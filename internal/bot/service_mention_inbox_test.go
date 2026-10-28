package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	mentiondelivery "github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const mentionInboxTestTargetUserID = "target"

type mentionInboxRepositoryStub struct {
	mu                 sync.Mutex
	claim              mentioninbox.Claim
	items              []mentioninbox.Item
	loadCalls          int
	prepareCalls       int
	deliveryStartCalls int
	sendFailureCalls   int
	completeCalls      int
	failCalls          int
	preparedBodies     []string
	deliveryStartErr   error
	listItemsErr       error
	sendFailureRaced   bool
	sendFailureErr     error
	completeErr        error
	failErr            error
}

func (stub *mentionInboxRepositoryStub) LoadActiveClaim(context.Context, string, string) (mentioninbox.Claim, bool, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	stub.loadCalls++
	if stub.claim.ID == "" ||
		stub.claim.State == mentioninbox.ClaimStateDelivered ||
		stub.claim.State == mentioninbox.ClaimStateFailed {
		return mentioninbox.Claim{}, false, nil
	}

	return stub.claim, true, nil
}

func (stub *mentionInboxRepositoryStub) loadCount() int {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	return stub.loadCalls
}

func (stub *mentionInboxRepositoryStub) ListClaimItems(context.Context, string) ([]mentioninbox.Item, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	if stub.listItemsErr != nil {
		return nil, stub.listItemsErr
	}

	return append([]mentioninbox.Item(nil), stub.items...), nil
}

func (stub *mentionInboxRepositoryStub) PrepareClaim(_ context.Context, _, body, hash string) (mentioninbox.Claim, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	stub.prepareCalls++

	stub.preparedBodies = append(stub.preparedBodies, body)
	stub.claim.State = mentioninbox.ClaimStateReady
	stub.claim.MarkdownBody = body
	stub.claim.BodySHA256 = hash
	stub.claim.RichText = true

	return stub.claim, nil
}

func (stub *mentionInboxRepositoryStub) RecordSendFailure(
	_ context.Context,
	_ string,
	failedAt time.Time,
) (mentioninbox.SendFailureResult, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	stub.sendFailureCalls++
	if stub.sendFailureErr != nil {
		return mentioninbox.SendFailureResult{}, stub.sendFailureErr
	}

	if stub.sendFailureRaced || stub.claim.State != mentioninbox.ClaimStateReady {
		return mentioninbox.SendFailureResult{}, nil
	}

	stub.claim.Attempts++

	failedAt = failedAt.UTC()

	if stub.claim.FirstAttemptAt == nil {
		stub.claim.FirstAttemptAt = &failedAt
	}

	stub.claim.LastAttemptAt = &failedAt

	if stub.claim.Attempts >= mentioninbox.MaxDeliveryAttempts {
		stub.claim.State = mentioninbox.ClaimStateFailed
	}

	return mentioninbox.SendFailureResult{
		Attempts: stub.claim.Attempts,
		State:    stub.claim.State,
		Applied:  true,
	}, nil
}

func (stub *mentionInboxRepositoryStub) RecordDeliveryStart(
	_ context.Context,
	_ string,
	startedAt time.Time,
) (bool, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	stub.deliveryStartCalls++
	if stub.deliveryStartErr != nil {
		return false, stub.deliveryStartErr
	}

	if stub.claim.State != mentioninbox.ClaimStateReady {
		return false, nil
	}

	if stub.claim.FirstAttemptAt == nil {
		startedAt = startedAt.UTC()
		stub.claim.FirstAttemptAt = &startedAt
	}

	return true, nil
}

func (stub *mentionInboxRepositoryStub) CompleteClaim(context.Context, string, time.Time) error {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	stub.completeCalls++
	if stub.completeErr != nil {
		return stub.completeErr
	}

	stub.claim.State = mentioninbox.ClaimStateDelivered

	return nil
}

func (stub *mentionInboxRepositoryStub) FailClaim(context.Context, string, time.Time) error {
	stub.mu.Lock()
	defer stub.mu.Unlock()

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
	mu       sync.Mutex
	commands []types.MarkdownReplyCommand
	errors   []error
}

func (stub *markdownReplierStub) SendMarkdownReply(_ context.Context, command types.MarkdownReplyCommand) error {
	stub.mu.Lock()
	defer stub.mu.Unlock()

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
			SourceThreadScope:  1,
			SenderUserID:       "sender",
			SenderNameSnapshot: "민수",
			MentionedAt:        returnedAt.Add(-time.Hour),
			State:              mentioninbox.ItemStateClaimed,
			ClaimID:            mentioninbox.ClaimID("1", mentionInboxTestTargetUserID, "200"),
		}},
	}
	replier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure"), nil}}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{
		RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201", RoomType: "OM",
	}
	meta := messageContextFromIncoming(message)

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, meta) {
		t.Fatal("first handleMentionInboxReturn() = false, want carrier processing to continue")
	}

	if repository.claim.Attempts != 1 {
		t.Fatalf("claim attempts after retryable failure = %d, want 1", repository.claim.Attempts)
	}

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, meta) {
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

	if repository.sendFailureCalls != 1 || repository.completeCalls != 1 || repository.failCalls != 0 {
		t.Fatalf(
			"send failure/complete/fail calls = %d/%d/%d, want 1/1/0",
			repository.sendFailureCalls,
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

	if first.LegacyPlaintext {
		t.Fatal("new digest retry must retain richtext format")
	}

	if first.ThreadID != "200" || first.ThreadScope != 2 || first.RoomID != "1" {
		t.Fatalf("thread command = %#v, want room 1 thread 200 scope 2", first)
	}

	if !first.OpenChat {
		t.Fatal("mention digest command OpenChat = false, want true for open chat carrier")
	}

	if first.ClientRequestID != mentioninbox.ClientRequestID(repository.claim.ID) {
		t.Fatalf("ClientRequestID = %q, want stable claim-derived value", first.ClientRequestID)
	}

	if !strings.Contains(first.Markdown, "민수") || !strings.Contains(first.Markdown, "메시지로 이동") {
		t.Fatalf("markdown body = %q, want sender and source link", first.Markdown)
	}
}

func TestHandleMentionInboxReturnPassesQuietlyWhenConcurrentCarrierResolvedClaim(t *testing.T) {
	repository := &mentionInboxRepositoryStub{
		claim:            readyMentionInboxClaim(0),
		sendFailureRaced: true,
	}
	replier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure")}}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)

	service.mentionInboxDelivery.Deps.Metrics = metrics

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want quiet pass after concurrent resolution")
	}

	if repository.sendFailureCalls != 1 || repository.failCalls != 0 || repository.claim.Attempts != 0 {
		t.Fatalf(
			"raced send failure calls = record %d fail %d attempts %d, want 1/0/0",
			repository.sendFailureCalls,
			repository.failCalls,
			repository.claim.Attempts,
		)
	}

	if len(metrics.sendResults) != 0 {
		t.Fatalf("digest send results = %#v, want no duplicate accounting", metrics.sendResults)
	}
}

func TestHandleMentionInboxReturnSkipsMineInvalidAndBannedInputs(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: mentioninbox.Claim{ID: "claim"}}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)

	for _, message := range []*types.IncomingMessage{
		{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200", IsMine: true},
		{RoomID: "not-numeric", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"},
		{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "not-numeric"},
	} {
		if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
			t.Fatalf("handleMentionInboxReturn(%#v) = false, want skipped success", message)
		}
	}

	service.mentionInboxDelivery.Deps.BannedRoomIDs["1"] = struct{}{}

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "200"}

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("banned room result = false, want skipped success")
	}

	if repository.loadCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf("skip paths loaded %d claims and sent %d commands", repository.loadCalls, len(replier.commands))
	}
}

type mentionInboxTestRepository interface {
	mentioninbox.DeliveryRepository
	mentioninbox.FailureRepository
}

func mentionInboxTestService(repository mentionInboxTestRepository, replier markdownReplier) *Service {
	return &Service{
		mentionInboxDelivery: &mentiondelivery.Controller{Deps: mentiondelivery.Dependencies{
			Repository:    repository,
			Failures:      repository,
			Replier:       replier,
			AccessPolicy:  mentioninbox.NewAccessPolicy(true, nil, nil),
			BannedRoomIDs: make(map[string]struct{}),
			BannedUserIDs: make(map[string]struct{}),
			Logger:        slog.New(slog.DiscardHandler),
		}},
	}
}

func (stub *markdownReplierStub) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := stub.SendMarkdownReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
