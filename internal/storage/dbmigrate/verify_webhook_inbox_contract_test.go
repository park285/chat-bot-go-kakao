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
			ddl:  []string{"ALTER TABLE iris_webhook_inbox ALTER COLUMN status DROP DEFAULT"},
			want: "iris_webhook_inbox.status",
		},
		{
			name: "status constraint shape",
			ddl: []string{
				"ALTER TABLE iris_webhook_inbox DROP CONSTRAINT chk_iris_webhook_inbox_status",
				"ALTER TABLE iris_webhook_inbox ADD CONSTRAINT chk_iris_webhook_inbox_status CHECK (true)",
			},
			want: "chk_iris_webhook_inbox_status",
		},
		{
			name: "payload constraint shape",
			ddl: []string{
				"ALTER TABLE iris_webhook_inbox DROP CONSTRAINT chk_iris_webhook_inbox_payload",
				"ALTER TABLE iris_webhook_inbox ADD CONSTRAINT chk_iris_webhook_inbox_payload CHECK (true)",
			},
			want: "chk_iris_webhook_inbox_payload",
		},
		{
			name: "message id uniqueness",
			ddl:  []string{"ALTER TABLE iris_webhook_inbox DROP CONSTRAINT uq_iris_webhook_inbox_identity"},
			want: "uq_iris_webhook_inbox_identity",
		},
		{
			name: "claim index shape",
			ddl: []string{
				"DROP INDEX idx_iris_webhook_inbox_claim",
				"CREATE INDEX idx_iris_webhook_inbox_claim ON iris_webhook_inbox (id)",
			},
			want: "idx_iris_webhook_inbox_claim",
		},
		{
			name: "terminal retention index shape",
			ddl: []string{
				"DROP INDEX idx_iris_webhook_inbox_prune",
				"CREATE INDEX idx_iris_webhook_inbox_prune ON iris_webhook_inbox (id)",
			},
			want: "idx_iris_webhook_inbox_prune",
		},
	}

	for _, test := range cases {
		t.Run(test.name, func(t *testing.T) {
			ctx := t.Context()
			db, pool := newTempDBAndPool(t, dsn)

			if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			for _, ddl := range test.ddl {
				if _, err := db.Exec(ctx, ddl); err != nil {
					t.Fatalf("mutate webhook inbox contract: %v", err)
				}
			}

			err := dbmigrate.VerifyBaselineSchemaForTest(ctx, pool)
			if err == nil {
				t.Fatal("VerifyRequiredSchema() error = nil, want divergent contract failure")
			}

			if !strings.Contains(err.Error(), test.want) {
				t.Fatalf("VerifyRequiredSchema() error = %v, want %s", err, test.want)
			}
		})
	}
}

func TestVerifyRequiredSchemaRejectsDivergentWebhookInboxOrderingKeyConstraint(t *testing.T) {
	t.Parallel()

	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db, pool := newTempDBAndPool(t, dsn)

	if err := dbmigrate.Apply(ctx, pool, pool.Config().ConnConfig.User); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	for _, ddl := range []string{
		"ALTER TABLE iris_webhook_inbox DROP CONSTRAINT chk_iris_webhook_inbox_ordering_key",
		"ALTER TABLE iris_webhook_inbox ADD CONSTRAINT chk_iris_webhook_inbox_ordering_key CHECK (true)",
	} {
		if _, err := db.Exec(ctx, ddl); err != nil {
			t.Fatalf("mutate webhook inbox ordering key constraint: %v", err)
		}
	}

	err := dbmigrate.VerifyBaselineSchemaForTest(ctx, pool)
	if err == nil {
		t.Fatal("VerifyRequiredSchema() error = nil, want divergent ordering key constraint failure")
	}

	if !strings.Contains(err.Error(), "chk_iris_webhook_inbox_ordering_key") {
		t.Fatalf("VerifyRequiredSchema() error = %v, want ordering key constraint", err)
	}
}
