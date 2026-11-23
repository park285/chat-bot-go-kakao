package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaRejectsDivergentWebhookInboxResolutionContract(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	cases := []struct {
		name, ddl, want string
	}{
		{
			name: "column type",
			ddl:  "ALTER TABLE chatbot_webhook_inbox_metadata ALTER COLUMN resolved_at TYPE timestamp",
			want: "chatbot_webhook_inbox_metadata.resolved_at",
		},
		{
			name: "column default",
			ddl:  "ALTER TABLE chatbot_webhook_inbox_metadata ALTER COLUMN resolved_by SET DEFAULT 'kapu'",
			want: "chatbot_webhook_inbox_metadata.resolved_by",
		},
		{
			name: "column nullability",
			ddl:  "ALTER TABLE chatbot_webhook_inbox_metadata ALTER COLUMN resolution_disposition SET NOT NULL",
			want: "chatbot_webhook_inbox_metadata.resolution_disposition",
		},
		{
			name: "constraint missing",
			ddl:  "ALTER TABLE chatbot_webhook_inbox_metadata DROP CONSTRAINT chatbot_inbox_resolution_consistent",
			want: "chatbot_inbox_resolution_consistent",
		},
		{
			name: "constraint shape",
			ddl: `ALTER TABLE chatbot_webhook_inbox_metadata DROP CONSTRAINT chatbot_inbox_resolution_consistent;
				ALTER TABLE chatbot_webhook_inbox_metadata ADD CONSTRAINT chatbot_inbox_resolution_consistent CHECK (true)`,
			want: "chatbot_inbox_resolution_consistent",
		},
		{
			name: "null unsafe constraint",
			ddl: `ALTER TABLE chatbot_webhook_inbox_metadata DROP CONSTRAINT chatbot_inbox_resolution_consistent;
				ALTER TABLE chatbot_webhook_inbox_metadata ADD CONSTRAINT chatbot_inbox_resolution_consistent CHECK (
					(resolved_at IS NULL AND resolved_by IS NULL AND resolution_disposition IS NULL)
					OR (resolved_at IS NOT NULL
						AND resolved_by = btrim(resolved_by, E' \t\n\r\f\013')
						AND length(resolved_by) > 0 AND length(resolved_by) <= 128
						AND resolution_disposition = 'closed_without_replay')
				)`,
			want: "chatbot_inbox_resolution_consistent",
		},
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			db, pool := newTempDBAndPool(t, dsn)
			if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
				t.Fatal(err)
			}

			if _, err := db.Exec(t.Context(), test.ddl); err != nil {
				t.Fatalf("mutate resolution contract: %v", err)
			}

			err := dbmigrate.VerifyBaselineSchemaForTest(t.Context(), pool)
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() = %v, want %s", err, test.want)
			}
		})
	}
}
