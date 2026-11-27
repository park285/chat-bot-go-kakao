package scripts

import (
	"os"
	"path/filepath"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb/pgimport"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const settleFreshCutoverSQL = `UPDATE public.chatbot_valkey_cutover SET disposition = 'fresh', imported_at = clock_timestamp(), counts = '{}'
WHERE singleton RETURNING target_id::text`

func TestRuntimeRoleImportsMigratedStateIntoSQLite(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	migratorRole := dbtest.UniqueDatabaseName(t, "chatbot_migrator_test")
	runtimeRole := dbtest.UniqueDatabaseName(t, "chatbot_runtime_test")
	exporterRole := dbtest.UniqueDatabaseName(t, "chatbot_exporter_test")
	credential := dbtest.UniqueDatabaseName(t, "chatbot_role_credential")

	t.Cleanup(func() { cleanupDatabaseRoles(t, dsn, []string{runtimeRole, migratorRole, exporterRole}) })

	admin, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())
	ctx := t.Context()

	if output, err := runDatabaseRoleInitScript(t, tempDSN, runtimeRole, migratorRole, exporterRole, credential); err != nil {
		t.Fatalf("apply database role init script: %v\n%s", err, output)
	}

	migratorPool := openRolePool(t, tempDSN, migratorRole, credential)
	if err := dbmigrate.Apply(ctx, migratorPool, runtimeRole); err != nil {
		t.Fatalf("migrate as migrator: %v", err)
	}

	seed, readErr := os.ReadFile(filepath.Join(repoRoot(t), "internal", "storage", "statedb", "pgimport", "testdata", "seed.sql"))
	if readErr != nil {
		t.Fatal(readErr)
	}

	if _, seedErr := migratorPool.Exec(ctx, string(seed)); seedErr != nil {
		t.Fatalf("seed as migrator: %v", seedErr)
	}

	var targetID string

	if settleErr := admin.QueryRow(ctx, settleFreshCutoverSQL).Scan(&targetID); settleErr != nil {
		t.Fatalf("settle cutover receipt: %v", settleErr)
	}

	state := statedbtest.Open(t)

	result, err := pgimport.Import(ctx, openRolePool(t, tempDSN, runtimeRole, credential), state, targetID)
	if err != nil {
		t.Fatalf("Import() as runtime role error = %v", err)
	}

	if result.SourceTargetID != targetID || len(result.Rows) == 0 {
		t.Fatalf("Import() = %+v, want rows from target %s", result, targetID)
	}

	if origin, err := statedb.ReadOrigin(ctx, state); err != nil || origin.Disposition != "imported" {
		t.Fatalf("ReadOrigin() = %+v, %v, want imported", origin, err)
	}
}
