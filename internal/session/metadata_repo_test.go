package session

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"os"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	_ "github.com/jackc/pgx/v5/stdlib"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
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

func TestPGMetadataRepo_NilReceiverPanics(t *testing.T) {
	t.Parallel()

	var repo *PGMetadataRepo

	ctx := t.Context()

	// nil receiver 호출 시 pool 역참조로 panic이 발생해야 한다.
	calls := []struct {
		name string
		fn   func()
	}{
		{"Upsert", func() { _ = repo.Upsert(ctx, &SessionMetadata{}) }},
		{"GetBySessionIDs", func() { _, _ = repo.GetBySessionIDs(ctx, []string{"x"}) }},
		{"GetLatestByThread", func() { _, _ = repo.GetLatestByThread(ctx, "r", "u", "t") }},
		{"GetBySeq", func() { _, _ = repo.GetBySeq(ctx, "r", "u", 1) }},
		{"Delete", func() { _ = repo.Delete(ctx, "x") }},
		{"SetPinned", func() { _ = repo.SetPinned(ctx, "x", true) }},
		{"NextSeq", func() { _, _ = repo.NextSeq(ctx, "r", "u") }},
		{"UpdateModel", func() { _ = repo.UpdateModel(ctx, "x", "m") }},
		{"UpdateTemperature", func() { _ = repo.UpdateTemperature(ctx, "x", nil) }},
		{"IncrementTurnCount", func() { _ = repo.IncrementTurnCount(ctx, "x", "p") }},
		{"IncrementTurnCountOnce", func() { _, _ = repo.IncrementTurnCountOnce(ctx, "x", "message:x", "p") }},
		{"UpdateSummary", func() { _ = repo.UpdateSummary(ctx, "x", "s") }},
		{"ResetTurnCount", func() { _ = repo.ResetTurnCount(ctx, "x") }},
		{"CountPinned", func() { _, _ = repo.CountPinned(ctx, "r", "u") }},
	}

	for _, tc := range calls {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			defer func() {
				if r := recover(); r == nil {
					t.Fatal("expected panic on nil receiver, got none")
				}
			}()

			tc.fn()
		})
	}
}

func TestPGMetadataRepoGetLatestByThreadUsesExactConversationScope(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	stamp := time.Now().UTC().Format("20060102150405.000000000")
	roomID := "room-thread-lookup-" + stamp
	userID := "user-thread-lookup"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

	now := time.Now().UTC()
	fixtures := []SessionMetadata{
		{SessionID: "sid-thread-old-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "thread-a", Seq: 1, UpdatedAt: now.Add(-2 * time.Hour)},
		{SessionID: "sid-thread-latest-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "thread-a", Seq: 2, UpdatedAt: now.Add(-time.Hour)},
		{SessionID: "sid-other-thread-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "thread-b", Seq: 3, UpdatedAt: now},
		{SessionID: "sid-root-" + stamp, RoomID: roomID, UserID: userID, ThreadID: "", Seq: 4, UpdatedAt: now.Add(-30 * time.Minute)},
	}

	for i := range fixtures {
		if err := repo.Upsert(ctx, &fixtures[i]); err != nil {
			t.Fatalf("Upsert(fixture %d) error = %v", i, err)
		}
	}

	thread, err := repo.GetLatestByThread(ctx, roomID, userID, "thread-a")
	if err != nil {
		t.Fatalf("GetLatestByThread(thread-a) error = %v", err)
	}

	if thread.SessionID != fixtures[1].SessionID {
		t.Fatalf("thread session = %q, want latest exact binding %q", thread.SessionID, fixtures[1].SessionID)
	}

	root, err := repo.GetLatestByThread(ctx, roomID, userID, "")
	if err != nil {
		t.Fatalf("GetLatestByThread(root) error = %v", err)
	}

	if root.SessionID != fixtures[3].SessionID {
		t.Fatalf("root session = %q, want exact root binding %q", root.SessionID, fixtures[3].SessionID)
	}

	if _, err := repo.GetLatestByThread(ctx, roomID, userID, "missing-thread"); !errors.Is(err, ErrMetadataNotFound) {
		t.Fatalf("GetLatestByThread(missing) error = %v, want %v", err, ErrMetadataNotFound)
	}
}

func TestPGMetadataRepo_GetBySessionIDs_EmptySlice(t *testing.T) {
	t.Parallel()

	// nil pool — empty input short-circuits before pool 접근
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
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomID, userID)
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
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

func TestPGMetadataMigrationBackfillsSequenceCounter(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	roomID := "room-backfill-" + time.Now().UTC().Format("20060102150405.000000000")
	userID := "user-backfill"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomID, userID)
		_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

	if _, err := pool.Exec(ctx,
		`INSERT INTO session_metadata (session_id, room_id, user_id, seq) VALUES ($1, $2, $3, 1)`,
		roomID+":"+userID+":1", roomID, userID,
	); err != nil {
		t.Fatalf("seed session_metadata: %v", err)
	}

	applyMetadataMigrations(ctx, t)

	seq, err := repo.NextSeq(ctx, roomID, userID)
	if err != nil {
		t.Fatalf("NextSeq() error = %v", err)
	}

	if seq != 2 {
		t.Fatalf("NextSeq() = %d, want 2 (bootstrap backfill from existing seq=1 avoids UNIQUE collision)", seq)
	}
}

func TestPGMetadataMigrationRestoresMissingSequenceCounterPerPair(t *testing.T) {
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
			_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, p[0], p[1])
			_, _ = pool.Exec(cleanupCtx, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, p[0], p[1])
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

	// pair B는 카운터만 존재: 전역 가드였다면 이 한 행 때문에 재실행이 통째로 스킵된다.
	if _, err := pool.Exec(ctx,
		`INSERT INTO session_sequence_counters (room_id, user_id, next_seq) VALUES ($1, $2, 99)
		 ON CONFLICT (room_id, user_id) DO UPDATE SET next_seq = EXCLUDED.next_seq`,
		roomB, userB,
	); err != nil {
		t.Fatalf("seed pair B counter: %v", err)
	}

	applyMetadataMigrations(ctx, t)

	if _, err := pool.Exec(ctx,
		`DELETE FROM session_sequence_counters WHERE room_id = $1 AND user_id = $2`, roomA, userA,
	); err != nil {
		t.Fatalf("delete pair A counter: %v", err)
	}

	applyMetadataMigrations(ctx, t)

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

func setupMetadataRepo(t *testing.T) (*PGMetadataRepo, *pgxpool.Pool) {
	t.Helper()

	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL not set, skipping integration test")
	}

	applyMetadataMigrations(t.Context(), t)

	cfg, err := pgxpool.ParseConfig(dsn)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig() error = %v", err)
	}

	pool, err := pgxpool.NewWithConfig(t.Context(), cfg)
	if err != nil {
		t.Fatalf("pgxpool.NewWithConfig() error = %v", err)
	}

	t.Cleanup(pool.Close)

	repo := NewPGMetadataRepo(pool)

	return repo, pool
}

func applyMetadataMigrations(ctx context.Context, t *testing.T) {
	t.Helper()

	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL not set, skipping integration test")
	}

	db, err := sql.Open("pgx", dsn)
	if err != nil {
		t.Fatalf("open db: %v", err)
	}

	defer func() { _ = db.Close() }()

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}
}
