package bot

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type panicOnceMarkdownReplier struct {
	mu    sync.Mutex
	calls int
}

func (replier *panicOnceMarkdownReplier) SendMarkdownReply(context.Context, types.MarkdownReplyCommand) error {
	replier.mu.Lock()
	defer replier.mu.Unlock()

	replier.calls++
	if replier.calls == 1 {
		panic("injected mention digest send panic")
	}

	return nil
}

func TestHandleMentionInboxReturnReleasesClaimLockAfterPanic(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	service := mentionInboxTestService(repository, &panicOnceMarkdownReplier{})
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	func() {
		defer func() {
			if recover() == nil {
				t.Fatal("first handleMentionInboxReturn() did not panic")
			}
		}()

		service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message))
	}()

	done := make(chan bool, 1)

	go func() {
		done <- service.mentionInboxDelivery.handleReturn(
			t.Context(),
			message,
			messageContextFromIncoming(message),
		)
	}()

	select {
	case result := <-done:
		if !result {
			t.Fatal("second handleMentionInboxReturn() = false, want successful retry")
		}
	case <-time.After(time.Second):
		t.Fatal("second handleMentionInboxReturn() blocked on leaked claim lock")
	}
}

func (replier *panicOnceMarkdownReplier) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := replier.SendMarkdownReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
