package bot

import (
	"errors"
	"log/slog"
	"slices"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type mentionInboxMetricsStub struct {
	sendResults  []string
	itemCounts   []int
	policyBlocks []string
}

func (stub *mentionInboxMetricsStub) ObserveMentionDigestSend(result string) {
	stub.sendResults = append(stub.sendResults, result)
}

func (stub *mentionInboxMetricsStub) ObserveMentionDigestItems(count int) {
	stub.itemCounts = append(stub.itemCounts, count)
}

func (stub *mentionInboxMetricsStub) ObserveMentionInboxPolicyBlock(phase, scope string, count int) {
	for range count {
		stub.policyBlocks = append(stub.policyBlocks, phase+":"+scope)
	}
}

func TestIrisMessageHandlerProcessesCarrierAfterRetryableMentionDigestFailure(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	digestReplier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure")}}
	digestMetrics := &mentionInboxMetricsStub{}
	botMetrics := &stubMetrics{}
	service := newMentionInboxCarrierTestService(t, repository, digestReplier, digestMetrics, botMetrics)

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), mentionInboxCarrierWebhookMessage())

	if botMetrics.ignored != 1 {
		t.Fatalf("carrier ignored outcome = %d, want 1 after normal processing", botMetrics.ignored)
	}

	if repository.sendFailureCalls != 1 || repository.claim.Attempts != 1 || repository.failCalls != 0 {
		t.Fatalf(
			"retryable send state = record calls %d attempts %d fail calls %d, want 1/1/0",
			repository.sendFailureCalls,
			repository.claim.Attempts,
			repository.failCalls,
		)
	}

	if !slices.Equal(digestMetrics.sendResults, []string{mentioninbox.SendResultRetryable}) {
		t.Fatalf("digest send results = %#v, want one retryable", digestMetrics.sendResults)
	}
}

func TestHandleMentionInboxReturnSerializesConcurrentCarriersForSameClaim(t *testing.T) {
	baseRepository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	repository := &mentionInboxLoadObserver{
		mentionInboxRepositoryStub: baseRepository,
		loads:                      make(chan int, 8),
	}
	release := make(chan struct{})

	var releaseOnce sync.Once

	t.Cleanup(func() { releaseOnce.Do(func() { close(release) }) })

	replier := &blockingMentionInboxReplier{
		started: make(chan struct{}),
		release: release,
	}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}
	results := make(chan bool, 2)

	go func() {
		results <- service.mentionInboxDelivery.HandleReturn(
			t.Context(),
			message,
			messageContextFromIncoming(message),
		)
	}()

	select {
	case <-replier.started:
	case <-time.After(time.Second):
		t.Fatal("first carrier did not reach digest send")
	}

	go func() {
		results <- service.mentionInboxDelivery.HandleReturn(
			t.Context(),
			message,
			messageContextFromIncoming(message),
		)
	}()

	awaitMentionInboxLoadCount(t, repository.loads, 3)
	releaseOnce.Do(func() { close(release) })

	for range 2 {
		select {
		case result := <-results:
			if !result {
				t.Fatal("concurrent handleMentionInboxReturn() = false, want both carriers to continue")
			}
		case <-time.After(time.Second):
			t.Fatal("concurrent mention inbox delivery did not finish")
		}
	}

	if got := replier.commandCount(); got != 1 {
		t.Fatalf("SendMarkdownReply() calls = %d, want 1", got)
	}

	if baseRepository.completeCalls != 1 || baseRepository.claim.State != mentioninbox.ClaimStateDelivered {
		t.Fatalf(
			"claim completion = calls %d state %q, want 1/delivered",
			baseRepository.completeCalls,
			baseRepository.claim.State,
		)
	}
}

func TestHandleMentionInboxReturnFailureSequenceTerminalizesAtAttemptCap(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{errors: []error{
		errors.New("failure one"),
		errors.New("failure two"),
		errors.New("failure three"),
	}}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)

	service.mentionInboxDelivery.Deps.Metrics = metrics

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	for attempt := 1; attempt <= mentioninbox.MaxDeliveryAttempts; attempt++ {
		if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
			t.Fatalf("handleMentionInboxReturn(%d) = false, want carrier processing to continue", attempt)
		}

		wantState := mentioninbox.ClaimStateReady

		if attempt == mentioninbox.MaxDeliveryAttempts {
			wantState = mentioninbox.ClaimStateFailed
		}

		if repository.claim.Attempts != attempt || repository.claim.State != wantState {
			t.Fatalf(
				"after failure %d: attempts %d state %q, want %d/%q",
				attempt,
				repository.claim.Attempts,
				repository.claim.State,
				attempt,
				wantState,
			)
		}
	}

	wantResults := []string{
		mentioninbox.SendResultRetryable,
		mentioninbox.SendResultRetryable,
		mentioninbox.SendResultPermanent,
	}
	if !slices.Equal(metrics.sendResults, wantResults) {
		t.Fatalf("digest send results = %#v, want %#v", metrics.sendResults, wantResults)
	}

	if repository.failCalls != 0 || len(replier.commands) != mentioninbox.MaxDeliveryAttempts {
		t.Fatalf(
			"terminal transition calls = fail %d sends %d, want 0/%d",
			repository.failCalls,
			len(replier.commands),
			mentioninbox.MaxDeliveryAttempts,
		)
	}

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("post-terminal handleMentionInboxReturn() = false, want terminal claim not to block")
	}

	if repository.sendFailureCalls != mentioninbox.MaxDeliveryAttempts || len(replier.commands) != mentioninbox.MaxDeliveryAttempts {
		t.Fatalf(
			"post-terminal calls = record %d sends %d, want %d/%d",
			repository.sendFailureCalls,
			len(replier.commands),
			mentioninbox.MaxDeliveryAttempts,
			mentioninbox.MaxDeliveryAttempts,
		)
	}
}

func TestHandleMentionInboxReturnContinuesWhenSendFailureRecordCannotCommit(t *testing.T) {
	repository := &mentionInboxRepositoryStub{
		claim:          readyMentionInboxClaim(0),
		sendFailureErr: errors.New("temporary database failure"),
	}
	replier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure")}}
	metrics := &mentionInboxMetricsStub{}
	service := mentionInboxTestService(repository, replier)

	service.mentionInboxDelivery.Deps.Metrics = metrics

	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = false, want carrier processing despite record failure")
	}

	if repository.claim.State != mentioninbox.ClaimStateReady || repository.claim.Attempts != 0 || repository.failCalls != 0 {
		t.Fatalf(
			"claim after record failure = state %q attempts %d fail calls %d, want ready/0/0",
			repository.claim.State,
			repository.claim.Attempts,
			repository.failCalls,
		)
	}

	if !slices.Equal(metrics.sendResults, []string{mentioninbox.SendResultRetryable}) {
		t.Fatalf("digest send results = %#v, want one retryable", metrics.sendResults)
	}
}

func TestHandleMentionInboxReturnCompletionFailureKeepsFirstAttemptCutoff(t *testing.T) {
	repository := &mentionInboxRepositoryStub{
		claim:       readyMentionInboxClaim(0),
		completeErr: errors.New("temporary completion failure"),
	}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = true, want durable retry after completion failure")
	}

	if repository.claim.FirstAttemptAt == nil || repository.claim.Attempts != 0 {
		t.Fatalf(
			"completion failure marker = first attempt %v attempts %d, want non-nil/0",
			repository.claim.FirstAttemptAt,
			repository.claim.Attempts,
		)
	}

	if repository.deliveryStartCalls != 1 || repository.completeCalls != 1 || len(replier.commands) != 1 {
		t.Fatalf(
			"completion failure calls = start %d complete %d send %d, want 1/1/1",
			repository.deliveryStartCalls,
			repository.completeCalls,
			len(replier.commands),
		)
	}

	expiredAt := time.Now().UTC().Add(-(144 * time.Hour) - time.Hour)

	repository.claim.FirstAttemptAt = &expiredAt

	if !service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("expired completion retry = false, want terminalized success")
	}

	if repository.claim.State != mentioninbox.ClaimStateFailed || repository.failCalls != 1 {
		t.Fatalf(
			"expired completion retry = state %q fail calls %d, want failed/1",
			repository.claim.State,
			repository.failCalls,
		)
	}

	if repository.deliveryStartCalls != 1 || len(replier.commands) != 1 {
		t.Fatalf(
			"expired completion retry calls = start %d send %d, want 1/1",
			repository.deliveryStartCalls,
			len(replier.commands),
		)
	}
}

func TestHandleMentionInboxReturnDoesNotSendWithoutDeliveryStartRecord(t *testing.T) {
	repository := &mentionInboxRepositoryStub{
		claim:            readyMentionInboxClaim(0),
		deliveryStartErr: errors.New("temporary delivery start failure"),
	}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}

	if service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)) {
		t.Fatal("handleMentionInboxReturn() = true, want durable retry before unrecorded egress")
	}

	if repository.deliveryStartCalls != 1 || repository.completeCalls != 0 || len(replier.commands) != 0 {
		t.Fatalf(
			"delivery start failure calls = start %d complete %d send %d, want 1/0/0",
			repository.deliveryStartCalls,
			repository.completeCalls,
			len(replier.commands),
		)
	}
}

func TestWebhookInboxCarrierRowSucceedsWhenMentionDigestReachesAttemptCap(t *testing.T) {
	repository := &mentionInboxRepositoryStub{
		claim: readyMentionInboxClaim(mentioninbox.MaxDeliveryAttempts - 1),
	}
	digestReplier := &markdownReplierStub{errors: []error{errors.New("temporary transport failure")}}
	digestMetrics := &mentionInboxMetricsStub{}
	service := newMentionInboxCarrierTestService(t, repository, digestReplier, digestMetrics, &stubMetrics{})
	store := newWebhookInboxStoreStub(webhookinbox.Item{
		ID:        1,
		MessageID: "message:201",
		Message:   *mentionInboxCarrierWebhookMessage(),
		Attempts:  1,
		CreatedAt: time.Now(),
	})

	runtime, err := webhookinbox.NewRuntime(t.Context(), store, NewIrisMessageHandler(service), webhookinbox.RuntimeConfig{
		Workers:             1,
		QueueSize:           2,
		JobTimeout:          2 * time.Second,
		MaxQueueAge:         5 * time.Second,
		CleanupTimeout:      time.Second,
		FinalizeConcurrency: 1,
		FinalizeCapacity:    3,
		PollInterval:        time.Millisecond,
		ClaimBatchSize:      2,
		ProcessingLease:     10 * time.Second,
		RetryBaseDelay:      time.Millisecond,
		MaxAttempts:         6,
		TerminalRetention:   time.Hour,
		PruneInterval:       time.Minute,
		PruneBatchSize:      1,
		PruneMaxBatches:     1,
		Logger:              slog.New(slog.DiscardHandler),
	})
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

	outcome := store.awaitOutcome(t)
	if outcome != "succeeded" {
		t.Fatalf("carrier row outcome = %q, want succeeded", outcome)
	}

	if repository.claim.State != mentioninbox.ClaimStateFailed || repository.claim.Attempts != mentioninbox.MaxDeliveryAttempts {
		t.Fatalf(
			"claim after terminal transition = state %q attempts %d, want failed/%d",
			repository.claim.State,
			repository.claim.Attempts,
			mentioninbox.MaxDeliveryAttempts,
		)
	}

	if !slices.Equal(digestMetrics.sendResults, []string{mentioninbox.SendResultPermanent}) {
		t.Fatalf("digest send results = %#v, want one permanent", digestMetrics.sendResults)
	}
}
