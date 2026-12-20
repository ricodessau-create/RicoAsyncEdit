package com.sk89q.worldedit.bukkit.adapter.impl.fawe.v26_4;

import net.minecraft.util.ProblemReporter;

/**
 * Simple {@link ProblemReporter.Problem} implementation. Since Minecraft 26.4 {@code Problem} is no longer a
 * functional interface, so the former lambdas are replaced by this small value class.
 */
final class LinProblem implements ProblemReporter.Problem {

    private final String description;
    private final boolean error;

    private LinProblem(final String description, final boolean error) {
        this.description = description;
        this.error = error;
    }

    static LinProblem error(final String description) {
        return new LinProblem(description, true);
    }

    @Override
    public String description() {
        return this.description;
    }

    @Override
    public boolean isError() {
        return this.error;
    }

}
