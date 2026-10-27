package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/stretchr/testify/require"
)

type admissionCommitBarrier struct {
	entered chan struct{}
	release chan struct{}
	err     error
}

func (b *admissionCommitBarrier) RecordAdmission(ctx context.Context, _ pgx.Tx, message *webhook.Message, _ time.Time) (func(), error) {
	if message.JSON.MessageID != "first" {
		return nil, nil //nolint:nilnil // AdmissionRecorder는 commit 후 hook이 없는 성공을 (nil, nil)로 반환한다.
	}

	close(b.entered)

	select {
	case <-b.release:
		return nil, b.err
	case <-ctx.Done():
		return nil, ctx.Err()
	}
}

func TestRepositoryAdmissionCommitSerializesScope(t *testing.T) {
	for _, rollback := range []bool{false, true} {
		name := "commit"

		if rollback {
			name = "rollback"
		}

		t.Run(name, func(t *testing.T) {
			checkAdmissionCommitOrder(t, rollback)
		})
	}
}

func checkAdmissionCommitOrder(t *testing.T, rollback bool) {
	t.Helper()

	barrier := &admissionCommitBarrier{entered: make(chan struct{}), release: make(chan struct{})}

	if rollback {
		barrier.err = errors.New("recorder failed")
	}

	repo, db := newTestRepository(t, WithAdmissionRecorder(barrier))
	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)

	defer cancel()

	first := admissionMessage("first", "room")
	second := admissionMessage("second", "room")
	firstDone := make(chan error, 1)

	go func() { firstDone <- admitTestMessage(ctx, t, repo, first) }()

	select {
	case <-barrier.entered:
	case <-ctx.Done():
		t.Fatal("first admission did not reach recorder")
	}

	secondDone := make(chan error, 1)

	go func() { secondDone <- admitTestMessage(ctx, t, repo, second) }()

	// 느린 goroutine을 잠금 성공으로 오인하지 않고 실제 PostgreSQL waiter를 관측한다.
	waitAdmissionLock(ctx, t, db, secondDone)

	require.NoError(t, admitTestMessage(ctx, t, repo, admissionMessage("other", "other-room")))

	claimed, err := repo.Claim(ctx, 3)
	require.NoError(t, err)
	require.Len(t, claimed.Items, 1)
	require.Equal(t, "message:other", claimed.Items[0].MessageID, "uncommitted scope must be invisible; other scope must progress")

	close(barrier.release)

	require.ErrorIs(t, <-firstDone, barrier.err)
	require.NoError(t, <-secondDone)

	want := "message:first"

	if rollback {
		want = "message:second"
	}

	claimed, err = repo.Claim(ctx, 3)
	require.NoError(t, err)
	require.Len(t, claimed.Items, 1)
	require.Equal(t, want, claimed.Items[0].MessageID)

	blocked, err := repo.Claim(ctx, 3)
	require.NoError(t, err)
	require.Empty(t, blocked.Items, "scope must have only one processing head")

	if !rollback {
		_, err = repo.MarkSucceeded(ctx, claimed.Items[0])
		require.NoError(t, err)

		next, nextErr := repo.Claim(ctx, 3)
		require.NoError(t, nextErr)
		require.Len(t, next.Items, 1)
		require.Equal(t, "message:second", next.Items[0].MessageID)
	}
}

func TestRepositoryAdmissionLockCancellation(t *testing.T) {
	t.Parallel()

	barrier := &admissionCommitBarrier{entered: make(chan struct{}), release: make(chan struct{})}
	repo, db := newTestRepository(t, WithAdmissionRecorder(barrier))
	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)

	defer cancel()

	firstDone := make(chan error, 1)

	go func() { firstDone <- admitTestMessage(ctx, t, repo, admissionMessage("first", "room")) }()

	select {
	case <-barrier.entered:
	case <-ctx.Done():
		t.Fatal("first admission did not reach recorder")
	}

	waitCtx, cancelWait := context.WithCancel(ctx)

	defer cancelWait()

	secondDone := make(chan error, 1)

	var result workercontract.AdmissionResult

	go func() {
		var err error

		second := admissionMessage("second", "room")

		result, err = repo.AdmitResult(waitCtx, second, testIrisBody(t, second))

		secondDone <- err
	}()

	waitAdmissionLock(ctx, t, db, secondDone)
	cancelWait()

	if err := <-secondDone; !errors.Is(err, context.Canceled) || result != workercontract.AdmissionFailed {
		t.Fatalf("canceled lock wait = %s, %v", result, err)
	}

	close(barrier.release)

	if err := <-firstDone; err != nil {
		t.Fatal(err)
	}

	assertInboxStatusCount(t, db, testInboxStatusPending, 1)
}

func admissionMessage(id, room string) *webhook.Message {
	return &webhook.Message{Room: room, JSON: &webhook.MessageJSON{MessageID: id}}
}

func waitAdmissionLock(ctx context.Context, t *testing.T, db *pgxpool.Pool, done <-chan error) {
	t.Helper()

	ticker := time.NewTicker(5 * time.Millisecond)

	defer ticker.Stop()

	for {
		var waiting bool

		if err := db.QueryRow(ctx, `SELECT EXISTS (
			SELECT 1 FROM pg_locks l JOIN pg_stat_activity a ON a.pid = l.pid
			WHERE a.datname = current_database() AND l.locktype = 'advisory' AND NOT l.granted
		)`).Scan(&waiting); err != nil {
			t.Fatal(err)
		}

		if waiting {
			return
		}

		select {
		case err := <-done:
			t.Fatalf("admission completed before prior transaction released: %v", err)
		case <-ctx.Done():
			t.Fatal("admission did not wait on PostgreSQL lock")
		case <-ticker.C:
		}
	}
}
