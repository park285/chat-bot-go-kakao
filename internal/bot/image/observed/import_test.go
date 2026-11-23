package observed

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

func TestObservedImportPreservesIndexExpiryAndConflict(t *testing.T) {
	ctx := t.Context()
	cfg := migrateddb.New(t).Config()

	cfg.ConnConfig.DefaultQueryExecMode = pgx.QueryExecModeExec

	pool, poolErr := pgxpool.NewWithConfig(ctx, cfg)
	if poolErr != nil {
		t.Fatal(poolErr)
	}

	t.Cleanup(pool.Close)

	store := NewPostgresStore(pool, TTL)

	store.maxRecords = 2

	now := time.Now().UTC().Truncate(time.Millisecond)

	store.SetNow(func() time.Time { return now })

	mini := miniredis.RunT(t)
	mini.SetTime(now)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{mini.Addr()}, DisableCache: true, ForceSingleClient: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)
	seedObservedAliases(t, mini, now)

	apply := func() error {
		return pgx.BeginFunc(ctx, pool, func(tx pgx.Tx) error {
			count, err := ImportValkey(ctx, client, tx)
			if err == nil && count != 2 {
				return errors.New("incomplete import")
			}

			return err
		})
	}

	for range 2 {
		if err := apply(); err != nil {
			t.Fatal(err)
		}
	}

	assertObservedAliases(t, mini, store, now)
	assertObservedImportRejectsUnknown(t, mini, now, apply)

	now = now.Add(time.Second)

	assertImportedCapacity(t, store, apply)
}

func assertImportedCapacity(t *testing.T, store *PostgresStore, apply func() error) {
	t.Helper()

	ctx := t.Context()

	if err := storeURL(ctx, store, &types.MessageContext{RoomID: "r", ChatLogID: "c"}); err != nil {
		t.Fatal(err)
	}

	if _, ok, err := getURL(ctx, store, &types.MessageContext{RoomID: "r", ThreadID: "b"}); err != nil || ok {
		t.Fatal("capacity eviction did not use original score")
	}

	if err := apply(); !errors.Is(err, errObservedImport) {
		t.Fatal("destination-only live state accepted")
	}

	if _, ok, err := getURL(ctx, store, &types.MessageContext{RoomID: "r", ThreadID: "b"}); err != nil || ok {
		t.Fatal("failed retry resurrected an evicted row")
	}
}

func seedObservedAliases(t *testing.T, mini *miniredis.Miniredis, now time.Time) {
	t.Helper()

	for i, anchor := range []string{"a", "b"} {
		meta := &types.MessageContext{RoomID: "r", ChatLogID: anchor}

		source, err := media.NewURLSource("https://example.test/" + anchor)
		if err != nil {
			t.Fatal(err)
		}

		record, err := NewSourceRecord([]media.ImageSource{source}, meta, now)
		if err != nil {
			t.Fatal(err)
		}

		raw, err := jsonv2.Marshal(record)
		if err != nil {
			t.Fatal("encode fixture")
		}

		key, err := StoreKey(meta)
		if err != nil {
			t.Fatal(err)
		}

		if err := mini.Set(key, string(raw)); err != nil {
			t.Fatal("seed observed source")
		}

		if _, err := mini.ZAdd(observedIndexKey, float64(now.UnixMilli()-int64(i)), key); err != nil {
			t.Fatal("seed observed index")
		}

		if i == 0 {
			mini.SetTTL(key, 7*time.Minute)
		}
	}
}

func assertObservedAliases(t *testing.T, mini *miniredis.Miniredis, store *PostgresStore, now time.Time) {
	t.Helper()

	ctx := t.Context()
	pool := store.pool

	for i, anchor := range []string{"a", "b"} {
		lookup := &types.MessageContext{RoomID: "r", ThreadID: anchor}

		key, err := LookupKey(lookup)
		if err != nil {
			t.Fatal(err)
		}

		var (
			expiry  *time.Time
			indexed int64
		)

		if scanErr := pool.QueryRow(ctx, `SELECT expires_at, indexed_at_ms FROM public.observed_image_context WHERE scope_id=sha256($1)`, []byte(key)).Scan(&expiry, &indexed); scanErr != nil {
			t.Fatal(scanErr)
		}

		if (i == 0 && (expiry == nil || !expiry.Equal(now.Add(7*time.Minute)))) || (i == 1 && expiry != nil) || indexed != now.UnixMilli()-int64(i) {
			t.Fatal("source expiry or index score changed")
		}

		got, ok, err := getURL(ctx, store, lookup)
		if err != nil || !ok || got != "https://example.test/"+anchor || !mini.Exists(key) {
			t.Fatal("observed URL not restored or source missing")
		}
	}
}

func assertObservedImportRejectsUnknown(t *testing.T, mini *miniredis.Miniredis, now time.Time, apply func() error) {
	t.Helper()

	const missing = KeyPrefix + "r:anchor:unaccounted"

	if _, err := mini.ZAdd(observedIndexKey, float64(now.UnixMilli()), missing); err != nil {
		t.Fatal(err)
	}

	if err := apply(); !errors.Is(err, errObservedImport) {
		t.Fatal("unexpired index membership without a payload passed migration")
	}

	if _, err := mini.ZRem(observedIndexKey, missing); err != nil {
		t.Fatal(err)
	}

	if err := mini.Set("bot:observed:image:old", "private"); err != nil {
		t.Fatal(err)
	}

	if err := apply(); !errors.Is(err, errObservedImport) {
		t.Fatal("unknown image lineage accepted")
	}

	mini.Del("bot:observed:image:old")
}

func TestObservedImportRejectsFutureRecordWithoutWritingDestination(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	src := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	src.SetTime(now)
	seedObservedAliases(t, src, now.Add(TTL))

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{src.Addr()}, DisableCache: true, ForceSingleClient: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	pool := migrateddb.New(t)

	err = pgx.BeginFunc(ctx, pool, func(tx pgx.Tx) error {
		_, copyErr := ImportValkey(ctx, client, tx)
		return copyErr
	})

	if !errors.Is(err, errObservedImport) {
		t.Fatal("future source timestamp passed migration")
	}

	var count int

	if scanErr := pool.QueryRow(ctx, `SELECT count(*) FROM public.observed_image_context`).Scan(&count); scanErr != nil || count != 0 {
		t.Fatalf("failed copy left %d rows: %v", count, scanErr)
	}
}

func TestObservedStaleWriteAndBoundedPruning(t *testing.T) {
	pool := migrateddb.New(t)
	store := NewPostgresStore(pool, time.Hour)
	now := time.Now().Add(-3 * time.Hour)

	store.SetNow(func() time.Time { return now })

	meta := &types.MessageContext{RoomID: "r", ChatLogID: "a", ThreadID: "a"}
	if err := storeURL(t.Context(), store, meta); err != nil {
		t.Fatal(err)
	}

	now = now.Add(-time.Minute)

	stale, err := media.NewURLSource("https://example.test/stale")
	if err != nil {
		t.Fatal(err)
	}

	if err := store.StoreSources(t.Context(), meta, []media.ImageSource{stale}); err != nil {
		t.Fatal(err)
	}

	if got, ok, err := getURL(t.Context(), store, meta); err != nil || !ok || got == stale.URL {
		t.Fatal("stale write replaced newer observed reference")
	}

	for _, want := range []int64{1, 0} {
		err := pgx.BeginFunc(t.Context(), pool, func(tx pgx.Tx) error {
			count, err := PruneExpired(t.Context(), tx, 1)
			if count != want {
				t.Errorf("pruned %d, want %d", count, want)
			}

			return err
		})
		if err != nil {
			t.Fatal(err)
		}
	}
}
