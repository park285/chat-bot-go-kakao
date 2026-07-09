package bot

import (
	"context"
	"testing"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func ctxWithDetachedHandlerDeadline(t *testing.T, until time.Duration) context.Context {
	t.Helper()

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(until))
	t.Cleanup(cancel)

	return withoutCancelWithRequestDeadlineValue(inbound)
}

func TestCB99BotGenerationRespectsWebhookDeadline_e26dd55a(t *testing.T) {
	t.Parallel()

	jobCtx := ctxWithDetachedHandlerDeadline(t, 5*time.Second)

	svc := &Service{serviceRuntimeConfig: &serviceRuntimeConfig{}}

	generationCtx, cancel := svc.newGenerationContext(jobCtx, 10*time.Minute)
	defer cancel()

	deadline, ok := generationCtx.Deadline()
	if !ok {
		t.Fatal("generation ctx has no deadline; generation is unbounded past webhook handler timeout")
	}

	remaining := time.Until(deadline)
	if remaining > 6*time.Second {
		t.Fatalf("generation deadline remaining = %v, want bounded by ~5s webhook handler deadline", remaining)
	}
}

func TestCB99GenerationTimeoutBoundedByHandlerDeadline_e26dd55a(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name          string
		handlerRemain time.Duration
		requested     time.Duration
		wantAtMost    time.Duration
		wantAtLeast   time.Duration
	}{
		{name: "handler tighter caps generation", handlerRemain: 3 * time.Second, requested: 30 * time.Second, wantAtMost: 3 * time.Second, wantAtLeast: time.Second},
		{name: "requested tighter wins", handlerRemain: 30 * time.Second, requested: 4 * time.Second, wantAtMost: 4 * time.Second, wantAtLeast: 4 * time.Second},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			ctx := ctxWithDetachedHandlerDeadline(t, tc.handlerRemain)

			got := generationTimeoutBoundedByHandlerDeadline(ctx, tc.requested)
			if got > tc.wantAtMost || got < tc.wantAtLeast {
				t.Fatalf("bounded timeout = %v, want within [%v, %v]", got, tc.wantAtLeast, tc.wantAtMost)
			}
		})
	}
}

func TestCB99GenerationTimeoutIgnoresExpiredHandlerDeadline_e26dd55a(t *testing.T) {
	t.Parallel()

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(-time.Second))
	defer cancel()

	ctx := withoutCancelWithRequestDeadlineValue(inbound)

	if _, ok := bottypes.DetachedRequestDeadline(ctx); !ok {
		t.Fatal("expected detached request deadline value to be present")
	}

	got := generationTimeoutBoundedByHandlerDeadline(ctx, 30*time.Second)
	if got != 30*time.Second {
		t.Fatalf("bounded timeout = %v, want full 30s (expired handler deadline must not consume generation budget)", got)
	}
}

func TestCB99GenerationTimeoutWithoutHandlerDeadlineUsesRequested_e26dd55a(t *testing.T) {
	t.Parallel()

	got := generationTimeoutBoundedByHandlerDeadline(t.Context(), 12*time.Second)
	if got != 12*time.Second {
		t.Fatalf("bounded timeout = %v, want 12s when no handler deadline is present", got)
	}
}

func TestQueuedJobCeilingOverridesHandlerDeadline(t *testing.T) {
	t.Parallel()

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(2*time.Second))
	defer cancel()

	jobCtx, jobCancel := detachedJobContextWithCeiling(inbound, 10*time.Second)
	defer jobCancel()

	detached, ok := bottypes.DetachedRequestDeadline(jobCtx)
	if !ok {
		t.Fatal("expected detached request deadline value on queued job ctx")
	}

	if remaining := time.Until(detached); remaining < 8*time.Second {
		t.Fatalf("detached deadline remaining = %v, want ~10s ceiling (handler deadline must not leak into queued jobs)", remaining)
	}

	svc := &Service{serviceRuntimeConfig: &serviceRuntimeConfig{}}

	generationCtx, genCancel := svc.newGenerationContext(jobCtx, 30*time.Second)
	defer genCancel()

	deadline, ok := generationCtx.Deadline()
	if !ok {
		t.Fatal("generation ctx has no deadline")
	}

	if remaining := time.Until(deadline); remaining < 8*time.Second || remaining > 11*time.Second {
		t.Fatalf("generation deadline remaining = %v, want ~10s (ceiling-bounded, not 2s handler / not 30s requested)", remaining)
	}
}

func TestQueuedJobWithoutCeilingKeepsHandlerDeadline(t *testing.T) {
	t.Parallel()

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(2*time.Second))
	defer cancel()

	jobCtx, jobCancel := detachedJobContextWithCeiling(inbound, 0)
	defer jobCancel()

	detached, ok := bottypes.DetachedRequestDeadline(jobCtx)
	if !ok {
		t.Fatal("expected detached request deadline value on ceiling-less job ctx")
	}

	if remaining := time.Until(detached); remaining > 2*time.Second {
		t.Fatalf("detached deadline remaining = %v, want handler deadline (~2s)", remaining)
	}
}
