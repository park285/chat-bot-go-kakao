package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
)

func TestVerifyRequiredSchemaDetectsDroppedLoadBearingColumns(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()

	cases := []struct {
		name string
		drop string
		want string
	}{
		{
			name: "session_metadata.thread_id",
			drop: "ALTER TABLE session_metadata DROP COLUMN thread_id",
			want: "session_metadata.thread_id",
		},
		{
			name: "memories.scope_key",
			drop: "ALTER TABLE memories DROP COLUMN scope_key",
			want: "memories.scope_key",
		},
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
