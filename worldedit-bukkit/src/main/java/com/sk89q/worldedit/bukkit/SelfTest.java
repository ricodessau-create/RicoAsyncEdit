/*
 * WorldEdit, a Minecraft world manipulation toolkit
 * Copyright (C) sk89q <http://www.sk89q.com>
 * Copyright (C) WorldEdit team and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.BuiltInClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardReader;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import com.sk89q.worldedit.function.mask.BlockTypeMask;
import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.function.operation.Operations;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.session.ClipboardHolder;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.biome.BiomeTypes;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.Callable;
import java.util.logging.Logger;

/**
 * Optional runtime self-test for CI. Only active when the environment variable {@code RICO_SELFTEST} is set to
 * {@code 1}; it does nothing on normal servers. It exercises real editing through the WorldEdit API (set, replace,
 * undo, copy/paste, biomes, fluids, regeneration, schematic round-trip) and logs {@code RICO-SELFTEST} lines.
 */
final class SelfTest implements Listener {

    private static final Logger LOG = Logger.getLogger("RicoAsyncEdit-SelfTest");

    private final WorldEditPlugin plugin;
    private int failures;

    private SelfTest(WorldEditPlugin plugin) {
        this.plugin = plugin;
    }

    static void registerIfEnabled(WorldEditPlugin plugin) {
        if (!"1".equals(System.getenv("RICO_SELFTEST"))) {
            return;
        }
        Bukkit.getPluginManager().registerEvents(new SelfTest(plugin), plugin);
    }

    @EventHandler
    public void onLoad(ServerLoadEvent event) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, this::runAll);
    }

    private void step(String name, Callable<Boolean> body) {
        try {
            if (Boolean.TRUE.equals(body.call())) {
                LOG.info("RICO-SELFTEST PASS " + name);
            } else {
                failures++;
                LOG.severe("RICO-SELFTEST FAIL " + name);
            }
        } catch (Throwable t) {
            failures++;
            LOG.severe("RICO-SELFTEST FAIL " + name + " threw " + t);
            t.printStackTrace();
        }
    }

    private EditSession session(World world) {
        return WorldEdit.getInstance().newEditSession(world);
    }

    private void runAll() {
        World world = BukkitAdapter.adapt(Bukkit.getWorlds().get(0));
        BlockVector3 min = BlockVector3.at(5000, 80, 5000);
        BlockVector3 max = BlockVector3.at(5019, 89, 5019);
        CuboidRegion region = new CuboidRegion(world, min, max);
        BlockVector3 probe = BlockVector3.at(5005, 85, 5005);
        BlockVector3 pasteAt = BlockVector3.at(5100, 80, 5100);
        BlockVector3 pasteProbe = BlockVector3.at(5105, 85, 5105);
        BlockVector3 waterProbe = BlockVector3.at(5010, 95, 5010);

        step("set", () -> {
            try (EditSession s = session(world)) {
                s.setBlocks((com.sk89q.worldedit.regions.Region) region, (com.sk89q.worldedit.function.pattern.Pattern) BlockTypes.STONE.getDefaultState());
            }
            try (EditSession s = session(world)) {
                return s.getBlock(probe).getBlockType() == BlockTypes.STONE;
            }
        });

        step("replace", () -> {
            try (EditSession s = session(world)) {
                s.replaceBlocks(region, new BlockTypeMask(s, BlockTypes.STONE), BlockTypes.OAK_PLANKS.getDefaultState());
            }
            try (EditSession s = session(world)) {
                return s.getBlock(probe).getBlockType() == BlockTypes.OAK_PLANKS;
            }
        });

        step("undo", () -> {
            EditSession edit = session(world);
            edit.setBlocks((com.sk89q.worldedit.regions.Region) region, (com.sk89q.worldedit.function.pattern.Pattern) BlockTypes.GOLD_BLOCK.getDefaultState());
            edit.close();
            try (EditSession s = session(world)) {
                if (s.getBlock(probe).getBlockType() != BlockTypes.GOLD_BLOCK) {
                    return false;
                }
            }
            EditSession undo = session(world);
            edit.undo(undo);
            undo.close();
            try (EditSession s = session(world)) {
                return s.getBlock(probe).getBlockType() == BlockTypes.OAK_PLANKS;
            }
        });

        BlockArrayClipboard[] clip = new BlockArrayClipboard[1];
        step("copy", () -> {
            clip[0] = new BlockArrayClipboard(region);
            try (EditSession s = session(world)) {
                ForwardExtentCopy copy = new ForwardExtentCopy(s, region, clip[0], region.getMinimumPoint());
                Operations.complete(copy);
            }
            return clip[0].getBlock(BlockVector3.at(5, 5, 5).add(min)).getBlockType() == BlockTypes.OAK_PLANKS;
        });

        step("paste", () -> {
            try (EditSession s = session(world)) {
                Operations.complete(new ClipboardHolder(clip[0]).createPaste(s).to(pasteAt).build());
            }
            try (EditSession s = session(world)) {
                return s.getBlock(pasteProbe).getBlockType() == BlockTypes.OAK_PLANKS;
            }
        });

        step("schematic-roundtrip", () -> {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try (ClipboardWriter w = BuiltInClipboardFormat.SPONGE_V3_SCHEMATIC.getWriter(out)) {
                w.write(clip[0]);
            }
            try (ClipboardReader r = BuiltInClipboardFormat.SPONGE_V3_SCHEMATIC.getReader(new ByteArrayInputStream(out.toByteArray()))) {
                Clipboard read = r.read();
                return read.getDimensions().equals(clip[0].getDimensions())
                        && read.getBlock(read.getMinimumPoint().add(5, 5, 5)).getBlockType() == BlockTypes.OAK_PLANKS;
            }
        });

        step("biome", () -> {
            try (EditSession s = session(world)) {
                s.setBiome(probe, BiomeTypes.DESERT);
            }
            try (EditSession s = session(world)) {
                return s.getBiome(probe) == BiomeTypes.DESERT;
            }
        });

        step("water", () -> {
            try (EditSession s = session(world)) {
                s.setBlock(waterProbe, BlockTypes.WATER.getDefaultState());
            }
            try (EditSession s = session(world)) {
                return s.getBlock(waterProbe).getBlockType() == BlockTypes.WATER;
            }
        });

        step("regenerate", () -> {
            boolean ok;
            try (EditSession s = session(world)) {
                ok = world.regenerate(region, s);
            }
            try (EditSession s = session(world)) {
                return ok && s.getBlock(probe).getBlockType() != BlockTypes.OAK_PLANKS;
            }
        });

        LOG.info("RICO-SELFTEST DONE failures=" + failures);
    }
}
