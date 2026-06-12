package agentmemory

import (
	"context"
	"database/sql"
	"fmt"
	"os"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
	_ "github.com/jackc/pgx/v5/stdlib"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
)

func TestStoreUpsertIdempotencyIntegration(t *testing.T) {
	env := newIntegrationStore(t, "upsert")
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-1"}
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	input := Record{
		ID:         env.recordID("same"),
		ScopeKey:   scope.Key(),
		RoomID:     scope.RoomID,
		UserID:     scope.UserID,
		ThreadID:   scope.ThreadID,
		Title:      "initial title",
		Summary:    "initial summary",
		Body:       "initial body",
		Tags:       []string{"initial"},
		Importance: 0.25,
		SourceKind: testSourceKindChatTurn,
		CreatedAt:  now,
	}
	if err := env.store.Upsert(t.Context(), input); err != nil {
		t.Fatalf("Upsert(insert) error = %v", err)
	}

	input.Title = "updated title"
	input.Tags = []string{"updated", "tag"}
	input.Importance = 0.9
	input.UpdatedAt = now.Add(time.Hour)

	if err := env.store.Upsert(t.Context(), input); err != nil {
		t.Fatalf("Upsert(update) error = %v", err)
	}

	got, err := env.store.List(t.Context(), scope, 10)
	if err != nil {
		t.Fatalf("List() error = %v", err)
	}

	if len(got) != 1 {
		t.Fatalf("List() len = %d, want 1", len(got))
	}

	if got[0].Title != "updated title" || got[0].Importance != 0.9 || strings.Join(got[0].Tags, ",") != "updated,tag" {
		t.Fatalf("List()[0] = %#v, want updated idempotent row", got[0])
	}
}

func TestStoreRecallRankingAndScopeIsolationIntegration(t *testing.T) {
	env := newIntegrationStore(t, "recall")
	ctx := t.Context()
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	scopeA := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-a"}
	scopeB := Scope{RoomID: env.roomID, UserID: env.userID + "-other", ThreadID: "thread-b"}

	records := recallSeedRecords(env, scopeA, scopeB, now)

	for _, record := range records {
		if err := env.store.Upsert(ctx, record); err != nil {
			t.Fatalf("Upsert(%s) error = %v", record.ID, err)
		}
	}

	got, err := env.store.Recall(ctx, scopeA, "sourdough starter", 5)
	if err != nil {
		t.Fatalf("Recall() error = %v", err)
	}

	if len(got) == 0 {
		t.Fatal("Recall() returned no rows, want bread record")
	}

	if got[0].ID != env.recordID("bread") {
		t.Fatalf("Recall()[0].ID = %q, want %q", got[0].ID, env.recordID("bread"))
	}

	for _, record := range got {
		if record.UserID != scopeA.UserID {
			t.Fatalf("Recall() leaked record for user %q: %#v", record.UserID, record)
		}
	}

	recent, err := env.store.Recall(ctx, scopeA, "", 1)
	if err != nil {
		t.Fatalf("Recall(empty query) error = %v", err)
	}

	if len(recent) != 1 || recent[0].ID != env.recordID("garden") {
		t.Fatalf("Recall(empty query) = %#v, want recent garden record", recent)
	}
}

func TestStoreRecallRespectsSessionSimilarityThresholdIntegration(t *testing.T) {
	env := newIntegrationStore(t, "threshold")
	ctx := t.Context()
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-th"}

	record := Record{
		ID:         env.recordID("bread"),
		ScopeKey:   scope.Key(),
		RoomID:     scope.RoomID,
		UserID:     scope.UserID,
		ThreadID:   scope.ThreadID,
		Title:      "sourdough starter schedule",
		Summary:    "bread baking memory",
		Body:       "The user feeds a sourdough starter every Saturday morning.",
		Importance: 0.4,
		CreatedAt:  now,
		UpdatedAt:  now,
	}
	if err := env.store.Upsert(ctx, record); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	// title의 연속 부분문자열이 아니라 ILIKE 비매칭, title similarity ≈ 0.577 — 0.1과 0.9 threshold 사이.
	const fuzzyQuery = "sourdoug starter"

	got, err := env.store.Recall(ctx, scope, fuzzyQuery, 5)
	if err != nil {
		t.Fatalf("Recall(threshold=0.1) error = %v", err)
	}

	if len(got) != 1 || got[0].ID != env.recordID("bread") {
		t.Fatalf("Recall(threshold=0.1) = %#v, want fuzzy-matched bread record", got)
	}

	strictPool := newThresholdPool(t, strings.TrimSpace(os.Getenv("TEST_DATABASE_URL")), "0.9")
	t.Cleanup(strictPool.Close)

	strictStore := NewStore(strictPool)

	got, err = strictStore.Recall(ctx, scope, fuzzyQuery, 5)
	if err != nil {
		t.Fatalf("Recall(threshold=0.9) error = %v", err)
	}

	if len(got) != 0 {
		t.Fatalf("Recall(threshold=0.9) = %#v, want empty (session threshold must gate fuzzy match)", got)
	}
}

func TestStoreRecallSurvivesLongBodyDilutionIntegration(t *testing.T) {
	env := newIntegrationStore(t, "dilution")
	ctx := t.Context()
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)
	scope := Scope{RoomID: env.roomID, UserID: env.userID, ThreadID: "thread-dl"}

	record := Record{
		ID:         env.recordID("kimchi"),
		ScopeKey:   scope.Key(),
		RoomID:     scope.RoomID,
		UserID:     scope.UserID,
		ThreadID:   scope.ThreadID,
		Title:      "kimchi recipe",
		Summary:    "",
		Body:       diverseFillerBody(40),
		Importance: 0.4,
		CreatedAt:  now,
		UpdatedAt:  now,
	}
	if err := env.store.Upsert(ctx, record); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	got, err := env.store.Recall(ctx, scope, "kimchi recipe", 5)
	if err != nil {
		t.Fatalf("Recall(exact) error = %v", err)
	}

	if len(got) != 1 || got[0].ID != env.recordID("kimchi") {
		t.Fatalf("Recall(exact) = %#v, want kimchi record via ILIKE branch", got)
	}

	// ILIKE 비매칭 fuzzy query — title sim 0.5, 문서 단위 sim 0.029(0.1 미달). 컬럼별 trigram 멤버십이어야 recall이 유지된다.
	got, err = env.store.Recall(ctx, scope, "kimchee recipie", 5)
	if err != nil {
		t.Fatalf("Recall(fuzzy) error = %v", err)
	}

	if len(got) != 1 || got[0].ID != env.recordID("kimchi") {
		t.Fatalf("Recall(fuzzy) = %#v, want kimchi record despite long-body dilution", got)
	}
}

func TestStorePreferencesIntegration(t *testing.T) {
	env := newIntegrationStore(t, "prefs")
	ctx := t.Context()

	enabled, err := env.store.IsMemoryEnabled(ctx, env.userID)
	if err != nil {
		t.Fatalf("IsMemoryEnabled(default) error = %v", err)
	}

	if !enabled {
		t.Fatal("IsMemoryEnabled(default) = false, want true")
	}

	if setErr := env.store.SetMemoryEnabled(ctx, env.userID, false); setErr != nil {
		t.Fatalf("SetMemoryEnabled(false) error = %v", setErr)
	}

	enabled, err = env.store.IsMemoryEnabled(ctx, env.userID)
	if err != nil {
		t.Fatalf("IsMemoryEnabled(false) error = %v", err)
	}

	if enabled {
		t.Fatal("IsMemoryEnabled(false) = true, want false")
	}

	temp := 0.7
	if setErr := env.store.SetChatSettings(ctx, env.userID, ChatSettings{Model: "gpt-test", Temperature: &temp}); setErr != nil {
		t.Fatalf("SetChatSettings() error = %v", setErr)
	}

	settings, err := env.store.GetChatSettings(ctx, env.userID)
	if err != nil {
		t.Fatalf("GetChatSettings() error = %v", err)
	}

	if settings.Model != "gpt-test" || settings.Temperature == nil || *settings.Temperature != temp {
		t.Fatalf("GetChatSettings() = %#v, want model/temp", settings)
	}
}

type integrationStoreEnv struct {
	store  *Store
	pool   *pgxpool.Pool
	roomID string
	userID string
	prefix string
}

func newIntegrationStore(t *testing.T, prefix string) integrationStoreEnv {
	t.Helper()

	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL is not set")
	}

	ctx := t.Context()

	sqlDB, err := sql.Open("pgx", dsn)
	if err != nil {
		t.Fatalf("sql.Open() error = %v", err)
	}

	defer func() { _ = sqlDB.Close() }()

	if migErr := dbmigrate.Apply(ctx, sqlDB, dbmigrate.WithOnly(
		"0002_user_preferences.sql", "0007_agent_memory.sql", "0009_pg18_autovacuum_policy.sql")); migErr != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", migErr)
	}

	// 운영 openMetadataRepo()의 AfterConnect(0.1)와 동기화 — 어긋나면 %가 다른 threshold로 평가된다.
	pool := newThresholdPool(t, dsn, "0.1")

	store := NewStore(pool)
	idPrefix := fmt.Sprintf("agentmemory-%s-%d", prefix, time.Now().UnixNano())
	env := integrationStoreEnv{
		store:  store,
		pool:   pool,
		roomID: idPrefix + "-room",
		userID: idPrefix + "-user",
		prefix: idPrefix,
	}

	t.Cleanup(func() {
		// cleanup 시점에는 t.Context()가 취소될 수 있으므로 독립 컨텍스트를 사용한다.
		//nolint:usetesting // cleanup용 DB 정리에는 Background가 필요하다.
		ctx := context.Background()

		_, _ = pool.Exec(ctx, "DELETE FROM memories WHERE id LIKE $1", env.prefix+"%")
		_, _ = pool.Exec(ctx, "DELETE FROM user_preferences WHERE user_id LIKE $1", env.prefix+"%")
		pool.Close()
	})

	return env
}

func (e integrationStoreEnv) recordID(suffix string) string {
	return e.prefix + "-" + suffix
}

func diverseFillerBody(tokens int) string {
	parts := make([]string, tokens)
	for i := range parts {
		parts[i] = fmt.Sprintf("%08x", uint32(i)*2654435761)
	}

	return strings.Join(parts, " ")
}

func newThresholdPool(t *testing.T, dsn, threshold string) *pgxpool.Pool {
	t.Helper()

	poolCfg, err := pgxpool.ParseConfig(dsn)
	if err != nil {
		t.Fatalf("pgxpool.ParseConfig() error = %v", err)
	}

	poolCfg.AfterConnect = func(ctx context.Context, conn *pgx.Conn) error {
		if _, execErr := conn.Exec(ctx, "SET pg_trgm.similarity_threshold = "+threshold); execErr != nil {
			return fmt.Errorf("set pg_trgm.similarity_threshold: %w", execErr)
		}

		return nil
	}

	pool, err := pgxpool.NewWithConfig(t.Context(), poolCfg)
	if err != nil {
		t.Fatalf("pgxpool.NewWithConfig() error = %v", err)
	}

	return pool
}

func recallSeedRecords(env integrationStoreEnv, scopeA, scopeB Scope, now time.Time) []Record {
	return []Record{
		{
			ID:         env.recordID("bread"),
			ScopeKey:   scopeA.Key(),
			RoomID:     scopeA.RoomID,
			UserID:     scopeA.UserID,
			ThreadID:   scopeA.ThreadID,
			Title:      "sourdough starter schedule",
			Summary:    "bread baking memory",
			Body:       "The user feeds a sourdough starter every Saturday morning.",
			Importance: 0.4,
			CreatedAt:  now.Add(-30 * 24 * time.Hour),
			UpdatedAt:  now.Add(-30 * 24 * time.Hour),
		},
		{
			ID:         env.recordID("garden"),
			ScopeKey:   scopeA.Key(),
			RoomID:     scopeA.RoomID,
			UserID:     scopeA.UserID,
			ThreadID:   scopeA.ThreadID,
			Title:      "garden notes",
			Summary:    "recent unrelated memory",
			Body:       "The user planted tomatoes yesterday.",
			Importance: 1.0,
			CreatedAt:  now.Add(-time.Hour),
			UpdatedAt:  now.Add(-time.Hour),
		},
		{
			ID:         env.recordID("other-user"),
			ScopeKey:   scopeB.Key(),
			RoomID:     scopeB.RoomID,
			UserID:     scopeB.UserID,
			ThreadID:   scopeB.ThreadID,
			Title:      "sourdough starter private",
			Summary:    "belongs to another user",
			Body:       "Another user also has sourdough notes.",
			Importance: 1.0,
			CreatedAt:  now,
			UpdatedAt:  now,
		},
	}
}
