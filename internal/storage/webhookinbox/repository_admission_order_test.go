package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

type admissionCommitBarrier struct {
	entered chan struct{}
	release chan struct{}
	err     error
}

func (b *admissionCommitBarrier) RecordAdmission(ctx context.Context, _ *statedb.Tx, message *webhook.Message, _ time.Time) (func(), error) {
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

	first := admissionMessage("first")
	second := admissionMessage("second")
	firstDone := make(chan error, 1)

	go func() { firstDone <- admitTestMessage(ctx, t, repo, first) }()

	select {
	case <-barrier.entered:
	case <-ctx.Done():
		t.Fatal("first admission did not reach recorder")
	}

	waits := db.Writer().Stats().WaitCount
	secondDone := make(chan error, 1)

	go func() { secondDone <- admitTestMessage(ctx, t, repo, second) }()

	waitWriterQueued(ctx, t, db, waits, secondDone)

	var visible int

	require.NoError(t, db.Reader().QueryRowContext(ctx, `SELECT count(*) FROM iris_webhook_inbox`).Scan(&visible))
	require.Zero(t, visible, "uncommitted admission must be invisible")

	close(barrier.release)

	require.ErrorIs(t, <-firstDone, barrier.err)
	require.NoError(t, <-secondDone)

	want := "message:first"

	if rollback {
		want = "message:second"
	}

	claimed, err := repo.Claim(ctx, 3)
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

func TestRepositoryAdmissionWriterWaitCancellation(t *testing.T) {
	t.Parallel()

	barrier := &admissionCommitBarrier{entered: make(chan struct{}), release: make(chan struct{})}
	repo, db := newTestRepository(t, WithAdmissionRecorder(barrier))
	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)

	defer cancel()

	firstDone := make(chan error, 1)

	go func() { firstDone <- admitTestMessage(ctx, t, repo, admissionMessage("first")) }()

	select {
	case <-barrier.entered:
	case <-ctx.Done():
		t.Fatal("first admission did not reach recorder")
	}

	waitCtx, cancelWait := context.WithCancel(ctx)

	defer cancelWait()

	waits := db.Writer().Stats().WaitCount
	secondDone := make(chan error, 1)

	var result workercontract.AdmissionResult

	go func() {
		var err error

		second := admissionMessage("second")

		result, err = repo.AdmitResult(waitCtx, second, testIrisBody(t, second))

		secondDone <- err
	}()

	waitWriterQueued(ctx, t, db, waits, secondDone)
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

func admissionMessage(id string) *webhook.Message {
	return &webhook.Message{Room: "room", JSON: &webhook.MessageJSON{MessageID: id}}
}

func waitWriterQueued(ctx context.Context, t *testing.T, db *statedb.DB, baseline int64, done <-chan error) {
	t.Helper()

	ticker := time.NewTicker(5 * time.Millisecond)

	defer ticker.Stop()

	for db.Writer().Stats().WaitCount <= baseline {
		select {
		case err := <-done:
			t.Fatalf("admission completed before prior transaction released: %v", err)
		case <-ctx.Done():
			t.Fatal("admission did not wait for the state writer")
		case <-ticker.C:
		}
	}
}
