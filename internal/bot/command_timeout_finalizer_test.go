package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func TestCommandInboxOutcomeStopsTimeoutRetryAfterFailureNotice(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: testActionAnswer},
		replier,
		allowGuard{},
		&stubMetrics{},
		Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}},
	)

	outcome := commandInboxOutcome(
		t.Context(),
		svc,
		"ask",
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		workerpool.JobOutcomeTimeout,
	)

	if outcome != webhookinbox.JobOutcomePermanentFailure {
		t.Fatalf("commandInboxOutcome() = %q, want permanent", outcome)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("replies = %#v, want [generation_failed]", replier.messages)
	}
}

func TestCommandInboxOutcomeRetriesTimeoutWhenFailureNoticeFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{err: errors.New("reply unavailable")}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: testActionAnswer},
		replier,
		allowGuard{},
		&stubMetrics{},
		Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}},
	)

	outcome := commandInboxOutcome(
		t.Context(),
		svc,
		"ask",
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		workerpool.JobOutcomeTimeout,
	)

	if outcome != workerpool.JobOutcomeTimeout {
		t.Fatalf("commandInboxOutcome() = %q, want timeout", outcome)
	}
}
