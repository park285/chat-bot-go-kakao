package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestHandleMentionInboxReturnHonorsIndependentRoomAndUserOptOuts(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"}

	service.mentionInboxDelivery.Deps.Metrics = metrics

	service.mentionInboxDelivery.Deps.AccessPolicy = mentioninbox.NewAccessPolicy(true, nil, []string{mentionInboxTestTargetUserID})
	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("disabled user result = false, want skipped success")
	}

	service.mentionInboxDelivery.Deps.AccessPolicy = mentioninbox.NewAccessPolicy(true, []string{"1"}, nil)
	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("disabled room result = false, want skipped success")
	}

	if repository.loadCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf("opt-out paths loaded %d claims and sent %d commands", repository.loadCalls, len(replier.commands))
	}

	if len(metrics.policyBlocks) != 2 || metrics.policyBlocks[0] != "delivery:user" || metrics.policyBlocks[1] != "delivery:room" {
		t.Fatalf("policy block metrics = %v, want delivery:user and delivery:room", metrics.policyBlocks)
	}
}

func TestHandleMentionInboxReturnKeepsClaimPendingUntilUserOptIn(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"}

	service.mentionInboxDelivery.Deps.AccessPolicy = mentioninbox.NewAccessPolicy(true, nil, []string{mentionInboxTestTargetUserID})
	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("disabled user result = false, want skipped success")
	}

	if repository.loadCalls != 0 || repository.claim.State != mentioninbox.ClaimStateReady {
		t.Fatalf("disabled user loaded %d claims with state %q, want 0 and ready", repository.loadCalls, repository.claim.State)
	}

	service.mentionInboxDelivery.Deps.AccessPolicy = mentioninbox.NewAccessPolicy(true, nil, nil)
	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("re-enabled user result = false, want delivery success")
	}

	if repository.completeCalls != 1 || repository.claim.State != mentioninbox.ClaimStateDelivered || len(replier.commands) != 1 {
		t.Fatalf("re-enabled user complete/state/send = %d/%q/%d, want 1/delivered/1", repository.completeCalls, repository.claim.State, len(replier.commands))
	}
}
