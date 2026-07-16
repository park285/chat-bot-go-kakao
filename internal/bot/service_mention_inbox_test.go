package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

const mentionInboxTestTargetUserID = "target"

type mentionInboxRepositoryStub struct {
	claim          mentioninbox.Claim
	items          []mentioninbox.Item
	loadCalls      int
	prepareCalls   int
	attemptCalls   int
	completeCalls  int
	failCalls      int
	preparedBodies []string
	attemptErr     error
	completeErr    error
	failErr        error
}

func (stub *mentionInboxRepositoryStub) LoadActiveClaim(context.Context, string, string) (mentioninbox.Claim, bool, error) {
	stub.loadCalls++
	if stub.claim.ID == "" {
		return mentioninbox.Claim{}, false, nil
	}

	return stub.claim, true, nil
}

func (stub *mentionInboxRepositoryStub) ListClaimItems(context.Context, string) ([]mentioninbox.Item, error) {
	return append([]mentioninbox.Item(nil), stub.items...), nil
}

func (stub *mentionInboxRepositoryStub) PrepareClaim(_ context.Context, _, body, hash string) (mentioninbox.Claim, error) {
	stub.prepareCalls++

	stub.preparedBodies = append(stub.preparedBodies, body)
	stub.claim.State = mentioninbox.ClaimStateReady
	stub.claim.MarkdownBody = body
	stub.claim.BodySHA256 = hash

	return stub.claim, nil
}

func (stub *mentionInboxRepositoryStub) RecordAttempt(context.Context, string, time.Time) error {
	stub.attemptCalls++

	return stub.attemptErr
}

func (stub *mentionInboxRepositoryStub) CompleteClaim(context.Context, string, time.Time) error {
	stub.completeCalls++
	if stub.completeErr != nil {
		return stub.completeErr
	}

	stub.claim.State = mentioninbox.ClaimStateDelivered

	return nil
}

func (stub *mentionInboxRepositoryStub) FailClaim(context.Context, string, time.Time) error {
	stub.failCalls++
	if stub.failErr != nil {
		return stub.failErr
	}

	stub.claim.State = mentioninbox.ClaimStateFailed

	return nil
}

func (*mentionInboxRepositoryStub) Prune(context.Context, time.Time, int) (mentioninbox.PruneResult, error) {
	return mentioninbox.PruneResult{}, nil
}

func (*mentionInboxRepositoryStub) CountPending(context.Context) (int, error) { return 0, nil }

type markdownReplierStub struct {
	commands []MarkdownReplyCommand
	errors   []error
}

func (stub *markdownReplierStub) SendMarkdownReply(_ context.Context, command MarkdownReplyCommand) error {
	stub.commands = append(stub.commands, command)
	if len(stub.errors) == 0 {
		return nil
	}

	err := stub.errors[0]

	stub.errors = stub.errors[1:]

	return err
}

func TestHandleMentionInboxReturnPreparesOnceAndRetriesStableCommand(t *testing.T) {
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
			State:            mentioninbox.ClaimStatePreparing,
		},
		items: []mentioninbox.Item{{
			ID:                 1,
			RoomID:             "1",
			TargetUserID:       mentionInboxTestTargetUserID,
			SourceMessageID:    "100",
			SenderUserID:       "sender",
			SenderNameSnapshot: "민수",
			MentionedAt:        returnedAt.Add(-time.Hour),
			State:              mentioninbox.ItemStateClaimed,
			ClaimID:            mentioninbox.ClaimID("1", mentionInboxTestTargetUserID, "200"),
		}},
	}
	replier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure"), nil}}
	service := mentionInboxTestService(repository, replier)
	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}
	meta := messageContextFromIncoming(message)

	if service.mentionInboxDelivery.handleReturn(t.Context(), message, meta) {
		t.Fatal("first handleMentionInboxReturn() = true, want retryable failure")
	}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, meta) {
		t.Fatal("second handleMentionInboxReturn() = false, want success")
	}

	assertMentionInboxRetryCounts(t, repository, replier)
	assertStableMentionInboxRetryCommand(t, repository, replier)
}

func assertMentionInboxRetryCounts(
	t *testing.T,
	repository *mentionInboxRepositoryStub,
	replier *markdownReplierStub,
) {
	t.Helper()

	if repository.prepareCalls != 1 {
		t.Fatalf("PrepareClaim() calls = %d, want 1", repository.prepareCalls)
	}

	if repository.attemptCalls != 2 || repository.completeCalls != 1 || repository.failCalls != 0 {
		t.Fatalf(
			"attempt/complete/fail calls = %d/%d/%d, want 2/1/0",
			repository.attemptCalls,
			repository.completeCalls,
			repository.failCalls,
		)
	}

	if len(replier.commands) != 2 {
		t.Fatalf("markdown command count = %d, want 2", len(replier.commands))
	}
}

func assertStableMentionInboxRetryCommand(
	t *testing.T,
	repository *mentionInboxRepositoryStub,
	replier *markdownReplierStub,
) {
	t.Helper()

	first, second := replier.commands[0], replier.commands[1]
	if first != second {
		t.Fatalf("retry command changed:\nfirst=%#v\nsecond=%#v", first, second)
	}

	if first.ThreadID != "200" || first.ThreadScope != 2 || first.RoomID != "1" {
		t.Fatalf("thread command = %#v, want room 1 thread 200 scope 2", first)
	}

	if first.ClientRequestID != mentioninbox.ClientRequestID(repository.claim.ID) {
		t.Fatalf("ClientRequestID = %q, want stable claim-derived value", first.ClientRequestID)
	}

	if !strings.Contains(first.Markdown, "민수") || !strings.Contains(first.Markdown, "메시지로 이동") {
		t.Fatalf("markdown body = %q, want sender and source link", first.Markdown)
	}
}

func TestHandleMentionInboxReturnTreatsConcurrentDeliveryAsSuccess(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	body := "stable body"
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
			MarkdownBody:     body,
			BodySHA256:       mentioninbox.MarkdownSHA256(body),
		},
		attemptErr: mentioninbox.ErrClaimAlreadyDelivered,
	}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want idempotent success")
	}

	if repository.attemptCalls != 1 || repository.completeCalls != 0 || repository.failCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf(
			"concurrent delivery calls = attempt %d complete %d fail %d send %d, want 1/0/0/0",
			repository.attemptCalls,
			repository.completeCalls,
			repository.failCalls,
			len(replier.commands),
		)
	}
}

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
	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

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

	if repository.attemptCalls != 0 || repository.completeCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf(
			"tampered claim calls = attempt %d complete %d send %d, want 0/0/0",
			repository.attemptCalls,
			repository.completeCalls,
			len(replier.commands),
		)
	}
}

func TestHandleMentionInboxReturnTerminalizesIrisPermanentFailure(t *testing.T) {
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	body := "stable body"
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
			MarkdownBody:     body,
			BodySHA256:       mentioninbox.MarkdownSHA256(body),
		},
	}
	replier := &markdownReplierStub{errors: []error{iris.ErrPermanent}}
	service := mentionInboxTestService(repository, replier)
	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want permanent failure to be terminalized")
	}

	if repository.attemptCalls != 1 || repository.failCalls != 1 || repository.completeCalls != 0 {
		t.Fatalf(
			"permanent send calls = attempt %d fail %d complete %d, want 1/1/0",
			repository.attemptCalls,
			repository.failCalls,
			repository.completeCalls,
		)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("permanent send command count = %d, want 1", len(replier.commands))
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
	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = true, want durable retry until failure resolution commits")
	}

	if repository.failCalls != 1 {
		t.Fatalf("FailClaim() calls = %d, want 1", repository.failCalls)
	}
}

func TestHandleMentionInboxReturnSkipsMineInvalidAndBannedInputs(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: mentioninbox.Claim{ID: "claim"}}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)

	for _, message := range []*IncomingMessage{
		{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200", IsMine: true},
		{RoomID: "not-numeric", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"},
		{RoomID: "1", UserID: "other", ChatLogID: "200"},
		{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "not-numeric"},
	} {
		if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
			t.Fatalf("handleMentionInboxReturn(%#v) = false, want skipped success", message)
		}
	}

	service.mentionInboxDelivery.bannedRoomIDs["1"] = struct{}{}

	message := &IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"}

	if !service.mentionInboxDelivery.handleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("banned room result = false, want skipped success")
	}

	if repository.loadCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf("skip paths loaded %d claims and sent %d commands", repository.loadCalls, len(replier.commands))
	}
}

func mentionInboxTestService(repository *mentionInboxRepositoryStub, replier markdownReplier) *Service {
	return &Service{
		mentionInboxDelivery: &mentionInboxDelivery{
			repository:    repository,
			failures:      repository,
			replier:       replier,
			targetUserIDs: map[string]struct{}{mentionInboxTestTargetUserID: {}},
			bannedRoomIDs: make(map[string]struct{}),
			bannedUserIDs: make(map[string]struct{}),
			logger:        slog.New(slog.DiscardHandler),
		},
	}
}
