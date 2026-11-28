package scripts

import (
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"github.com/stretchr/testify/require"
)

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

			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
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

func TestChatbotgoRedeployFlowRequiresHostMCSPolicyBeforeInstall(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	if err := os.RemoveAll(f.mcsPolicyDir("chatbotgo-bot-preflight")); err != nil {
		t.Fatal(err)
	}

	stateBefore := readTempTextFile(t, f.stateFile)
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	if err == nil || !strings.Contains(output, "chatbotgo-bot-preflight has no host MCS policy") {
		t.Fatalf("redeploy without the host MCS policy = %v\n%s", err, output)
	}

	if events := f.events(t); slices.ContainsFunc(events, func(event string) bool {
		return strings.HasPrefix(event, "quadlet ") || strings.HasPrefix(event, "systemctl mask")
	}) || readTempTextFile(t, f.stateFile) != stateBefore || !f.exists("bot-active") {
		t.Fatalf("missing MCS policy must refuse before installing units or stopping the writer:\n%s", strings.Join(events, "\n"))
	}
}

func TestChatbotgoRedeployFlowOperatorMaskKeepsCurrentInstallAsRollback(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+strings.Repeat("a", 64))
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	current := readTempTextFile(t, f.stateFile)

	require.NoError(t, os.Remove(filepath.Join(f.fakeState, "bot-active")))
	writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)

	for attempt := range 2 {
		output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT="+chatbotgoFlowBotService)
		if err == nil || !f.exists("bot-masked") || f.exists("bot-active") {
			t.Fatalf("attempt %d: failed activation did not hold the writer: err=%v\n%s", attempt, err, output)
		}

		if got := readTempTextFile(t, f.stateFile+".rollback"); got != current {
			t.Fatalf("attempt %d: rollback state belongs to another generation:\n%s\nwant the install that ran before the operator mask:\n%s", attempt, got, current)
		}
	}
}

func TestChatbotgoRedeployFlowRetiresPostgresEraInstall(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	legacy := "POSTGRES_IMAGE=sha256:085329dbeb20e68f3eb57a46c47b3b38f9bf912163897e64d1a6dd6fab9c31d0\nCHATBOTGO_POSTGRES_CONFIG_DIGEST=" + strings.Repeat("d", 64) + "\n"
	writeChatbotgoFlowFile(t, f.stateFile, readTempTextFile(t, f.stateFile)+legacy, 0o600)

	for _, unit := range []string{"chatbotgo-postgres.container", "chatbotgo-pgdata19.volume", "chatbotgo-db-migrate.container"} {
		writeChatbotgoFlowFile(t, filepath.Join(f.quadletDir, unit), "[Unit]\n", 0o644)
	}

	retiredPolicy := filepath.Join(f.mcsPolicyDir("chatbotgo-postgres"), "50-mcs-level.conf")
	writeChatbotgoFlowFile(t, retiredPolicy, "[Container]\nSecurityLabelLevel=s0:c902,c903\n", 0o644)

	events := f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	if f.stateImage(t) != "sha256:"+chatbotgoFlowNewImage || !f.exists("bot-active") || f.exists("bot-masked") {
		t.Fatalf("PostgreSQL-era install did not upgrade on the default path:\n%s", strings.Join(events, "\n"))
	}

	if state := readTempTextFile(t, f.stateFile); strings.Contains(state, "POSTGRES") {
		t.Fatalf("upgraded Quadlet state kept retired PostgreSQL keys:\n%s", state)
	}

	for _, unit := range []string{"chatbotgo-postgres.container", "chatbotgo-pgdata19.volume", "chatbotgo-db-migrate.container"} {
		if _, err := os.Stat(filepath.Join(f.quadletDir, unit)); !os.IsNotExist(err) {
			t.Fatalf("retired unit %s stayed installed: %v", unit, err)
		}
	}

	if slices.ContainsFunc(events, func(event string) bool { return strings.Contains(event, "postgres") }) {
		t.Fatalf("default path touched a retired PostgreSQL unit:\n%s", strings.Join(events, "\n"))
	}

	require.FileExists(t, retiredPolicy)
	require.Contains(t, readTempTextFile(t, filepath.Join(filepath.Dir(f.stateFile), "quadlet.env.rollback")), "CHATBOTGO_POSTGRES_CONFIG_DIGEST=")
}
