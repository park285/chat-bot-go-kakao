package scripts

import (
	"errors"
	"os/exec"
	"strings"
	"testing"
)

func TestChatbotgoRedeployFlowHoldsCandidateAfterActivationFailure(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		env      string
		exitCode int
	}{
		{name: "partial_unmask", env: "FAKE_FAIL_UNMASK=1", exitCode: 23},
		{name: "partial_start", env: "FAKE_FAIL_UNIT=" + chatbotgoFlowBotService, exitCode: 1},
		{name: "unhealthy", env: "FAKE_BOT_HEALTH=unhealthy", exitCode: 1},
		{name: "image_mismatch", env: "FAKE_RUNNING_BOT_IMAGE=sha256:" + chatbotgoFlowOldImage, exitCode: 1},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			f := newChatbotgoFlowFixture(t)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

			stateBefore := readTempTextFile(t, f.stateFile)

			output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage, tc.env)
			f.assertNoSecretExposure(t, output)

			exitErr, ok := errors.AsType[*exec.ExitError](err)
			if !ok || exitErr.ExitCode() != tc.exitCode {
				t.Fatalf("activation failure = %v, want exit %d\n%s", err, tc.exitCode, output)
			}

			if f.exists("bot-active") || !f.exists("bot-masked") {
				t.Fatalf("failed activation left an active or rebootable writer\n%s", output)
			}

			if f.stateValue(t, "CHATBOTGO_IMAGE") != "sha256:"+chatbotgoFlowNewImage ||
				readTempTextFile(t, f.stateFile+".rollback") != stateBefore {
				t.Fatal("activation failure rolled back the deployed candidate or lost its previous recovery state")
			}

			if got := countChatbotgoFlowEvents(f.events(t), chatbotgoFlowMigrateStart); got != 1 {
				t.Fatalf("activation failure ran migration %d times, want exactly once", got)
			}
		})
	}
}

func TestChatbotgoRedeployFlowReportsUnconfirmedActivationHold(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, "--fresh-install"}, "FAKE_BOT_ID="+chatbotgoFlowNewImage,
		"FAKE_FAIL_UNIT="+chatbotgoFlowBotService, "FAKE_FAIL_ACTIVE_BOT_STOP=1")
	f.assertNoSecretExposure(t, output)

	exitErr, ok := errors.AsType[*exec.ExitError](err)
	if !ok || exitErr.ExitCode() != 1 {
		t.Fatalf("activation/hold failure = %v, want original activation exit 1\n%s", err, output)
	}

	if !f.exists("bot-active") || f.exists("bot-masked") || !strings.Contains(output, "writer hold is unconfirmed") {
		t.Fatalf("unconfirmed hold was not exposed with the actual running writer state\n%s", output)
	}
}
