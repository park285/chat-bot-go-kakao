package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestNicknameProjectionEventsPKIncludesUserID(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	rows, err := db.QueryContext(ctx, `
		SELECT kcu.column_name
		FROM information_schema.table_constraints AS tc
		JOIN information_schema.key_column_usage AS kcu
		  ON kcu.constraint_name = tc.constraint_name
		 AND kcu.table_schema = tc.table_schema
		WHERE tc.table_schema = 'public'
		  AND tc.table_name = 'nickname_projection_events'
		  AND tc.constraint_type = 'PRIMARY KEY'
		ORDER BY kcu.ordinal_position`)
	if err != nil {
		t.Fatalf("query PK columns: %v", err)
	}

	defer func() { _ = rows.Close() }()

	var got []string

	for rows.Next() {
		var column string

		if scanErr := rows.Scan(&column); scanErr != nil {
			t.Fatalf("scan PK column: %v", scanErr)
		}

		got = append(got, column)
	}

	if rows.Err() != nil {
		t.Fatalf("iterate PK columns: %v", rows.Err())
	}

	want := []string{"room_id", "user_id", "source_log_id"}
	if len(got) != len(want) {
		t.Fatalf("PK columns = %v, want %v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("PK columns = %v, want %v", got, want)
		}
	}
}

func readMigrationSQL(t *testing.T, name string) string {
	t.Helper()

	raw, err := migrations.FS.ReadFile(name)
	if err != nil {
		t.Fatalf("read migration %s: %v", name, err)
	}

	return string(raw)
}
