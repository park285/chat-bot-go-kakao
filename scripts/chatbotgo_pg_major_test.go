package scripts

import (
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"
)

const (
	chatbotgoPgMajorFlag    = "--pg-major-upgrade"
	chatbotgoPgMajorDump    = "podman exec chatbotgo-postgres pg_dump --username postgres --format=custom --dbname chatbot"
	chatbotgoPgMajorRestore = "podman exec -i chatbotgo-postgres pg_restore --username postgres --dbname chatbot --single-transaction --exit-on-error"
	chatbotgoPgMajorRoles   = "podman exec chatbotgo-postgres /docker-entrypoint-initdb.d/01-init-chatbot-roles.sh"
)

func newChatbotgoPgMajorFixture(t *testing.T) *chatbotgoFlowFixture {
	t.Helper()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	if err := os.Remove(filepath.Join(f.fakeState, "postgres-volume")); err != nil {
		t.Fatal(err)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "mounts"), "/var/lib/postgresql|chat-bot-go-kakao_pgdata18\n", 0o600)

	return f
}

func (f *chatbotgoFlowFixture) pgMajorMarker() string {
	return filepath.Join(filepath.Dir(f.stateFile), ".pg-major.pending")
}

func (f *chatbotgoFlowFixture) pgMajorDeploy(t *testing.T, env ...string) (string, error) {
	t.Helper()

	return f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoPgMajorFlag},
		append([]string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage, "FAKE_SERVER_VERSION_NUM=180006"}, env...)...)
}

func TestChatbotgoPgMajorUpgradeRestoresIntoNewClusterBeforeBotRecreation(t *testing.T) {
	t.Parallel()

	f := newChatbotgoPgMajorFixture(t)
	oldImage, newImage := "sha256:"+chatbotgoFlowOldImage, "sha256:"+chatbotgoFlowNewImage

	output, err := f.pgMajorDeploy(t)
	events := f.events(t)

	if err != nil {
		t.Fatalf("major upgrade failed: %v\n%s\nevents:\n%s", err, output, strings.Join(events, "\n"))
	}

	f.assertNoSecretExposure(t, output)
	assertChatbotgoFlowOrder(t, events,
		"quadlet -dryrun",
		"systemctl start chatbotgo-db-transport-preflight.service candidate="+newImage+" deployed="+oldImage,
		"systemctl mask --now "+chatbotgoFlowBotService+" deployed="+oldImage,
		chatbotgoPgMajorDump,
		"systemctl stop chatbotgo-postgres.service",
		"systemctl start chatbotgo-postgres.service",
		chatbotgoPgMajorRoles,
		chatbotgoPgMajorRestore,
		chatbotgoPgMajorRoles,
		chatbotgoFlowMigrateStart+" candidate="+newImage+" deployed="+oldImage,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+newImage,
	)

	dumps, err := filepath.Glob(filepath.Join(filepath.Dir(f.stateFile), "pg-major", "*", "chatbot.dump"))
	if err != nil || len(dumps) != 1 {
		t.Fatalf("dump files = %v, %v; want exactly one kept dump", dumps, err)
	}

	for path, mode := range map[string]os.FileMode{dumps[0]: 0o600, filepath.Dir(dumps[0]): 0o700 | os.ModeDir} {
		info, statErr := os.Stat(path)
		if statErr != nil || info.Mode() != mode {
			t.Fatalf("%s mode = %v, %v; want %v", path, info.Mode(), statErr, mode)
		}
	}

	if f.exists("bot-masked") || f.stateValue(t, "CHATBOTGO_IMAGE") != newImage {
		t.Fatal("completed upgrade must deploy the candidate and unmask the bot")
	}

	if _, statErr := os.Lstat(f.pgMajorMarker()); !os.IsNotExist(statErr) {
		t.Fatalf("completed upgrade left its pending marker: %v", statErr)
	}
}

func TestChatbotgoPgMajorUpgradeAbortGuidesRecoveryForThePreviousGeneration(t *testing.T) {
	t.Parallel()

	for name, pooler := range map[string]bool{"direct": false, "pooler": true} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoPgMajorFixture(t)

			if pooler {
				writeChatbotgoFlowFile(t, filepath.Join(f.quadletDir, "chatbotgo-pgbouncer.container"), "[Container]\nImage=localhost/pooler:1\n", 0o600)
				require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)
			}

			output, err := f.pgMajorDeploy(t, "FAKE_RESTORE_FAIL=1")
			if err == nil || !strings.Contains(output, "PostgreSQL major upgrade aborted") {
				t.Fatalf("error = %v, want an aborted upgrade\n%s", err, output)
			}

			directResume := strings.Contains(output, "To resume on the previous cluster: systemctl start chatbotgo-postgres.service, then systemctl unmask")
			poolerResume := strings.Contains(output, "pg_hba.conf accepts the pooler again") &&
				strings.Contains(output, "confirm a chatbot_runtime TLS login through chatbotgo-pgbouncer:6432")

			if directResume == pooler || poolerResume != pooler {
				t.Fatalf("recovery guidance does not match the restored generation (pooler=%t):\n%s", pooler, output)
			}
		})
	}
}

func TestChatbotgoPgMajorUpgradeAbortWithholdsResumeGuidanceWhenRecoveryFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoPgMajorFixture(t)

	output, err := f.pgMajorDeploy(t, "FAKE_RESTORE_FAIL=1", "FAKE_FAIL_POSTGRES_STOP=1")
	if err == nil || !strings.Contains(output, "PostgreSQL major upgrade aborted, but recovery is unconfirmed") ||
		!strings.Contains(output, "stop chatbotgo-postgres.service") {
		t.Fatalf("error = %v, want an unconfirmed recovery naming the failed step\n%s", err, output)
	}

	if strings.Contains(output, "systemctl unmask chatbotgo-bot.service") || strings.Contains(output, "previous units are installed") {
		t.Fatalf("unconfirmed recovery still guided the operator to start the writer:\n%s", output)
	}

	if _, statErr := os.Stat(f.pgMajorMarker()); statErr != nil {
		t.Fatalf("unconfirmed recovery removed the pending marker: %v", statErr)
	}
}

func TestChatbotgoPgMajorUpgradeAbortKeepsPreviousUnitsAndBlocksLaterDeploys(t *testing.T) {
	t.Parallel()

	for _, failure := range []string{"FAKE_FINGERPRINT_DRIFT=1", "FAKE_RESTORE_FAIL=1"} {
		t.Run(failure, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoPgMajorFixture(t)
			previous := filepath.Join(f.quadletDir, "previous-install")
			writeChatbotgoFlowFile(t, previous, "", 0o600)

			stateBefore := readTempTextFile(t, f.stateFile)

			output, err := f.pgMajorDeploy(t, failure)
			events := f.events(t)

			if err == nil || !strings.Contains(output, "PostgreSQL major upgrade aborted") {
				t.Fatalf("error = %v, want an aborted upgrade\n%s", err, output)
			}

			f.assertNoSecretExposure(t, output)

			if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
				!f.exists("bot-masked") || f.exists("postgres-active") {
				t.Fatalf("aborted upgrade must leave the bot masked, PostgreSQL stopped and migration unrun:\n%s", strings.Join(events, "\n"))
			}

			if _, statErr := os.Stat(previous); statErr != nil || readTempTextFile(t, f.stateFile) != stateBefore {
				t.Fatalf("aborted upgrade did not restore the previous units and host state: %v", statErr)
			}

			if _, statErr := os.Stat(f.pgMajorMarker()); statErr != nil {
				t.Fatalf("aborted upgrade must keep its pending marker: %v", statErr)
			}

			output, err = f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
			if err == nil || !strings.Contains(output, "unresolved PostgreSQL major upgrade") ||
				countChatbotgoFlowEvents(f.events(t), "systemctl") != 0 {
				t.Fatalf("deploy after an aborted upgrade must refuse before any unit change: %v\n%s", err, output)
			}
		})
	}
}

func TestChatbotgoPgMajorUpgradeRefusesUnsupportedSourcesBeforeWriterStop(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name, want string
		major      bool
		env        []string
		setup      func(t *testing.T, f *chatbotgoFlowFixture)
	}{
		{name: "normal deploy without target volume", want: "Use --pg-major-upgrade"},
		{name: "image swap approval without target volume", want: "Use --pg-major-upgrade", env: []string{"ALLOW_PG_IMAGE_SWAP=1"}},
		{name: "source already on the target major", want: "PostgreSQL 18 sources only", major: true, env: []string{"FAKE_SERVER_VERSION_NUM=190000"}},
		{
			name: "target volume already present", want: "already exists or cannot be confirmed", major: true,
			setup: func(t *testing.T, f *chatbotgoFlowFixture) {
				t.Helper()
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "postgres-volume"), "", 0o600)
			},
		},
		{
			name: "source mounted on the target volume", want: "must use a volume other than", major: true,
			setup: func(t *testing.T, f *chatbotgoFlowFixture) {
				t.Helper()
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "mounts"), "/var/lib/postgresql|chat-bot-go-kakao_pgdata19\n", 0o600)
			},
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoPgMajorFixture(t)

			if tc.setup != nil {
				tc.setup(t, f)
			}

			var (
				output string
				err    error
			)

			if tc.major {
				output, err = f.pgMajorDeploy(t, tc.env...)
			} else {
				output, err = f.deploy(t, append([]string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage}, tc.env...)...)
			}

			events := f.events(t)

			if err == nil || !strings.Contains(output, tc.want) {
				t.Fatalf("error = %v, want %q\n%s", err, tc.want, output)
			}

			if countChatbotgoFlowEvents(events, "systemctl mask") != 0 || countChatbotgoFlowEvents(events, "systemctl stop") != 0 ||
				countChatbotgoFlowEvents(events, "quadlet") != 0 || !f.exists("bot-active") {
				t.Fatalf("refused upgrade must not touch the writer or units:\n%s", strings.Join(events, "\n"))
			}

			if _, statErr := os.Lstat(f.pgMajorMarker()); !os.IsNotExist(statErr) {
				t.Fatalf("refused upgrade wrote a pending marker: %v", statErr)
			}
		})
	}
}

func TestChatbotgoPgMajorUpgradeRechecksSourceBeforeDump(t *testing.T) {
	t.Parallel()

	f := newChatbotgoPgMajorFixture(t)

	output, err := f.pgMajorDeploy(t, "FAKE_TARGET_APPEARS_AT_WRITER_STOP=1")
	events := f.events(t)

	if err == nil || !strings.Contains(output, "already exists or cannot be confirmed") ||
		!strings.Contains(output, "PostgreSQL major upgrade aborted") {
		t.Fatalf("error = %v, want a source recheck abort\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, chatbotgoPgMajorDump) != 0 || !f.exists("bot-masked") {
		t.Fatalf("source recheck must stop before pg_dump and keep the bot masked:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoPgMajorUpgradeAbortWithholdsResumeGuidanceWhileWriterOrServerMayReturn(t *testing.T) {
	t.Parallel()

	for name, env := range map[string]string{
		"runtime mask":             "FAKE_UNIT_FILE_STATE=masked-runtime",
		"server container unknown": "FAKE_STOPPED_POSTGRES_EXISTS_STATUS=125",
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoPgMajorFixture(t)

			output, err := f.pgMajorDeploy(t, "FAKE_RESTORE_FAIL=1", env)
			if err == nil || !strings.Contains(output, "PostgreSQL major upgrade aborted, but recovery is unconfirmed") ||
				strings.Contains(output, "systemctl unmask chatbotgo-bot.service") {
				t.Fatalf("error = %v, want an unconfirmed recovery without resume guidance\n%s", err, output)
			}
		})
	}
}

func TestChatbotgoPgMajorUpgradeRequiresInstalledUnitsAsRecoveryPoint(t *testing.T) {
	t.Parallel()

	f := newChatbotgoPgMajorFixture(t)
	require.NoError(t, os.RemoveAll(f.quadletDir))

	output, err := f.pgMajorDeploy(t)
	events := f.events(t)

	if err == nil || !strings.Contains(output, "installed Quadlet units") {
		t.Fatalf("error = %v, want a refusal without a recovery point\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, "systemctl mask") != 0 || countChatbotgoFlowEvents(events, "quadlet") != 0 || !f.exists("bot-active") {
		t.Fatalf("refused upgrade touched the writer or units:\n%s", strings.Join(events, "\n"))
	}
}
