package scripts

import (
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

// 재배포 helper의 실행 모드(--infra-only, --app-only)별 흐름 시험이다. fixture는 chatbotgo_redeploy_flow_test.go에 있다.

// --infra-only 첫 설치는 bot을 mask한 채 끝나 restore 창의 재부팅이 bot을 띄우지 못하고, 이어진 정상 배포만 unmask한다.
func TestChatbotgoRedeployFlowInfraOnlyOnFreshHostKeepsBotMasked(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	events := f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, "--infra-only"}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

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
	f.mustDeployWith(t, []string{chatbotgoFlowNoBuild, "--infra-only"}, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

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
// 실행 중 postgres와 설정이 같을 때만 bot을 교체하고, 다르면 아무것도 바꾸기 전에 거부한다.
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

	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, "--infra-only"}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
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

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, "--infra-only"}, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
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
