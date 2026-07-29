package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaDetectsDroppedLoadBearingColumns(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	cases := []struct {
		name string
		drop string
		want string
	}{
		{name: "session_metadata.thread_id", drop: "ALTER TABLE session_metadata DROP COLUMN thread_id CASCADE", want: "session_metadata.thread_id"},
		{name: "session_thread_bindings.binding_kind", drop: "ALTER TABLE session_thread_bindings DROP COLUMN binding_kind CASCADE", want: "session_thread_bindings"},
		{name: "webhook_inbox.completed_at", drop: "ALTER TABLE webhook_inbox DROP COLUMN completed_at", want: "webhook_inbox.completed_at"},
		{name: "webhook_inbox.last_error", drop: "ALTER TABLE webhook_inbox DROP COLUMN last_error", want: "webhook_inbox.last_error"},
		{name: "webhook_inbox.ordering_partition", drop: "ALTER TABLE webhook_inbox DROP COLUMN ordering_partition", want: "webhook_inbox.ordering_partition"},
		{name: "webhook_inbox.updated_at", drop: "ALTER TABLE webhook_inbox DROP COLUMN updated_at", want: "webhook_inbox.updated_at"},
		{name: "user_preferences.thread_replies_enabled", drop: "ALTER TABLE user_preferences DROP COLUMN thread_replies_enabled", want: "user_preferences.thread_replies_enabled"},
		{name: "user_preferences.persona_id", drop: "ALTER TABLE user_preferences DROP COLUMN persona_id", want: "user_preferences.persona_id"},
		{name: "ai_usage_ledger.token_count", drop: "ALTER TABLE ai_usage_ledger DROP COLUMN token_count", want: "ai_usage_ledger.token_count"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			db := dbtest.NewTempDB(t, dsn, t.Name())
			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if _, err := db.ExecContext(ctx, tc.drop); err != nil {
				t.Fatalf("drop column: %v", err)
			}

			err := dbmigrate.VerifyRequiredSchema(ctx, db)
			if err == nil {
				t.Fatalf("VerifyRequiredSchema() = nil, want missing column failure for %s", tc.want)
			}

			if !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want mention of %s", err, tc.want)
			}
		})
	}
}
