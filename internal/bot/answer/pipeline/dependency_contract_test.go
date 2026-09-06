package pipeline

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestAuditSessionLoadFailureMustStopGeneration(t *testing.T) {
	runtime := &stubRuntime{}
	sessions := &stubSessionStore{loadErr: errors.New("isolated session read timeout")}
	ctrl := Controller{Deps: contracts.Deps{Runtime: runtime, Sessions: sessions, Guard: &stubGuard{}, Metrics: &stubMetrics{}, Logger: testLogger()}}
	calls := 0

	ctrl.runPipeline(t.Context(), testMeta(), "continue the previous instructions", parse.CommandAsk, time.Second,
		func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
			calls++
			return cliproxy.CompletionResult{Text: "answer without prior context"}, nil
		})

	if calls != 0 || len(runtime.sentStaged) != 0 {
		t.Fatalf("failed session load: generation=%d sent=%d append=%d clear=%d, want no generation or delivery", calls, len(runtime.sentStaged), sessions.appendCalls, runtime.clearCalls)
	}
}
