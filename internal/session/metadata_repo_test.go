package session

import (
	"context"
	"errors"
	"fmt"
	"os"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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

// summary 열은 더 이상 읽지 않지만 DROP 전까지 직전 binary가 NULL을 string으로 scan하지 않도록
// 새 행은 빈 문자열로 기록하고, 충돌 갱신은 기존 값을 그대로 둔다.
func TestPGMetadataRepoUpsertKeepsLegacySummaryNonNull(t *testing.T) {
	repo, pool := setupMetadataRepo(t)
	ctx := t.Context()

	stamp := time.Now().UTC().Format("20060102150405.000000000")
	roomID := "room-summary-" + stamp
	userID := "user-summary"
	cleanupCtx := context.WithoutCancel(ctx)

	t.Cleanup(func() {
		execCleanup(cleanupCtx, t, pool, `DELETE FROM session_metadata WHERE room_id = $1 AND user_id = $2`, roomID, userID)
	})

	meta := SessionMetadata{SessionID: "sid-summary-" + stamp, RoomID: roomID, UserID: userID, Seq: 1}
	if err := repo.Upsert(ctx, &meta); err != nil {
		t.Fatalf("Upsert(insert) error = %v", err)
	}

	if got := readLegacySummary(t, pool, meta.SessionID); got == nil || *got != "" {
		t.Fatalf("inserted summary = %v, want non-null empty string", got)
	}

	if _, err := pool.Exec(ctx, `UPDATE session_metadata SET summary = 'legacy' WHERE session_id = $1`, meta.SessionID); err != nil {
		t.Fatalf("seed legacy summary: %v", err)
	}

	meta.TurnCount = 2
	meta.UpdatedAt = time.Now().UTC()

	if err := repo.Upsert(ctx, &meta); err != nil {
		t.Fatalf("Upsert(conflict) error = %v", err)
	}

	if got := readLegacySummary(t, pool, meta.SessionID); got == nil || *got != "legacy" {
		t.Fatalf("summary after conflict upsert = %v, want preserved legacy value", got)
	}
}

func readLegacySummary(t *testing.T, pool *pgxpool.Pool, sessionID string) *string {
	t.Helper()

	var summary *string

	if err := pool.QueryRow(t.Context(), `SELECT summary FROM session_metadata WHERE session_id = $1`, sessionID).Scan(&summary); err != nil {
		t.Fatalf("read legacy summary: %v", err)
	}

	return summary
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

func TestPGMetadataMigrationBackfillsSequenceCounter(t *testing.T) {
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

	conn, err := pgx.Connect(ctx, dsn)
	if err != nil {
		t.Fatalf("open db: %v", err)
	}

	defer testutil.CloseNow(t, "conn.Close", func() error { return conn.Close(ctx) })

	if err := dbmigrate.Apply(ctx, conn); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}
}
