package audit

import (
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestImportPreservesAuditOrderDuplicatesAndOriginalExpiry(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	pool := migrateddb.New(t)
	server := miniredis.RunT(t)
	now := time.Now().UTC().Truncate(time.Millisecond)
	server.SetTime(now)

	src, clientErr := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if clientErr != nil {
		t.Fatal(clientErr)
	}

	t.Cleanup(src.Close)

	const (
		first = `{"action":"first","adminUserId":"unit","createdAt":"2026-01-01T00:00:00.000000002Z"}`
		other = `{"action":"other","adminUserId":"unit","createdAt":"2026-01-01T00:00:00.000000001Z"}`
	)

	if _, err := server.Push(DefaultAuditLogKey, first, first, other); err != nil {
		t.Fatal(err)
	}

	server.SetTTL(DefaultAuditLogKey, time.Hour)

	importErr := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		n, err := ImportValkey(ctx, src, tx)
		if err == nil && n != 3 {
			return errors.New("unexpected copied audit count")
		}

		return err
	})
	if importErr != nil {
		t.Fatal(importErr)
	}

	length, err := src.Do(ctx, src.B().Llen().Key(DefaultAuditLogKey).Build()).AsInt64()
	if err != nil || length != 3 || server.TTL(DefaultAuditLogKey) != time.Hour {
		t.Fatal("audit source changed")
	}

	server.Close()
	assertImportedAudit(t, pool, now)
}

func assertImportedAudit(t *testing.T, pool *pgxpool.Pool, now time.Time) {
	t.Helper()

	ctx := t.Context()
	log := NewPostgresAuditLog(pool, 5, 0)
	page, err := log.List(ctx, AuditListOptions{})

	if err != nil || len(page.Items) != 3 || page.Items[0].Action != "first" || page.Items[1].Action != "first" || page.Items[2].Action != "other" {
		t.Fatalf("list after cache loss: %+v, %v", page, err)
	}

	page, err = log.List(ctx, AuditListOptions{Since: time.Date(2026, time.January, 1, 0, 0, 0, 2, time.UTC)})
	if err != nil || page.TotalCount != 2 {
		t.Fatalf("nanosecond lower bound: %+v, %v", page, err)
	}

	if err := log.Append(ctx, &AuditEntry{Action: "new"}); err != nil {
		t.Fatal(err)
	}

	var sameExpiry bool

	if err := pool.QueryRow(ctx, `SELECT bool_and(expires_at IS NOT DISTINCT FROM $1::timestamptz) FROM public.chatbot_admin_audit`, now.Add(time.Hour)).Scan(&sameExpiry); err != nil || !sameExpiry {
		t.Fatalf("preserve original key expiry: %v, %v", sameExpiry, err)
	}

	if _, err := pool.Exec(ctx, `UPDATE public.chatbot_admin_audit SET expires_at = clock_timestamp()`); err != nil {
		t.Fatal(err)
	}

	if page, err := log.List(ctx, AuditListOptions{}); err != nil || page.TotalCount != 0 {
		t.Fatalf("list after original key expiry: %+v, %v", page, err)
	}
}

func TestImportRejectsMalformedAuditAndRollsBackWithoutDisclosingValue(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)
	src := testutil.NewValkeyClient(t)
	ctx := t.Context()

	const marker = "private-audit-test-marker"

	if err := src.Do(ctx, src.B().Rpush().Key(DefaultAuditLogKey).Element(`{"createdAt":"2026-01-01T00:00:00Z"}`, marker).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	err := pgx.BeginTxFunc(ctx, pool, pgx.TxOptions{IsoLevel: pgx.ReadCommitted}, func(tx pgx.Tx) error {
		_, err := ImportValkey(ctx, src, tx)
		return err
	})
	if err == nil || strings.Contains(err.Error(), marker) {
		t.Fatal("invalid audit source accepted or disclosed")
	}

	var occupied bool

	if err := pool.QueryRow(ctx, `SELECT EXISTS (SELECT FROM public.chatbot_admin_audit)`).Scan(&occupied); err != nil || occupied {
		t.Fatalf("partial audit import = %v, %v", occupied, err)
	}
}

func TestAuditImportPreservesNoExpiryAndRejectsUnexplainedDestination(t *testing.T) {
	t.Parallel()

	pool := migrateddb.New(t)
	src := testutil.NewValkeyClient(t)
	ctx := t.Context()

	if err := src.Do(ctx, src.B().Lpush().Key(DefaultAuditLogKey).Element(`{"action":"unit","createdAt":"2026-01-01T00:00:00Z"}`).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	copySource := func(tx pgx.Tx) error {
		_, err := ImportValkey(ctx, src, tx)
		return err
	}
	opts := pgx.TxOptions{IsoLevel: pgx.ReadCommitted}

	if err := pgx.BeginTxFunc(ctx, pool, opts, copySource); err != nil {
		t.Fatal(err)
	}

	if err := pgx.BeginTxFunc(ctx, pool, opts, copySource); err == nil {
		t.Fatal("accepted unproven destination on repeated import")
	}

	var permanent int

	if err := pool.QueryRow(ctx, `SELECT count(*) FROM public.chatbot_admin_audit WHERE expires_at IS NULL`).Scan(&permanent); err != nil || permanent != 1 {
		t.Fatalf("permanent entries = %d, err = %v", permanent, err)
	}
}
