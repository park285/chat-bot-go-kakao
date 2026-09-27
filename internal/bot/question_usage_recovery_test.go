package bot

import (
	"context"
	"errors"
	"testing"
	"time"

	answerpipeline "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/pipeline"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestQuestionUsageFailOnceRecoveryRecordsOnlyActuallySentAttempt(t *testing.T) {
	repo := &statusUsageRepo{stageErrs: []error{errors.New("transient"), nil}}
	markdown := &stubMarkdownReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{MarkdownReplier: markdown})

	svc.questionStatus.Usage = repo
	svc.questionStatus.LookupTimeout = time.Second

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "message:durable-1"}
	controller := answerpipeline.Controller{Deps: answerDepsVal(svc)}

	runAttempt := func(text string, tokens int) {
		controller.RunAnswerPipeline(t.Context(), meta, "question", parse.CommandAsk, time.Second,
			func(context.Context, []cliproxy.Message) (cliproxy.CompletionResult, error) {
				return cliproxy.CompletionResult{Text: structuredAnswerPayload(t, text), Usage: cliproxy.TokenUsage{TotalTokens: tokens}}, nil
			})
	}

	runAttempt("first unsent payload", 111)

	if len(markdown.commands) != 0 {
		t.Fatalf("answers after failed stage = %#v, want none", markdown.commands)
	}

	runAttempt("second visible payload", 222)

	if len(markdown.commands) != 1 || markdown.commands[0].Markdown != "second visible payload" {
		t.Fatalf("visible answers = %#v, want retry payload", markdown.commands)
	}

	wantRequestID := irisreply.AnswerClientRequestID(meta)
	if markdown.commands[0].ClientRequestID != wantRequestID {
		t.Fatalf("answer request ID = %q, want stable %q", markdown.commands[0].ClientRequestID, wantRequestID)
	}

	if len(repo.delivered) != 1 || repo.delivered["message:durable-1"] != 222 {
		t.Fatalf("delivered usage = %#v, want sent retry's 222 tokens", repo.delivered)
	}
}
