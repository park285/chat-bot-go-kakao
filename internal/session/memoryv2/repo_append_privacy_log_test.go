package memoryv2

import (
	"context"
	"errors"
	"io"
	"net"
	"strings"
	"sync/atomic"
	"testing"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/pgwrite"
)

func TestContextWriteFailureReturnsNoContentAndDoesNotConsumeReceipt(t *testing.T) {
	r := newTestRepository(t)
	ctx := t.Context()
	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, IdempotencyKey: "PRIVATE-MARKER", TTLSeconds: 60}

	p.UserTurn.Content = "PRIVATE-CONTENT"

	execTestSQL(t, r, "ALTER TABLE session_catalog_index ADD CONSTRAINT reject_activity CHECK(score<0)")

	if err := r.AppendExchange(ctx, p); err == nil || strings.Contains(err.Error(), testSID) || strings.Contains(err.Error(), "PRIVATE-") {
		t.Fatalf("unexpected public failure: %v", err)
	}

	got := mustLoadSnapshot(t, r, testSID, "rolled back")
	if len(got.Recent) != 0 || got.RecentMeta.TurnSeq != 0 {
		t.Fatal("failed catalog write committed a partial exchange")
	}

	execTestSQL(t, r, "ALTER TABLE session_catalog_index DROP CONSTRAINT reject_activity")

	if err := NewRepository(r.pool, nil, 0).AppendExchange(ctx, p); err != nil {
		t.Fatal(err)
	}

	if got := mustLoadSnapshot(t, r, testSID, "retry"); len(got.Recent) != 2 {
		t.Fatal("retry lost exchange")
	}
}

type lostCommitReply struct{ armed atomic.Bool }

func (f *lostCommitReply) TraceQueryStart(ctx context.Context, _ *pgx.Conn, q pgx.TraceQueryStartData) context.Context {
	if strings.EqualFold(q.SQL, "commit") {
		f.armed.Store(true)
	}

	return ctx
}

func (*lostCommitReply) TraceQueryEnd(context.Context, *pgx.Conn, pgx.TraceQueryEndData) {}

type replyDroppingConn struct {
	net.Conn

	fault *lostCommitReply
}

func (c *replyDroppingConn) Read(buf []byte) (int, error) {
	n, err := c.Conn.Read(buf)
	if n > 0 && c.fault.armed.Swap(false) {
		return 0, io.ErrUnexpectedEOF
	}

	return n, err
}

func TestAppendRetriesCommittedExchangeAfterLosingCommitReply(t *testing.T) {
	r := newTestRepository(t)
	cfg := r.pool.Config()
	fault := new(lostCommitReply)

	cfg.ConnConfig.Tracer = fault

	dial := cfg.ConnConfig.DialFunc

	cfg.ConnConfig.DialFunc = func(ctx context.Context, network, address string) (net.Conn, error) {
		conn, err := dial(ctx, network, address)
		if err != nil {
			return nil, err
		}

		return &replyDroppingConn{Conn: conn, fault: fault}, nil
	}

	pool, err := pgxpool.NewWithConfig(t.Context(), cfg)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	p := AppendParams{SID: testSID, RoomID: appendTestRoomID, UserID: appendTestUserID, TTLSeconds: 120, IdempotencyKey: "lost-commit"}
	if err := NewRepository(pool, nil, 0).AppendExchange(t.Context(), p); !errors.Is(err, pgwrite.ErrCommitUnknown) {
		t.Fatalf("lost COMMIT reply: %v", err)
	}

	before := mustLoadSnapshot(t, r, testSID, "committed before lost response")
	assertRecentLen(t, &before, 2)

	if err := r.AppendExchange(t.Context(), p); err != nil {
		t.Fatal(err)
	}

	after := mustLoadSnapshot(t, r, testSID, "retry")
	assertRecentLen(t, &after, 2)
}
