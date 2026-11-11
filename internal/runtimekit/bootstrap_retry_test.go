package runtimekit

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"math"
	"net"
	"strings"
	"testing"
	"testing/synctest"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

// bootstrapStubClient는 연결 성공을 표시하는 값일 뿐이며 메서드를 부르면 panic한다.
type bootstrapStubClient struct {
	valkey.Client
}

// bootstrapAttempts는 처음 failures번은 err로 실패하고 그 뒤에는 연결에 성공한다.
type bootstrapAttempts struct {
	calls    int
	failures int
	err      error
}

func (a *bootstrapAttempts) connect(context.Context) (valkey.Client, error) {
	a.calls++

	if a.calls <= a.failures {
		return nil, a.err
	}

	return bootstrapStubClient{}, nil
}

func TestCreateBootstrapValkeyClientRetriesTransientFailure(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		var logs bytes.Buffer

		refused := errors.New("ping valkey: connection refused")
		attempts := &bootstrapAttempts{failures: 2, err: refused}
		started := time.Now()

		client, err := createBootstrapValkeyClient(t.Context(), slog.New(slog.NewJSONHandler(&logs, nil)), attempts.connect)
		if err != nil {
			t.Fatalf("createBootstrapValkeyClient() error = %v", err)
		}

		if _, ok := client.(bootstrapStubClient); !ok {
			t.Fatalf("client = %T, want the connected client", client)
		}

		if attempts.calls != 3 {
			t.Fatalf("connect attempts = %d, want 3", attempts.calls)
		}

		if elapsed := time.Since(started); elapsed != 2*valkeyBootstrapRetryInterval {
			t.Fatalf("elapsed = %v, want two retry intervals", elapsed)
		}

		if got := strings.Count(logs.String(), `"msg":"valkey_bootstrap_retrying"`); got != 2 {
			t.Fatalf("retry warnings = %d, want 2; logs=%s", got, logs.String())
		}
	})
}

func TestCreateBootstrapValkeyClientFailsAfterRetryBudgetExhausted(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		refused := errors.New("dial tcp 172.17.0.1:6380: connect: connection refused")
		attempts := &bootstrapAttempts{failures: math.MaxInt, err: refused}
		started := time.Now()

		client, err := createBootstrapValkeyClient(t.Context(), slog.New(slog.DiscardHandler), attempts.connect)
		if client != nil || !errors.Is(err, refused) {
			t.Fatalf("createBootstrapValkeyClient() = %v, %v, want last connection error", client, err)
		}

		if want := int(valkeyBootstrapMaxWait / valkeyBootstrapRetryInterval); attempts.calls != want {
			t.Fatalf("connect attempts = %d, want %d within the bootstrap budget", attempts.calls, want)
		}

		if elapsed := time.Since(started); elapsed != valkeyBootstrapMaxWait {
			t.Fatalf("elapsed = %v, want bootstrap budget %v", elapsed, valkeyBootstrapMaxWait)
		}
	})
}

func TestCreateBootstrapValkeyClientBoundsBlockedAttemptByTotalBudget(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		started := time.Now()

		_, err := createBootstrapValkeyClient(t.Context(), slog.New(slog.DiscardHandler), func(ctx context.Context) (valkey.Client, error) {
			<-ctx.Done()

			return nil, context.Cause(ctx)
		})
		if !errors.Is(err, errValkeyBootstrapBudget) {
			t.Fatalf("createBootstrapValkeyClient() error = %v, want bootstrap budget cause", err)
		}

		if elapsed := time.Since(started); elapsed != valkeyBootstrapMaxWait {
			t.Fatalf("elapsed = %v, want bootstrap budget %v", elapsed, valkeyBootstrapMaxWait)
		}
	})
}

func TestCreateBootstrapValkeyClientCancelsRetryWaitPromptly(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		ctx, cancel := context.WithCancel(t.Context())
		attempts := &bootstrapAttempts{failures: math.MaxInt, err: errors.New("unavailable")}
		started := time.Now()
		done := make(chan error, 1)

		go func() {
			_, err := createBootstrapValkeyClient(ctx, slog.New(slog.DiscardHandler), attempts.connect)
			done <- err
		}()

		synctest.Wait()
		cancel()

		if err := <-done; !errors.Is(err, context.Canceled) {
			t.Fatalf("createBootstrapValkeyClient() error = %v, want cancellation", err)
		}

		if elapsed := time.Since(started); elapsed != 0 || attempts.calls != 1 {
			t.Fatalf("elapsed = %v attempts = %d, want cancellation during the first retry wait", elapsed, attempts.calls)
		}
	})
}

func TestCreateBootstrapValkeyClientDoesNotAttemptAfterCancellation(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	attempts := &bootstrapAttempts{}

	_, err := createBootstrapValkeyClient(ctx, slog.New(slog.DiscardHandler), attempts.connect)
	if !errors.Is(err, context.Canceled) || attempts.calls != 0 {
		t.Fatalf("createBootstrapValkeyClient() error = %v attempts = %d, want cancellation before any attempt", err, attempts.calls)
	}
}

// valkey_bootstrap_retrying 로그의 error 속성과 기동 오류가 이 문자열을 그대로 쓴다.
func TestConnectBootstrapValkeyNamesClientCreationOnce(t *testing.T) {
	t.Parallel()

	listener, err := (&net.ListenConfig{}).Listen(t.Context(), "tcp", "127.0.0.1:0")
	if err != nil {
		t.Fatalf("Listen() error = %v", err)
	}

	refusedAddr := listener.Addr().String()

	if closeErr := listener.Close(); closeErr != nil {
		t.Fatalf("Close() error = %v", closeErr)
	}

	for _, cfg := range []config.ValkeyConfig{
		{ValkeyURL: "redis://invalid%zz/0"},
		{ValkeyURL: "redis://" + refusedAddr, ValkeyDisableCache: true},
	} {
		client, connectErr := connectBootstrapValkey(t.Context(), cfg)
		if client != nil {
			client.Close()
		}

		if connectErr == nil || !strings.HasPrefix(connectErr.Error(), "create valkey client: ") || strings.Count(connectErr.Error(), "create valkey client") != 1 {
			t.Fatalf("connectBootstrapValkey(%s) error = %v, want exactly one create valkey client prefix", cfg.ValkeyURL, connectErr)
		}
	}
}

func TestCreateBootstrapValkeyClientRejectsInvalidConfigurationWithoutRetry(t *testing.T) {
	t.Parallel()

	missingCA := t.TempDir() + "/missing-ca.pem"

	synctest.Test(t, func(t *testing.T) {
		for _, cfg := range []config.ValkeyConfig{
			{ValkeyURL: "redis://invalid%zz/0"},
			{ValkeyURL: "redis://127.0.0.1:6379", ValkeySentinelMasterSet: "chatbotgo"},
			{ValkeyURL: "rediss://127.0.0.1:6379", ValkeyTLSCAFile: missingCA},
		} {
			started := time.Now()

			client, err := createBootstrapValkeyClient(t.Context(), slog.New(slog.DiscardHandler), func(ctx context.Context) (valkey.Client, error) {
				return connectBootstrapValkey(ctx, cfg)
			})
			if client != nil {
				client.Close()
			}

			if !errors.Is(err, errValkeyConfiguration) || time.Since(started) != 0 {
				t.Fatalf("invalid connection configuration %+v entered startup retry: elapsed=%v error=%v", cfg, time.Since(started), err)
			}
		}
	})
}
