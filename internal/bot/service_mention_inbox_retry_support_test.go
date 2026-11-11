package bot

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newMentionInboxCarrierTestService(
	t *testing.T,
	repository *mentionInboxRepositoryStub,
	digestReplier *markdownReplierStub,
	digestMetrics *mentionInboxMetricsStub,
	botMetrics *stubMetrics,
) *Service {
	t.Helper()

	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: "ok"},
		&stubReplier{},
		allowGuard{},
		botMetrics,
		Options{
			AsyncOptions:                  AsyncOptions{},
			MentionInboxEnabled:           true,
			MentionInboxRepository:        repository,
			MentionInboxFailureRepository: repository,
			MentionInboxMetrics:           digestMetrics,
			MarkdownReplier:               digestReplier,
		},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	return service
}

func mentionInboxCarrierWebhookMessage() *webhook.Message {
	return &webhook.Message{
		Msg:  "그냥 텍스트",
		Room: "1",
		JSON: &webhook.MessageJSON{
			ChatLogID: "201",
			UserID:    mentionInboxTestTargetUserID,
		},
	}
}

type webhookInboxStoreStub struct {
	mu       sync.Mutex
	claims   []webhookinbox.Item
	outcomes chan string
}

type requeueingWebhookInboxStore struct {
	*webhookInboxStoreStub
}

func newRequeueingWebhookInboxStore(items ...webhookinbox.Item) *requeueingWebhookInboxStore {
	return &requeueingWebhookInboxStore{webhookInboxStoreStub: newWebhookInboxStoreStub(items...)}
}

func (store *requeueingWebhookInboxStore) MarkRetry(
	_ context.Context,
	item webhookinbox.Item,
	reason string,
	_ time.Time,
	_ int,
) (webhookinbox.Transition, error) {
	item.Attempts++
	store.requeue(item)

	store.outcomes <- "retry:" + reason

	return webhookinbox.Transition{Kind: webhookinbox.TransitionRetry}, nil
}

func (store *requeueingWebhookInboxStore) requeue(item webhookinbox.Item) {
	store.mu.Lock()
	defer store.mu.Unlock()

	store.claims = append(store.claims, item)
}

func newWebhookInboxStoreStub(items ...webhookinbox.Item) *webhookInboxStoreStub {
	return &webhookInboxStoreStub{claims: items, outcomes: make(chan string, 8)}
}

func (stub *webhookInboxStoreStub) Admit(context.Context, *webhook.Message) error { return nil }

func (stub *webhookInboxStoreStub) AdmitResult(context.Context, *webhook.Message, []byte) (workercontract.AdmissionResult, error) {
	return workercontract.AdmissionAccepted, nil
}

func (stub *webhookInboxStoreStub) Claim(_ context.Context, limit int) (webhookinbox.ClaimResult, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	if len(stub.claims) == 0 {
		return webhookinbox.ClaimResult{}, nil
	}

	items := stub.claims
	if len(items) > limit {
		items = items[:limit]
	}

	stub.claims = stub.claims[len(items):]

	return webhookinbox.ClaimResult{Items: items}, nil
}

func (stub *webhookInboxStoreStub) MarkSucceeded(context.Context, webhookinbox.Item) (webhookinbox.Transition, error) {
	stub.outcomes <- "succeeded"

	return webhookinbox.Transition{Kind: webhookinbox.TransitionSucceeded}, nil
}

func (stub *webhookInboxStoreStub) MarkRetry(
	_ context.Context,
	_ webhookinbox.Item,
	reason string,
	_ time.Time,
	_ int,
) (webhookinbox.Transition, error) {
	stub.outcomes <- "retry:" + reason

	return webhookinbox.Transition{Kind: webhookinbox.TransitionRetry}, nil
}

func (stub *webhookInboxStoreStub) MarkStaleClaim(context.Context, webhookinbox.Item) (webhookinbox.Transition, error) {
	stub.outcomes <- "stale"

	return webhookinbox.Transition{Kind: webhookinbox.TransitionStale}, nil
}

func (stub *webhookInboxStoreStub) MarkUnattempted(
	context.Context,
	webhookinbox.Item,
	time.Time,
) (webhookinbox.Transition, error) {
	stub.outcomes <- "released"

	return webhookinbox.Transition{Kind: webhookinbox.TransitionReleased}, nil
}

func (*webhookInboxStoreStub) Policy() webhookinbox.InboxPolicy {
	return webhookinbox.InboxPolicy{Lease: 10 * time.Second, TerminalRetention: time.Hour}
}

func (stub *webhookInboxStoreStub) RecoverExpiredClaims(
	context.Context,
	time.Time,
	int,
	int,
) (webhookinbox.RecoveryResult, error) {
	return webhookinbox.RecoveryResult{}, nil
}

func (stub *webhookInboxStoreStub) MarkStaleBefore(context.Context, time.Time, int) (webhookinbox.RecoveryResult, error) {
	return webhookinbox.RecoveryResult{}, nil
}

func (stub *webhookInboxStoreStub) PruneTerminalBefore(context.Context, time.Time, int) (int64, error) {
	return 0, nil
}

func (stub *webhookInboxStoreStub) ReadActiveBacklogSnapshot(context.Context) (webhookinbox.ActiveBacklogSnapshot, error) {
	return webhookinbox.ActiveBacklogSnapshot{}, nil
}

func (stub *webhookInboxStoreStub) ReadTerminalBacklogSnapshot(context.Context) (webhookinbox.TerminalBacklogSnapshot, error) {
	return webhookinbox.TerminalBacklogSnapshot{}, nil
}

func (stub *webhookInboxStoreStub) ReadReadySnapshot(context.Context) (webhookinbox.ReadySnapshot, error) {
	stub.mu.Lock()
	defer stub.mu.Unlock()

	return webhookinbox.ReadySnapshot{Depth: len(stub.claims)}, nil
}

func (stub *webhookInboxStoreStub) awaitOutcome(t *testing.T) string {
	t.Helper()

	select {
	case outcome := <-stub.outcomes:
		return outcome
	case <-time.After(3 * time.Second):
		t.Fatal("timed out waiting for carrier inbox state transition")

		return ""
	}
}

//nolint:usetesting // Cleanup은 t.Context가 취소된 뒤 실행되므로 독립된 bounded context가 필요하다.
func closeWebhookInboxRuntimeForTest(t *testing.T, runtime *webhookinbox.Runtime) {
	t.Helper()

	ctx, cancel := context.WithTimeout(context.Background(), 2*time.Second)
	defer cancel()

	if err := runtime.CloseContext(ctx); err != nil {
		t.Errorf("CloseContext() error = %v", err)
	}
}

func readyMentionInboxClaim(attempts int) mentioninbox.Claim {
	// 고정 날짜가 지나 claim이 만료되지 않도록 현재 재시도 기간 안에 둔다.
	returnedAt := time.Now().UTC().Add(-time.Hour)
	body := "stable body"

	claim := mentioninbox.Claim{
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
		Attempts:         attempts,
		CreatedAt:        returnedAt,
	}

	if attempts > 0 {
		firstAttemptAt := returnedAt.Add(time.Minute)

		claim.FirstAttemptAt = &firstAttemptAt
		claim.LastAttemptAt = &firstAttemptAt
	}

	return claim
}

type mentionInboxLoadObserver struct {
	*mentionInboxRepositoryStub

	loads chan int
}

func (observer *mentionInboxLoadObserver) LoadActiveClaim(
	ctx context.Context,
	roomID string,
	targetUserID string,
) (mentioninbox.Claim, bool, error) {
	claim, found, err := observer.mentionInboxRepositoryStub.LoadActiveClaim(ctx, roomID, targetUserID)
	if err != nil {
		return mentioninbox.Claim{}, false, fmt.Errorf("observe active mention inbox claim: %w", err)
	}

	observer.loads <- observer.loadCount()

	return claim, found, nil
}

type blockingMentionInboxReplier struct {
	mu       sync.Mutex
	once     sync.Once
	started  chan struct{}
	release  <-chan struct{}
	commands []types.MarkdownReplyCommand
}

func (replier *blockingMentionInboxReplier) SendMarkdownReply(
	_ context.Context,
	command types.MarkdownReplyCommand,
) error {
	replier.mu.Lock()

	replier.commands = append(replier.commands, command)
	replier.mu.Unlock()

	replier.once.Do(func() { close(replier.started) })
	<-replier.release

	return nil
}

func (replier *blockingMentionInboxReplier) commandCount() int {
	replier.mu.Lock()
	defer replier.mu.Unlock()

	return len(replier.commands)
}

func awaitMentionInboxLoadCount(t *testing.T, loads <-chan int, want int) {
	t.Helper()

	for {
		select {
		case count := <-loads:
			if count >= want {
				return
			}
		case <-time.After(time.Second):
			t.Fatalf("LoadActiveClaim() calls did not reach %d", want)
		}
	}
}

func (replier *blockingMentionInboxReplier) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := replier.SendMarkdownReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
