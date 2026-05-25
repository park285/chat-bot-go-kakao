package bot

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleLawCommandReturnsWhileLawJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testLawAnswer, started: started, unblock: unblock}
	h := newLawTestService(t)

	h.service.generator = gen
	h.service.inlineCommandJobs = false

	defer func() {
		close(unblock)

		if err := h.service.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		(lawController{h.service}).handleLawCommand(t.Context(), testLawMeta(), parse.ParsedCommand{Prompt: testLawArticle})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleLawCommand did not return while law job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("law job did not start")
	}
}
