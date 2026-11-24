package abuse

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestImportPreservesIndependentMuteStageAndWindow(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	pool := migrateddb.New(t)
	src := testutil.NewValkeyClient(t)
	key := "room/unit"

	for kind, value := range map[string]string{"mute": "1", "mc": "3", "vio": "1"} {
		if err := src.Do(ctx, src.B().Set().Key("bot:guard:"+kind+":{"+key+"}").Value(value).Build()).Error(); err != nil {
			t.Fatal(err)
		}
	}

	if err := src.Do(ctx, src.B().Pexpire().Key("bot:guard:mc:{"+key+"}").Milliseconds(time.Hour.Milliseconds()).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	if err := src.Do(ctx, src.B().Set().Key("bot:guard:mute:room/retired").Value("1").Build()).Error(); err != nil {
		t.Fatal(err)
	}

	before := time.Now()

	err := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		count, err := ImportValkey(ctx, src, tx)
		if err == nil && count != 3 {
			return errors.New("unexpected imported component count")
		}

		return err
	})
	if err != nil {
		t.Fatal(err)
	}

	var (
		permanent int
		until     time.Time
	)

	if err := pool.QueryRow(ctx, `SELECT count(*) FILTER (WHERE expires_at IS NULL), max(expires_at) FROM public.chatbot_abuse_state`).Scan(&permanent, &until); err != nil || permanent != 2 || until.Before(before.Add(time.Hour-time.Second)) || until.After(time.Now().Add(time.Hour)) {
		t.Fatalf("copied expiry = %v, permanent = %d, err = %v", until, permanent, err)
	}

	if raw, err := src.Do(ctx, src.B().Get().Key("bot:guard:mute:room/retired").Build()).ToString(); err != nil || raw != "1" {
		t.Fatal("retired source was modified")
	}

	src.Close()
	assertImportedAbuse(t, pool, key)
}

func assertImportedAbuse(t *testing.T, pool *pgxpool.Pool, key string) {
	t.Helper()

	ctx := t.Context()
	tracker := NewPostgresTracker(pool, Policy{Window: time.Minute, Threshold: 2, BaseMute: time.Minute, MaxMute: time.Hour})

	if muted, err := tracker.Muted(ctx, "room/retired"); err != nil || muted {
		t.Fatalf("retired layout revived: %v, %v", muted, err)
	}

	if muted, err := tracker.Muted(ctx, key); err != nil || !muted {
		t.Fatalf("mute after cache loss = %v, %v", muted, err)
	}

	if got, err := tracker.Record(ctx, key); err != nil || !got.Muted || got.Duration != 8*time.Minute {
		t.Fatalf("escalation after import = %+v, %v", got, err)
	}

	if _, err := pool.Exec(ctx, `UPDATE public.chatbot_abuse_state SET expires_at = statement_timestamp()`); err != nil {
		t.Fatal(err)
	}

	if muted, err := tracker.Muted(ctx, key); err != nil || muted {
		t.Fatalf("expired mute before pruning = %v, %v", muted, err)
	}

	err := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		count, err := PruneExpired(ctx, tx, 1)
		if err == nil && count != 1 {
			return errors.New("prune exceeded or missed batch")
		}

		return err
	})
	if err != nil {
		t.Fatal(err)
	}
}

func TestImportRejectsUnrecognizedGuardLineage(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)
	src := testutil.NewValkeyClient(t)
	ctx := t.Context()

	const marker = "private-test-marker"

	if err := src.Do(ctx, src.B().Set().Key("bot:guard:vio:"+marker).Value("1").Build()).Error(); err != nil {
		t.Fatal(err)
	}

	err := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		_, err := ImportValkey(ctx, src, tx)
		return err
	})
	if err == nil || strings.Contains(err.Error(), marker) {
		t.Fatal("unknown legacy layout accepted or disclosed")
	}
}

func TestTaggedGuardRequiresRoomAndUser(t *testing.T) {
	t.Parallel()

	for _, key := range []string{"bot:guard:mc:{orphan}", "bot:guard:mute:{room/}", "bot:guard:vio:{/user}"} {
		if _, _, _, ok := legacyGuardComponent(key); ok {
			t.Fatal("accepted an unowned abuse component")
		}
	}
}

func TestImportFailsClosedOnRetiredActiveCollision(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)
	src := testutil.NewValkeyClient(t)
	ctx := t.Context()

	for _, key := range []string{"bot:guard:mc:unit/user", "bot:guard:mc:{unit/user}"} {
		if err := src.Do(ctx, src.B().Set().Key(key).Value("2").Build()).Error(); err != nil {
			t.Fatal(err)
		}
	}

	err := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		_, err := ImportValkey(ctx, src, tx)
		return err
	})
	if err == nil {
		t.Fatal("conflicting legacy components accepted")
	}
}
