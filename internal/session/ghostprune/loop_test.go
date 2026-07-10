package ghostprune

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestRunOnceReturnsSummaryAndObservesSuccessfulPrune(t *testing.T) {
	server, client := newTestValkeyClient(t)
	mustZAdd(t, server, "chatbot:session-index:{room}:user", "keep", "ghost")

	repo := &stubMetadataRepo{
		get: func(_ context.Context, sessionIDs []string) ([]session.SessionMetadata, error) {
			if len(sessionIDs) != 2 {
				t.Fatalf("sessionIDs = %v, want two entries", sessionIDs)
			}

			return []session.SessionMetadata{{SessionID: "keep"}}, nil
		},
	}
	catalog := &stubCatalog{
		prune: func(_ context.Context, roomID, userID string, valid map[string]struct{}) (int, error) {
			if roomID != "room" || userID != "user" {
				t.Fatalf("identity = (%q, %q), want (room, user)", roomID, userID)
			}

			if _, ok := valid["keep"]; !ok || len(valid) != 1 {
				t.Fatalf("valid session IDs = %v, want keep only", valid)
			}

			return 1, nil
		},
	}

	var logs bytes.Buffer

	metrics := &stubMetrics{}
	loop := Loop{
		Catalog:      catalog,
		MetadataRepo: repo,
		ValkeyClient: client,
		Metrics:      metrics,
		Logger:       testLogger(&logs),
	}

	summary, err := loop.RunOnce(t.Context())
	if err != nil {
		t.Fatalf("RunOnce() error = %v", err)
	}

	if want := (Summary{KeysScanned: 1, Pruned: 1}); summary != want {
		t.Fatalf("RunOnce() summary = %+v, want %+v", summary, want)
	}

	if metrics.pruned != 1 || metrics.partialFailures != 0 {
		t.Fatalf("metrics = %+v, want pruned=1 partialFailures=0", metrics)
	}

	assertLogContains(t, logs.String(),
		`"msg":"session_index_ghost_prune_finished"`,
		`"keys_scanned":1`,
		`"total_pruned":1`,
		`"partial_failures":0`,
	)
}

func TestRunOnceReturnsScanFailureInsteadOfSuccessfulFinish(t *testing.T) {
	server, client := newTestValkeyClient(t)
	server.SetError("scan unavailable")

	var logs bytes.Buffer

	metrics := &stubMetrics{}

	loop := Loop{
		Catalog:      &stubCatalog{},
		MetadataRepo: &stubMetadataRepo{},
		ValkeyClient: client,
		Metrics:      metrics,
		Logger:       testLogger(&logs),
	}

	summary, err := loop.RunOnce(t.Context())
	if err == nil || !strings.Contains(err.Error(), "scan session indexes") {
		t.Fatalf("RunOnce() error = %v, want scan failure", err)
	}

	if want := (Summary{PartialFailures: 1}); summary != want {
		t.Fatalf("RunOnce() summary = %+v, want %+v", summary, want)
	}

	if metrics.pruned != 0 || metrics.partialFailures != 1 {
		t.Fatalf("metrics = %+v, want pruned=0 partialFailures=1", metrics)
	}

	assertLogContains(t, logs.String(),
		`"level":"WARN"`,
		`"msg":"session_index_ghost_prune_failed"`,
		`"partial_failures":1`,
		`scan unavailable`,
	)

	if strings.Contains(logs.String(), `"msg":"session_index_ghost_prune_finished"`) {
		t.Fatalf("scan failure logged as successful finish: %s", logs.String())
	}
}

func TestRunOncePreservesMetadataAndCatalogPartialFailures(t *testing.T) {
	metadataErr := errors.New("metadata unavailable")
	catalogErr := errors.New("catalog unavailable")

	tests := []partialFailureTestCase{
		{
			name: "metadata",
			repo: &stubMetadataRepo{get: func(context.Context, []string) ([]session.SessionMetadata, error) {
				return nil, metadataErr
			}},
			catalog: &stubCatalog{},
			wantErr: metadataErr,
		},
		{
			name: "catalog with partial prune",
			repo: &stubMetadataRepo{get: func(context.Context, []string) ([]session.SessionMetadata, error) {
				return []session.SessionMetadata{{SessionID: "keep"}}, nil
			}},
			catalog: &stubCatalog{prune: func(context.Context, string, string, map[string]struct{}) (int, error) {
				return 2, catalogErr
			}},
			wantErr:    catalogErr,
			wantPruned: 2,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			runPartialFailureTest(t, tt)
		})
	}
}

type partialFailureTestCase struct {
	name       string
	repo       *stubMetadataRepo
	catalog    *stubCatalog
	wantErr    error
	wantPruned int
}

func runPartialFailureTest(t *testing.T, tt partialFailureTestCase) {
	t.Helper()

	const indexKey = "chatbot:session-index:{private-room-42}:private-user-77"

	server, client := newTestValkeyClient(t)
	mustZAdd(t, server, indexKey, "keep", "ghost")

	var logs bytes.Buffer

	metrics := &stubMetrics{}
	loop := Loop{
		Catalog:      tt.catalog,
		MetadataRepo: tt.repo,
		ValkeyClient: client,
		Metrics:      metrics,
		Logger:       testLogger(&logs),
	}

	summary, err := loop.RunOnce(t.Context())
	if !errors.Is(err, tt.wantErr) {
		t.Fatalf("RunOnce() error = %v, want wrapped %v", err, tt.wantErr)
	}

	if want := (Summary{KeysScanned: 1, Pruned: tt.wantPruned, PartialFailures: 1}); summary != want {
		t.Fatalf("RunOnce() summary = %+v, want %+v", summary, want)
	}

	if metrics.pruned != tt.wantPruned || metrics.partialFailures != 1 {
		t.Fatalf("metrics = %+v, want pruned=%d partialFailures=1", metrics, tt.wantPruned)
	}

	assertLogContains(t, logs.String(),
		`"level":"WARN"`,
		`"msg":"session_index_ghost_prune_key_failed"`,
		`"key_ref":"`,
		`"msg":"session_index_ghost_prune_failed"`,
		`"partial_failures":1`,
		tt.wantErr.Error(),
	)
	assertLogOmits(t, logs.String(), indexKey, "private-room-42", "private-user-77")
}

func TestRunOnceReturnsContextCancellationWithoutFailureObservation(t *testing.T) {
	_, client := newTestValkeyClient(t)
	metrics := &stubMetrics{}

	var logs bytes.Buffer

	loop := Loop{
		Catalog:      &stubCatalog{},
		MetadataRepo: &stubMetadataRepo{},
		ValkeyClient: client,
		Metrics:      metrics,
		Logger:       testLogger(&logs),
	}
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	summary, err := loop.RunOnce(ctx)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("RunOnce() error = %v, want context.Canceled", err)
	}

	if summary != (Summary{}) {
		t.Fatalf("RunOnce() summary = %+v, want zero", summary)
	}

	if metrics.pruned != 0 || metrics.partialFailures != 0 {
		t.Fatalf("canceled run observed metrics: %+v", metrics)
	}

	if logs.Len() != 0 {
		t.Fatalf("canceled run logged operational failure: %s", logs.String())
	}
}

func TestRunStopsPromptlyOnContextCancellation(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	done := make(chan struct{})

	go func() {
		Loop{Interval: time.Hour}.Run(ctx)
		close(done)
	}()

	cancel()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("Run() did not stop after context cancellation")
	}
}

type stubCatalog struct {
	prune func(context.Context, string, string, map[string]struct{}) (int, error)
}

func (s *stubCatalog) GhostPrune(ctx context.Context, roomID, userID string, valid map[string]struct{}) (int, error) {
	if s.prune == nil {
		return 0, nil
	}

	pruned, err := s.prune(ctx, roomID, userID, valid)
	if err != nil {
		return pruned, fmt.Errorf("stub catalog prune: %w", err)
	}

	return pruned, nil
}

type stubMetadataRepo struct {
	get func(context.Context, []string) ([]session.SessionMetadata, error)
}

func (s *stubMetadataRepo) GetBySessionIDs(ctx context.Context, sessionIDs []string) ([]session.SessionMetadata, error) {
	if s.get == nil {
		return nil, nil
	}

	metas, err := s.get(ctx, sessionIDs)
	if err != nil {
		return nil, fmt.Errorf("stub metadata lookup: %w", err)
	}

	return metas, nil
}

type stubMetrics struct {
	pruned          int
	partialFailures int
}

func (m *stubMetrics) ObserveSessionGhostPruned(count int) {
	m.pruned += count
}

func (m *stubMetrics) ObserveSessionGhostPrunePartialFailures(count int) {
	m.partialFailures += count
}

func newTestValkeyClient(t *testing.T) (*miniredis.Miniredis, valkey.Client) {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
		DisableRetry: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return server, client
}

func mustZAdd(t *testing.T, server *miniredis.Miniredis, key string, members ...string) {
	t.Helper()

	for i, member := range members {
		if _, err := server.ZAdd(key, float64(i+1), member); err != nil {
			t.Fatalf("ZAdd(%q, %q) error = %v", key, member, err)
		}
	}
}

func testLogger(out *bytes.Buffer) *slog.Logger {
	return slog.New(slog.NewJSONHandler(out, &slog.HandlerOptions{Level: slog.LevelDebug}))
}

func assertLogContains(t *testing.T, log string, wants ...string) {
	t.Helper()

	for _, want := range wants {
		if !strings.Contains(log, want) {
			t.Fatalf("log missing %q:\n%s", want, log)
		}
	}
}

func assertLogOmits(t *testing.T, log string, forbidden ...string) {
	t.Helper()

	for _, value := range forbidden {
		if strings.Contains(log, value) {
			t.Fatalf("log contains forbidden value %q:\n%s", value, log)
		}
	}
}
