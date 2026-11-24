package draw

import (
	"bytes"
	"errors"
	"math"
	"strconv"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/valkey-io/valkey-go"
)

func TestDrawImportRestoresExactAliasesAndRejectsDivergence(t *testing.T) {
	store := newTestDrawStateStore(t)
	ctx := t.Context()
	mini := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	mini.SetTime(now)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{mini.Addr()}, DisableCache: true, ForceSingleClient: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	meta := openChatObservedThreadMeta()
	state := transactionTestImageState()

	p, err := prepareDrawStateRecord(state, meta, now, drawStateTTL, defaultDrawStateLimits())
	if err != nil {
		t.Fatal(err)
	}

	expires := now.Add(17 * time.Minute)

	for _, key := range p.keys {
		if err := mini.Set(key, string(p.raw)); err != nil {
			t.Fatal("seed draw state")
		}
	}

	mini.SetTTL(p.keys[0], expires.Sub(now))

	apply := func() error {
		return pgx.BeginFunc(ctx, store.pool, func(tx pgx.Tx) error {
			count, err := ImportValkey(ctx, client, tx)
			if err == nil && count != int64(len(p.keys)) {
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

	assertDrawImportIndex(t, mini, p, expires, apply)
	assertDrawAliasExpiry(t, store, p, expires)

	if raw, err := mini.Get(p.keys[0]); err != nil || !bytes.Equal([]byte(raw), p.raw) || mini.TTL(p.keys[0]) != expires.Sub(now) {
		t.Fatal("import changed source record or expiry")
	}

	if got, ok, err := store.Get(ctx, meta); err != nil || !ok || got == nil || !bytes.Equal(got.Image.Data, state.Image.Data) {
		t.Fatal("imported image is not usable for editing")
	}

	assertDrawImportRejectsConflict(t, store, mini, p, apply)
}

func assertDrawImportIndex(t *testing.T, mini *miniredis.Miniredis, p preparedDrawStateRecord, expires time.Time, apply func() error) {
	t.Helper()

	if err := mini.Set(drawStateKeyPrefix+"index:ready", "1"); err != nil {
		t.Fatal(err)
	}

	if err := apply(); !errors.Is(err, errDrawImport) {
		t.Fatal("incomplete committed size index passed migration")
	}

	for _, key := range p.keys {
		mini.HSet(drawStateKeyPrefix+"index:bytes", key, strconv.Itoa(len(p.raw)))

		if _, err := mini.ZAdd(drawStateKeyPrefix+"index:expiry", float64(expires.UnixMilli()), key); err != nil {
			t.Fatal(err)
		}
	}

	if err := apply(); !errors.Is(err, errDrawImport) {
		t.Fatal("finite index score accepted for a permanent alias")
	}

	if _, err := mini.ZAdd(drawStateKeyPrefix+"index:expiry", math.Inf(1), p.keys[1]); err != nil {
		t.Fatal(err)
	}

	if _, err := mini.ZAdd(drawStateKeyPrefix+"index:expiry", float64(expires.Add(time.Hour).UnixMilli()), p.keys[0]); err != nil {
		t.Fatal(err)
	}

	if err := apply(); !errors.Is(err, errDrawImport) {
		t.Fatal("inconsistent expiry score accepted for a finite alias")
	}

	if _, err := mini.ZAdd(drawStateKeyPrefix+"index:expiry", float64(expires.UnixMilli()), p.keys[0]); err != nil {
		t.Fatal(err)
	}

	if err := apply(); err != nil {
		t.Fatal(err)
	}
}

func assertDrawAliasExpiry(t *testing.T, store *PostgresDrawStateStore, p preparedDrawStateRecord, expires time.Time) {
	t.Helper()

	ctx := t.Context()

	for i, key := range p.keys {
		var (
			expiry *time.Time
			equal  bool
		)

		if err := store.pool.QueryRow(ctx, `SELECT expires_at, payload=$2 FROM public.draw_image_context WHERE scope_id=$1`, drawDigest(key), p.raw).Scan(&expiry, &equal); err != nil || !equal {
			t.Fatal("draw alias payload mismatch")
		}

		if (i == 0 && (expiry == nil || !expiry.Equal(expires))) || (i == 1 && expiry != nil) {
			t.Fatal("source absolute expiry or persistent-key marker was changed")
		}
	}
}

func assertDrawImportRejectsConflict(t *testing.T, store *PostgresDrawStateStore, mini *miniredis.Miniredis, p preparedDrawStateRecord, apply func() error) {
	t.Helper()

	ctx := t.Context()

	if err := mini.Set(drawStateKeyPrefix+"old-unattributed", string(p.raw)); err != nil {
		t.Fatal("seed legacy lineage")
	}

	if err := apply(); !errors.Is(err, errDrawImport) {
		t.Fatal("unrecognized key did not block migration")
	}

	mini.Del(drawStateKeyPrefix + "old-unattributed")

	if _, err := store.pool.Exec(ctx, `UPDATE public.draw_image_context SET payload='x'::bytea WHERE scope_id=$1`, drawDigest(p.keys[0])); err != nil {
		t.Fatal(err)
	}

	if err := apply(); !errors.Is(err, errDrawImport) {
		t.Fatal("retry silently accepted divergent destination")
	}

	var untouched bool

	if err := store.pool.QueryRow(ctx, `SELECT payload='x'::bytea FROM public.draw_image_context WHERE scope_id=$1`, drawDigest(p.keys[0])).Scan(&untouched); err != nil || !untouched {
		t.Fatal("failed migration overwrote divergent destination")
	}
}
