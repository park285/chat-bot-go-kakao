package scripts

import (
	jsonv2 "encoding/json/v2"
	"os"
	"os/exec"
	"path/filepath"
	"reflect"
	"regexp"
	"slices"
	"strings"
	"testing"
)

var nilawayVersionPin = regexp.MustCompile(`(?m)^NILAWAY_VERSION="v[0-9]+\.[0-9]+\.[0-9]+-[0-9]{14}-[0-9a-f]{12}"$`)

func TestPrePushGateRunsPartitionRaceSuiteWithPostgres(t *testing.T) {
	path := filepath.Join(repoRoot(t), "scripts", "ci", "pre-push-gate.sh")

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read pre-push gate: %v", err)
	}

	script := string(data)

	phaseStart := strings.Index(script, "run_reusable_phase() {")
	phaseEnd := strings.Index(script, "run_freshness_phase() {")

	if phaseStart < 0 || phaseEnd < 0 || phaseStart >= phaseEnd {
		t.Fatal("reusable phase must exist")
	}

	reusable := script[phaseStart:phaseEnd]
	provision := strings.Index(reusable, "\n  provision_db_for_tests\n")
	partition := strings.Index(reusable, "\n  compute_test_partition\n")
	raceScope := strings.Index(reusable, "\n  partition_race_scope \\\n    ./internal/bot/... \\\n    ./internal/config/... \\\n    ./internal/cliproxy/... \\\n    ./internal/storage/webhookinbox/...\n")
	raceDB := strings.Index(reusable, "go test -race -count=1 -p=1 \"${RACE_DB_PARTITION[@]}\"")
	cleanup := strings.Index(reusable, "\n  cleanup_ephemeral_postgres\n")

	if provision < 0 || partition < 0 || raceScope < 0 || raceDB < 0 || cleanup < 0 {
		t.Fatal("pre-push gate must provision PostgreSQL, partition the suite, run the partition race suite, and clean up")
	}

	if provision >= partition || partition >= raceScope || raceScope >= raceDB || raceDB >= cleanup {
		t.Fatal("partitioned race suite must run while ephemeral PostgreSQL is available")
	}
}

func TestPrePushGateProfileManifest(t *testing.T) {
	path := filepath.Join(repoRoot(t), "scripts", "ci", "pre-push-gate-profile-v1.json")

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read gate profile: %v", err)
	}

	var got map[string]any

	if err := jsonv2.Unmarshal(data, &got); err != nil {
		t.Fatalf("decode gate profile: %v", err)
	}

	want := map[string]any{
		"schema_version": float64(1),
		"protocol":       "iris-stack-pre-push-gate-v1",
		"profile_id":     "chat-bot-go-kakao-v1",
	}
	if !reflect.DeepEqual(got, want) {
		t.Fatalf("gate profile mismatch: got %#v, want %#v", got, want)
	}
}

func requireSectionContains(t *testing.T, section, sectionName string, needles []string) {
	t.Helper()

	for _, needle := range needles {
		if !strings.Contains(section, needle) {
			t.Errorf("%s missing %q", sectionName, needle)
		}
	}
}

func requireSectionLacks(t *testing.T, section, sectionName string, needles []string) {
	t.Helper()

	for _, needle := range needles {
		if strings.Contains(section, needle) {
			t.Errorf("%s must not contain %q", sectionName, needle)
		}
	}
}

func TestPrePushGateDefaultPhaseOrderAndOwnership(t *testing.T) {
	path := filepath.Join(repoRoot(t), "scripts", "ci", "pre-push-gate.sh")

	data, err := os.ReadFile(path) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read pre-push gate: %v", err)
	}

	script := string(data)

	found := strings.Contains(script, "  run_reusable_phase\n  run_freshness_phase\n  run_ambient_phase\n")
	if !found {
		t.Fatal("no-argument dispatcher must run reusable, freshness, then ambient")
	}

	reusableStart := strings.Index(script, "run_reusable_phase() {")
	freshnessStart := strings.Index(script, "run_freshness_phase() {")
	ambientStart := strings.Index(script, "run_ambient_phase() {")
	dispatchStart := strings.Index(script, "if [[ -z \"${requested_phase}\" ]]; then")

	if reusableStart < 0 || freshnessStart < 0 || ambientStart < 0 || dispatchStart < 0 {
		t.Fatal("all phase functions and the no-argument dispatcher must exist")
	}

	if reusableStart >= freshnessStart || freshnessStart >= ambientStart || ambientStart >= dispatchStart {
		t.Fatal("phase definitions must precede the dispatcher in execution order")
	}

	reusable := script[reusableStart:freshnessStart]
	freshness := script[freshnessStart:ambientStart]
	ambient := script[ambientStart:dispatchStart]

	requireSectionContains(t, reusable, "reusable phase", []string{
		"bash scripts/ci/check-workflow-secrets.sh",
		"run_self_test scripts/ci/lib/nilaway_test.sh",
		"run_self_test scripts/ci/lib/ephemeral-postgres_test.sh scripts/ci/lib/ephemeral-postgres.sh",
		"./scripts/build-go-binaries.sh",
		"run_nilaway",
		"compute_test_partition",
		`go test -count=1 -p=1 "${DB_TEST_PARTITION[@]}"`,
		`go test -count=1 "${NON_DB_TEST_PARTITION[@]}"`,
		`go test -race -count=1 -p=1 "${RACE_DB_PARTITION[@]}"`,
		`go test -race -count=1 "${RACE_NON_DB_PARTITION[@]}"`,
		"cleanup_ephemeral_postgres",
	})

	requireSectionLacks(t, reusable, "reusable phase (unpartitioned suite)", []string{
		"go mod tidy -diff",
		"go test -count=1 -p=1 ./...",
		"go test -count=1 ./...",
		"go test -race -count=1 ./...",
	})

	requireSectionContains(t, freshness, "freshness phase", []string{"go mod tidy -diff"})

	if !strings.Contains(freshness, "go install \"golang.org/x/vuln/cmd/govulncheck@${GOVULNCHECK_VERSION}\"") ||
		!strings.Contains(freshness, "\"${govulncheck_bin}\" ./...") {
		t.Error("freshness phase must own pinned govulncheck installation and scan")
	}

	if !strings.Contains(ambient, "GOWORK=\"${ROOT_DIR}/../go.work\" go build ./...") {
		t.Error("ambient phase must own the sibling workspace build")
	}

	if strings.Contains(reusable, "govulncheck") || strings.Contains(reusable, "workspace compatibility smoke") {
		t.Error("reusable phase must not absorb freshness or ambient commands")
	}
}

func TestPrePushGateNilAwayContract(t *testing.T) {
	root := repoRoot(t)

	gateData, err := os.ReadFile(filepath.Join(root, "scripts", "ci", "pre-push-gate.sh")) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read pre-push gate: %v", err)
	}

	toolingData, err := os.ReadFile(filepath.Join(root, "scripts", "ci", "lib", "nilaway.sh")) //nolint:gosec // 테스트가 저장소의 고정 경로만 읽는다.
	if err != nil {
		t.Fatalf("read NilAway tooling: %v", err)
	}

	gate := string(gateData)
	tooling := string(toolingData)

	if !nilawayVersionPin.MatchString(tooling) {
		t.Error("NilAway tooling must pin NILAWAY_VERSION to a module pseudo-version literal")
	}

	for _, fragment := range []string{
		`NILAWAY_GOMEMLIMIT="${NILAWAY_GOMEMLIMIT:-10GiB}"`,
		`NILAWAY_VERSION="${NILAWAY_VERSION}" bash "${tooling_dir}/nilaway-models/build.sh"`,
		`GOFLAGS="${GOFLAGS:+${GOFLAGS} }-mod=readonly"`,
		`go vet -p 1 -vettool="${bin}" -pretty-print -exclude-test-files=false`,
		`-include-errors-in-files="${root}" ./...`,
	} {
		if !strings.Contains(tooling, fragment) {
			t.Errorf("NilAway tooling missing %q", fragment)
		}
	}

	for _, fragment := range []string{
		`"nilaway=${NILAWAY_VERSION}"`,
		`"nilaway_gomemlimit=${NILAWAY_GOMEMLIMIT}"`,
		`source "${ROOT_DIR}/scripts/ci/lib/nilaway.sh"`,
	} {
		if !strings.Contains(gate, fragment) {
			t.Errorf("pre-push gate missing %q", fragment)
		}
	}

	if strings.Contains(tooling, "-exclude-test-files=true") || strings.Contains(gate, "RUN_NILAWAY") {
		t.Error("blocking NilAway gate must not exclude test files or expose a skip switch")
	}
}

func TestPrePushGateFingerprintProtocol(t *testing.T) {
	root := repoRoot(t)
	dockerStubDir := t.TempDir()
	dockerStub := filepath.Join(dockerStubDir, "docker")

	realGit, lookupErr := exec.LookPath("git")
	if lookupErr != nil {
		t.Fatalf("locate git: %v", lookupErr)
	}

	if writeErr := os.WriteFile(dockerStub, []byte("#!/usr/bin/env bash\nprintf '%s\\n' '27.5.1|27.5.1'\n"), 0o755); writeErr != nil { //nolint:gosec // 실행 전용 임시 테스트 fixture다.
		t.Fatalf("write docker stub: %v", writeErr)
	}

	gitStub := filepath.Join(dockerStubDir, "git")
	gitScript := "#!/usr/bin/env bash\n" +
		"if [[ \"$*\" == 'status --porcelain=v1 --untracked-files=all' ]]; then\n" +
		"  [[ -n \"${MOCK_GIT_STATUS_FAIL:-}\" ]] && exit 42\n" +
		"  [[ -n \"${MOCK_GIT_DIRTY:-}\" ]] && printf '?? dirty\\n'\n" +
		"  exit 0\n" +
		"fi\n" +
		"exec \"${REAL_GIT:?}\" \"$@\"\n"

	if writeErr := os.WriteFile(gitStub, []byte(gitScript), 0o755); writeErr != nil { //nolint:gosec // 실행 전용 임시 테스트 fixture다.
		t.Fatalf("write git stub: %v", writeErr)
	}

	cmd := exec.CommandContext(t.Context(), "bash", "scripts/ci/pre-push-gate.sh", "--phase=fingerprint")

	cmd.Dir = root

	cmd.Env = append(os.Environ(),
		"PATH="+dockerStubDir+string(os.PathListSeparator)+os.Getenv("PATH"),
		"REAL_GIT="+realGit,
		"BASE_SHA=",
		"HEAD_SHA=",
		"PRE_PUSH_MODE=fast",
		"RUN_DB_TESTS=true",
		"TEST_DATABASE_URL=",
		"DB_TEST_IMAGE=registry.invalid/private:credential-bearing-value@sha256:22c89fe0d0f507606260237fd55e51f6137f58b2d5bcf6152242b96d9fe8f9a4",
	)

	output, err := cmd.Output()
	if err != nil {
		t.Fatalf("fingerprint phase: %v", err)
	}

	assertPrePushFingerprint(t, output)

	dirtyCmd := exec.CommandContext(t.Context(), "bash", "scripts/ci/pre-push-gate.sh", "--phase=fingerprint")

	dirtyCmd.Dir = root

	dirtyCmd.Env = slices.Clone(cmd.Env)
	dirtyCmd.Env = append(dirtyCmd.Env, "MOCK_GIT_DIRTY=1")

	if err := dirtyCmd.Run(); err == nil {
		t.Fatal("fingerprint must reject a dirty repository")
	}

	statusFailCmd := exec.CommandContext(t.Context(), "bash", "scripts/ci/pre-push-gate.sh", "--phase=fingerprint")

	statusFailCmd.Dir = root

	statusFailCmd.Env = slices.Clone(cmd.Env)
	statusFailCmd.Env = append(statusFailCmd.Env, "MOCK_GIT_STATUS_FAIL=1")

	if err := statusFailCmd.Run(); err == nil {
		t.Fatal("fingerprint must reject git status failure")
	}
}

func TestPrePushGateDocsOnlyReusableStillRunsReleaseCheck(t *testing.T) {
	root := repoRoot(t)
	stubDir := t.TempDir()
	logPath := filepath.Join(stubDir, "calls.log")
	pythonCommand := exec.CommandContext(t.Context(), filepath.Join(root, "scripts", "ci", "python-runner.sh"), "--print-interpreter") //nolint:gosec // repository의 고정 runner만 실행합니다.

	pythonCommand.Dir = root

	pythonOutput, err := pythonCommand.Output()
	if err != nil {
		t.Fatalf("select Python runtime: %v", err)
	}

	pythonBin := strings.TrimSpace(string(pythonOutput))
	if pythonBin == "" {
		t.Fatal("selected Python runtime is empty")
	}

	if writeErr := os.WriteFile(filepath.Join(stubDir, "bash"), []byte("#!/bin/bash\nprintf 'bash %s\\n' \"$*\" >>\"${GATE_TEST_LOG:?}\"\n"), 0o755); writeErr != nil { //nolint:gosec // 실행 전용 임시 테스트 fixture다.
		t.Fatalf("write bash stub: %v", writeErr)
	}

	gitScript := "#!/bin/bash\n" +
		"if [[ \"${1:-}\" == diff && \"${2:-}\" == --name-only ]]; then printf 'docs/cache.md\\n'; exit 0; fi\n" +
		"exit 1\n"
	if writeErr := os.WriteFile(filepath.Join(stubDir, "git"), []byte(gitScript), 0o755); writeErr != nil { //nolint:gosec // 실행 전용 임시 테스트 fixture다.
		t.Fatalf("write git stub: %v", writeErr)
	}

	cmd := exec.CommandContext(t.Context(), "/usr/bin/bash", "scripts/ci/pre-push-gate.sh", "--phase=reusable")

	cmd.Dir = root

	cmd.Env = append(os.Environ(),
		"PATH="+stubDir+string(os.PathListSeparator)+os.Getenv("PATH"),
		"GATE_TEST_LOG="+logPath,
		"BASE_SHA=1111111111111111111111111111111111111111",
		"HEAD_SHA=2222222222222222222222222222222222222222",
		"PRE_PUSH_MODE=fast",
		"RUN_DB_TESTS=true",
		"TEST_DATABASE_URL=",
		"CI_PYTHON_BIN="+pythonBin,
		"CI_PYTHON_RUNTIME_ROOT="+root,
	)

	if output, runErr := cmd.CombinedOutput(); runErr != nil {
		t.Fatalf("docs-only reusable phase: %v; output=%s", runErr, output)
	}

	logData, err := os.ReadFile(logPath) //nolint:gosec // 테스트 임시 파일이다.
	if err != nil {
		t.Fatalf("read gate log: %v", err)
	}

	if !strings.Contains(string(logData), "scripts/check-release-version.sh") {
		t.Fatalf("docs-only reusable phase skipped release check: %q", logData)
	}
}

func TestPrePushGateFingerprintRejectsLegacyDBOverrides(t *testing.T) {
	cmd := exec.CommandContext(t.Context(), "bash", "scripts/ci/pre-push-gate.sh", "--phase=fingerprint")

	cmd.Dir = repoRoot(t)

	cmd.Env = append(os.Environ(), "RUN_DB_TESTS=false", "TEST_DATABASE_URL=")

	if err := cmd.Run(); err == nil {
		t.Fatal("fingerprint must fail so legacy DB overrides fall back to the no-argument path")
	}
}

func TestPrePushGateRejectsUnknownArguments(t *testing.T) {
	cmd := exec.CommandContext(t.Context(), "bash", "scripts/ci/pre-push-gate.sh", "--phase=unknown")

	cmd.Dir = repoRoot(t)

	if err := cmd.Run(); err == nil {
		t.Fatal("unknown phase must fail")
	}
}

func assertPrePushFingerprint(t *testing.T, output []byte) {
	t.Helper()

	if strings.Contains(string(output), "credential-bearing-value") || strings.Count(strings.TrimSpace(string(output)), "\n") != 0 {
		t.Fatalf("fingerprint must be one JSON object without raw environment values: %q", output)
	}

	var got map[string]any

	if err := jsonv2.Unmarshal(output, &got); err != nil {
		t.Fatalf("decode fingerprint: %v; output=%q", err, output)
	}

	wantKeys := []string{"effective_base_sha", "profile_id", "profile_inputs_fingerprint", "route_fingerprint", "schema_version", "toolchain_fingerprint"}
	gotKeys := make([]string, 0, len(got))

	for key := range got {
		gotKeys = append(gotKeys, key)
	}

	slices.Sort(gotKeys)

	if !reflect.DeepEqual(gotKeys, wantKeys) {
		t.Fatalf("fingerprint keys: got %v, want %v", gotKeys, wantKeys)
	}

	if got["schema_version"] != float64(1) || got["profile_id"] != "chat-bot-go-kakao-v1" || got["effective_base_sha"] != "" {
		t.Fatalf("unexpected fixed fingerprint fields: %#v", got)
	}

	hex64 := regexp.MustCompile(`^[0-9a-f]{64}$`)

	for _, key := range []string{"route_fingerprint", "toolchain_fingerprint", "profile_inputs_fingerprint"} {
		value, ok := got[key].(string)
		if !ok || !hex64.MatchString(value) {
			t.Errorf("%s must be lowercase 64-hex, got %#v", key, got[key])
		}
	}
}
