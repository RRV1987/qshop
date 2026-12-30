## Summary

<!-- What changed and why (2–5 lines). -->

## Related Issues / Decisions

<!-- e.g. QSHOP-12; DEC-040, DEC-064, DEC-069 -->

## Author Checklist (Completed Before Review)

- [ ] **Scope:** Changes are focused on a single task; no unrelated modifications.
- [ ] **Tests:** Tests are added or updated where needed; `./gradlew clean check` passes locally.
- [ ] **Documentation:** README, `docs/`, OpenAPI, or ADRs updated (or N/A).
- [ ] **Migrations:** Flyway migrations included and verified (or N/A).
- [ ] **No secrets:** No credentials, tokens, or sensitive data committed.
- [ ] **Style:** `./gradlew spotlessCheck` passes (or changes are pure formatting under `style:`).

## Merge policy (DEC-064)

- Technical review verdict is recorded by the reviewer in a PR comment titled **Technical review** (`Approved` or `Changes requested`).
- The author merges only after **Approved** and a green CI check (`Gradle Check`).
- No exceptions for small changes.