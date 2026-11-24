package draw

import (
	"bytes"
	"errors"
	"log/slog"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func newTestDrawStateStore(t *testing.T) *PostgresDrawStateStore {
	t.Helper()

	return NewPostgresDrawStateStore(migrateddb.New(t), time.Hour, slog.New(slog.DiscardHandler))
}

func openChatObservedThreadMeta() *types.MessageContext {
	return &types.MessageContext{RoomID: "open-room", UserID: "open-user", RoomType: "OD", ObservedThreadID: "observed-thread"}
}

func transactionTestImageState() *ImageState {
	return &ImageState{Prompt: "edit", Image: types.ImageDownloadResult{Data: []byte("fixture"), MIMEType: testImageMimePng}, EditCount: 2}
}

func TestDrawPostgresAliasSelectionAndExpiry(t *testing.T) {
	store := newTestDrawStateStore(t)
	ctx := t.Context()
	meta := openChatObservedThreadMeta()
	keys, keyErr := drawStateKeys(meta)
	want := []string{"bot:draw:state:{open-room:open-user}:thread:observed-thread:open-user", "bot:draw:state:{open-room:open-user}:anchor:observed-thread:open-user"}

	if keyErr != nil || !slices.Equal(keys, want) {
		t.Fatal("unexpected canonical alias scopes")
	}

	now := time.Now().UTC().Truncate(time.Millisecond)

	store.now = func() time.Time { return now }

	state := transactionTestImageState()

	if err := store.Store(ctx, state, meta); err != nil {
		t.Fatal(err)
	}

	reopened := NewPostgresDrawStateStore(store.pool, store.ttl, nil)

	reopened.now = store.now

	assertReopenedDrawAliases(t, reopened, meta, state, now)

	now = now.Add(-time.Minute)

	stale := transactionTestImageState()

	stale.Prompt = "stale"

	if err := store.Store(ctx, stale, meta); err != nil {
		t.Fatal(err)
	}

	if _, err := store.pool.Exec(ctx, `UPDATE public.draw_image_context SET payload='x'::bytea WHERE scope_id=$1`, drawDigest(keys[0])); err != nil {
		t.Fatal(err)
	}

	got, ok, keyErr := reopened.Get(ctx, meta)
	if keyErr != nil || !ok || got == nil || got.Prompt != state.Prompt {
		t.Fatal("valid second alias was lost or overwritten by a stale update")
	}

	assertCorruptAndExpiredAliases(t, store, meta)
}

func assertReopenedDrawAliases(t *testing.T, reopened *PostgresDrawStateStore, meta *types.MessageContext, state *ImageState, now time.Time) {
	t.Helper()

	ctx := t.Context()

	for _, lookup := range []*types.MessageContext{
		{RoomID: meta.RoomID, UserID: meta.UserID, ThreadID: meta.ObservedThreadID},
		{RoomID: meta.RoomID, UserID: meta.UserID, RoomType: "OD", ChatLogID: meta.ObservedThreadID},
	} {
		got, ok, err := reopened.Get(ctx, lookup)
		if err != nil || !ok || got == nil || !bytes.Equal(got.Image.Data, state.Image.Data) || got.Prompt != state.Prompt || got.EditCount != state.EditCount || !got.StoredAt.Equal(now) {
			t.Fatal("reopened store did not preserve both edit aliases")
		}
	}
}

func assertCorruptAndExpiredAliases(t *testing.T, store *PostgresDrawStateStore, meta *types.MessageContext) {
	t.Helper()

	ctx := t.Context()

	if _, err := store.pool.Exec(ctx, `UPDATE public.draw_image_context SET payload='x'::bytea`); err != nil {
		t.Fatal(err)
	}

	if got, ok, err := store.Get(ctx, meta); got != nil || ok || !errors.Is(err, ErrNoValidDrawStateCandidate) {
		t.Fatal("corrupt aliases did not preserve the invalid candidate result")
	}

	if _, err := store.pool.Exec(ctx, `UPDATE public.draw_image_context SET expires_at=now()-interval '1 hour'`); err != nil {
		t.Fatal(err)
	}

	if got, ok, err := store.Get(ctx, meta); got != nil || ok || err != nil {
		t.Fatal("expired image context was not a miss")
	}

	for _, count := range []int64{1, 1, 0} {
		err := pgx.BeginFunc(ctx, store.pool, func(tx pgx.Tx) error {
			deleted, err := PruneExpired(ctx, tx, 1)
			if deleted != count {
				t.Errorf("pruned %d records, want %d", deleted, count)
			}

			return err
		})
		if err != nil {
			t.Fatal(err)
		}
	}
}

func TestDrawPostgresConcurrentCapacityAndAtomicAliasDenial(t *testing.T) {
	store := newTestDrawStateStore(t)

	store.limits.maxRecords = 2

	var wg sync.WaitGroup

	results := make(chan error, 4)

	for _, room := range []string{"r1", "r2", "r3", "r4"} {
		wg.Go(func() {
			reopened := NewPostgresDrawStateStore(store.pool, store.ttl, nil)

			reopened.limits = store.limits

			results <- reopened.Store(t.Context(), transactionTestImageState(), &types.MessageContext{RoomID: room, UserID: "owner"})
		})
	}

	wg.Wait()
	close(results)

	accepted := 0

	for err := range results {
		switch {
		case err == nil:
			accepted++
		case !errors.Is(err, ErrDrawStateLimitExceeded):
			t.Fatalf("unexpected admission error: %v", err)
		}
	}

	if accepted != store.limits.maxRecords {
		t.Fatalf("accepted %d writes, want %d", accepted, store.limits.maxRecords)
	}

	meta := openChatObservedThreadMeta()
	store.limits.maxRecords++

	if err := store.Store(t.Context(), transactionTestImageState(), meta); !errors.Is(err, ErrDrawStateLimitExceeded) {
		t.Fatal("multi-scope write not denied when only one slot remained")
	}

	if got, ok, err := store.Get(t.Context(), meta); got != nil || ok || err != nil {
		t.Fatal("alias write partially committed after capacity denial")
	}
}

func TestDrawPostgresFailedAliasReplacementIsAtomicAndRedacted(t *testing.T) {
	ctx := t.Context()
	store := newTestDrawStateStore(t)
	meta := openChatObservedThreadMeta()
	state := transactionTestImageState()

	if err := store.Store(ctx, state, meta); err != nil {
		t.Fatal(err)
	}

	_, err := store.pool.Exec(ctx, `ALTER TABLE public.draw_image_context ADD CONSTRAINT reject_anchor_fixture
CHECK (scope_id <> sha256('bot:draw:state:{open-room:open-user}:anchor:observed-thread:open-user'::bytea)) NOT VALID`)
	if err != nil {
		t.Fatal(err)
	}

	replacement := transactionTestImageState()

	replacement.Prompt = "sensitive-test-prompt"

	err = store.Store(ctx, replacement, meta)
	if err == nil || !errors.Is(err, errDrawStateDatabase) || strings.Contains(err.Error(), replacement.Prompt) || strings.Contains(err.Error(), meta.RoomID) {
		t.Fatal("failed alias replacement did not return a redacted database error")
	}

	for _, lookup := range []*types.MessageContext{
		{RoomID: meta.RoomID, UserID: meta.UserID, ThreadID: meta.ObservedThreadID},
		{RoomID: meta.RoomID, UserID: meta.UserID, RoomType: "OD", ChatLogID: meta.ObservedThreadID},
	} {
		got, ok, err := store.Get(ctx, lookup)
		if err != nil || !ok || got == nil || got.Prompt != state.Prompt {
			t.Fatal("database failure replaced part of an existing alias pair")
		}
	}
}
