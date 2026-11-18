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

const DSNEnv = "TEST_DATABASE_URL"

const (
	ownerTokenEnv          = "TEST_DATABASE_OWNER_TOKEN"
	allowExternalTestDBEnv = "ALLOW_EXTERNAL_TEST_DB"
)

const SentinelQuery = "SELECT token FROM ci_ephemeral_sentinel LIMIT 1"

//go:embed queries/schema_snapshot.sql
var schemaSnapshotQuery string

type Querier interface {
	Query(ctx context.Context, sql string, args ...any) (pgx.Rows, error)
	QueryRow(ctx context.Context, sql string, args ...any) pgx.Row
}

func RequireDSN(t *testing.T) string {
	t.Helper()

	dsn := strings.TrimSpace(os.Getenv(DSNEnv))
	if dsn == "" {
		t.Skipf("%s not set, skipping integration test", DSNEnv)
	}

	return dsn
}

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

func SchemaSnapshot(ctx context.Context, db Querier) (string, error) {
	rows, err := db.Query(ctx, schemaSnapshotQuery)
	if err != nil {
		return "", fmt.Errorf("schema snapshot: query: %w", err)
	}

	lines, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil {
		return "", fmt.Errorf("schema snapshot: collect rows: %w", err)
	}

	for i, line := range lines {
		if strings.ContainsFunc(line, unicode.IsControl) {
			return "", fmt.Errorf("schema snapshot: row %d: unescaped control character, extend the escape chain in queries/schema_snapshot.sql: %q", i+1, line)
		}
	}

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
