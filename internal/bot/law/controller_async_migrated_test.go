package law

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestMigratedHandleLawCommandReturnsWhileLawJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	h := newLawControllerHarness(t, func(h *lawControllerHarness) {
		h.asyncJobs = true
	})

	h.generator.started = started
	h.generator.unblock = unblock

	done := make(chan struct{})

	go func() {
		defer close(done)

		h.controller.HandleLawCommand(t.Context(), testLawMeta(), parse.ParsedCommand{Prompt: testLawArticle})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("HandleLawCommand did not return while law job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("law job did not start")
	}

	close(unblock)
	waitForLawRelease(t, h)
}

func waitForLawRelease(t *testing.T, h *lawControllerHarness) {
	t.Helper()

	deadline := time.Now().Add(time.Second)
	for time.Now().Before(deadline) {
		if h.releaseCalls.Load() > 0 {
			return
		}

		time.Sleep(10 * time.Millisecond)
	}

	t.Fatal("law job did not release command lock")
}
