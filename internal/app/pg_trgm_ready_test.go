package app

import (
	"context"
	"net/url"
	"os"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func TestPGTrgmDependencyCheckReportsProblemWhenPoolNil(t *testing.T) {
	t.Parallel()

	snap := runtimekit.EvaluateDependencyStatus(t.Context(), newPGTrgmDependencyCheck(nil))
	if len(snap.Problems) != 1 || snap.Problems[0] != "pg_trgm" {
		t.Fatalf("Problems = %#v, want [pg_trgm]", snap.Problems)
	}
}

func TestPGTrgmDependencyCheckDiscriminatesExtensionPresence(t *testing.T) {
	dsn := strings.TrimSpace(os.Getenv("TEST_DATABASE_URL"))
	if dsn == "" {
		t.Skip("TEST_DATABASE_URL not set, skipping integration test")
	}

	ctx := t.Context()

	adminPool, err := pgxpool.New(ctx, dsn)
	if err != nil {
		t.Fatalf("admin pool: %v", err)
	}

	t.Cleanup(adminPool.Close)

	var ownershipToken string

	ownershipErr := adminPool.QueryRow(ctx, dbtest.SentinelQuery).Scan(&ownershipToken)
	dbtest.RequireOwnedAdmin(t, ownershipToken, ownershipErr)

	dbName := dbtest.UniqueDatabaseName(t, "pgtrgm_check")
	if _, createErr := adminPool.Exec(ctx, "CREATE DATABASE "+dbName); createErr != nil {
		t.Fatalf("create db: %v", createErr)
	}

	t.Cleanup(func() {
		_, _ = adminPool.Exec(context.WithoutCancel(ctx), "DROP DATABASE IF EXISTS "+dbName+" WITH (FORCE)")
	})

	u, err := url.Parse(dsn)
	if err != nil {
		t.Fatalf("parse dsn: %v", err)
	}

	u.Path = "/" + dbName

	pool, err := pgxpool.New(ctx, u.String())
	if err != nil {
		t.Fatalf("target pool: %v", err)
	}

	t.Cleanup(pool.Close)

	check := newPGTrgmDependencyCheck(pool)

	absent := runtimekit.EvaluateDependencyStatus(ctx, check)
	if len(absent.Problems) != 1 || absent.Problems[0] != "pg_trgm" {
		t.Fatalf("without pg_trgm, Problems = %#v, want [pg_trgm]", absent.Problems)
	}

	if _, err := pool.Exec(ctx, "CREATE EXTENSION IF NOT EXISTS pg_trgm"); err != nil {
		t.Fatalf("create pg_trgm: %v", err)
	}

	present := runtimekit.EvaluateDependencyStatus(ctx, check)
	if len(present.Problems) != 0 {
		t.Fatalf("with pg_trgm present, Problems = %#v, want none", present.Problems)
	}
}
