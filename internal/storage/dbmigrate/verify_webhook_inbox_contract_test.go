package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

func TestVerifyRequiredSchemaRejectsDivergentWebhookInboxContract(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	cases := []struct {
		name string
		ddl  []string
		want string
	}{
		{
			name: "status default",
			ddl:  []string{"ALTER TABLE webhook_inbox ALTER COLUMN status DROP DEFAULT"},
			want: "webhook_inbox.status",
		},
		{
			name: "status constraint shape",
			ddl: []string{
				"ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_status_valid",
				"ALTER TABLE webhook_inbox ADD CONSTRAINT webhook_inbox_status_valid CHECK (true)",
			},
			want: "webhook_inbox_status_valid",
		},
		{
			name: "payload constraint shape",
			ddl: []string{
				"ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_payload_object",
				"ALTER TABLE webhook_inbox ADD CONSTRAINT webhook_inbox_payload_object CHECK (true)",
			},
			want: "webhook_inbox_payload_object",
		},
		{
			name: "message id uniqueness",
			ddl:  []string{"ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_message_id_unique"},
			want: "webhook_inbox_message_id_unique",
		},
		{
			name: "claim index shape",
			ddl: []string{
				"DROP INDEX idx_webhook_inbox_claim",
				"CREATE INDEX idx_webhook_inbox_claim ON webhook_inbox (id)",
			},
			want: "idx_webhook_inbox_claim",
		},
		{
			name: "terminal retention index shape",
			ddl: []string{
				"DROP INDEX idx_webhook_inbox_terminal_retention",
				"CREATE INDEX idx_webhook_inbox_terminal_retention ON webhook_inbox (id)",
			},
			want: "idx_webhook_inbox_terminal_retention",
		},
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			ctx := t.Context()
			db := dbtest.NewTempDB(t, dsn, t.Name())

			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			for _, ddl := range test.ddl {
				if _, err := db.ExecContext(ctx, ddl); err != nil {
					t.Fatalf("mutate webhook inbox contract: %v", err)
				}
			}

			err := dbmigrate.VerifyRequiredSchema(ctx, db)
			if err == nil {
				t.Fatal("VerifyRequiredSchema() error = nil, want divergent contract failure")
			}

			if !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want %s", err, test.want)
			}
		})
	}
}

func TestVerifyRequiredSchemaRejectsDivergentWebhookInboxOrderingPartitionConstraint(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	for _, ddl := range []string{
		"ALTER TABLE webhook_inbox DROP CONSTRAINT webhook_inbox_ordering_partition_not_blank",
		"ALTER TABLE webhook_inbox ADD CONSTRAINT webhook_inbox_ordering_partition_not_blank CHECK (true)",
	} {
		if _, err := db.ExecContext(ctx, ddl); err != nil {
			t.Fatalf("mutate webhook inbox ordering partition constraint: %v", err)
		}
	}

	err := dbmigrate.VerifyRequiredSchema(ctx, db)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want divergent ordering partition constraint failure")
	}

	if !strings.Contains(err.Error(), "webhook_inbox_ordering_partition_not_blank") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want ordering partition constraint", err)
	}
}
