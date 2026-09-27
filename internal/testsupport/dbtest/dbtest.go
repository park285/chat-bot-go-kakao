// Package dbtest는 마이그레이션/스키마 테스트용 PostgreSQL 하니스를 제공한다.
// 테스트마다 격리된 임시 데이터베이스를 만들어 DDL을 적용하고, pg_catalog 기반 스냅샷으로
// migration 결과 스키마를 golden 및 운영 catalog와 대조한다. 임시 DB는 빈 상태로 시작해
// public 스키마에 테이블을 생성하는 prod 구조를 그대로 재현한다.
package dbtest

import (
	"context"
	cryptorand "crypto/rand"
	_ "embed"
	"encoding/hex"
	"errors"
	"fmt"
	"net/url"
	"os"
	"strings"
	"testing"
	"unicode"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"
)

// DSNEnv는 테스트 DB 접속 문자열을 담는 환경변수다.
const DSNEnv = "TEST_DATABASE_URL"

const (
	ownerTokenEnv          = "TEST_DATABASE_OWNER_TOKEN"
	allowExternalTestDBEnv = "ALLOW_EXTERNAL_TEST_DB"
)

// SentinelQuery는 ephemeral PostgreSQL 소유권 토큰을 읽는다.
const SentinelQuery = "SELECT token FROM ci_ephemeral_sentinel LIMIT 1"

//go:embed queries/schema_snapshot.sql
var schemaSnapshotQuery string

// Querier는 스냅샷/존재 검사 헬퍼가 요구하는 최소 쿼리 표면이다
// (*pgxpool.Pool, *pgx.Conn, pgx.Tx가 충족).
type Querier interface {
	Query(ctx context.Context, sql string, args ...any) (pgx.Rows, error)
	QueryRow(ctx context.Context, sql string, args ...any) pgx.Row
}

// RequireDSN은 TEST_DATABASE_URL을 반환하며, 미설정이면 테스트를 skip한다.
func RequireDSN(t *testing.T) string {
	t.Helper()

	dsn := strings.TrimSpace(os.Getenv(DSNEnv))
	if dsn == "" {
		t.Skipf("%s not set, skipping integration test", DSNEnv)
	}

	return dsn
}

// NewTempDB는 dsn이 가리키는 서버에 격리된 빈 데이터베이스를 생성하고 그 DB로의
// *pgxpool.Pool을 반환한다. T.Cleanup에서 풀을 닫고 데이터베이스를 DROP한다.
// Suffix는 테스트별 고유 식별자(예: t.Name 기반)다.
func NewTempDB(t *testing.T, dsn, suffix string) *pgxpool.Pool {
	t.Helper()

	pool, _ := NewTempDBWithDSN(t, dsn, suffix)

	return pool
}

func NewTempDBWithDSN(t *testing.T, dsn, suffix string) (*pgxpool.Pool, string) {
	t.Helper()

	sanitizedSuffix := sanitizeIdent(suffix)
	if sanitizedSuffix == "" {
		t.Fatal("empty temp db suffix")
	}

	name := UniqueDatabaseName(t, "migtest_"+sanitizedSuffix)

	//nolint:usetesting // cleanup 포함 임시 DB 생명주기가 테스트 ctx와 다름
	ctx := context.Background()

	admin, err := pgx.Connect(ctx, dsn)
	if err != nil {
		t.Fatalf("open admin db: %v", err)
	}

	defer func() {
		if closeErr := admin.Close(ctx); closeErr != nil {
			t.Errorf("close admin db: %v", closeErr)
		}
	}()

	var ownershipToken string

	ownershipErr := admin.QueryRow(ctx, SentinelQuery).Scan(&ownershipToken)
	RequireOwnedAdmin(t, ownershipToken, ownershipErr)

	createStmt := fmt.Sprintf("CREATE DATABASE %s", name)
	if _, execErr := admin.Exec(ctx, createStmt); execErr != nil {
		t.Fatalf("admin %q: %v", createStmt, execErr)
	}

	t.Cleanup(func() {
		//nolint:usetesting // cleanup은 t.Context()가 이미 취소된 시점에 실행되므로 Background가 필요하다.
		cleanupCtx := context.Background()

		adminCleanup, openErr := pgx.Connect(cleanupCtx, dsn)
		if openErr != nil {
			t.Logf("cleanup open admin: %v", openErr)

			return
		}

		defer func() {
			if closeErr := adminCleanup.Close(cleanupCtx); closeErr != nil {
				t.Logf("cleanup close admin: %v", closeErr)
			}
		}()

		if _, dropErr := adminCleanup.Exec(cleanupCtx,
			fmt.Sprintf("DROP DATABASE IF EXISTS %s WITH (FORCE)", name)); dropErr != nil {
			t.Logf("drop temp db %q: %v", name, dropErr)
		}
	})

	tempDSN := replaceDBName(t, dsn, name)

	pool, err := pgxpool.New(ctx, tempDSN)
	if err != nil {
		t.Fatalf("open temp db: %v", err)
	}

	t.Cleanup(pool.Close)

	return pool, tempDSN
}

// RequireOwnedAdmin은 destructive test DB 작업 전에 sentinel 또는 명시적 외부 DB opt-in을 요구한다.
func RequireOwnedAdmin(tb testing.TB, gotToken string, queryErr error) {
	tb.Helper()

	if err := validateAdminOwnership(gotToken, queryErr); err != nil {
		tb.Fatal(err)
	}
}

func validateAdminOwnership(gotToken string, queryErr error) error {
	expectedToken := strings.TrimSpace(os.Getenv(ownerTokenEnv))
	if expectedToken == "" {
		if os.Getenv(allowExternalTestDBEnv) == "true" {
			return nil
		}

		return fmt.Errorf("dbtest: unproven database ownership; use the ephemeral helper or opt in to a dedicated disposable server with %s=true", allowExternalTestDBEnv)
	}

	if queryErr != nil {
		return fmt.Errorf("dbtest: read ownership sentinel: %w", queryErr)
	}

	if gotToken != expectedToken {
		return errors.New("dbtest: ownership sentinel mismatch")
	}

	return nil
}

// UniqueDatabaseName은 PostgreSQL 식별자 한도 안에서 실행별 난수 suffix를 붙인다.
func UniqueDatabaseName(tb testing.TB, prefix string) string {
	tb.Helper()

	const (
		randomBytes         = 4
		maxIdentifierLength = 63
		randomSuffixLength  = 1 + randomBytes*2
	)

	normalized := sanitizeIdent(prefix)
	if normalized == "" {
		tb.Fatal("empty database name prefix")
	}

	if len(normalized) > maxIdentifierLength-randomSuffixLength {
		normalized = normalized[:maxIdentifierLength-randomSuffixLength]
	}

	randomPart := make([]byte, randomBytes)
	if _, err := cryptorand.Read(randomPart); err != nil {
		tb.Fatalf("generate database name suffix: %v", err)
	}

	return normalized + "_" + hex.EncodeToString(randomPart)
}

// TableExists는 주어진 스키마에 테이블이 존재하는지 반환한다.
func TableExists(ctx context.Context, db Querier, schema, table string) (bool, error) {
	const q = `SELECT EXISTS (
		SELECT 1 FROM information_schema.tables
		WHERE table_schema = $1 AND table_name = $2
	)`

	var exists bool

	if err := db.QueryRow(ctx, q, schema, table).Scan(&exists); err != nil {
		return false, fmt.Errorf("check table exists: %w", err)
	}

	return exists, nil
}

// SchemaSnapshot은 public 스키마에서 migration이 소유하는 catalog(relation·저장 옵션·컬럼·제약·
// 인덱스·트리거·함수 md5)를 정렬된 텍스트로 직렬화한다. 직렬화는 전부 queries/schema_snapshot.sql에
// 있으며, 운영 catalog를 같은 파일로 `psql --no-psqlrc -At` 추출하면 golden과 바이트 단위로 비교된다.
// SQL이 이스케이프하지 못한 제어문자가 결과에 남으면 오류를 반환한다.
func SchemaSnapshot(ctx context.Context, db Querier) (string, error) {
	rows, err := db.Query(ctx, schemaSnapshotQuery)
	if err != nil {
		return "", fmt.Errorf("schema snapshot: query: %w", err)
	}

	lines, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil {
		return "", fmt.Errorf("schema snapshot: collect rows: %w", err)
	}

	// 한 행이 golden 한 줄이라는 계약은 SQL의 이스케이프 목록에 달려 있다. 목록 밖의 제어문자가 정의에
	// 새로 들어오면 줄이 쪼개지거나 diff에서 보이지 않게 바뀌므로, 조용히 통과시키지 않고 실패시킨다.
	for i, line := range lines {
		if strings.ContainsFunc(line, unicode.IsControl) {
			return "", fmt.Errorf("schema snapshot: row %d: unescaped control character, extend the escape chain in queries/schema_snapshot.sql: %q", i+1, line)
		}
	}

	// psql -At는 마지막 행 뒤에도 개행을 출력하므로 같은 모양으로 맞춰 운영 추출본과 그대로 diff한다.
	return strings.Join(lines, "\n") + "\n", nil
}

func replaceDBName(t *testing.T, dsn, name string) string {
	t.Helper()

	u, err := url.Parse(dsn)
	if err != nil {
		t.Fatalf("parse dsn: %v", err)
	}

	u.Path = "/" + name

	return u.String()
}

func sanitizeIdent(s string) string {
	var b strings.Builder

	for _, r := range strings.ToLower(s) {
		switch {
		case r == '_' || (r >= 'a' && r <= 'z') || (r >= '0' && r <= '9'):
			b.WriteRune(r)
		default:
			b.WriteRune('_')
		}
	}

	return b.String()
}
