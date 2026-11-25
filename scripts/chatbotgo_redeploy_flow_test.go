package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"slices"
	"strconv"
	"strings"
	"syscall"
	"testing"
)

const (
	chatbotgoFlowOldImage         = "1111111111111111111111111111111111111111111111111111111111111111"
	chatbotgoFlowNewImage         = "2222222222222222222222222222222222222222222222222222222222222222"
	chatbotgoFlowPostgresImage    = "085329dbeb20e68f3eb57a46c47b3b38f9bf912163897e64d1a6dd6fab9c31d0"
	chatbotgoFlowBotService       = "chatbotgo-bot.service"
	chatbotgoFlowMigrateStart     = "systemctl start chatbotgo-db-migrate.service"
	chatbotgoFlowNoBuild          = "--no-build"
	chatbotgoFlowInstalledAppOnly = "--installed-app-only"
	chatbotgoSourceRunID          = "0123456789abcdef0123456789abcdef01234567"
)

var chatbotgoFlowSecrets = chatbotgoFlowCanaries(
	"POSTGRES_PASSWORD",
	"CHATBOT_DB_PASSWORD",
	"CHATBOT_DB_MIGRATOR_PASSWORD",
	"POSTGRES_EXPORTER_PASSWORD",
	"OPENAI_API_KEY",
	"IRIS_BOT_TOKEN",
	"IRIS_WEBHOOK_TOKEN",
	"DATABASE_MIGRATION_URL",
)

var chatbotgoFlowMigrationURL = "postgres://chatbot_migrator:" + chatbotgoFlowSecrets["DATABASE_MIGRATION_URL"] +
	"@postgres:5432/chatbot?sslmode=verify-full"

func chatbotgoFlowCanaries(keys ...string) map[string]string {
	values := make(map[string]string, len(keys))
	for _, key := range keys {
		values[key] = strings.ToLower(strings.ReplaceAll(key, "_", "-")) + "-canary-" + strconv.Itoa(len(key))
	}

	return values
}

type chatbotgoFlowFixture struct {
	fakeState  string
	stateFile  string
	quadletDir string
	commonEnv  string
	script     string
	root       string
	env        []string
}

func newChatbotgoFlowFixture(t *testing.T) *chatbotgoFlowFixture {
	t.Helper()

	root, err := filepath.EvalSymlinks(t.TempDir())
	if err != nil {
		t.Fatal(err)
	}

	secrets := filepath.Join(root, "stack-secrets")
	fake := writeChatbotgoFlowProgram(t, root, secrets)
	stateDir := filepath.Join(root, "var", "lib", "chat-bot-go-kakao")
	f := &chatbotgoFlowFixture{
		root:       root,
		script:     filepath.Join(root, "scripts", "chatbotgo-redeploy.sh"),
		fakeState:  filepath.Join(root, "fake-state"),
		stateFile:  filepath.Join(stateDir, "quadlet.env"),
		quadletDir: filepath.Join(root, "etc", "containers", "systemd", "chat-bot-go-kakao"),
		commonEnv:  filepath.Join(secrets, "common.env"),
	}

	writeChatbotgoFlowInputs(t, root, secrets)
	f.writeCommonEnv(t, "192.0.2.10")
	f.writeMCSPolicies(t)

	canaries := make([]string, 0, len(chatbotgoFlowSecrets))
	for _, secret := range chatbotgoFlowSecrets {
		canaries = append(canaries, secret)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "canaries"), strings.Join(canaries, "\n")+"\n", 0o600)

	f.env = []string{
		"PATH=" + fake + ":" + os.Getenv("PATH"),
		"HOME=" + root,
		"TMPDIR=" + filepath.Join(root, "tmp"),
		"CHATBOTGO_UID=" + strconv.Itoa(os.Getuid()),
		"CHATBOTGO_GID=" + strconv.Itoa(os.Getgid()),
		"CHATBOTGO_COMMON_ENV_FILE=" + f.commonEnv,
		"CHATBOTGO_QUADLET_DIR=" + f.quadletDir,
		"CHATBOTGO_STATE_DIR=" + stateDir,
		"CHATBOTGO_QUADLET_GENERATOR=" + filepath.Join(fake, "quadlet"),
		"FAKE_STATE=" + f.fakeState,
		"FAKE_STATE_FILE=" + f.stateFile,
		"FAKE_QUADLET_DIR=" + f.quadletDir,
		"FAKE_PLATFORM=linux/arm64",
		"FAKE_PG_ID=" + chatbotgoFlowPostgresImage,
	}

	return f
}

func writeChatbotgoFlowProgram(t *testing.T, root, secrets string) string {
	t.Helper()

	repo := repoRoot(t)

	for _, rel := range []string{
		"deploy", "scripts/chatbotgo-redeploy.sh", "scripts/db", "scripts/init-db", "internal/storage/dbmigrate/queries",
		"scripts/lib/chatbotgo-image-candidate.sh", "scripts/lib/chatbotgo-quadlet.sh", "scripts/lib/chatbotgo-resume-activation.sh",
		"scripts/lib/chatbotgo-pg-major.sh", "scripts/lib/chatbotgo-installed-probe.sh", "scripts/lib/chatbotgo-valkey-cutover.sh",
	} {
		writeChatbotgoFlowSymlink(t, filepath.Join(repo, rel), filepath.Join(root, rel))
	}

	writeChatbotgoFlowFile(t, filepath.Join(root, "scripts", "lib", "chatbotgo-runtime-env.sh"), strings.Join([]string{
		". " + shellQuote(filepath.Join(repo, "scripts", "lib", "chatbotgo-runtime-env.sh")),
		"CHATBOTGO_BOT_ENV_FILE=" + shellQuote(filepath.Join(secrets, "bot.env")),
		"CHATBOTGO_MIGRATOR_ENV_FILE=" + shellQuote(filepath.Join(secrets, "migrator.env")),
		"require_runtime_secret_files() { :; }",
	}, "\n")+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(root, "scripts", "lib", "chatbotgo-build-metadata.sh"), chatbotgoFlowBuildMetadataStub, 0o600)

	fake := filepath.Join(root, "fake-bin")

	for name, content := range map[string]string{
		"podman": chatbotgoFlowFakePodman, "systemctl": chatbotgoFlowFakeSystemctl, "journalctl": chatbotgoFlowFakeJournalctl,
		"quadlet": chatbotgoFlowFakeQuadlet, "id": chatbotgoFlowFakeID, "go": chatbotgoFlowFakeGo, "python3": chatbotgoFlowFakePython,
	} {
		writeChatbotgoFlowFile(t, filepath.Join(fake, name), content, 0o700)
	}

	return fake
}

func writeChatbotgoFlowInputs(t *testing.T, root, secrets string) {
	t.Helper()

	writeChatbotgoFlowFile(t, filepath.Join(secrets, "bot.env"), strings.Join([]string{
		"DATABASE_URL=postgres://chatbot_runtime@postgres:5432/chatbot?sslmode=verify-full",
		"IRIS_BASE_URL=https://iris.example.test",
		"IRIS_BOT_TOKEN=" + chatbotgoFlowSecrets["IRIS_BOT_TOKEN"],
		"IRIS_WEBHOOK_TOKEN=" + chatbotgoFlowSecrets["IRIS_WEBHOOK_TOKEN"],
		"SERVER_PORT=31001",
		"VALKEY_USERNAME=chatbotgo-cache",
		"VALKEY_PASSWORD_FILE=/run/chatbotgo/secrets/valkey-cache-password",
		"VALKEY_TLS_CA_FILE=/run/chatbotgo/certs/iris-ca.pem",
		"VALKEY_URL=rediss://100.100.1.8:16380",
	}, "\n")+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(secrets, "migrator.env"), "DATABASE_MIGRATION_URL="+chatbotgoFlowMigrationURL+"\n", 0o600)
	writeChatbotgoFlowFile(t, filepath.Join(root, "logs", "bot-chatbotgo.log"), "", 0o600)

	if err := os.MkdirAll(filepath.Join(root, "tmp"), 0o700); err != nil {
		t.Fatal(err)
	}
}

func (f *chatbotgoFlowFixture) writeCommonEnv(t *testing.T, bindIP string) {
	t.Helper()

	keys := []string{"POSTGRES_PASSWORD", "CHATBOT_DB_PASSWORD", "CHATBOT_DB_MIGRATOR_PASSWORD", "POSTGRES_EXPORTER_PASSWORD", "OPENAI_API_KEY"}
	lines := make([]string, 0, len(keys)+3)

	lines = append(lines, "TAILSCALE_BIND_IP="+bindIP, "IRIS_PEER_IPV4=192.0.2.20", "IMAGE_QUOTA_DAILY=10")

	for _, key := range keys {
		lines = append(lines, key+"="+chatbotgoFlowSecrets[key])
	}

	writeChatbotgoFlowFile(t, f.commonEnv, strings.Join(lines, "\n")+"\n", 0o600)
}

func writeChatbotgoFlowSymlink(t *testing.T, target, link string) {
	t.Helper()

	if err := os.MkdirAll(filepath.Dir(link), 0o700); err != nil {
		t.Fatal(err)
	}

	if err := os.Symlink(target, link); err != nil {
		t.Fatal(err)
	}
}

func (f *chatbotgoFlowFixture) mcsPolicyDir(unit string) string {
	return filepath.Join(filepath.Dir(f.quadletDir), unit+".container.d")
}

func (f *chatbotgoFlowFixture) writeMCSPolicies(t *testing.T) {
	t.Helper()

	for _, unit := range []string{"postgres", "bot", "bot-preflight", "db-transport-preflight", "db-runtime-check", "db-migrate", "db-migrate-preflight"} {
		dir := f.mcsPolicyDir("chatbotgo-" + unit)
		writeChatbotgoFlowFile(t, filepath.Join(dir, "50-mcs-level.conf"), "[Container]\nSecurityLabelLevel=s0:c902,c903\n", 0o644)

		if err := os.Chmod(dir, 0o755); err != nil { //nolint:gosec // installed_mcs_policy는 Quadlet drop-in 디렉터리 권한 0755를 요구한다.
			t.Fatal(err)
		}
	}
}

func writeChatbotgoFlowFile(t *testing.T, path, content string, mode os.FileMode) {
	t.Helper()

	if err := os.MkdirAll(filepath.Dir(path), 0o700); err != nil {
		t.Fatal(err)
	}

	if err := os.WriteFile(path, []byte(content), mode); err != nil {
		t.Fatal(err)
	}
}

func (f *chatbotgoFlowFixture) deploy(t *testing.T, env ...string) (string, error) {
	t.Helper()

	return f.deployWith(t, []string{chatbotgoFlowNoBuild}, env...)
}

func (f *chatbotgoFlowFixture) deployWith(t *testing.T, args []string, env ...string) (string, error) {
	t.Helper()

	if err := os.WriteFile(filepath.Join(f.fakeState, "events"), nil, 0o600); err != nil {
		t.Fatal(err)
	}

	cmd := exec.CommandContext(t.Context(), "bash", append([]string{f.script}, args...)...) //nolint:gosec // 테스트가 만든 fixture 경로만 실행한다.

	cmd.Dir = f.root
	cmd.Env = append(slices.Clone(f.env), env...)

	output, err := cmd.CombinedOutput()

	return string(output), err
}

func (f *chatbotgoFlowFixture) mustDeploy(t *testing.T, env ...string) []string {
	t.Helper()

	args := []string{chatbotgoFlowNoBuild}

	if !f.exists("cutover-receipt") {
		args = append(args, "--fresh-install")
	}

	return f.mustDeployWith(t, args, env...)
}

func (f *chatbotgoFlowFixture) mustDeployWith(t *testing.T, args []string, env ...string) []string {
	t.Helper()

	output, err := f.deployWith(t, args, env...)
	if err != nil {
		t.Fatalf("redeploy failed: %v\n%s\nevents:\n%s", err, output, strings.Join(f.events(t), "\n"))
	}

	f.assertNoSecretExposure(t, output)

	return f.events(t)
}

func (f *chatbotgoFlowFixture) events(t *testing.T) []string {
	t.Helper()

	return strings.Split(strings.TrimSpace(readTempTextFile(t, filepath.Join(f.fakeState, "events"))), "\n")
}

func (f *chatbotgoFlowFixture) stateValue(t *testing.T, key string) string {
	t.Helper()

	for line := range strings.SplitSeq(readTempTextFile(t, f.stateFile), "\n") {
		if value, ok := strings.CutPrefix(line, key+"="); ok {
			return value
		}
	}

	return ""
}

func (f *chatbotgoFlowFixture) exists(name string) bool {
	_, err := os.Stat(filepath.Join(f.fakeState, name))

	return err == nil
}

func (f *chatbotgoFlowFixture) copyDeploySources(t *testing.T) string {
	t.Helper()

	target := filepath.Join(f.root, "deploy")
	if err := os.Remove(target); err != nil {
		t.Fatal(err)
	}

	if output, err := exec.CommandContext(t.Context(), "cp", "-a", filepath.Join(repoRoot(t), "deploy"), target).CombinedOutput(); err != nil { //nolint:gosec // 저장소 deploy를 테스트 임시 디렉터리로만 복사한다.
		t.Fatalf("copy deploy sources: %v\n%s", err, output)
	}

	return filepath.Join(target, "quadlet", "chat-bot-go-kakao")
}

func (f *chatbotgoFlowFixture) assertNoSecretExposure(t *testing.T, output string) {
	t.Helper()

	events := strings.Join(f.events(t), "\n")

	for key, secret := range chatbotgoFlowSecrets {
		if strings.Contains(output, secret) || strings.Contains(events, secret) {
			t.Fatalf("%s reached helper output or command argv:\n%s\nevents:\n%s", key, output, events)
		}
	}

	if strings.Contains(events, "podman environment exposed a secret") {
		t.Fatalf("secret value was exported to podman's environment:\n%s", events)
	}
}

func assertChatbotgoFlowOrder(t *testing.T, events []string, want ...string) {
	t.Helper()

	next := 0

	for _, event := range events {
		if next < len(want) && event == want[next] {
			next++
		}
	}

	if next < len(want) {
		t.Fatalf("event %q missing or out of order:\n%s", want[next], strings.Join(events, "\n"))
	}
}

func countChatbotgoFlowEvents(events []string, prefix string) int {
	count := 0

	for _, event := range events {
		if strings.HasPrefix(event, prefix) {
			count++
		}
	}

	return count
}

func TestChatbotgoRedeployFlowPreflightsBeforeInfrastructureOnFreshHost(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	image := "sha256:" + chatbotgoFlowOldImage
	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		"quadlet -dryrun",
		"systemctl mask "+chatbotgoFlowBotService+" deployed=",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-db-transport-preflight.service candidate="+image+" deployed="+image,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+image,
		"podman secret create --replace chatbotgo-postgres-password -",
		"systemctl start chatbotgo-postgres.service",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		chatbotgoFlowMigrateStart+" candidate="+image+" deployed="+image,
		"import --fresh-install",
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+image,
	)

	if got := countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService); got != 1 || f.exists("bot-masked") {
		t.Fatalf("bot started %d times (masked=%v), want once after migration and unmasked:\n%s", got, f.exists("bot-masked"), strings.Join(events, "\n"))
	}

	for _, spec := range []string{
		"chatbotgo-postgres-password:POSTGRES_PASSWORD", "chatbotgo-db-password:CHATBOT_DB_PASSWORD",
		"chatbotgo-db-migrator-password:CHATBOT_DB_MIGRATOR_PASSWORD", "chatbotgo-postgres-exporter-password:POSTGRES_EXPORTER_PASSWORD",
	} {
		name, key, _ := strings.Cut(spec, ":")
		if got := readTempTextFile(t, filepath.Join(f.fakeState, "secret-"+name)); got != chatbotgoFlowSecrets[key] {
			t.Fatalf("podman secret %s stdin = %q, want common.env %s", name, got, key)
		}
	}

	if got := readTempTextFile(t, filepath.Join(f.fakeState, "secret-chatbotgo-migration-url")); got != chatbotgoFlowMigrationURL {
		t.Fatalf("migration URL secret stdin = %q, want the validated migrator.env value", got)
	}
}

func TestChatbotgoRedeployFlowStopsWriterBeforeMigrationAndSwitchesImageLast(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	oldImage, newImage := "sha256:"+chatbotgoFlowOldImage, "sha256:"+chatbotgoFlowNewImage
	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	assertChatbotgoFlowOrder(t, events,
		"quadlet -dryrun",
		"podman secret create --replace chatbotgo-migration-url -",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-db-transport-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl start chatbotgo-db-migrate-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl start chatbotgo-bot-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+oldImage,
		"systemctl start chatbotgo-postgres.service (already active)",
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
		"systemctl start chatbotgo-db-runtime-check.service candidate="+newImage+" deployed="+oldImage,
		chatbotgoFlowMigrateStart+" candidate="+newImage+" deployed="+oldImage,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+newImage,
	)

	if countChatbotgoFlowEvents(events, "import ") != 0 || countChatbotgoFlowEvents(events, "podman secret inspect --format {{.ID}} chatbotgo-valkey-import-password") != 0 {
		t.Fatal("완료된 DB를 재배포하면서 이미 이관한 원본 또는 자격에 접근함")
	}

	if got := countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart); got != 1 {
		t.Fatalf("migration ran %d times, want exactly once:\n%s", got, strings.Join(events, "\n"))
	}

	if got := countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) +
		countChatbotgoFlowEvents(events, "systemctl restart "+chatbotgoFlowBotService); got != 1 {
		t.Fatalf("bot started %d times, want once after migration:\n%s", got, strings.Join(events, "\n"))
	}

	if f.stateValue(t, "CHATBOTGO_IMAGE") != newImage || f.exists("bot-masked") {
		t.Fatal("successful redeploy must leave the candidate deployed and the bot unmasked")
	}
}

func TestChatbotgoRedeployFlowOwnsCheckedOutLogDirectory(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	logs := filepath.Join(f.root, "logs")

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	info, err := os.Stat(logs)
	if err != nil {
		t.Fatal(err)
	}

	if got := info.Mode().Perm(); got != 0o750 {
		t.Fatalf("checked-out logs directory mode = %o, want runtime-owned 750", got)
	}
}

func TestChatbotgoRedeployFlowRestartsPostgresOnlyWhenConfigDigestChanges(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	image := "FAKE_BOT_ID=" + chatbotgoFlowOldImage

	f.mustDeploy(t, image)

	if events := f.mustDeploy(t, image); !slices.Contains(events, "systemctl start chatbotgo-postgres.service (already active)") ||
		countChatbotgoFlowEvents(events, "systemctl restart") != 0 {
		t.Fatalf("unchanged configuration must keep postgres running:\n%s", strings.Join(events, "\n"))
	}

	f.writeCommonEnv(t, "192.0.2.11")
	assertChatbotgoFlowOrder(t, f.mustDeploy(t, image),
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed=sha256:"+chatbotgoFlowOldImage,
		"systemctl restart chatbotgo-postgres.service",
		chatbotgoFlowMigrateStart+" candidate=sha256:"+chatbotgoFlowOldImage+" deployed=sha256:"+chatbotgoFlowOldImage,
	)
}

func TestChatbotgoRedeployFlowKeepsBotStoppedAfterUnknownMigrationOutcome(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-db-migrate.service")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "do not rerun blindly") {
		t.Fatalf("error = %v, want unknown migration outcome\n%s", err, output)
	}

	f.assertNoSecretExposure(t, output)

	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 1 ||
		countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) != 0 {
		t.Fatalf("unknown migration outcome must run migration once and leave the bot masked:\n%s", strings.Join(events, "\n"))
	}

	if !f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowOldImage {
		t.Fatal("bot must stay masked with the previous deployed image after an unknown migration outcome")
	}

	events = f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	assertChatbotgoFlowOrder(t, events,
		"systemctl daemon-reload",
		chatbotgoFlowMigrateStart+" candidate=sha256:"+chatbotgoFlowNewImage+" deployed=sha256:"+chatbotgoFlowOldImage,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image=sha256:"+chatbotgoFlowNewImage,
	)

	if f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowNewImage {
		t.Fatal("recovery redeploy must unmask the bot and deploy the candidate")
	}
}

func TestChatbotgoRedeployFlowRestoresPreviousInstallWhenPreflightFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)
	botEnv := filepath.Join(filepath.Dir(f.stateFile), "bot-interpolated.env")
	botEnvBefore := readTempTextFile(t, botEnv)

	_, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-bot-preflight.service", "IMAGE_QUOTA_DAILY=25")
	events := f.events(t)

	if err == nil || countChatbotgoFlowEvents(events, "systemctl mask") != 0 || countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 ||
		!f.exists("bot-active") {
		t.Fatalf("preflight failure must fail without stopping the writer (err=%v):\n%s", err, strings.Join(events, "\n"))
	}

	if _, statErr := os.Stat(marker); statErr != nil {
		t.Fatalf("previous unit directory was not restored: %v", statErr)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore || readTempTextFile(t, botEnv) != botEnvBefore {
		t.Fatal("Quadlet host state or bot env kept the rejected values after a failed preflight")
	}

	if got := readTempTextFile(t, filepath.Join(f.fakeState, "live-env-at-preflight")); got != botEnvBefore {
		t.Fatalf("running bot's env file changed before the writer stopped:\n%s", got)
	}

	if !strings.Contains(readTempTextFile(t, filepath.Join(f.fakeState, "candidate-env-at-preflight")), "IMAGE_QUOTA_DAILY=25\n") {
		t.Fatal("preflight did not see the candidate bot env")
	}

	assertChatbotgoFlowOrder(t, events, "systemctl start chatbotgo-bot-preflight.service candidate=sha256:"+chatbotgoFlowNewImage+" deployed=sha256:"+chatbotgoFlowOldImage, "systemctl daemon-reload")

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	leftovers, err := filepath.Glob(filepath.Join(filepath.Dir(f.stateFile), "*.previous"))
	if err != nil || len(leftovers) != 0 {
		t.Fatalf("successful redeploy left previous host files: %v (err=%v)", leftovers, err)
	}
}

func TestChatbotgoRedeployFlowStopsBeforeMigrationWhenRuntimeRoleCheckFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_EXEC=chatbotgo-postgres-runtime-check.sh")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "runtime role check failed") {
		t.Fatalf("error = %v, want runtime role check failure\n%s", err, output)
	}

	assertChatbotgoFlowOrder(t, events,
		"podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh",
		"podman exec chatbotgo-postgres /bin/sh /opt/chatbotgo-postgres/chatbotgo-postgres-runtime-check.sh",
	)

	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowOldImage {
		t.Fatalf("runtime role check failure must stop before migration with the previous image deployed:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowInstallsNothingWhenDryRunFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)
	botEnv := filepath.Join(filepath.Dir(f.stateFile), "bot-interpolated.env")
	botEnvBefore := readTempTextFile(t, botEnv)
	changedQuota := "IMAGE_QUOTA_DAILY=25"

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_QUADLET_FAIL=1", changedQuota)
	events := f.events(t)

	if err == nil || !strings.Contains(output, "nothing was installed") {
		t.Fatalf("error = %v, want dry-run rejection\n%s", err, output)
	}

	if _, statErr := os.Stat(marker); statErr != nil {
		t.Fatalf("installed unit directory was replaced after a rejected dry-run: %v", statErr)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore {
		t.Fatal("Quadlet host state changed after a rejected dry-run")
	}

	if readTempTextFile(t, botEnv) != botEnvBefore {
		t.Fatal("running bot's env file changed after a rejected dry-run")
	}

	if countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "podman secret") != 0 {
		t.Fatalf("rejected dry-run must not touch systemd or podman secrets:\n%s", strings.Join(events, "\n"))
	}

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, changedQuota)

	if !strings.Contains(readTempTextFile(t, botEnv), changedQuota+"\n") {
		t.Fatal("accepted redeploy did not render the changed bot env value")
	}
}

func TestChatbotgoRedeployRejectsConcurrentStateOwner(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)

	if mkdirErr := os.MkdirAll(filepath.Dir(f.stateFile), 0o700); mkdirErr != nil {
		t.Fatal(mkdirErr)
	}

	lock, err := os.Create(filepath.Join(filepath.Dir(f.stateFile), ".redeploy.lock"))
	if err != nil {
		t.Fatal(err)
	}
	defer lock.Close()

	if lockErr := syscall.Flock(int(lock.Fd()), syscall.LOCK_EX|syscall.LOCK_NB); lockErr != nil {
		t.Fatal(lockErr)
	}

	output, err := f.deploy(t)
	if err == nil || !strings.Contains(output, "another redeploy owns") {
		t.Fatalf("concurrent deploy error = %v, output = %s", err, output)
	}

	if events := strings.TrimSpace(strings.Join(f.events(t), "\n")); events != "" {
		t.Fatalf("blocked deploy mutated runtime: %s", events)
	}

	if unlockErr := syscall.Flock(int(lock.Fd()), syscall.LOCK_UN); unlockErr != nil {
		t.Fatal(unlockErr)
	}

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)
}

func TestChatbotgoRedeployCutoverDisposition(t *testing.T) {
	t.Parallel()

	const (
		pendingLegacy  = "pending_legacy"
		selectedSource = "--source-run-id=" + chatbotgoSourceRunID
	)

	for _, tc := range []struct {
		name, pending, arg, result string
		start, attempted           bool
	}{
		{"fresh-without-selection", "pending_fresh", "", "ok", false, false},
		{"legacy-as-fresh", pendingLegacy, "--fresh-install", "ok", false, false},
		{"wrong-completed-source", "imported:" + strings.Repeat("a", 40), selectedSource, "ok", false, false},
		{"legacy-import", pendingLegacy, selectedSource, "ok", true, true},
		{"missing-receipt", pendingLegacy, selectedSource, "missing-receipt", false, true},
		{"unknown-commit", pendingLegacy, selectedSource, "unknown", false, true},
		{"completed-source-again", "imported:" + chatbotgoSourceRunID, selectedSource, "ok", false, false},
		{"old-actor-present", pendingLegacy, selectedSource, "old-actor", false, false},
		{"source-changed-after-commit", pendingLegacy, selectedSource, "source-drift", false, true},
		{"destination-changed-after-commit", pendingLegacy, selectedSource, "target-drift", false, true},
		{"writer-returned-after-commit", pendingLegacy, selectedSource, "writer-returned", false, true},
		{"source-not-recorded", pendingLegacy, selectedSource, "record-refused", false, false},
		{"stage-tool-replaced-before-record", pendingLegacy, selectedSource, "stage-swapped", false, false},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			args := []string{chatbotgoFlowNoBuild}

			if tc.arg != "" {
				args = append(args, tc.arg)
			}

			env := []string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage, "FAKE_INITIAL_RECEIPT=" + tc.pending, "FAKE_IMPORT_RESULT=" + tc.result}
			out, err := f.deployWith(t, args, env...)
			f.assertNoSecretExposure(t, out)

			events := f.events(t)
			if (err == nil) != tc.start || f.exists("bot-active") != tc.start || f.exists("bot-masked") == tc.start ||
				(countChatbotgoFlowEvents(events, "import ") == 1) != tc.attempted {
				t.Fatalf("이관 또는 writer 기동 결과 불일치: %v\n%s\n%s", err, out, strings.Join(events, "\n"))
			}

			requireChatbotgoSourceRecordedBeforeImport(t, events, tc.pending == pendingLegacy && tc.arg == selectedSource && tc.result != "stage-swapped")

			if !tc.start && tc.attempted {
				if _, retryErr := f.deployWith(t, args, env...); retryErr == nil || countChatbotgoFlowEvents(f.events(t), chatbotgoFlowMigrateStart) != 0 {
					t.Fatal("미해결 이관 뒤 migration을 재시도함")
				}
			}

			if !tc.attempted {
				if _, statErr := os.Stat(filepath.Join(filepath.Dir(f.stateFile), "valkey-import.pending")); !os.IsNotExist(statErr) {
					t.Fatalf("이관을 시작하지 않은 실패가 미해결 표식을 남김: %v", statErr)
				}
			}
		})
	}
}

func requireChatbotgoSourceRecordedBeforeImport(t *testing.T, events []string, recorded bool) {
	t.Helper()

	at := slices.Index(events, "record-source "+chatbotgoSourceRunID)
	imported := slices.IndexFunc(events, func(event string) bool { return strings.HasPrefix(event, "import ") })

	if (at >= 0) != recorded || countChatbotgoFlowEvents(events, "record-source ") > 1 || (recorded && imported >= 0 && at > imported) {
		t.Fatalf("이관 원본 세대를 이관기 실행 전에 한 번 기록하지 않음\n%s", strings.Join(events, "\n"))
	}

	firstMask := slices.IndexFunc(events, func(event string) bool { return strings.HasPrefix(event, "systemctl mask") })
	trusted := slices.Index(events, "stage-tool-trusted")
	contract := slices.Index(events, "stage-tool-contract")

	if recorded && (at < 2 || events[at-2] != "stage-tool-trusted" || events[at-1] != "stage-tool-contract" ||
		trusted < 0 || contract < trusted || (firstMask >= 0 && contract > firstMask)) {
		t.Fatalf("writer 정지 전과 기록 직전에 단계 도구의 root 소유 경로와 target-id 계약을 확인하지 않음\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoStageToolPathMustBeRootOwnedAndUnshared(t *testing.T) {
	t.Parallel()

	userFile := filepath.Join(t.TempDir(), "stage.py")
	if err := os.WriteFile(userFile, []byte("print()\n"), 0o600); err != nil {
		t.Fatal(err)
	}

	cases := map[string]bool{userFile: false, "/usr/bin/env": true, "/usr/bin": false}

	if info, err := os.Lstat("/bin"); err == nil && info.Mode()&os.ModeSymlink != 0 {
		cases["/bin/sh"] = false
	}

	library := filepath.Join(repoRoot(t), "scripts", "lib", "chatbotgo-valkey-cutover.sh")

	for path, trusted := range cases {
		cmd := exec.CommandContext(t.Context(), "bash", "-c", `. "$1"; chatbotgo_root_exec_path_trusted "$2"`, "trust", library, path) //nolint:gosec // 테스트는 저장소의 고정 라이브러리와 고정 경로 목록만 실행한다.
		if out, err := cmd.CombinedOutput(); (err == nil) != trusted {
			t.Errorf("%s: trusted=%v, err=%v\n%s", path, trusted, err, out)
		}
	}
}

func TestChatbotgoRedeployRefusesUntrustedStageToolBeforeStoppingWriter(t *testing.T) {
	t.Parallel()

	for result, contractChecks := range map[string]int{"stage-untrusted": 0, "stage-old": 1, "stage-other-contract": 1, "stage-previous-contract": 1} {
		t.Run(result, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			args := []string{chatbotgoFlowNoBuild, "--source-run-id=" + chatbotgoSourceRunID}
			out, err := f.deployWith(t, args, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_INITIAL_RECEIPT=pending_legacy", "FAKE_IMPORT_RESULT="+result)
			f.assertNoSecretExposure(t, out)

			events := f.events(t)
			if err == nil || f.exists("bot-masked") || countChatbotgoFlowEvents(events, "stage-tool-trusted") != 1 ||
				countChatbotgoFlowEvents(events, "stage-tool-contract") != contractChecks ||
				countChatbotgoFlowEvents(events, "systemctl mask") != 0 || countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 {
				t.Fatalf("검증되지 않은 단계 도구로 writer를 정지하거나 배포를 진행함: %v\n%s\n%s", err, out, strings.Join(events, "\n"))
			}
		})
	}
}
