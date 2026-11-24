package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaDetectsDroppedLoadBearingColumns(t *testing.T) {
	dsn := dbtest.RequireDSN(t)

	cases := []struct {
		name string
		drop string
		want string
	}{
		{name: "session_metadata.thread_id", drop: "ALTER TABLE session_metadata DROP COLUMN thread_id CASCADE", want: "session_metadata.thread_id"},
		{name: "session_thread_bindings.binding_kind", drop: "ALTER TABLE session_thread_bindings DROP COLUMN binding_kind CASCADE", want: "session_thread_bindings"},
		{name: "iris_webhook_inbox.terminal_at", drop: "ALTER TABLE iris_webhook_inbox DROP COLUMN terminal_at", want: "iris_webhook_inbox.terminal_at"},
		{name: "chatbot_webhook_inbox_metadata.last_error", drop: "ALTER TABLE chatbot_webhook_inbox_metadata DROP COLUMN last_error", want: "chatbot_webhook_inbox_metadata.last_error"},
		{name: "iris_webhook_inbox.ordering_key", drop: "ALTER TABLE iris_webhook_inbox DROP COLUMN ordering_key", want: "iris_webhook_inbox.ordering_key"},
		{name: "iris_webhook_inbox.updated_at", drop: "ALTER TABLE iris_webhook_inbox DROP COLUMN updated_at", want: "iris_webhook_inbox.updated_at"},
		{name: "user_preferences.thread_replies_enabled", drop: "ALTER TABLE user_preferences DROP COLUMN thread_replies_enabled", want: "user_preferences.thread_replies_enabled"},
		{name: "user_preferences.persona_id", drop: "ALTER TABLE user_preferences DROP COLUMN persona_id", want: "user_preferences.persona_id"},
		{name: "ai_usage_ledger.token_count", drop: "ALTER TABLE ai_usage_ledger DROP COLUMN token_count", want: "ai_usage_ledger.token_count"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			ctx := t.Context()
			db, pool := newTempDBAndPool(t, dsn)

			if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			if _, err := db.Exec(ctx, tc.drop); err != nil {
				t.Fatalf("drop column: %v", err)
			}

			err := dbmigrate.VerifyBaselineSchemaForTest(ctx, pool)
			if err == nil {
				t.Fatalf("VerifyRequiredSchema() = nil, want missing column failure for %s", tc.want)
			}

			if !strings.Contains(err.Error(), tc.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want mention of %s", err, tc.want)
			}
		})
	}
}
