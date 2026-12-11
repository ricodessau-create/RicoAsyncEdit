# Contributing to RicoAsyncEdit

## Before implementation

- Keep changes small and reviewable.
- Record the upstream FAWE commit/tag that the work is based on.
- Preserve upstream license and copyright notices.
- Do not replace upstream implementations with simplified stubs.
- Add or update tests for every behavior change.

## Compatibility rules

- Target Paper 26.4 first; record the exact Paper build used in each test run.
- Use Paper/Bukkit APIs for supported operations.
- Isolate unavoidable NMS or implementation-specific access in version adapters.
- Follow Paper's region/thread ownership and scheduler rules. Never assume that arbitrary asynchronous Bukkit world access is safe.
- Do not advertise support for a version that has not passed the compatibility suite.

## Definition of done

A change is complete only when:

1. The project compiles with the pinned JDK and Gradle wrapper.
2. Relevant unit and integration tests pass.
3. No existing FAWE feature or compatibility contract regresses.
4. Cancellation, error handling, and resource cleanup are covered where applicable.
5. The change is documented.

## Releases

A release must identify its upstream base, Paper build range, Java requirement, test results, known limitations, and included downstream patches. A green compile alone is not sufficient.
