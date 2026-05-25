package runtimekit

import (
	"context"
	"errors"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"reflect"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

const testComponentValkey = "valkey"

type runtimekitBoolPinger struct {
	ok bool
}

func (p runtimekitBoolPinger) Ping(context.Context) bool {
	return p.ok
}

type runtimekitErrorPinger struct {
	err error
}

func (p runtimekitErrorPinger) Ping(context.Context) error {
	return p.err
}

type runtimekitCloser struct {
	err    error
	closed bool
}

func (c *runtimekitCloser) Close() error {
	c.closed = true
	return c.err
}

func TestReadyStatusCacheStoresCopiesAndExpires(t *testing.T) {
	t.Parallel()

	if cache := NewReadyStatusCache(0); cache != nil {
		t.Fatalf("NewReadyStatusCache(0) = %#v, want nil", cache)
	}

	var nilCache *ReadyStatusCache

	if _, _, ok := nilCache.Load(time.Now()); ok {
		t.Fatal("nil cache Load() ok = true, want false")
	}

	nilCache.Store(time.Now(), admin.DependencyStatus{Valkey: true}, []string{"ignored"})

	now := time.Date(2026, time.May, 24, 12, 0, 0, 0, time.UTC)
	cache := NewReadyStatusCache(time.Minute)
	problems := []string{testComponentValkey}
	cache.Store(now, admin.DependencyStatus{Valkey: true}, problems)

	problems[0] = "mutated"

	deps, gotProblems, ok := cache.Load(now.Add(30 * time.Second))
	if !ok {
		t.Fatal("Load() ok = false, want true")
	}

	if !deps.Valkey || !reflect.DeepEqual(gotProblems, []string{testComponentValkey}) {
		t.Fatalf("Load() = (%#v, %#v), want copied valkey status", deps, gotProblems)
	}

	gotProblems[0] = "changed"
	_, gotProblems, ok = cache.Load(now.Add(45 * time.Second))

	if !ok || !reflect.DeepEqual(gotProblems, []string{testComponentValkey}) {
		t.Fatalf("Load() after caller mutation = (%#v, %v), want cached copy", gotProblems, ok)
	}

	if _, _, ok := cache.Load(now.Add(time.Minute + time.Nanosecond)); ok {
		t.Fatal("Load() after expiration ok = true, want false")
	}
}

func TestEvaluateDependencyStatusChecks(t *testing.T) {
	t.Parallel()

	result := EvaluateDependencyStatus(t.Context(),
		NewDependencyCheck("postgres", func(context.Context) bool { return true }, func(deps *admin.DependencyStatus) {
			deps.Postgres = true
		}),
		NewDependencyCheck("iris", func(context.Context) bool { return false }, func(deps *admin.DependencyStatus) {
			deps.Iris = true
		}),
		NewDependencyCheck("quota", nil, func(deps *admin.DependencyStatus) {
			deps.QuotaDB = true
		}),
		NewBoolPingDependencyCheck("memory", runtimekitBoolPinger{ok: true}, func(deps *admin.DependencyStatus) {
			deps.MemoryService = true
		}),
		NewBoolPingDependencyCheck("nil-bool", nil, nil),
		NewErrorPingDependencyCheck("error-ok", runtimekitErrorPinger{}, func(deps *admin.DependencyStatus) {
			deps.Valkey = true
		}),
		NewErrorPingDependencyCheck("error-fail", runtimekitErrorPinger{err: errors.New("down")}, nil),
	)

	if !result.Deps.Postgres || !result.Deps.MemoryService || !result.Deps.Valkey {
		t.Fatalf("EvaluateDependencyStatus() deps = %#v, want successful marks", result.Deps)
	}

	if result.Deps.Iris || result.Deps.QuotaDB {
		t.Fatalf("EvaluateDependencyStatus() deps = %#v, want failed checks unmarked", result.Deps)
	}

	wantProblems := []string{"iris", "quota", "nil-bool", "error-fail"}
	if !reflect.DeepEqual(result.Problems, wantProblems) {
		t.Fatalf("EvaluateDependencyStatus() problems = %#v, want %#v", result.Problems, wantProblems)
	}
}

func TestCachedDependencyStatusUsesFreshLoadOncePerTTL(t *testing.T) {
	t.Parallel()

	cache := NewReadyStatusCache(time.Minute)
	loads := 0
	load := func(context.Context) DependencyStatusSnapshot {
		loads++

		return DependencyStatusSnapshot{
			Deps:     admin.DependencyStatus{Iris: true},
			Problems: []string{"first"},
		}
	}

	first := CachedDependencyStatus(t.Context(), cache, load)
	second := CachedDependencyStatus(t.Context(), cache, load)

	if loads != 1 {
		t.Fatalf("load calls = %d, want 1", loads)
	}

	if !reflect.DeepEqual(first, second) {
		t.Fatalf("cached result = %#v, want %#v", second, first)
	}

	noCacheLoads := 0

	_ = CachedDependencyStatus(t.Context(), nil, func(context.Context) DependencyStatusSnapshot {
		noCacheLoads++
		return DependencyStatusSnapshot{}
	})

	if noCacheLoads != 1 {
		t.Fatalf("nil cache load calls = %d, want 1", noCacheLoads)
	}
}

func TestRegisterHealthRoutes(t *testing.T) {
	t.Parallel()

	RegisterHealthRoutes(nil, HealthRoutesOptions{})

	mux := http.NewServeMux()
	degraded := false

	RegisterHealthRoutes(mux, HealthRoutesOptions{
		DependencyStatus: func(context.Context) (admin.DependencyStatus, []string) {
			if degraded {
				return admin.DependencyStatus{Valkey: false}, []string{testComponentValkey}
			}

			return admin.DependencyStatus{Valkey: true}, nil
		},
		ReadyTimeout:           time.Second,
		ReadyIncludeDependency: true,
		DependencyPayload: func(deps admin.DependencyStatus) any {
			return map[string]bool{testComponentValkey: deps.Valkey}
		},
	})

	healthRecorder := httptest.NewRecorder()
	mux.ServeHTTP(healthRecorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/health", http.NoBody))

	if healthRecorder.Code != http.StatusOK {
		t.Fatalf("/health status = %d, want %d", healthRecorder.Code, http.StatusOK)
	}

	if !strings.Contains(healthRecorder.Body.String(), `"status":"ok"`) {
		t.Fatalf("/health body = %s, want status ok", healthRecorder.Body.String())
	}

	readyRecorder := httptest.NewRecorder()
	mux.ServeHTTP(readyRecorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	if readyRecorder.Code != http.StatusOK {
		t.Fatalf("/ready status = %d, want %d", readyRecorder.Code, http.StatusOK)
	}

	var readyPayload map[string]any

	if err := json.Unmarshal(readyRecorder.Body.Bytes(), &readyPayload); err != nil {
		t.Fatalf("decode /ready response: %v", err)
	}

	if readyPayload["status"] != "ready" {
		t.Fatalf("/ready status field = %#v, want ready", readyPayload["status"])
	}

	deps, ok := readyPayload["dependencies"].(map[string]any)
	if !ok || deps[testComponentValkey] != true {
		t.Fatalf("/ready dependencies = %#v, want valkey true", readyPayload["dependencies"])
	}

	degraded = true

	degradedRecorder := httptest.NewRecorder()
	mux.ServeHTTP(degradedRecorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/ready", http.NoBody))

	if degradedRecorder.Code != http.StatusServiceUnavailable {
		t.Fatalf("degraded /ready status = %d, want %d", degradedRecorder.Code, http.StatusServiceUnavailable)
	}

	if !strings.Contains(degradedRecorder.Body.String(), `"status":"degraded"`) {
		t.Fatalf("degraded /ready body = %s, want degraded", degradedRecorder.Body.String())
	}
}

func TestCollectRuntimeTailCloseErrors(t *testing.T) {
	t.Parallel()

	traceErr := errors.New("trace close failed")
	logErr := errors.New("log close failed")
	logCloser := &runtimekitCloser{err: logErr}
	valkeyClosed := false

	errs := CollectRuntimeTailCloseErrors(t.Context(), func(context.Context) error {
		return traceErr
	}, logCloser, func() {
		valkeyClosed = true
	})

	if !reflect.DeepEqual(errs, []string{traceErr.Error(), logErr.Error()}) {
		t.Fatalf("CollectRuntimeTailCloseErrors() = %#v, want trace and log errors", errs)
	}

	if !logCloser.closed || !valkeyClosed {
		t.Fatalf("close calls = log:%v valkey:%v, want both true", logCloser.closed, valkeyClosed)
	}
}

func TestRuntimeBootstrapCloseAggregatesErrorsAndClearsClosers(t *testing.T) {
	t.Parallel()

	if err := (*RuntimeBootstrap)(nil).Close(t.Context()); err != nil {
		t.Fatalf("nil RuntimeBootstrap.Close() error = %v, want nil", err)
	}

	traceErr := errors.New("trace failed")
	logErr := errors.New("log failed")
	logCloser := &runtimekitCloser{err: logErr}
	canceledCtx, cancel := context.WithCancel(t.Context())
	cancel()

	runtime := &RuntimeBootstrap{
		TraceShutdown: func(ctx context.Context) error {
			if ctx.Err() != nil {
				t.Fatalf("TraceShutdown ctx.Err() = %v, want nil", ctx.Err())
			}

			return traceErr
		},
		LogCloser: logCloser,
	}
	err := runtime.Close(canceledCtx)

	if err == nil || !strings.Contains(err.Error(), traceErr.Error()) || !strings.Contains(err.Error(), logErr.Error()) {
		t.Fatalf("RuntimeBootstrap.Close() error = %v, want aggregated trace and log errors", err)
	}

	if runtime.TraceShutdown != nil || runtime.LogCloser != nil || !logCloser.closed {
		t.Fatalf("RuntimeBootstrap after Close = %#v, log closed %v; want cleared fields", runtime, logCloser.closed)
	}
}

func TestBuildRuntimeBootstrapCleansUpOnTracingFailure(t *testing.T) {
	oldCreateLogger := createLogger
	oldSetupTracing := setupTracing

	t.Cleanup(func() {
		createLogger = oldCreateLogger
		setupTracing = oldSetupTracing
	})

	logCloser := &runtimekitCloser{}

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return slog.New(slog.DiscardHandler), logCloser, nil
	}
	setupTracing = func(context.Context, ...observability.TracingConfig) (func(context.Context) error, error) {
		return nil, errors.New("trace setup failed")
	}

	_, err := BuildRuntimeBootstrap(t.Context(), &config.Config{})
	if err == nil || !strings.Contains(err.Error(), "setup tracing") {
		t.Fatalf("BuildRuntimeBootstrap() error = %v, want setup tracing error", err)
	}

	if !logCloser.closed {
		t.Fatal("log closer was not closed after tracing failure")
	}
}

func TestBuildRuntimeBootstrapReturnsLoggerCreationError(t *testing.T) {
	oldCreateLogger := createLogger

	t.Cleanup(func() {
		createLogger = oldCreateLogger
	})

	createLogger = func(slog.Level, string, string, string) (*slog.Logger, io.Closer, error) {
		return nil, nil, errors.New("logger setup failed")
	}

	_, err := BuildRuntimeBootstrap(t.Context(), &config.Config{})
	if err == nil || !strings.Contains(err.Error(), "create logger") {
		t.Fatalf("BuildRuntimeBootstrap() error = %v, want create logger error", err)
	}
}

func TestValkeyBootstrapRetryHelpers(t *testing.T) {
	oldMaxWait := valkeyBootstrapMaxWait
	oldRetryInterval := valkeyBootstrapRetryInterval
	oldNow := valkeyBootstrapNow

	t.Cleanup(func() {
		valkeyBootstrapMaxWait = oldMaxWait
		valkeyBootstrapRetryInterval = oldRetryInterval
		valkeyBootstrapNow = oldNow
	})

	now := time.Date(2026, time.May, 24, 12, 0, 0, 0, time.UTC)

	valkeyBootstrapNow = func() time.Time { return now }
	valkeyBootstrapMaxWait = time.Second

	if !shouldRetryValkeyBootstrap(now.Add(time.Second)) {
		t.Fatal("shouldRetryValkeyBootstrap() = false, want true before deadline")
	}

	valkeyBootstrapMaxWait = 0

	if shouldRetryValkeyBootstrap(now.Add(time.Second)) {
		t.Fatal("shouldRetryValkeyBootstrap() = true, want false when max wait is disabled")
	}

	valkeyBootstrapRetryInterval = 0

	if got := normalizedValkeyBootstrapRetryInterval(); got != 100*time.Millisecond {
		t.Fatalf("normalizedValkeyBootstrapRetryInterval() = %v, want 100ms", got)
	}

	valkeyBootstrapRetryInterval = 250 * time.Millisecond
	if got := normalizedValkeyBootstrapRetryInterval(); got != 250*time.Millisecond {
		t.Fatalf("normalizedValkeyBootstrapRetryInterval() = %v, want 250ms", got)
	}
}

func TestCreateBootstrapValkeyClientInvalidURLStopsWithoutRetry(t *testing.T) {
	oldMaxWait := valkeyBootstrapMaxWait

	t.Cleanup(func() {
		valkeyBootstrapMaxWait = oldMaxWait
	})

	valkeyBootstrapMaxWait = 0

	_, err := createBootstrapValkeyClient(t.Context(), nil, "://bad", true)

	if err == nil || !strings.Contains(err.Error(), "create valkey client") {
		t.Fatalf("createBootstrapValkeyClient() error = %v, want create valkey client error", err)
	}
}
