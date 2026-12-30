# Contributing Guide

This document outlines the branch naming conventions, commit standards, and pull request workflow for the repository (aligned with **DEC-040**, **DEC-064**, and **DEC-069**).

## Branch Naming Rules

Create a dedicated branch from `main` for every task using the format `<type>/<issue-key>-<short-description>`:

- `feature/QSHOP-12-quality-baseline` — new features or engineering improvements
- `fix/QSHOP-15-order-validation` — bug fixes
- `chore/QSHOP-20-update-dependencies` — maintenance, dependencies, and build configuration
- `docs/QSHOP-22-api-readme` — documentation updates
- `refactor/QSHOP-25-payment-module` — code refactoring without behavior changes
- `test/QSHOP-28-modulith-events` — adding or updating tests

Use lowercase letters and hyphens (`kebab-case`) for the description.

## Commit Messages (Conventional Commits)

Follow the [Conventional Commits](https://conventionalcommits.org) specification (**DEC-040**), referencing the issue key in parentheses:

```text
<type>(<optional-scope>): <description> (<issue-key>)
```

### Allowed Types
- `feat`: A new feature
- `fix`: A bug fix
- `chore`: Build process, dependencies, or auxiliary tool changes
- `docs`: Documentation-only changes
- `style`: Code formatting changes (Spotless / AOSP style) with no logic impact
- `refactor`: Code change that neither fixes a bug nor adds a feature
- `test`: Adding or correcting tests
- `ci`: Changes to CI configuration files and scripts

### Examples
- `feat(catalog): add product search endpoint (QSHOP-14)`
- `fix(flyway): correct event_publication index migration (QSHOP-15)`
- `chore(ci): add Spotless, JaCoCo, Dependabot, and PR conventions (QSHOP-12)`

## Code Quality & Local Verification

Before opening a pull request, ensure formatting and tests pass locally:

```bash
./gradlew spotlessApply
./gradlew clean check
```

## Pull Request & Review Process

1. Open a pull request targeting `main` and complete the **Author Checklist** in the PR description.
2. Ensure all CI checks (`Gradle Check`) pass.
3. Obtain a technical review verdict (**Approved** or **Changes requested**) according to **DEC-064**.
4. Merge only after receiving an **Approved** verdict and a green CI status.
