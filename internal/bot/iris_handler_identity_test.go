package bot

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func irisIdentityContext(t *testing.T) context.Context {
	t.Helper()

	return webhookinbox.WithCanonicalMessageID(t.Context(), "message:"+t.Name())
}

func newIrisIdentityTestService(t *testing.T, sessions *stubSessionStore, generator *stubGenerator, replier *stubReplier) *Service {
	t.Helper()

	service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	t.Cleanup(func() { _ = service.Close() })

	return service
}

func TestCanonicalMessageIDFromIrisContextPrefersRuntimeIdentity(t *testing.T) {
	ctx := webhookinbox.WithCanonicalMessageID(t.Context(), "source:account:3:4")

	if got := canonicalMessageIDFromIrisContext(ctx); got != "source:account:3:4" {
		t.Fatalf("canonicalMessageIDFromIrisContext() = %q, want runtime identity", got)
	}
}

func TestCanonicalMessageIDFromIrisContextEmptyWithoutRuntimeIdentity(t *testing.T) {
	if got := canonicalMessageIDFromIrisContext(t.Context()); got != "" {
		t.Fatalf("canonicalMessageIDFromIrisContext() = %q, want empty without runtime identity", got)
	}
}

func TestCanonicalMessageIDPropagatesIntoMessageContext(t *testing.T) {
	incoming := &types.IncomingMessage{CanonicalMessageID: " message:1 "}
	if got := messageContextFromIncoming(incoming).CanonicalMessageID; got != "message:1" {
		t.Fatalf("MessageContext.CanonicalMessageID = %q, want message:1", got)
	}
}

func TestIrisMessageHandlerSeededIdentityReachesService(t *testing.T) {
	const identity = "message:adapter-seeded"

	sessions := &stubSessionStore{}
	replier := &stubReplier{}
	service := newIrisIdentityTestService(t, sessions, &stubGenerator{reply: "ok"}, replier)
	ctx := webhookinbox.WithCanonicalMessageID(t.Context(), identity)

	NewIrisMessageHandler(service).HandleMessage(ctx, &webhook.Message{Msg: testAskHello, Room: "1", JSON: &webhook.MessageJSON{UserID: "123"}})

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1", len(replier.commands))
	}

	want := strings.Join([]string{"chatbotgo", stringutil.TruncatedLogHash(identity), answerReplyKind}, ":")
	if got := replier.commands[0].ClientRequestID; got != want {
		t.Fatalf("ClientRequestID = %q, want identity-derived %q", got, want)
	}

	if sessions.appendCalls != 1 {
		t.Fatalf("session appendCalls = %d, want 1 keyed on the runtime identity", sessions.appendCalls)
	}
}

func TestIrisMessageHandlerRejectsMessageWithoutIdentity(t *testing.T) {
	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: "ok"}
	replier := &stubReplier{}
	service := newIrisIdentityTestService(t, sessions, generator, replier)

	var logs bytes.Buffer

	service.logger = slog.New(slog.NewJSONHandler(&logs, nil))

	message := &webhook.Message{Msg: testAskHello, Room: "1", JSON: &webhook.MessageJSON{UserID: "123"}}
	adapter := &irisMessageHandlerAdapter{service: service}

	err := adapter.handleMessage(t.Context(), message)
	if !errors.Is(err, webhookinbox.ErrMissingMessageIdentity) {
		t.Fatalf("handleMessage() error = %v, want ErrMissingMessageIdentity", err)
	}

	store := newWebhookInboxStoreStub(webhookinbox.Item{ID: 1, Message: *message, Attempts: 1, CreatedAt: time.Now()})
	runtime := newIrisIdentityTestRuntime(t, service, store)

	t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

	if outcome := store.awaitOutcome(t); outcome != "retry:"+string(webhookinbox.JobOutcomePermanentFailure) {
		t.Fatalf("identity-less row outcome = %q, want permanent failure", outcome)
	}

	if generator.calls != 0 || len(replier.commands) != 0 || sessions.appendCalls != 0 {
		t.Fatalf("service reached without identity: generator=%d replies=%d appends=%d", generator.calls, len(replier.commands), sessions.appendCalls)
	}

	if got := strings.Count(logs.String(), "iris_message_identity_missing"); got != 2 {
		t.Fatalf("missing identity warn logs = %d, want 2 (seam + runtime), got %q", got, logs.String())
	}
}

func newIrisIdentityTestRuntime(t *testing.T, service *Service, store webhookinbox.Store) *webhookinbox.Runtime {
	t.Helper()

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

	return runtime
}
