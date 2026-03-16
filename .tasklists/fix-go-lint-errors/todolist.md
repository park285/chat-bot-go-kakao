[todolist]
task-id: fix-go-lint-errors
task: Replace lint-policy workarounds with actual golangci-lint fixes
goal: Re-enable the relaxed lint rules and make `golangci-lint run` pass through real code fixes.
- [x] Scope the request and inspect lint configuration
  Checked repo guidance, `.golangci.yml`, `go.mod`, and existing tasklists.
- [x] Capture the current `golangci-lint run` failures and group them by area
  `golangci-lint run` reports 465 issues. Highest-count linters: `gocritic` 107, `wrapcheck` 84, `errcheck` 51, `revive` 41, `noctx` 40. Highest-count files include `internal/bot/service.go`, `internal/security/rulepack.go`, `internal/app/app.go`, `internal/memory/store.go`, and several test files with repeated `noctx`/`errcheck`.
- [x] Restore the lint rules that were relaxed as a workaround
  Re-enabled the disabled lint buckets and removed workaround exclusions. Fresh strict baseline on 2026-03-16: 425 issues.
- [x] Fix the resulting failures in production code with minimal real changes
  Final production-side cleanup removed remaining `gocritic`, `wrapcheck`, `wsl_v5`, `interfacebloat`, `maintidx`, and `gocognit` hotspots through real code changes in `internal/admin`, `internal/bot`, `internal/app`, `internal/config`, `internal/prompt`, `internal/iris`, `internal/memoryhttp`, `internal/observability`, `internal/security`, `internal/memory`, `internal/memoryapp`, `internal/memoryqueue`, and supporting packages.
- [x] Fix the resulting failures in tests without suppressing them
  Test-side cleanup removed the remaining strict-lint failures by restructuring helpers/subtests and adjusting signatures in `internal/memory`, `internal/security`, `internal/session`, `internal/memoryhttp`, and other affected packages without adding exceptions.
- [x] Re-run `golangci-lint run` and `go test ./...` with the stricter configuration
  Fresh verification on 2026-03-16: `golangci-lint run` -> `0 issues`, `go test ./...` -> pass.
- [x] Reconcile the final state against the request and summarize what was actually fixed
  The relaxed `.golangci.yml` workaround remains removed, strict lint now passes through code changes only, and public behavior was preserved while reducing residual complexity through helper extraction and signature cleanup.
