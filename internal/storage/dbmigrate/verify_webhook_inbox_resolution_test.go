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
			ddl:  "ALTER TABLE webhook_inbox ALTER COLUMN resolved_at TYPE timestamp",
			want: "webhook_inbox.resolved_at",
		},
		{
			name: "column default",
			ddl:  "ALTER TABLE webhook_inbox ALTER COLUMN resolved_by SET DEFAULT 'kapu'",
			want: "webhook_inbox.resolved_by",
		},
		{
			name: "column nullability",
			ddl:  "ALTER TABLE webhook_inbox ALTER COLUMN resolution_disposition SET NOT NULL",
			want: "webhook_inbox.resolution_disposition",
		},
		{
			name: "constraint missing",
			ddl:  "ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_resolution_consistent",
			want: "webhook_inbox_resolution_consistent",
		},
		{
			name: "constraint shape",
			ddl: `ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_resolution_consistent;
				ALTER TABLE webhook_inbox ADD CONSTRAINT webhook_inbox_resolution_consistent CHECK (true)`,
			want: "webhook_inbox_resolution_consistent",
		},
		{
			name: "null unsafe constraint",
			ddl: `ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_resolution_consistent;
				ALTER TABLE webhook_inbox ADD CONSTRAINT webhook_inbox_resolution_consistent CHECK (
					(resolved_at IS NULL AND resolved_by IS NULL AND resolution_disposition IS NULL)
					OR (status = 'dead' AND resolved_at IS NOT NULL
						AND resolved_by = btrim(resolved_by, E' \t\n\r\f\013')
						AND length(resolved_by) > 0 AND length(resolved_by) <= 128
						AND resolution_disposition = 'closed_without_replay')
				)`,
			want: "webhook_inbox_resolution_consistent",
		},
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			db, pool := newTempDBAndPool(t, dsn)
			if err := dbmigrate.Apply(t.Context(), pool); err != nil {
				t.Fatal(err)
			}

			if _, err := db.Exec(t.Context(), test.ddl); err != nil {
				t.Fatalf("mutate resolution contract: %v", err)
			}

			err := dbmigrate.VerifyRequiredSchema(t.Context(), pool)
			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() = %v, want %s", err, test.want)
			}
		})
	}
}
