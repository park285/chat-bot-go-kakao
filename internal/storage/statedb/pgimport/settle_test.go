package pgimport

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const settleTargetID = "8b0e7c1e-3f4a-4c55-9d1e-2b6f0a9c7d31"

func TestFailedCopyWithACommittedOriginKeepsTheImport(t *testing.T) {
	db := statedbtest.Open(t)

	if err := statedb.Write(t.Context(), db, func(tx *statedb.Tx) error {
		return statedb.RecordImportedOrigin(t.Context(), tx, settleTargetID, "{}")
	}); err != nil {
		t.Fatalf("record origin: %v", err)
	}

	snapshotErr := errors.New("pgxdb: rollback: conn closed")
	if err := settleFailedCopy(t.Context(), nil, db, settleTargetID, false, snapshotErr); err != nil {
		t.Fatalf("a committed import was reported as %v", err)
	}
}

func TestFailedCopyWithoutAnOriginKeepsAnEarlierFence(t *testing.T) {
	db := statedbtest.Open(t)

	copyErr := errors.New("insert failed")
	if err := settleFailedCopy(t.Context(), nil, db, settleTargetID, true, copyErr); !errors.Is(err, copyErr) {
		t.Fatalf("settle = %v; want the copy error", err)
	}
}
