package dbmigrate_test

import (
	"database/sql"
	"fmt"
	"math"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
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
		var col string

		if scanErr := rows.Scan(&col); scanErr != nil {
			t.Fatalf("scan PK column: %v", scanErr)
		}

		got = append(got, col)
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

func TestMemoriesRejectsEmptyIDAtDatabaseLevel(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	for _, id := range []string{"", " \t "} {
		if _, err := db.ExecContext(ctx, `
			INSERT INTO memories (id, scope_key, room_id, user_id)
			VALUES ($1, 'user::u1', 'r1', 'u1')`, id); err == nil {
			t.Fatalf("insert with blank id %q succeeded, want CHECK constraint violation", id)
		}
	}

	var validated bool

	if err := db.QueryRowContext(ctx, `
		SELECT convalidated FROM pg_constraint
		WHERE conname = 'memories_id_not_empty'
		  AND conrelid = 'public.memories'::regclass`).Scan(&validated); err != nil {
		t.Fatalf("read memories_id_not_empty constraint: %v", err)
	}

	if !validated {
		t.Fatal("memories_id_not_empty must be validated after migration")
	}
}

func TestMemoriesRejectsBlankRoomAtDatabaseLevel(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.ExecContext(ctx, `
		INSERT INTO memories (id, scope_key, room_id, user_id)
		VALUES ('m1', 'user::u1', E' \t ', 'u1')`); err == nil {
		t.Fatal("insert with blank room succeeded, want CHECK constraint violation")
	}
}

func TestMemoriesRejectsMismatchedOwnerScopeAtDatabaseLevel(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	invalid := []struct {
		id       string
		scopeKey string
		userID   string
	}{
		{id: "m1", scopeKey: "user::other", userID: "u1"},
		{id: "m2", scopeKey: "", userID: ""},
		{id: "m3", scopeKey: "room::other", userID: ""},
	}
	for _, record := range invalid {
		if _, err := db.ExecContext(ctx, `
			INSERT INTO memories (id, scope_key, room_id, user_id)
			VALUES ($1, $2, 'r1', $3)`, record.id, record.scopeKey, record.userID); err == nil {
			t.Fatalf("insert with owner scope %q and user %q succeeded, want CHECK constraint violation", record.scopeKey, record.userID)
		}
	}

	if _, err := db.ExecContext(ctx, `
		INSERT INTO memories (id, scope_key, room_id, user_id)
		VALUES ('room-scoped', 'room::r1', 'r1', '')`); err != nil {
		t.Fatalf("insert valid room-scoped memory: %v", err)
	}
}

func TestMemoriesRejectsNonArrayTagsAtDatabaseLevel(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.ExecContext(ctx, `
		INSERT INTO memories (id, scope_key, room_id, user_id, tags)
		VALUES ('m1', 'user::u1', 'r1', 'u1', '{"tag":"invalid"}'::jsonb)`); err == nil {
		t.Fatal("insert with non-array tags succeeded, want CHECK constraint violation")
	}
}

func TestMemoriesRejectsInvalidImportanceAtDatabaseLevel(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(ctx, db); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	invalid := []float64{-0.01, 1.01, math.NaN(), math.Inf(1), math.Inf(-1)}
	for i, importance := range invalid {
		if _, err := db.ExecContext(ctx, `
			INSERT INTO memories (id, scope_key, room_id, user_id, importance)
			VALUES ($1, 'user::u1', 'r1', 'u1', $2)`,
			fmt.Sprintf("m%d", i), importance); err == nil {
			t.Fatalf("insert with importance %v succeeded, want CHECK constraint violation", importance)
		}
	}
}

func TestMemoryIntegrityMigrationsUpgradeExistingRowsAndReexecute(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	ctx := t.Context()
	db := dbtest.NewTempDB(t, dsn, t.Name())

	for _, name := range []string{"0007_agent_memory.sql", "0019_memories_id_not_empty.sql"} {
		if _, err := db.ExecContext(ctx, readMigrationSQL(t, name)); err != nil {
			t.Fatalf("execute base migration %s: %v", name, err)
		}
	}

	if _, err := db.ExecContext(ctx, `
		INSERT INTO memories (id, scope_key, room_id, user_id, tags, importance)
		VALUES
			('existing-user', 'user::u1', 'r1', 'u1', '["one"]'::jsonb, 1),
			('existing-room', 'room::r2', 'r2', '', '[]'::jsonb, 0)`); err != nil {
		t.Fatalf("insert valid pre-existing rows: %v", err)
	}

	addSQL := readMigrationSQL(t, "0020_memories_integrity_constraints.sql")
	validateSQL := readMigrationSQL(t, "0021_memories_integrity_constraints_validate.sql")

	if _, err := db.ExecContext(ctx, addSQL); err != nil {
		t.Fatalf("execute 0020 add constraints: %v", err)
	}

	if got := countMemoryIntegrityConstraints(t, db, false); got != 5 {
		t.Fatalf("unvalidated memory integrity constraints after 0020 = %d, want 5", got)
	}

	if _, err := db.ExecContext(ctx, validateSQL); err != nil {
		t.Fatalf("execute 0021 validate constraints: %v", err)
	}

	if got := countMemoryIntegrityConstraints(t, db, true); got != 5 {
		t.Fatalf("validated memory integrity constraints after 0021 = %d, want 5", got)
	}

	for _, migration := range []struct {
		name string
		sql  string
	}{
		{name: "0020", sql: addSQL},
		{name: "0021", sql: validateSQL},
	} {
		if _, err := db.ExecContext(ctx, migration.sql); err != nil {
			t.Fatalf("direct re-execute %s: %v", migration.name, err)
		}
	}

	var rowCount int

	if err := db.QueryRowContext(ctx, `SELECT count(*) FROM memories`).Scan(&rowCount); err != nil {
		t.Fatalf("count upgraded memories: %v", err)
	}

	if rowCount != 2 {
		t.Fatalf("upgraded memories count = %d, want 2", rowCount)
	}
}

func TestVerifyRequiredSchemaRejectsMissingOrUnvalidatedMemoryConstraints(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	constraintDDLs := map[string][2]string{
		"memories_id_not_blank": {
			"ALTER TABLE memories DROP CONSTRAINT memories_id_not_blank",
			"ALTER TABLE memories ADD CONSTRAINT memories_id_not_blank CHECK (true) NOT VALID",
		},
		"memories_room_not_blank": {
			"ALTER TABLE memories DROP CONSTRAINT memories_room_not_blank",
			"ALTER TABLE memories ADD CONSTRAINT memories_room_not_blank CHECK (true) NOT VALID",
		},
		"memories_owner_scope_consistent": {
			"ALTER TABLE memories DROP CONSTRAINT memories_owner_scope_consistent",
			"ALTER TABLE memories ADD CONSTRAINT memories_owner_scope_consistent CHECK (true) NOT VALID",
		},
		"memories_tags_json_array": {
			"ALTER TABLE memories DROP CONSTRAINT memories_tags_json_array",
			"ALTER TABLE memories ADD CONSTRAINT memories_tags_json_array CHECK (true) NOT VALID",
		},
		"memories_importance_range": {
			"ALTER TABLE memories DROP CONSTRAINT memories_importance_range",
			"ALTER TABLE memories ADD CONSTRAINT memories_importance_range CHECK (true) NOT VALID",
		},
	}

	for constraint, ddl := range constraintDDLs {
		t.Run(constraint, func(t *testing.T) {
			ctx := t.Context()
			db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

			if err := dbmigrate.Apply(ctx, db); err != nil {
				t.Fatalf("Apply() error = %v", err)
			}

			pool := newTempPool(t, tempDSN)

			if _, err := db.ExecContext(ctx, ddl[0]); err != nil {
				t.Fatalf("drop constraint %s: %v", constraint, err)
			}

			assertMemoryConstraintVerificationFails(t, db, pool, constraint, "missing")

			if _, err := db.ExecContext(ctx, ddl[1]); err != nil {
				t.Fatalf("add unvalidated constraint %s: %v", constraint, err)
			}

			assertMemoryConstraintVerificationFails(t, db, pool, constraint, "unvalidated")
		})
	}
}

func assertMemoryConstraintVerificationFails(
	t *testing.T,
	db *sql.DB,
	pool *pgxpool.Pool,
	constraint string,
	state string,
) {
	t.Helper()

	verifiers := []struct {
		name string
		run  func() error
	}{
		{name: "database/sql", run: func() error { return dbmigrate.VerifyRequiredSchema(t.Context(), db) }},
		{name: "pgx", run: func() error { return dbmigrate.VerifyRequiredSchemaPGX(t.Context(), pool) }},
	}

	for _, verifier := range verifiers {
		err := verifier.run()
		if err == nil {
			t.Fatalf("%s verifier accepted %s constraint %s", verifier.name, state, constraint)
		}

		if !strings.Contains(err.Error(), constraint) {
			t.Fatalf("%s verifier error = %v, want constraint %s", verifier.name, err, constraint)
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

func countMemoryIntegrityConstraints(t *testing.T, db *sql.DB, validated bool) int {
	t.Helper()

	var count int

	if err := db.QueryRowContext(t.Context(), `
		SELECT count(*)
		FROM pg_constraint
		WHERE conrelid = 'public.memories'::regclass
		  AND conname = ANY($1)
		  AND convalidated = $2`, []string{
		"memories_id_not_blank",
		"memories_room_not_blank",
		"memories_owner_scope_consistent",
		"memories_tags_json_array",
		"memories_importance_range",
	}, validated).Scan(&count); err != nil {
		t.Fatalf("count memory integrity constraints: %v", err)
	}

	return count
}
