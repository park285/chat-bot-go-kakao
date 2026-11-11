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
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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
	catalog := newStubCatalog(client,
		func(_ context.Context, indexKey string, _ []string, valid map[string]struct{}) (int, error) {
			if want := memoryv2.SessionIndexKey("room", "user"); indexKey != want {
				t.Fatalf("index key = %q, want %q", indexKey, want)
			}

			if _, ok := valid["keep"]; !ok || len(valid) != 1 {
				t.Fatalf("valid session IDs = %v, want keep only", valid)
			}

			return 1, nil
		},
	)

	var logs bytes.Buffer

	metrics := &stubMetrics{}
	loop := Loop{
		Catalog:      catalog,
		MetadataRepo: repo,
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

func TestRunOnceLeavesForeignIndexKeyUntouched(t *testing.T) {
	const foreignKey = "chatbot:session-index:foreign"

	server, client := newTestValkeyClient(t)
	mustZAdd(t, server, foreignKey, "ghost")

	repo := &stubMetadataRepo{
		get: func(context.Context, []string) ([]session.SessionMetadata, error) {
			t.Fatal("metadata lookup must not run for a key the app does not create")

			return nil, nil
		},
	}
	catalog := newStubCatalog(client,
		func(context.Context, string, []string, map[string]struct{}) (int, error) {
			t.Fatal("ghost prune must not run for a key the app does not create")

			return 0, nil
		},
	)

	metrics := &stubMetrics{}
	loop := Loop{
		Catalog:      catalog,
		MetadataRepo: repo,
		Metrics:      metrics,
		Logger:       testLogger(&bytes.Buffer{}),
	}

	summary, err := loop.RunOnce(t.Context())
	if err == nil || !strings.Contains(err.Error(), "parse session index key") {
		t.Fatalf("RunOnce() error = %v, want parse failure", err)
	}

	if want := (Summary{KeysScanned: 1, PartialFailures: 1}); summary != want {
		t.Fatalf("RunOnce() summary = %+v, want %+v", summary, want)
	}

	if members, err := server.ZMembers(foreignKey); err != nil || len(members) != 1 {
		t.Fatalf("foreign index members = %v, %v, want untouched", members, err)
	}
}

func TestRunOnceReturnsScanFailureInsteadOfSuccessfulFinish(t *testing.T) {
	server, client := newTestValkeyClient(t)
	server.SetError("scan unavailable")

	var logs bytes.Buffer

	metrics := &stubMetrics{}

	loop := Loop{
		Catalog:      newStubCatalog(client, nil),
		MetadataRepo: &stubMetadataRepo{},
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

func TestRunOnceRotatesBoundedKeysAcrossPasses(t *testing.T) {
	server, client := newTestValkeyClient(t)

	for _, key := range []string{
		"chatbot:session-index:{room-a}:user",
		"chatbot:session-index:{room-b}:user",
		"chatbot:session-index:{room-c}:user",
	} {
		mustZAdd(t, server, key, "keep")
	}

	seen := make(map[string]int)
	loop := Loop{
		Catalog: newStubCatalog(client, func(_ context.Context, indexKey string, _ []string, _ map[string]struct{}) (int, error) {
			seen[indexKey]++
			return 0, nil
		}),
		MetadataRepo: &stubMetadataRepo{get: func(_ context.Context, ids []string) ([]session.SessionMetadata, error) {
			return []session.SessionMetadata{{SessionID: ids[0]}}, nil
		}},
		MaxKeys: 1,
	}

	for range 3 {
		summary, err := loop.RunOnce(t.Context())
		if err != nil || summary.KeysScanned != 1 || summary.PartialFailures != 0 {
			t.Fatalf("bounded pass = %+v, %v", summary, err)
		}
	}

	if len(seen) != 3 {
		t.Fatalf("visited owners = %v, want all three", seen)
	}
}

func TestRunOnceRevisitsTimedKeyOnNextSweep(t *testing.T) {
	server, client := newTestValkeyClient(t)
	mustZAdd(t, server, "chatbot:session-index:{room}:user", "keep")

	calls := 0
	loop := Loop{
		Catalog: newStubCatalog(client, nil),
		MetadataRepo: &stubMetadataRepo{get: func(ctx context.Context, ids []string) ([]session.SessionMetadata, error) {
			calls++
			if calls == 1 {
				<-ctx.Done()

				return nil, ctx.Err()
			}

			return []session.SessionMetadata{{SessionID: ids[0]}}, nil
		}},
		MaxDuration: 100 * time.Millisecond,
	}

	first, err := loop.RunOnce(t.Context())
	if !errors.Is(err, context.DeadlineExceeded) || first.KeysScanned != 1 || first.PartialFailures != 1 {
		t.Fatalf("timed pass = %+v, %v", first, err)
	}

	second, err := loop.RunOnce(t.Context())
	if err != nil || second.KeysScanned != 1 || calls != 2 {
		t.Fatalf("resumed pass = %+v, %v, calls=%d", second, err, calls)
	}
}

func TestRunOnceTimedKeyDoesNotStarveOtherKeys(t *testing.T) {
	server, client := newTestValkeyClient(t)

	for i, key := range []string{
		"chatbot:session-index:{room-a}:user",
		"chatbot:session-index:{room-b}:user",
		"chatbot:session-index:{room-c}:user",
	} {
		mustZAdd(t, server, key, fmt.Sprintf("keep-%d", i))
	}

	seen := make(map[string]int)
	slowRoom := ""
	loop := Loop{
		Catalog: newStubCatalog(client, func(_ context.Context, indexKey string, _ []string, _ map[string]struct{}) (int, error) {
			seen[indexKey]++
			return 0, nil
		}),
		MetadataRepo: &stubMetadataRepo{get: func(ctx context.Context, ids []string) ([]session.SessionMetadata, error) {
			if slowRoom == "" {
				slowRoom = ids[0]
			}

			if ids[0] == slowRoom {
				<-ctx.Done()

				return nil, ctx.Err()
			}

			return []session.SessionMetadata{{SessionID: ids[0]}}, nil
		}},
		MaxDuration: 30 * time.Millisecond,
	}

	for range 4 {
		if _, runErr := loop.RunOnce(t.Context()); runErr != nil && !errors.Is(runErr, context.DeadlineExceeded) {
			t.Fatal(runErr)
		}
	}

	if len(seen) != 2 {
		t.Fatalf("successful owners = %v, want both after timed key %q", seen, slowRoom)
	}

	mustZAdd(t, server, "chatbot:session-index:{room-new}:user", "keep-new")

	for range 4 {
		if _, runErr := loop.RunOnce(t.Context()); runErr != nil && !errors.Is(runErr, context.DeadlineExceeded) {
			t.Fatal(runErr)
		}
	}

	if seen[memoryv2.SessionIndexKey("room-new", "user")] == 0 {
		t.Fatalf("new owner starved by timed key %q: %v", slowRoom, seen)
	}
}

func TestRunOnceReportsIndependentDeadlineAndPartialPrune(t *testing.T) {
	server, client := newTestValkeyClient(t)
	mustZAdd(t, server, "chatbot:session-index:{room}:user", "ghost")

	var logs bytes.Buffer

	loop := Loop{
		Catalog: newStubCatalog(client, func(context.Context, string, []string, map[string]struct{}) (int, error) {
			return 1, context.DeadlineExceeded
		}),
		MetadataRepo: &stubMetadataRepo{},
		Logger:       testLogger(&logs),
		MaxDuration:  time.Second,
	}

	summary, err := loop.RunOnce(t.Context())
	if !errors.Is(err, context.DeadlineExceeded) || summary != (Summary{KeysScanned: 1, Pruned: 1, PartialFailures: 1}) {
		t.Fatalf("partial prune = %+v, %v", summary, err)
	}

	assertLogContains(t, logs.String(), `"total_pruned":1`, `"partial_failures":1`, `"msg":"session_index_ghost_prune_failed"`)
}

func TestRunOncePreservesLifecycleChangesBetweenPasses(t *testing.T) {
	server, client := newTestValkeyClient(t)
	catalog := session.NewValkeySessionCatalog(client, time.Hour)

	first, err := catalog.CreateSession(t.Context(), "room-a", "user", "", mustSessionID(t))
	if err != nil {
		t.Fatal(err)
	}

	deleted, err := catalog.CreateSession(t.Context(), "room-b", "user", "", mustSessionID(t))
	if err != nil {
		t.Fatal(err)
	}

	valid := map[string]bool{first.SessionID: true, deleted.SessionID: true}
	seen := make(map[string]int)
	loop := Loop{
		Catalog: catalog,
		MetadataRepo: &stubMetadataRepo{get: func(_ context.Context, ids []string) ([]session.SessionMetadata, error) {
			metas := make([]session.SessionMetadata, 0, len(ids))
			for _, id := range ids {
				seen[id]++
				if valid[id] {
					metas = append(metas, session.SessionMetadata{SessionID: id})
				}
			}

			return metas, nil
		}},
		MaxKeys: 1,
	}

	if _, runErr := loop.RunOnce(t.Context()); runErr != nil {
		t.Fatal(runErr)
	}

	created, err := catalog.CreateSession(t.Context(), "room-new", "user", "", mustSessionID(t))
	if err != nil {
		t.Fatal(err)
	}

	valid[created.SessionID] = true
	if pinErr := catalog.PinSession(t.Context(), created.SessionID); pinErr != nil {
		t.Fatal(pinErr)
	}

	if deleteErr := catalog.DeleteSession(t.Context(), "room-b", "user", deleted.SessionID); deleteErr != nil {
		t.Fatal(deleteErr)
	}

	delete(valid, deleted.SessionID)

	for range 8 {
		if _, runErr := loop.RunOnce(t.Context()); runErr != nil {
			t.Fatal(runErr)
		}
	}

	assertLifecycleChanges(t, catalog, server, seen, created.SessionID)
}

func assertLifecycleChanges(t *testing.T, catalog *session.ValkeySessionCatalog, server *miniredis.Miniredis, seen map[string]int, createdID string) {
	t.Helper()

	if seen[createdID] == 0 || !server.Exists(memoryv2.PinnedKey(createdID)) {
		t.Fatalf("new pinned session lost: seen=%v", seen)
	}

	newRefs, err := catalog.ListSessions(t.Context(), "room-new", "user", 5)
	if err != nil || len(newRefs) != 1 || newRefs[0].SessionID != createdID {
		t.Fatalf("new session index lost: refs=%v, err=%v", newRefs, err)
	}

	refs, err := catalog.ListSessions(t.Context(), "room-b", "user", 5)
	if err != nil || len(refs) != 0 {
		t.Fatalf("deleted session retained: refs=%v, err=%v", refs, err)
	}
}

func TestRunOnceDoesNotPruneSessionAddedDuringMetadataLookup(t *testing.T) {
	server, client := newTestValkeyClient(t)
	catalog := session.NewValkeySessionCatalog(client, time.Hour)

	oldID, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	newID, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	const (
		roomID = "room"
		userID = "user"
	)

	key := memoryv2.SessionIndexKey(roomID, userID)
	mustZAdd(t, server, key, oldID)

	inserted := false
	loop := Loop{
		Catalog: catalog,
		MetadataRepo: &stubMetadataRepo{get: func(ctx context.Context, _ []string) ([]session.SessionMetadata, error) {
			if !inserted {
				inserted = true

				if writeErr := client.Do(ctx, client.B().Zadd().Key(key).ScoreMember().ScoreMember(float64(time.Now().Unix()), newID).Build()).Error(); writeErr != nil {
					return nil, fmt.Errorf("add concurrent session: %w", writeErr)
				}

				if pinErr := catalog.PinSession(ctx, newID); pinErr != nil {
					return nil, fmt.Errorf("pin concurrent session: %w", pinErr)
				}
			}

			return nil, nil
		}},
	}
	summary, err := loop.RunOnce(t.Context())

	if err != nil || summary.Pruned != 1 {
		t.Fatalf("prune snapshot = %+v, %v", summary, err)
	}

	refs, err := catalog.ListSessions(t.Context(), roomID, userID, 5)
	if err != nil || len(refs) != 1 || refs[0].SessionID != newID || !server.Exists(memoryv2.PinnedKey(newID)) {
		t.Fatalf("new pinned session lost: refs=%v, err=%v", refs, err)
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
			wantErr: metadataErr,
		},
		{
			name: "catalog with partial prune",
			repo: &stubMetadataRepo{get: func(context.Context, []string) ([]session.SessionMetadata, error) {
				return []session.SessionMetadata{{SessionID: "keep"}}, nil
			}},
			prune: func(context.Context, string, []string, map[string]struct{}) (int, error) {
				return 2, catalogErr
			},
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
	prune      func(context.Context, string, []string, map[string]struct{}) (int, error)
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
		Catalog:      newStubCatalog(client, tt.prune),
		MetadataRepo: tt.repo,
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
		Catalog:      newStubCatalog(client, nil),
		MetadataRepo: &stubMetadataRepo{},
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
		loop := Loop{Interval: time.Hour}
		loop.Run(ctx)
		close(done)
	}()

	cancel()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("Run() did not stop after context cancellation")
	}
}

// stubCatalog는 인덱스 순회와 멤버 조회는 실제 catalog에 맡기고 제거만 가로챈다.
type stubCatalog struct {
	*session.ValkeySessionCatalog

	prune func(context.Context, string, []string, map[string]struct{}) (int, error)
}

func newStubCatalog(client valkey.Client, prune func(context.Context, string, []string, map[string]struct{}) (int, error)) *stubCatalog {
	return &stubCatalog{ValkeySessionCatalog: session.NewValkeySessionCatalog(client, time.Hour), prune: prune}
}

func (s *stubCatalog) GhostPrune(ctx context.Context, indexKey string, candidates []string, valid map[string]struct{}) (int, error) {
	if s.prune == nil {
		return 0, nil
	}

	pruned, err := s.prune(ctx, indexKey, candidates, valid)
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

func mustSessionID(t *testing.T) string {
	t.Helper()

	id, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	return id
}

func (m *stubMetrics) ObserveSessionGhostPruned(count int) {
	m.pruned += count
}

func (m *stubMetrics) ObserveSessionGhostPrunePartialFailures(count int) {
	m.partialFailures += count
}

func newTestValkeyClient(t *testing.T) (*miniredis.Miniredis, valkey.Client) {
	t.Helper()

	server := testutil.RunMiniredis(t)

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
