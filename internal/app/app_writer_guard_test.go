package app

import (
	"context"
	"errors"
	"slices"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestAppCloseReleasesWriterGuard(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)

	guard, err := runtimekit.AcquireWriterGuard(t.Context(), pool, time.Minute)
	if err != nil {
		t.Fatal(err)
	}

	app := &App{cfg: &config.Config{}, writerGuard: guard}
	if closeErr := app.Close(t.Context()); closeErr != nil {
		t.Fatalf("Close() error = %v", closeErr)
	}

	next, err := runtimekit.AcquireWriterGuard(t.Context(), pool, time.Minute)
	if err != nil {
		t.Fatalf("another writer cannot acquire after Close: %v", err)
	}

	testutil.CloseNow(t, "next writer", func() error { return next.CloseContext(t.Context()) })
}

func TestAppWriterGuardMonitorReportsLoss(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)

	guard, err := runtimekit.AcquireWriterGuard(t.Context(), pool, writerGuardLossTestTTL)
	if err != nil {
		t.Fatal(err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	workCtx, cancel := context.WithCancel(t.Context())
	defer cancel()

	app := &App{writerGuard: guard, runtimeCancel: cancel}
	maintenanceCanceled := make(chan struct{})
	loop := startBackgroundLoop(workCtx, nil, "guard_loss_work", func(ctx context.Context) {
		<-ctx.Done()
		close(maintenanceCanceled)
	})

	t.Cleanup(func() {
		if err := loop.stop(t.Context()); err != nil {
			t.Error(err)
		}
	})

	errCh := make(chan error, 1)
	app.startWriterGuardMonitor(errCh)

	if _, err := pool.Exec(t.Context(), `DELETE FROM chatbot_writer_lease WHERE singleton`); err != nil {
		t.Fatal(err)
	}

	awaitWriterGuardLoss(t, guard)

	select {
	case err := <-errCh:
		if workCtx.Err() == nil {
			t.Fatal("guard loss was reported before runtime cancellation")
		}

		select {
		case <-maintenanceCanceled:
		case <-time.After(time.Second):
			t.Fatal("guard loss did not cancel maintenance")
		}

		if !errors.Is(err, runtimekit.ErrWriterGuardLost) {
			t.Fatalf("monitor error = %v, want %v", err, runtimekit.ErrWriterGuardLost)
		}
	case <-time.After(time.Second):
		t.Fatal("writer guard monitor did not report guard loss")
	}
}

func TestAppDependencyStatusReportsWriterGuardLoss(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)

	guard, err := runtimekit.AcquireWriterGuard(t.Context(), pool, writerGuardLossTestTTL)
	if err != nil {
		t.Fatal(err)
	}

	defer testutil.CloseNow(t, "guard.Close", func() error { return guard.CloseContext(t.Context()) })

	if _, err := pool.Exec(t.Context(), `DELETE FROM chatbot_writer_lease WHERE singleton`); err != nil {
		t.Fatal(err)
	}

	awaitWriterGuardLoss(t, guard)

	app := &App{
		cfg:         &config.Config{},
		irisClient:  &trackingAppIrisClient{},
		writerGuard: guard,
	}
	status := app.dependencyStatus(t.Context())

	if !containsString(status.Problems, "writer-guard") {
		t.Fatalf("Problems = %#v, want writer-guard", status.Problems)
	}
}

func containsString(values []string, want string) bool {
	return slices.Contains(values, want)
}

const writerGuardLossTestTTL = 300 * time.Millisecond

func awaitWriterGuardLoss(t *testing.T, guard *runtimekit.WriterGuard) {
	t.Helper()

	select {
	case <-guard.Lost():
	case <-time.After(5 * time.Second):
		t.Fatal("writer guard renew loop did not report loss")
	}

	if err := guard.Err(); !errors.Is(err, runtimekit.ErrWriterGuardLost) {
		t.Fatalf("guard.Err() = %v, want %v", err, runtimekit.ErrWriterGuardLost)
	}
}
