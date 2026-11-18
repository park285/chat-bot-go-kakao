package scripts

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

const chatbotgoFlowInfraOnly = "--infra-only"

func TestChatbotgoRedeployFlowInfraOnlyOnFreshHostKeepsBotMasked(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	events := f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		"systemctl mask "+chatbotgoFlowBotService+" deployed=",
		"systemctl daemon-reload",
		"systemctl start chatbotgo-postgres.service",
	)

	if !f.exists("bot-masked") || countChatbotgoFlowEvents(events, "systemctl unmask") != 0 ||
		countChatbotgoFlowEvents(events, "systemctl start "+chatbotgoFlowBotService) != 0 {
		t.Fatalf("--infra-only on a fresh host must leave the bot masked and not started:\n%s", strings.Join(events, "\n"))
	}

	// state에는 후보 image가 남지만 bot은 배포된 적이 없다(mask). restore 준비를 다시 하는 --infra-only는 허용해야 한다.
	f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	image := "sha256:" + chatbotgoFlowOldImage

	events = f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	assertChatbotgoFlowOrder(t, events,
		chatbotgoFlowMigrateStart+" candidate="+image+" deployed="+image,
		"systemctl unmask "+chatbotgoFlowBotService,
		"systemctl start "+chatbotgoFlowBotService+" image="+image,
	)

	if f.exists("bot-masked") {
		t.Fatal("first full redeploy after --infra-only must unmask the bot")
	}
}

// app-only가 postgres unit 변경을 설치하면 다음 postgres 재시작(kill·재부팅)이 검증 없이 그 변경을 적용한다.
func TestChatbotgoRedeployFlowAppOnlyRefusesPostgresUnitChange(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	appOnly := []string{chatbotgoFlowNoBuild, "--app-only"}

	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	events := f.mustDeployWith(t, appOnly, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if countChatbotgoFlowEvents(events, chatbotgoFlowMigrateStart) != 0 || countChatbotgoFlowEvents(events, "systemctl restart") != 0 ||
		!slices.Contains(events, "systemctl start "+chatbotgoFlowBotService+" image=sha256:"+chatbotgoFlowNewImage) {
		t.Fatalf("app-only with unchanged PostgreSQL configuration must replace only the bot:\n%s", strings.Join(events, "\n"))
	}

	if got := f.stateValue(t, "CHATBOTGO_POSTGRES_CONFIG_DIGEST"); got != strings.TrimSpace(readTempTextFile(t, filepath.Join(f.fakeState, "postgres-label"))) {
		t.Fatalf("app-only wrote PostgreSQL config digest %q that differs from the running postgres label", got)
	}

	unitDir := f.copyDeploySources(t)
	postgresUnit := filepath.Join(unitDir, "chatbotgo-postgres.container")
	writeChatbotgoFlowFile(t, postgresUnit, readTempTextFile(t, postgresUnit)+"# fixture: changed postgres unit\n", 0o600)

	output, err := f.deployWith(t, appOnly, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	events = f.events(t)

	if err == nil || !strings.Contains(output, "app-only cannot change the PostgreSQL configuration") {
		t.Fatalf("error = %v, want app-only refusal of a PostgreSQL unit change\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "quadlet") != 0 {
		t.Fatalf("refused app-only must not install units or touch systemd:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowInfraOnlyRefusesHostWithDeployedBot(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	events := f.events(t)

	if err == nil || !strings.Contains(output, "--infra-only is only for a host without a deployed bot") {
		t.Fatalf("error = %v, want --infra-only refusal\n%s", err, output)
	}

	if countChatbotgoFlowEvents(events, "quadlet -dryrun") != 0 || countChatbotgoFlowEvents(events, "systemctl") != 0 {
		t.Fatalf("refused --infra-only must not touch units or systemd:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowRefusesStateWithoutDeployedBotImage(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name      string
		imageLine string
	}{
		{name: "missing key"},
		{name: "empty value", imageLine: "CHATBOTGO_IMAGE="},
		{name: "blank value", imageLine: "CHATBOTGO_IMAGE= "},
		{name: "quoted value", imageLine: `CHATBOTGO_IMAGE="` + chatbotgoFlowOldImage + `"`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			var kept []string

			for line := range strings.SplitSeq(strings.TrimRight(readTempTextFile(t, f.stateFile), "\n"), "\n") {
				if !strings.HasPrefix(line, "CHATBOTGO_IMAGE=") {
					kept = append(kept, line)
				}
			}

			if tc.imageLine != "" {
				kept = append(kept, tc.imageLine)
			}

			writeChatbotgoFlowFile(t, f.stateFile, strings.Join(kept, "\n")+"\n", 0o600)

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowInfraOnly}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
			events := f.events(t)

			if err == nil || !strings.Contains(output, "CHATBOTGO_IMAGE is unreadable") {
				t.Fatalf("error = %v, want refusal for a state without the deployed bot image\n%s", err, output)
			}

			if countChatbotgoFlowEvents(events, "quadlet -dryrun") != 0 || countChatbotgoFlowEvents(events, "systemctl") != 0 {
				t.Fatalf("refused redeploy must not touch units or systemd:\n%s", strings.Join(events, "\n"))
			}
		})
	}
}

func TestChatbotgoRedeployFlowAppOnlyRejectsPoolerChangesBeforeSideEffects(t *testing.T) {
	t.Parallel()

	for _, change := range []string{"capacity", "unit", "stopped", "image"} {
		t.Run(change, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			stateBefore := readTempTextFile(t, f.stateFile)
			configPath := filepath.Join(filepath.Dir(f.stateFile), "pgbouncer", "pgbouncer.ini")
			configBefore := readTempTextFile(t, configPath)
			args := []string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage}

			switch change {
			case "capacity":
				botEnv := filepath.Join(f.root, "stack-secrets", "bot.env")
				writeChatbotgoFlowFile(t, botEnv, readTempTextFile(t, botEnv)+"DATABASE_MAX_OPEN_CONNS=10\n", 0o600)
			case "unit":
				unit := filepath.Join(f.copyDeploySources(t), "chatbotgo-pgbouncer.container")
				writeChatbotgoFlowFile(t, unit, readTempTextFile(t, unit)+"\n", 0o600)
			case "stopped":
				if err := os.Remove(filepath.Join(f.fakeState, "pgbouncer-active")); err != nil {
					t.Fatal(err)
				}
			case "image":
				args = append(args, "FAKE_POOLER_ID="+chatbotgoFlowNewImage)
			}

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, "--app-only"}, args...)
			if err == nil {
				t.Fatalf("app-only accepted changed pooler %s: %s", change, output)
			}

			events := f.events(t)
			if countChatbotgoFlowEvents(events, "systemctl") != 0 || countChatbotgoFlowEvents(events, "podman secret") != 0 ||
				countChatbotgoFlowEvents(events, "quadlet") != 0 || !f.exists("bot-active") ||
				readTempTextFile(t, f.stateFile) != stateBefore || readTempTextFile(t, configPath) != configBefore {
				t.Fatalf("rejected app-only changed the running installation: %s", strings.Join(events, "\n"))
			}
		})
	}
}

func TestChatbotgoRedeployFlowFreshPreflightFailureDoesNotStartInfrastructure(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage, "FAKE_FAIL_UNIT=chatbotgo-db-transport-preflight.service")

	if err == nil || f.exists("postgres-active") || f.exists("pgbouncer-active") || f.exists("roles-reconciled") || f.exists("bot-active") {
		t.Fatalf("failed first-install transport preflight changed infrastructure: err=%v\n%s", err, output)
	}
}

func TestChatbotgoRedeployFlowPoolerFailureKeepsWriterStoppedAndRecoveryInputs(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	stateBefore := readTempTextFile(t, f.stateFile)
	configDir := filepath.Join(filepath.Dir(f.stateFile), "pgbouncer")
	configBefore := readTempTextFile(t, filepath.Join(configDir, "pgbouncer.ini"))
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-pgbouncer.service")

	if err == nil || !f.exists("bot-masked") || f.exists("bot-active") || f.exists("pgbouncer-active") ||
		countChatbotgoFlowEvents(f.events(t), chatbotgoFlowMigrateStart) != 0 {
		t.Fatalf("failed pooler start continued deployment: err=%v\n%s", err, output)
	}

	if readTempTextFile(t, f.stateFile+".rollback") != stateBefore ||
		readTempTextFile(t, filepath.Join(configDir+".rollback", "pgbouncer.ini")) != configBefore {
		t.Fatal("writer-stopped failure lost the previous image/configuration recovery point")
	}
}

func TestChatbotgoRedeployFlowRejectsPoolerProvenanceBeforeMutation(t *testing.T) {
	t.Parallel()

	for _, override := range []string{"FAKE_POOLER_TITLE=foreign-pooler", "FAKE_POOLER_PLATFORM=linux/amd64", "PGBOUNCER_IMAGE=remote/pooler:latest"} {
		t.Run(override, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage, override)

			if err == nil || countChatbotgoFlowEvents(f.events(t), "systemctl") != 0 ||
				countChatbotgoFlowEvents(f.events(t), "podman secret") != 0 {
				t.Fatalf("invalid pooler image reached deployment: err=%v\n%s", err, output)
			}
		})
	}
}

func TestChatbotgoRedeployFlowUnconfirmedPoolerStopDoesNotResetCredentials(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name string
		env  string
	}{
		{name: "still_running", env: "FAKE_KEEP_POOLER=1"},
		{name: "presence_unknown", env: "FAKE_POOLER_STOP_LOOKUP_ERROR=1"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, tc.env)
			f.assertNoSecretExposure(t, output)

			if err == nil || !f.exists("bot-masked") || f.exists("bot-active") ||
				countChatbotgoFlowEvents(f.events(t), "podman exec chatbotgo-postgres") != 0 {
				t.Fatalf("unconfirmed pooler stop reset credentials or restarted writer: err=%v\n%s", err, output)
			}
		})
	}
}
