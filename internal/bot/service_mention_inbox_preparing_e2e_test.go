package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func preparingMentionInboxClaim(createdAt time.Time) mentioninbox.Claim {
	claim := readyMentionInboxClaim(0)

	claim.State = mentioninbox.ClaimStatePreparing
	claim.MarkdownBody = ""
	claim.BodySHA256 = ""
	claim.CreatedAt = createdAt

	return claim
}

func TestHandleMentionInboxReturnRetriesPreparingFailureInsideWindow(t *testing.T) {
	now := time.Now().UTC()
	repository := &mentionInboxRepositoryStub{
		claim:        preparingMentionInboxClaim(now.Add(-time.Minute)),
		listItemsErr: errors.New("acquire connection"),
	}

	service := mentionInboxTestService(repository, &markdownReplierStub{})
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleReturn() = true, want retryable failure to hold the carrier")
	}

	if repository.failCalls != 0 || repository.claim.State != mentioninbox.ClaimStatePreparing {
		t.Fatalf("fail calls=%d state=%q, want 0/preparing", repository.failCalls, repository.claim.State)
	}
}

func TestHandleMentionInboxReturnTerminalizesPreparingClaimPastWindow(t *testing.T) {
	now := time.Now().UTC()
	repository := &mentionInboxRepositoryStub{
		claim:        preparingMentionInboxClaim(now.Add(-mentionDigestPrepareWindow - time.Minute)),
		listItemsErr: errors.New("acquire connection"),
	}

	service := mentionInboxTestService(repository, &markdownReplierStub{})
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleReturn() = false, want the expired preparing claim to stop blocking the pipeline")
	}

	if repository.failCalls != 1 || repository.claim.State != mentioninbox.ClaimStateFailed {
		t.Fatalf("fail calls=%d state=%q, want 1/failed", repository.failCalls, repository.claim.State)
	}
}
