package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type failOnceObservedImageStore struct {
	mu         sync.Mutex
	delegate   imageobserved.Repository
	storeCalls int
}

type observerImageRetryState struct {
	repository     *mentionInboxRepositoryStub
	digestReplier  *markdownReplierStub
	observedImages *failOnceObservedImageStore
	botReplier     *stubReplier
	generator      *stubGenerator
	message        *webhook.Message
	imageURL       string
}

func newFailOnceObservedImageStore() *failOnceObservedImageStore {
	return &failOnceObservedImageStore{delegate: imageobserved.NewInMemoryStore()}
}

func (store *failOnceObservedImageStore) StoreSources(
	ctx context.Context,
	meta *types.MessageContext,
	sources []media.ImageSource,
) error {
	if store.nextCall() == 1 {
		return errors.New("temporary observed image store failure")
	}

	if err := store.delegate.StoreSources(ctx, meta, sources); err != nil {
		return fmt.Errorf("delegate observed image store: %w", err)
	}

	return nil
}

func (store *failOnceObservedImageStore) GetSources(
	ctx context.Context,
	meta *types.MessageContext,
) ([]media.ImageSource, bool, error) {
	sources, found, err := store.delegate.GetSources(ctx, meta)
	if err != nil {
		return nil, false, fmt.Errorf("delegate observed image lookup: %w", err)
	}

	return sources, found, nil
}

func (store *failOnceObservedImageStore) nextCall() int {
	store.mu.Lock()
	defer store.mu.Unlock()

	store.storeCalls++

	return store.storeCalls
}

func (store *failOnceObservedImageStore) calls() int {
	store.mu.Lock()
	defer store.mu.Unlock()

	return store.storeCalls
}

func newObserverImageRetryRuntime(
	t *testing.T,
	service *Service,
	message *webhook.Message,
) (*webhookinbox.Runtime, *requeueingWebhookInboxStore) {
	t.Helper()

	store := newRequeueingWebhookInboxStore(webhookinbox.Item{
		ID:        1,
		MessageID: "message:201",
		Message:   *message,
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

	return runtime, store
}

func assertObserverImageRetryOutcomes(t *testing.T, store *requeueingWebhookInboxStore) {
	t.Helper()

	if outcome := store.awaitOutcome(t); outcome != "retry:failed" {
		t.Fatalf("first carrier row outcome = %q, want retry:failed", outcome)
	}

	if outcome := store.awaitOutcome(t); outcome != "succeeded" {
		t.Fatalf("second carrier row outcome = %q, want succeeded", outcome)
	}
}

func assertObserverImageRetryState(t *testing.T, state observerImageRetryState) {
	t.Helper()

	followUpMeta := &types.MessageContext{
		RoomID:           state.message.JSON.ChatID,
		ThreadID:         state.message.JSON.ChatLogID,
		ObservedThreadID: state.message.JSON.ChatLogID,
	}

	sources, found, err := state.observedImages.GetSources(t.Context(), followUpMeta)
	if err != nil {
		t.Fatalf("observedImages.GetSources() error = %v", err)
	}

	if !found || len(sources) != 1 || sources[0].URL != state.imageURL {
		t.Fatalf("observed image after retry = (%#v, %t), want URL %q", sources, found, state.imageURL)
	}

	if calls := state.observedImages.calls(); calls != 2 {
		t.Fatalf("observed image store calls = %d, want 2", calls)
	}

	if len(state.digestReplier.commands) != 1 || state.repository.completeCalls != 1 {
		t.Fatalf(
			"mention digest sends/completions = %d/%d, want 1/1 across retry",
			len(state.digestReplier.commands),
			state.repository.completeCalls,
		)
	}

	if state.generator.calls != 0 || len(state.botReplier.commands) != 0 {
		t.Fatalf(
			"observer command pipeline calls = generator %d replies %d, want 0/0",
			state.generator.calls,
			len(state.botReplier.commands),
		)
	}
}

func TestWebhookInboxRetriesObserverImageStoreFailureWithoutDuplicatingMentionDigest(t *testing.T) {
	const imageURL = "https://dn.kakaocdn.net/observer-retry-root.jpg"

	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	digestReplier := &markdownReplierStub{}
	digestMetrics := &mentionInboxMetricsStub{}
	observedImages := newFailOnceObservedImageStore()
	botReplier := &stubReplier{}
	generator := &stubGenerator{reply: testGeneratorMustNotRun}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		botReplier,
		allowGuard{},
		&stubMetrics{},
		Options{
			ObservedImageStore:            observedImages,
			MentionInboxEnabled:           true,
			MentionInboxRepository:        repository,
			MentionInboxFailureRepository: repository,
			MentionInboxMetrics:           digestMetrics,
			MarkdownReplier:               digestReplier,
		},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	message := mentionInboxCarrierWebhookMessage()

	message.JSON.Route = testObserverRoute
	message.JSON.Type = image.ImageMessageType
	message.JSON.Attachment = `{"url":"` + imageURL + `"}`

	runtime, store := newObserverImageRetryRuntime(t, service, message)

	t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

	assertObserverImageRetryOutcomes(t, store)
	assertObserverImageRetryState(t, observerImageRetryState{
		repository:     repository,
		digestReplier:  digestReplier,
		observedImages: observedImages,
		botReplier:     botReplier,
		generator:      generator,
		message:        message,
		imageURL:       imageURL,
	})
}
