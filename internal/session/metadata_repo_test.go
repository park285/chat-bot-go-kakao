package session

import (
	"errors"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const seedMetadataSQL = `INSERT INTO session_metadata (session_id, room_id, user_id, thread_id, seq, created_at, updated_at)
VALUES (?1, ?2, ?3, ?4, ?5, 0, 0)`

func TestNewStateMetadataRepo_NilDB(t *testing.T) {
	t.Parallel()

	repo := NewStateMetadataRepo(nil)
	if repo == nil {
		t.Fatal("NewStateMetadataRepo(nil) returned nil, want non-nil struct")
	}

	if repo.db != nil {
		t.Fatal("NewStateMetadataRepo(nil).db is non-nil, want nil")
	}
}

func TestMetadataUpsertCannotOverwriteForeignOwnerOrTombstone(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	sid := mustNewSessionID(t)
	statedbtest.Exec(t, db, seedMetadataSQL, sid, "original-room", "original-user", "origin", 1)

	md := SessionMetadata{SessionID: sid, RoomID: "foreign-room", UserID: "original-user", ThreadID: "origin", Seq: 1, Preview: "foreign"}
	if err := repo.Upsert(t.Context(), &md); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("foreign upsert: %v", err)
	}

	result, err := repo.ResolveThread(t.Context(), "original-room", md.UserID, md.ThreadID)
	if err != nil || result.Metadata.SessionID != sid || result.Metadata.Preview != "" {
		t.Fatalf("original owner and nullable preview: %+v, %v", result, err)
	}

	statedbtest.Exec(t, db, `INSERT INTO session_deletion_tombstones(session_id, deleted_at) VALUES (?1, 0)`, sid)

	md.RoomID = "original-room"
	if err := repo.Upsert(t.Context(), &md); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("tombstoned upsert: %v", err)
	}
}

func TestStateMetadataRepoResolveThreadUsesExactConversationScope(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()

	roomID := "room-thread-lookup"
	userID := "user-thread-lookup"

	now := time.Now().UTC()
	fixtures := []SessionMetadata{
		{SessionID: "sid-thread", RoomID: roomID, UserID: userID, ThreadID: "thread-a", Seq: 1, UpdatedAt: now.Add(-time.Hour)},
		{SessionID: "sid-other-thread", RoomID: roomID, UserID: userID, ThreadID: "thread-b", Seq: 2, UpdatedAt: now},
		{SessionID: "sid-root", RoomID: roomID, UserID: userID, ThreadID: "", Seq: 3, UpdatedAt: now.Add(-30 * time.Minute)},
	}

	for i := range fixtures {
		if err := repo.Upsert(ctx, &fixtures[i]); err != nil {
			t.Fatalf("Upsert(fixture %d) error = %v", i, err)
		}
	}

	resolved, err := repo.ResolveThread(ctx, roomID, userID, "thread-a")
	if err != nil {
		t.Fatalf("ResolveThread(thread-a) error = %v", err)
	}

	if resolved.Metadata.SessionID != fixtures[0].SessionID || resolved.Source != ThreadResolutionExactMetadata {
		t.Fatalf("thread resolution = %#v, want exact metadata %q", resolved, fixtures[0].SessionID)
	}

	if !resolved.Metadata.UpdatedAt.Equal(fixtures[0].UpdatedAt.Truncate(time.Millisecond)) {
		t.Fatalf("resolved updated_at = %v, want %v at millisecond precision", resolved.Metadata.UpdatedAt, fixtures[0].UpdatedAt)
	}

	if _, err := repo.ResolveThread(ctx, roomID, userID, "missing-thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(missing) error = %v, want %v", err, ErrMetadataNotFound)
	}
}

func TestStateMetadataRepo_GetBySessionIDs_EmptySlice(t *testing.T) {
	t.Parallel()

	repo := NewStateMetadataRepo(nil)

	got, err := repo.GetBySessionIDs(t.Context(), nil)
	if err != nil {
		t.Fatalf("GetBySessionIDs(nil) error = %v, want nil", err)
	}

	if got != nil {
		t.Fatalf("GetBySessionIDs(nil) = %v, want nil", got)
	}

	got, err = repo.GetBySessionIDs(t.Context(), []string{})
	if err != nil {
		t.Fatalf("GetBySessionIDs([]) error = %v, want nil", err)
	}

	if got != nil {
		t.Fatalf("GetBySessionIDs([]) = %v, want nil", got)
	}
}

func TestStateMetadataRepoGetBySessionIDsOrdersByRecency(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	now := time.Now().UTC()
	fixtures := []SessionMetadata{
		{SessionID: "sid-old", RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 1, UpdatedAt: now.Add(-time.Hour)},
		{SessionID: "sid-new", RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 2, UpdatedAt: now},
		{SessionID: "sid-other", RoomID: catalogTestRoom, UserID: catalogTestUser, Seq: 3, UpdatedAt: now},
	}

	for i := range fixtures {
		if err := repo.Upsert(t.Context(), &fixtures[i]); err != nil {
			t.Fatalf("Upsert(%s) error = %v", fixtures[i].SessionID, err)
		}
	}

	got, err := repo.GetBySessionIDs(t.Context(), []string{"sid-old", "sid-new", "sid-missing"})
	if err != nil || len(got) != 2 || got[0].SessionID != "sid-new" || got[1].SessionID != "sid-old" {
		t.Fatalf("GetBySessionIDs() = %+v, %v, want sid-new then sid-old", got, err)
	}
}

func TestStateMetadataRepoNextSeqConcurrentAllocatesUniqueSeqs(t *testing.T) {
	repo, _ := setupMetadataRepo(t)
	ctx := t.Context()

	roomID := "room-nextseq-concurrent"
	userID := "user-nextseq-concurrent"

	const totalCalls = 64

	seqs := make(chan int, totalCalls)
	errs := make(chan error, totalCalls)

	var wg sync.WaitGroup

	for range totalCalls {
		wg.Go(func() {
			seq, err := repo.NextSeq(ctx, roomID, userID)
			if err != nil {
				errs <- err

				return
			}

			seqs <- seq
		})
	}

	wg.Wait()
	close(seqs)
	close(errs)

	for err := range errs {
		t.Fatalf("NextSeq() error = %v", err)
	}

	seen := make(map[int]struct{}, totalCalls)

	for seq := range seqs {
		if _, ok := seen[seq]; ok {
			t.Fatalf("duplicate seq allocated: %d", seq)
		}

		seen[seq] = struct{}{}
	}

	if len(seen) != totalCalls {
		t.Fatalf("allocated seq count = %d, want %d", len(seen), totalCalls)
	}

	for seq := 1; seq <= totalCalls; seq++ {
		if _, ok := seen[seq]; !ok {
			t.Fatalf("missing seq %d from allocated set %#v", seq, seen)
		}
	}
}

func TestStateMetadataNextSeqStartsAfterExistingRows(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	roomID, userID := "room-backfill", "user-backfill"

	statedbtest.Exec(t, db, seedMetadataSQL, roomID+":"+userID+":1", roomID, userID, "", 1)

	seq, err := repo.NextSeq(t.Context(), roomID, userID)
	if err != nil {
		t.Fatalf("NextSeq() error = %v", err)
	}

	if seq != 2 {
		t.Fatalf("NextSeq() = %d, want 2 (bootstrap backfill from existing seq=1 avoids UNIQUE collision)", seq)
	}
}

func TestStateMetadataNextSeqRecoversMissingSequenceCounterPerPair(t *testing.T) {
	repo, db := setupMetadataRepo(t)
	roomA, userA := "room-heal-a", "user-heal-a"
	roomB, userB := "room-heal-b", "user-heal-b"

	for seq := 1; seq <= 5; seq++ {
		statedbtest.Exec(t, db, seedMetadataSQL, fmt.Sprintf("%s:%s:%d", roomA, userA, seq), roomA, userA, "", seq)
	}

	statedbtest.Exec(t, db, `INSERT INTO session_sequence_counters (room_id, user_id, next_seq) VALUES (?1, ?2, 99)
		 ON CONFLICT (room_id, user_id) DO UPDATE SET next_seq = excluded.next_seq`, roomB, userB)
	statedbtest.Exec(t, db, `DELETE FROM session_sequence_counters WHERE room_id = ?1 AND user_id = ?2`, roomA, userA)

	seq, err := repo.NextSeq(t.Context(), roomA, userA)
	if err != nil {
		t.Fatalf("NextSeq() error = %v", err)
	}

	if seq != 6 {
		t.Fatalf("NextSeq() = %d, want 6 (max(seq)=5 + 1; a global guard would leave pair A missing and return 1)", seq)
	}

	statedbtest.Exec(t, db, seedMetadataSQL, fmt.Sprintf("%s:%s:%d", roomA, userA, seq), roomA, userA, "", seq)
}

func TestTruncatePreview(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		input    string
		maxRunes int
		want     string
	}{
		{"empty", "", 40, ""},
		{"within_limit", "hello", 40, "hello"},
		{"exact_limit", "abcd", 4, "abcd"},
		{"over_limit", "abcde", 4, "abcd"},
		{"multibyte_within", "가나다", 3, "가나다"},
		{"multibyte_over", "가나다라", 3, "가나다"},
		{"whitespace_trimmed", "  hello  ", 40, "hello"},
		{"whitespace_then_truncate", "  abcde  ", 4, "abcd"},
		{"zero_max", "hello", 0, ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := truncatePreview(tc.input, tc.maxRunes)
			if got != tc.want {
				t.Fatalf("truncatePreview(%q, %d) = %q, want %q", tc.input, tc.maxRunes, got, tc.want)
			}
		})
	}
}

func TestErrMetadataNotFoundSentinel(t *testing.T) {
	t.Parallel()

	if ErrMetadataNotFound == nil {
		t.Fatal("ErrMetadataNotFound is nil")
	}

	if ErrMetadataNotFound.Error() == "" {
		t.Fatal("ErrMetadataNotFound.Error() is empty")
	}
}

func setupMetadataRepo(t *testing.T) (*StateMetadataRepo, *statedb.DB) {
	t.Helper()

	db := statedbtest.Open(t)

	return NewStateMetadataRepo(db), db
}

func countRows(t *testing.T, db *statedb.DB, query string, args ...any) int {
	t.Helper()

	var count int

	if err := db.Reader().QueryRowContext(t.Context(), query, args...).Scan(&count); err != nil {
		t.Fatalf("count rows %q: %v", query, err)
	}

	return count
}
