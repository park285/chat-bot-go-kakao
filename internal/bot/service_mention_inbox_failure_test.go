package bot

import (
	"errors"
	"fmt"
	"net/http"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestHandleMentionInboxReturnTerminalizesTamperedClaimAndContinues(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	repository := &mentionInboxRepositoryStub{
		claim: mentioninbox.Claim{
			ID:               mentioninbox.ClaimID("1", mentionInboxTestTargetUserID, "200"),
			RoomID:           "1",
			TargetUserID:     mentionInboxTestTargetUserID,
			ReturnMessageID:  "200",
			ReplyThreadID:    "200",
			ReplyThreadScope: 2,
			ReturnedAt:       returnedAt,
			State:            mentioninbox.ClaimStateReady,
			MarkdownBody:     "stable body",
			BodySHA256:       mentioninbox.MarkdownSHA256("different body"),
		},
	}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want original message pipeline to continue")
	}

	if repository.failCalls != 1 || repository.claim.State != mentioninbox.ClaimStateFailed {
		t.Fatalf(
			"permanent claim resolution = fail calls %d state %q, want 1/failed",
			repository.failCalls,
			repository.claim.State,
		)
	}

	if repository.sendFailureCalls != 0 || repository.completeCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf(
			"tampered claim calls = send failure %d complete %d send %d, want 0/0/0",
			repository.sendFailureCalls,
			repository.completeCalls,
			len(replier.commands),
		)
	}
}

func TestHandleMentionInboxReturnTerminalizesIrisPermanentFailure(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{errors: []error{iris.ErrPermanent}}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want permanent failure to be terminalized")
	}

	if repository.sendFailureCalls != 0 || repository.failCalls != 1 || repository.completeCalls != 0 {
		t.Fatalf(
			"permanent send calls = send failure %d fail %d complete %d, want 0/1/0",
			repository.sendFailureCalls,
			repository.failCalls,
			repository.completeCalls,
		)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("permanent send command count = %d, want 1", len(replier.commands))
	}
}

func TestHandleMentionInboxReturnTerminalizesPersistentIrisConflict(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{errors: []error{
		fmt.Errorf("wrapped conflict: %w", &iris.HTTPError{StatusCode: http.StatusConflict, URL: "/reply"}),
	}}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)

	service.mentionInboxDelivery.metrics = metrics

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want persistent conflict to terminalize claim")
	}

	if repository.claim.State != mentioninbox.ClaimStateFailed || repository.claim.Attempts != 0 {
		t.Fatalf(
			"claim after conflict = state %q attempts %d, want failed/0",
			repository.claim.State,
			repository.claim.Attempts,
		)
	}

	if repository.sendFailureCalls != 0 || repository.failCalls != 1 || repository.completeCalls != 0 {
		t.Fatalf(
			"conflict transitions = record %d fail %d complete %d, want 0/1/0",
			repository.sendFailureCalls,
			repository.failCalls,
			repository.completeCalls,
		)
	}

	if len(metrics.sendResults) != 1 || metrics.sendResults[0] != mentioninbox.SendResultPermanent {
		t.Fatalf("digest send results = %#v, want one permanent", metrics.sendResults)
	}
}

func TestHandleMentionInboxReturnExpiresRetryFromFirstAttempt(t *testing.T) {
	now := time.Now().UTC()
	firstAttemptAt := now.Add(-mentionDigestRetryWindow - time.Hour)
	lastAttemptAt := now.Add(-time.Hour)
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(2)}

	repository.claim.FirstAttemptAt = &firstAttemptAt
	repository.claim.LastAttemptAt = &lastAttemptAt

	replier := &markdownReplierStub{}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)

	service.mentionInboxDelivery.metrics = metrics

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want expired retry to terminalize claim")
	}

	if repository.claim.State != mentioninbox.ClaimStateFailed || repository.failCalls != 1 {
		t.Fatalf(
			"expired retry = state %q fail calls %d, want failed/1",
			repository.claim.State,
			repository.failCalls,
		)
	}

	if len(replier.commands) != 0 {
		t.Fatalf("expired retry sent %d commands, want 0", len(replier.commands))
	}

	if len(metrics.sendResults) != 1 || metrics.sendResults[0] != mentioninbox.SendResultPermanent {
		t.Fatalf("digest send results = %#v, want one permanent", metrics.sendResults)
	}
}

func TestHandleMentionInboxReturnExpiresLegacyRetryWithoutFirstAttempt(t *testing.T) {
	now := time.Now().UTC()
	createdAt := now.Add(-mentionDigestRetryWindow - time.Hour)
	lastAttemptAt := now.Add(-time.Hour)
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(1)}

	repository.claim.CreatedAt = createdAt
	repository.claim.FirstAttemptAt = nil
	repository.claim.LastAttemptAt = &lastAttemptAt

	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want legacy retry to terminalize claim")
	}

	if repository.claim.State != mentioninbox.ClaimStateFailed || repository.failCalls != 1 {
		t.Fatalf(
			"legacy retry = state %q fail calls %d, want failed/1",
			repository.claim.State,
			repository.failCalls,
		)
	}

	if len(replier.commands) != 0 {
		t.Fatalf("legacy retry sent %d commands, want 0", len(replier.commands))
	}
}

func TestHandleMentionInboxReturnRetriesWhenPermanentResolutionCannotCommit(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	repository := &mentionInboxRepositoryStub{
		claim: mentioninbox.Claim{
			ID:               mentioninbox.ClaimID("1", mentionInboxTestTargetUserID, "200"),
			RoomID:           "1",
			TargetUserID:     mentionInboxTestTargetUserID,
			ReturnMessageID:  "200",
			ReplyThreadID:    "200",
			ReplyThreadScope: 2,
			ReturnedAt:       returnedAt,
			State:            mentioninbox.ClaimStateReady,
			MarkdownBody:     "stable body",
			BodySHA256:       mentioninbox.MarkdownSHA256("different body"),
		},
		failErr: errors.New("temporary database failure"),
	}
	service := mentionInboxTestService(repository, &markdownReplierStub{})
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = true, want durable retry until failure resolution commits")
	}

	if repository.failCalls != 1 {
		t.Fatalf("FailClaim() calls = %d, want 1", repository.failCalls)
	}
}
