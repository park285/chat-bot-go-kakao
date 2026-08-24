package app

import (
	"errors"
	"slices"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestAppCloseReleasesWriterGuard(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := runtimekit.AcquireValkeyWriterGuard(t.Context(), valkeyEnv.client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	observer, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{valkeyEnv.addr}, DisableCache: true})
	if err != nil {
		t.Fatalf("create observer Valkey client: %v", err)
	}
	defer observer.Close()

	app := &App{writerGuard: guard, valkeyClient: valkeyEnv.client}
	if closeErr := app.Close(t.Context()); closeErr != nil {
		t.Fatalf("Close() error = %v", closeErr)
	}

	exists, err := observer.Do(t.Context(), observer.B().Exists().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatalf("Exists(%q) error = %v", key, err)
	}

	if exists != 0 {
		t.Fatalf("Exists(%q) = %d, want 0 after App.Close", key, exists)
	}
}

func TestAppWriterGuardMonitorReportsLoss(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := runtimekit.AcquireValkeyWriterGuard(t.Context(), valkeyEnv.client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", guard.Close)

	app := &App{writerGuard: guard}
	errCh := make(chan error, 1)
	app.startWriterGuardMonitor(errCh)

	if err := valkeyEnv.client.Do(t.Context(), valkeyEnv.client.B().Set().Key(key).Value("owner-2").Build()).Error(); err != nil {
		t.Fatalf("Set(%q) error = %v", key, err)
	}

	if err := guard.Renew(t.Context()); !errors.Is(err, runtimekit.ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, runtimekit.ErrWriterGuardLost)
	}

	select {
	case err := <-errCh:
		if !errors.Is(err, runtimekit.ErrWriterGuardLost) {
			t.Fatalf("monitor error = %v, want %v", err, runtimekit.ErrWriterGuardLost)
		}
	case <-time.After(time.Second):
		t.Fatal("writer guard monitor did not report guard loss")
	}
}

func TestAppDependencyStatusReportsWriterGuardLoss(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	key := "chatbot:writer-guard:test"

	guard, err := runtimekit.AcquireValkeyWriterGuard(t.Context(), valkeyEnv.client, key, "owner-1", time.Minute)
	if err != nil {
		t.Fatalf("AcquireValkeyWriterGuard() error = %v", err)
	}

	defer testutil.CloseNow(t, "guard.Close", guard.Close)

	if err := valkeyEnv.client.Do(t.Context(), valkeyEnv.client.B().Set().Key(key).Value("owner-2").Build()).Error(); err != nil {
		t.Fatalf("Set(%q) error = %v", key, err)
	}

	if err := guard.Renew(t.Context()); !errors.Is(err, runtimekit.ErrWriterGuardLost) {
		t.Fatalf("Renew() error = %v, want %v", err, runtimekit.ErrWriterGuardLost)
	}

	app := &App{
		cfg:          testBootstrapConfig(t, false),
		valkeyClient: valkeyEnv.client,
		irisClient:   &trackingAppIrisClient{},
		writerGuard:  guard,
	}
	status := app.dependencyStatus(t.Context())

	if !containsString(status.Problems, "writer-guard") {
		t.Fatalf("Problems = %#v, want writer-guard", status.Problems)
	}
}

func containsString(values []string, want string) bool {
	return slices.Contains(values, want)
}
