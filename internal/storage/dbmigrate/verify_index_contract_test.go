package dbmigrate_test

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/postgres/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaToleratesRetiredObjects(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	for _, retired := range []string{
		"public.idx_mention_digest_claims_active_return",
		"public.idx_question_reply_outbox_retention",
		"public.chatbotgo_observed_rooms",
	} {
		var remaining *string

		if err := db.QueryRow(t.Context(), "SELECT to_regclass($1)::text", retired).Scan(&remaining); err != nil || remaining != nil {
			t.Fatalf("retired object %s remains after migrations: %v, %v", retired, remaining, err)
		}
	}

	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() without retired objects error = %v", err)
	}
}

type indexContractMutation struct {
	name string
	ddl  []string
	want string
}

func TestVerifyRequiredSchemaReportsIndexContractByName(t *testing.T) {
	checkIndexContracts(t, []indexContractMutation{
		{name: "ai usage user date missing", ddl: []string{"DROP INDEX idx_ai_usage_ledger_user_date"}, want: "index public.idx_ai_usage_ledger_user_date valid contract"},
		{name: "ai usage retention missing", ddl: []string{"DROP INDEX idx_ai_usage_ledger_retention"}, want: "index public.idx_ai_usage_ledger_retention valid contract"},
		{name: "outbox terminal retention missing", ddl: []string{"DROP INDEX idx_question_reply_outbox_terminal_retention"}, want: "index public.idx_question_reply_outbox_terminal_retention valid contract"},
		{name: "outbox active retention missing", ddl: []string{"DROP INDEX idx_question_reply_outbox_active_retention"}, want: "index public.idx_question_reply_outbox_active_retention valid contract"},
		{name: "tombstone retention missing", ddl: []string{"DROP INDEX idx_session_deletion_tombstones_retention"}, want: "index public.idx_session_deletion_tombstones_retention valid contract"},
		{name: "turn application session missing", ddl: []string{"DROP INDEX idx_session_turn_applications_session_id"}, want: "index public.idx_session_turn_applications_session_id valid contract"},
		{name: "turn application retention missing", ddl: []string{"DROP INDEX idx_session_turn_applications_retention"}, want: "index public.idx_session_turn_applications_retention valid contract"},
		{name: "inbox lease missing", ddl: []string{"DROP INDEX idx_iris_webhook_inbox_lease"}, want: "index public.idx_iris_webhook_inbox_lease valid contract"},
		{name: "inbox head by id missing", ddl: []string{"DROP INDEX IF EXISTS idx_iris_webhook_inbox_head_by_id"}, want: "index public.idx_iris_webhook_inbox_head_by_id valid contract"},
		{
			name: "inbox head by id ordered by creation time",
			ddl: []string{
				"DROP INDEX IF EXISTS idx_iris_webhook_inbox_head_by_id",
				"CREATE INDEX idx_iris_webhook_inbox_head_by_id ON iris_webhook_inbox (scope, ordering_key, created_at, id) WHERE status IN ('pending', 'processing')",
			},
			want: "index public.idx_iris_webhook_inbox_head_by_id valid contract",
		},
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
	})
}

func checkIndexContracts(t *testing.T, cases []indexContractMutation) {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	_, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			err := verifyAfterRolledBackDDL(t.Context(), pool, test.ddl)
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want %q", err, test.want)
			}
		})
	}

	if err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool); err != nil {
		t.Fatalf("VerifyRequiredSchema() after rolled back mutations error = %v", err)
	}
}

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

	if err := dbmigrate.VerifyBaselineSchemaForTest(ctx, tx); err != nil {
		return fmt.Errorf("verify mutated schema: %w", err)
	}

	return nil
}
