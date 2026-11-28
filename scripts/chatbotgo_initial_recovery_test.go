package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

const chatbotgoInitialPublicationBoundary = "unit publication"

func TestChatbotgoInitialInstallationRequiresConfirmedAbsence(t *testing.T) {
	for _, state := range []string{"missing deployed state", "masked deployed state", "running orphan", "unknown container", "failed manager"} {
		t.Run(state, func(t *testing.T) {
			f := newChatbotgoFlowFixture(t)

			var originalUnit string

			var extras []string

			switch state {
			case "missing deployed state", "masked deployed state":
				f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

				originalUnit = readTempTextFile(t, filepath.Join(f.quadletDir, "chatbotgo-bot.container"))

				if err := os.Remove(f.stateFile); err != nil {
					t.Fatal(err)
				}

				if state == "masked deployed state" {
					writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-masked"), "", 0o600)

					if err := os.Remove(filepath.Join(f.fakeState, "bot-active")); err != nil {
						t.Fatal(err)
					}
				}
			case "running orphan":
				writeChatbotgoFlowFile(t, filepath.Join(f.fakeState, "bot-active"), "", 0o600)
			case "unknown container":
				extras = append(extras, "FAKE_BOT_EXISTS_STATUS=125")
			case "failed manager":
				systemctl := strings.Replace(chatbotgoFlowFakeSystemctl, "  show)\n", "  show)\n    echo not-found; exit 73\n", 1)
				writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "systemctl"), systemctl, 0o700)
			}

			output, err := f.deployWith(t, []string{chatbotgoFlowNoBuild, chatbotgoFlowFreshInstall}, append([]string{"FAKE_BOT_ID=" + chatbotgoFlowNewImage}, extras...)...)
			if err == nil {
				t.Fatalf("unconfirmed absence was classified as an initial installation:\n%s", output)
			}

			if _, err := os.Stat(f.stateFile); !os.IsNotExist(err) {
				t.Fatalf("unconfirmed initial installation wrote host state: %v", err)
			}

			if countChatbotgoFlowEvents(f.events(t), "systemctl mask") != 0 {
				t.Fatal("unconfirmed initial installation changed the service mask")
			}

			if originalUnit != "" && readTempTextFile(t, filepath.Join(f.quadletDir, "chatbotgo-bot.container")) != originalUnit {
				t.Fatal("unconfirmed initial installation changed the deployed bot unit")
			}
		})
	}
}

func TestChatbotgoInitialInstallationResumesRecordedPreparation(t *testing.T) {
	for _, boundary := range []string{"mask", "mask result", chatbotgoInitialPublicationBoundary} {
		t.Run(boundary, func(t *testing.T) {
			f := interruptedChatbotgoInitialInstall(t, boundary)
			f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

			if f.exists("bot-masked") || !f.exists("bot-active") {
				t.Fatal("resumed initial installation did not reach the normal activation step")
			}

			if _, err := os.Stat(filepath.Join(filepath.Dir(f.stateFile), ".fresh-install.pending")); !os.IsNotExist(err) {
				t.Fatalf("completed initial installation kept its preparation proof: %v", err)
			}
		})
	}
}

func TestChatbotgoInitialInstallationResumesAfterPreflightFailure(t *testing.T) {
	f := newChatbotgoFlowFixture(t)
	args := []string{chatbotgoFlowNoBuild, chatbotgoFlowFreshInstall}

	output, err := f.deployWith(t, args, "FAKE_BOT_ID="+chatbotgoFlowNewImage, "FAKE_FAIL_UNIT=chatbotgo-bot-preflight.service")
	if err == nil || f.exists("bot-active") || f.stateDBExists() || countChatbotgoFlowEvents(f.events(t), chatbotgoFlowStateInit) != 0 {
		t.Fatalf("preflight failure continued the first installation: %v\n%s", err, output)
	}

	f.mustDeployWith(t, args, "FAKE_BOT_ID="+chatbotgoFlowNewImage)

	if !f.exists("bot-active") || f.exists("bot-masked") {
		t.Fatal("first installation did not resume with the same candidate")
	}

	if _, err := os.Stat(filepath.Join(filepath.Dir(f.stateFile), ".fresh-install.pending")); !os.IsNotExist(err) {
		t.Fatalf("completed first installation kept its preparation proof: %v", err)
	}
}

func TestChatbotgoInitialRecoveryRejectsAnotherCandidate(t *testing.T) {
	f := interruptedChatbotgoInitialInstall(t, "mask")
	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	if err == nil || !strings.Contains(output, "refusing fresh-install classification") {
		t.Fatalf("another candidate reused an incomplete preparation: %v\n%s", err, output)
	}

	if !f.exists("bot-masked") || countChatbotgoFlowEvents(f.events(t), "systemctl unmask") != 0 {
		t.Fatal("rejected initial recovery removed the existing mask")
	}
}

func interruptedChatbotgoInitialInstall(t *testing.T, boundary string) *chatbotgoFlowFixture {
	t.Helper()

	f := newChatbotgoFlowFixture(t)
	systemctl := chatbotgoFlowFakeSystemctl

	switch boundary {
	case "mask":
		systemctl = strings.Replace(systemctl, `touch "$s/bot-masked"`, "touch \"$s/bot-masked\"\n    kill -KILL \"$PPID\"", 1)
	case "mask result":
		systemctl = strings.Replace(systemctl, `touch "$s/bot-masked"`, "touch \"$s/bot-masked\"\n    exit 73", 1)
	case chatbotgoInitialPublicationBoundary:
		mv, err := exec.LookPath("mv")
		if err != nil {
			t.Fatal(err)
		}

		writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "mv"), `#!/usr/bin/env bash
set -euo pipefail
if [[ "${!#}" == "$FAKE_QUADLET_DIR" ]]; then
  `+shellQuote(mv)+` "$@"
  kill -KILL "$PPID"
  exit 0
fi
exec `+shellQuote(mv)+` "$@"
`, 0o700)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "systemctl"), systemctl, 0o700)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if err == nil || !f.exists("bot-masked") {
		t.Fatalf("initial installation did not reach the interrupted boundary: %v\n%s", err, output)
	}

	if _, err := os.Stat(f.stateFile); !os.IsNotExist(err) {
		t.Fatalf("initial installation already published its host state: %v", err)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "systemctl"), chatbotgoFlowFakeSystemctl, 0o700)

	if boundary == chatbotgoInitialPublicationBoundary {
		if err := os.Remove(filepath.Join(f.root, "fake-bin", "mv")); err != nil {
			t.Fatal(err)
		}
	}

	return f
}
