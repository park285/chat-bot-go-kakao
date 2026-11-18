package scripts

import (
	"os"
	"os/exec"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRedeployFlowRestoresUnitsWhenPublicationFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "retained", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)

	mv, err := exec.LookPath("mv")
	if err != nil {
		t.Fatal(err)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "mv"), `#!/usr/bin/env bash
set -euo pipefail
if [[ "${2:-}" == */.chatbotgo-quadlet.* && "${2:-}" != */.chatbotgo-quadlet.previous ]]; then
  echo 'injected unit publication failure' >&2
  exit 73
fi
exec `+shellQuote(mv)+` "$@"
`, 0o700)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if err == nil || !strings.Contains(output, "injected unit publication failure") {
		t.Fatalf("publication failure was not preserved: %v\n%s", err, output)
	}

	if _, err := os.Stat(marker); err != nil {
		t.Fatalf("previous unit installation was not restored: %v", err)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore || !f.exists("bot-active") {
		t.Fatal("publication failure changed the previous host state or running writer")
	}
}

func TestChatbotgoRedeployFlowRejectsPartialHostStateSnapshot(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	f.mustDeploy(t, "FAKE_BOT_ID="+chatbotgoFlowOldImage)

	marker := filepath.Join(f.quadletDir, "previous-install")
	writeChatbotgoFlowFile(t, marker, "retained", 0o600)

	stateBefore := readTempTextFile(t, f.stateFile)

	cp, err := exec.LookPath("cp")
	if err != nil {
		t.Fatal(err)
	}

	writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "cp"), `#!/usr/bin/env bash
set -euo pipefail
if [[ "${@: -2:1}" == "$FAKE_STATE_FILE" ]]; then
  printf partial >"${@: -1}"
  echo 'injected host snapshot failure' >&2
  exit 73
fi
exec `+shellQuote(cp)+` "$@"
`, 0o700)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if err == nil || !strings.Contains(output, "injected host snapshot failure") {
		t.Fatalf("host snapshot failure was not preserved: %v\n%s", err, output)
	}

	if _, err := os.Stat(marker); err != nil {
		t.Fatalf("previous unit installation was not retained: %v", err)
	}

	if readTempTextFile(t, f.stateFile) != stateBefore || !f.exists("bot-active") {
		t.Fatal("host snapshot failure changed the previous state or running writer")
	}

	previous := filepath.Join(filepath.Dir(f.stateFile), "quadlet.env.previous")
	if _, err := os.Stat(previous); !os.IsNotExist(err) {
		t.Fatalf("partial host snapshot was retained as a recovery point: %v", err)
	}
}

func TestChatbotgoRedeployFlowPublishesNoUnitsWhenInitialMaskFails(t *testing.T) {
	t.Parallel()

	f := newChatbotgoFlowFixture(t)
	systemctl := strings.Replace(chatbotgoFlowFakeSystemctl, "  mask)\n", "  mask)\n    echo 'injected initial mask failure' >&2; exit 73\n", 1)
	writeChatbotgoFlowFile(t, filepath.Join(f.root, "fake-bin", "systemctl"), systemctl, 0o700)

	output, err := f.deploy(t, "FAKE_BOT_ID="+chatbotgoFlowNewImage)
	if err == nil || !strings.Contains(output, "injected initial mask failure") {
		t.Fatalf("mask failure was not preserved: %v\n%s", err, output)
	}

	if _, err := os.Stat(filepath.Join(f.quadletDir, "chatbotgo-bot.container")); !os.IsNotExist(err) {
		t.Fatalf("unmasked bot unit was published before initial mask succeeded: %v", err)
	}

	if _, err := os.Stat(f.stateFile); !os.IsNotExist(err) {
		t.Fatalf("initial mask failure published host state: %v", err)
	}
}
