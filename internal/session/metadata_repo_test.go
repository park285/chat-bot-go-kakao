package session

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestNewPGMetadataRepo_NilPool(t *testing.T) {
	t.Parallel()

	repo := NewPGMetadataRepo(nil)
	if repo == nil {
		t.Fatal("NewPGMetadataRepo(nil) returned nil, want non-nil struct")
	}

	if repo.pool != nil {
		t.Fatal("NewPGMetadataRepo(nil).pool is non-nil, want nil")
	}
}

func TestMetadataUpsertCannotOverwriteForeignOwnerOrTombstone(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	sid := mustNewSessionID(t)
	catalogExec(t, pool, `INSERT INTO session_metadata(session_id,room_id,user_id,thread_id,seq) VALUES ($1,'original-room','original-user','origin',1)`, sid)

	md := SessionMetadata{SessionID: sid, RoomID: "foreign-room", UserID: "original-user", ThreadID: "origin", Seq: 1, Preview: "foreign"}
	if err := repo.Upsert(t.Context(), &md); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("foreign upsert: %v", err)
	}

	result, err := repo.ResolveThread(t.Context(), "original-room", md.UserID, md.ThreadID)
	if err != nil || result.Metadata.SessionID != sid || result.Metadata.Preview != "" {
		t.Fatalf("original owner and nullable preview: %+v, %v", result, err)
	}

	catalogExec(t, pool, `INSERT INTO session_deletion_tombstones(session_id) VALUES ($1)`, sid)

	md.RoomID = "original-room"
	if err := repo.Upsert(t.Context(), &md); !errors.Is(err, errPublicationBlocked) {
		t.Fatalf("tombstoned upsert: %v", err)
	}
}

func TestPGMetadataRepoResolveThreadUsesExactConversationScope(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	stamp := time.Now().UTC().Format("20060102150405.000000000")
	roomID := "room-thread-lookup-" + stamp
	userID := "user-thread-lookup"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

	now := time.Now().UTC()
	fixtures := []SessionMetadata{
		{SessionID: "sid-thread-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "thread-a", Seq: 1, UpdatedAt: now.Add(-time.Hour)},
		{SessionID: "sid-other-thread-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "thread-b", Seq: 2, UpdatedAt: now},
		{SessionID: "sid-root-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "", Seq: 3, UpdatedAt: now.Add(-30 * time.Minute)},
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

	if _, err := repo.ResolveThread(ctx, roomID, userID, "missing-thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("ResolveThread(missing) error = %v, want %v", err, ErrMetadataNotFound)
	}
}

func TestPGMetadataRepo_GetBySessionIDs_EmptySlice(t *testing.T) {
	t.Parallel()

	repo := NewPGMetadataRepo(nil)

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

func TestPGMetadataRepoNextSeqConcurrentAllocatesUniqueSeqs(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	roomID := "room-nextseq-concurrent-" + time.Now().UTC().Format("20060102150405.000000000")
	userID := "user-nextseq-concurrent"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomID, userID)

		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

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

func TestPGMetadataNextSeqStartsAfterExistingRows(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	roomID := "room-backfill-" + time.Now().UTC().Format("20060102150405.000000000")
	userID := "user-backfill"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomID, userID)

		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

	if _, err := pool.Exec(ctx,
		`INSERT INTO session_metadata (session_id, room_id, user_id, seq) VALUES ($1, $2, $3, 1)`,
		roomID+":"+userID+":1", roomID, userID,
	); err != nil {
		t.Fatalf("seed session_metadata: %v", err)
	}

	seq, err := repo.NextSeq(ctx, roomID, userID)
	if err != nil {
		t.Fatalf("NextSeq() error = %v", err)
	}

	if seq != 2 {
		t.Fatalf("NextSeq() = %d, want 2 (bootstrap backfill from existing seq=1 avoids UNIQUE collision)", seq)
	}
}

func TestPGMetadataNextSeqRecoversMissingSequenceCounterPerPair(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	stamp := time.Now().UTC().Format("20060102150405.000000000")
	roomA := "room-heal-a-" + stamp
	userA := "user-heal-a"
	roomB := "room-heal-b-" + stamp
	userB := "user-heal-b"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		for _, p := range [][2]string{{roomA, userA}, {roomB, userB}} {
			execCleanup(cleanupCtx, t, pool, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, p[0], p[1])

			execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, p[0], p[1])
		}
	})

	for seq := 1; seq <= 5; seq++ {
		if _, err := pool.Exec(ctx,
			`INSERT INTO session_metadata (session_id, room_id, user_id, seq) VALUES ($1, $2, $3, $4)`,
			fmt.Sprintf("%s:%s:%d", roomA, userA, seq), roomA, userA, seq,
		); err != nil {
			t.Fatalf("seed session_metadata seq=%d: %v", seq, err)
		}
	}

	if _, err := pool.Exec(ctx,
		`INSERT INTO session_sequence_counters (room_id, user_id, next_seq) VALUES ($1, $2, 99)
		 ON CONFLICT (room_id, user_id) DO UPDATE SET next_seq = EXCLUDED.next_seq`,
		roomB, userB,
	); err != nil {
		t.Fatalf("seed pair B counter: %v", err)
	}

	if _, err := pool.Exec(ctx,
		`DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomA, userA,
	); err != nil {
		t.Fatalf("delete pair A counter: %v", err)
	}

	seq, err := repo.NextSeq(ctx, roomA, userA)
	if err != nil {
		t.Fatalf("NextSeq() error = %v", err)
	}

	if seq != 6 {
		t.Fatalf("NextSeq() = %d, want 6 (max(seq)=5 + 1; a global guard would leave pair A missing and return 1)", seq)
	}

	if _, err := pool.Exec(ctx,
		`INSERT INTO session_metadata (session_id, room_id, user_id, seq) VALUES ($1, $2, $3, $4)`,
		fmt.Sprintf("%s:%s:%d", roomA, userA, seq), roomA, userA, seq,
	); err != nil {
		t.Fatalf("INSERT session_metadata at reissued seq=%d (UNIQUE collision means counter not healed): %v", seq, err)
	}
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

type cleanupExecer interface {
	Exec(ctx context.Context, sql string, arguments ...any) (pgconn.CommandTag, error)
}

func execCleanup(ctx context.Context, t *testing.T, pool cleanupExecer, query string, args ...any) {
	t.Helper()

	if _, err := pool.Exec(ctx, query, args...); err != nil {
		t.Errorf("cleanup exec error = %v", err)
	}
}

func setupMetadataRepo(t *testing.T) (*PGMetadataRepo, *pgxpool.Pool) {
	t.Helper()

	pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("apply metadata schema: %v", err)
	}

	return NewPGMetadataRepo(pool), pool
}
