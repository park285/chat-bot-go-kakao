package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"
)

func TestServiceCloseContextHonorsDeadline(t *testing.T) {
	t.Parallel()

	pool := workerpool.NewQueued(workerpool.QueuedConfig{Workers: 1, QueueSize: 1})

	blockRelease := make(chan struct{})
	started := make(chan struct{})

	if ok := pool.TrySubmit(func() {
		close(started)
		<-blockRelease
	}); !ok {
		t.Fatal("TrySubmit() = false, want true")
	}

	<-started

	svc := &Service{serviceAsyncDeps: &serviceAsyncDeps{commandPool: pool}}

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	done := make(chan error, 1)

	start := time.Now()

	go func() {
		done <- svc.CloseContext(ctx)
	}()

	select {
	case err := <-done:
		elapsed := time.Since(start)

		close(blockRelease)

		if err == nil {
			t.Fatal("CloseContext() error = nil, want context deadline error")
		}

		if elapsed > 500*time.Millisecond {
			t.Fatalf("CloseContext() returned after %v, want bounded by ctx deadline (~50ms)", elapsed)
		}
	case <-time.After(2 * time.Second):
		close(blockRelease)
		t.Fatal("CloseContext() did not return within 2s; close drain is unbounded by ctx")
	}
}

func TestEnqueueCommandJobContextCarriesCeilingDeadline(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout: 45 * time.Second,
		StreamOptions:     StreamOptions{StreamGenerationTimeout: 3 * time.Minute},
	})

	svc.inlineCommandJobs = false

	pool := workerpool.NewQueued(workerpool.QueuedConfig{Workers: 1, QueueSize: 1})

	t.Cleanup(pool.StopAndWait)

	svc.commandPool = pool

	wantCeiling := maxCommandJobTimeout(svc)

	type observed struct {
		deadline time.Time
		ok       bool
	}

	result := make(chan observed, 1)

	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	enqueuedAt := time.Now()

	ok := enqueueCommandJob(t.Context(), svc, "ask", meta, func() {}, func(jobCtx context.Context, _ *messageContext) {
		dl, has := jobCtx.Deadline()
		result <- observed{deadline: dl, ok: has}
	})
	if !ok {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	select {
	case got := <-result:
		if !got.ok {
			t.Fatal("job ctx has no Deadline; detached job context carries no real deadline")
		}

		gotCeiling := got.deadline.Sub(enqueuedAt)

		if gotCeiling < wantCeiling-time.Second || gotCeiling > wantCeiling+5*time.Second {
			t.Fatalf("job ceiling = %v, want ~%v (maxCommandJobTimeout)", gotCeiling, wantCeiling)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("command job did not run within 2s")
	}
}

func TestEnqueueCommandJobCeilingSurvivesExpiredInboundDeadline(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout: 45 * time.Second,
	})

	svc.inlineCommandJobs = false

	pool := workerpool.NewQueued(workerpool.QueuedConfig{Workers: 1, QueueSize: 1})

	t.Cleanup(pool.StopAndWait)

	svc.commandPool = pool

	expired, cancelExpired := context.WithDeadline(t.Context(), time.Now().Add(-time.Second))
	defer cancelExpired()

	type observed struct {
		err       error
		remaining time.Duration
		ok        bool
	}

	result := make(chan observed, 1)

	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if ok := enqueueCommandJob(expired, svc, "ask", meta, func() {}, func(jobCtx context.Context, _ *messageContext) {
		dl, has := jobCtx.Deadline()
		result <- observed{err: jobCtx.Err(), remaining: time.Until(dl), ok: has}
	}); !ok {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	want := maxCommandJobTimeout(svc)

	select {
	case got := <-result:
		if got.err != nil {
			t.Fatalf("job ctx already expired at start (%v); queue wait must not consume the job ceiling", got.err)
		}

		if !got.ok || got.remaining < want-time.Second || got.remaining > want+5*time.Second {
			t.Fatalf("job ceiling remaining = %v, want ~%v measured from job start", got.remaining, want)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("command job did not run within 2s")
	}
}
