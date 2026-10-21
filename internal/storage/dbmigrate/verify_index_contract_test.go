package dbmigrate_test

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

// Release B의 DROP이 기동 검증을 깨지 않도록, verifier가 퇴역 예정 객체를 요구하지 않는지 확인한다.
func TestVerifyRequiredSchemaToleratesRetiredObjects(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	var retiredIndex *string

	if err := db.QueryRow(t.Context(), "SELECT to_regclass('public.idx_mention_digest_claims_active_return')::text").Scan(&retiredIndex); err != nil || retiredIndex != nil {
		t.Fatalf("retired index remains after migrations: %v, %v", retiredIndex, err)
	}

	for _, ddl := range []string{
		"DROP INDEX idx_question_reply_outbox_retention",
		"DROP TABLE chatbotgo_observed_rooms",
	} {
		if _, err := db.Exec(t.Context(), ddl); err != nil {
			t.Fatalf("%s: %v", ddl, err)
		}
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() without retired objects error = %v", err)
	}
}

// 공용 expected_indexes 목록으로 옮긴 인덱스가 누락·형태 불일치 시 기존 진단 이름으로 보고되는지 확인한다.
func TestVerifyRequiredSchemaReportsIndexContractByName(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	_, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	cases := []struct {
		name string
		ddl  []string
		want string
	}{
		{name: "ai usage user date missing", ddl: []string{"DROP INDEX idx_ai_usage_ledger_user_date"}, want: "index public.idx_ai_usage_ledger_user_date valid contract"},
		{name: "ai usage retention missing", ddl: []string{"DROP INDEX idx_ai_usage_ledger_retention"}, want: "index public.idx_ai_usage_ledger_retention valid contract"},
		{name: "outbox terminal retention missing", ddl: []string{"DROP INDEX idx_question_reply_outbox_terminal_retention"}, want: "index public.idx_question_reply_outbox_terminal_retention valid contract"},
		{name: "outbox active retention missing", ddl: []string{"DROP INDEX idx_question_reply_outbox_active_retention"}, want: "index public.idx_question_reply_outbox_active_retention valid contract"},
		{name: "tombstone retention missing", ddl: []string{"DROP INDEX idx_session_deletion_tombstones_retention"}, want: "index public.idx_session_deletion_tombstones_retention valid contract"},
		{name: "turn application session missing", ddl: []string{"DROP INDEX idx_session_turn_applications_session_id"}, want: "index public.idx_session_turn_applications_session_id valid contract"},
		{name: "turn application retention missing", ddl: []string{"DROP INDEX idx_session_turn_applications_retention"}, want: "index public.idx_session_turn_applications_retention valid contract"},
		{name: "inbox lease missing", ddl: []string{"DROP INDEX idx_iris_webhook_inbox_lease"}, want: "index public.idx_iris_webhook_inbox_lease valid contract"},
		{name: "admin observations period missing", ddl: []string{"DROP INDEX idx_admin_ai_observations_started"}, want: "index admin_ai_observations period contract"},
		{
			name: "ai usage user date without include",
			ddl: []string{
				"DROP INDEX idx_ai_usage_ledger_user_date",
				"CREATE INDEX idx_ai_usage_ledger_user_date ON ai_usage_ledger (user_id, used_date)",
			},
			want: "index public.idx_ai_usage_ledger_user_date valid contract",
		},
		{
			name: "outbox terminal retention without predicate",
			ddl: []string{
				"DROP INDEX idx_question_reply_outbox_terminal_retention",
				"CREATE INDEX idx_question_reply_outbox_terminal_retention ON question_reply_outbox (terminal_at, canonical_message_id)",
			},
			want: "index public.idx_question_reply_outbox_terminal_retention valid contract",
		},
		{
			name: "outbox active retention without state predicate",
			ddl: []string{
				"DROP INDEX idx_question_reply_outbox_active_retention",
				"CREATE INDEX idx_question_reply_outbox_active_retention ON question_reply_outbox (created_at, canonical_message_id)",
			},
			want: "index public.idx_question_reply_outbox_active_retention valid contract",
		},
		{
			name: "index on another table",
			ddl: []string{
				"DROP INDEX idx_session_turn_applications_session_id",
				"CREATE INDEX idx_session_turn_applications_session_id ON session_metadata (session_id)",
			},
			want: "index public.idx_session_turn_applications_session_id valid contract",
		},
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			err := verifyAfterRolledBackDDL(t.Context(), pool, test.ddl)
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want %q", err, test.want)
			}
		})
	}

	if err := dbmigrate.VerifyRequiredSchema(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() after rolled back mutations error = %v", err)
	}
}

// verifyAfterRolledBackDDL은 스키마 변형과 검증을 한 transaction 안에서 수행한 뒤 되돌린다.
func verifyAfterRolledBackDDL(ctx context.Context, pool *pgxpool.Pool, ddl []string) (verifyErr error) {
	tx, err := pool.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin schema mutation: %w", err)
	}

	defer func() {
		if rollbackErr := pgxdb.Rollback(ctx, tx); rollbackErr != nil {
			verifyErr = errors.Join(verifyErr, fmt.Errorf("rollback schema mutation: %w", rollbackErr))
		}
	}()

	for _, statement := range ddl {
		if _, execErr := tx.Exec(ctx, statement); execErr != nil {
			return fmt.Errorf("mutate schema %q: %w", statement, execErr)
		}
	}

	if err := dbmigrate.VerifyRequiredSchema(ctx, tx); err != nil {
		return fmt.Errorf("verify mutated schema: %w", err)
	}

	return nil
}
