package dbmigrate

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql queries/*.sql.tpl
var queryFS embed.FS

var (
	constraintModesSQL              = pgxdb.MustStatement(queryFS, "queries/constraint_modes.sql")
	installationCatalogSQL          = pgxdb.MustStatement(queryFS, "queries/installation_catalog.sql")
	installationLineageSQL          = pgxdb.MustStatement(queryFS, "queries/installation_lineage.sql")
	installedReceiptSQL             = pgxdb.MustStatement(queryFS, "queries/installed_receipt.sql")
	baselineInstallationContractSQL = pgxdb.MustStatement(queryFS, "queries/verify_installation_contract.sql")
	baselineRequiredQueries         = [...]pgxdb.Statement{
		pgxdb.MustStatement(queryFS, "queries/verify_required_schema.sql"),
		pgxdb.MustStatement(queryFS, "queries/verify_mention_inbox_schema.sql"),
		pgxdb.MustStatement(queryFS, "queries/verify_inbox_metadata.sql"),
	}
	tryMigrationLockSQL           = pgxdb.MustStatement(queryFS, "queries/try_migration_lock.sql")
	setRuntimeRoleSQL             = pgxdb.MustStatement(queryFS, "queries/set_runtime_role.sql")
	setMigrationSearchPathSQL     = pgxdb.MustStatement(queryFS, "queries/set_migration_search_path.sql")
	loadReceiptsSQL               = pgxdb.MustStatement(queryFS, "queries/load_receipts.sql")
	setInstallingEmptyDatabaseSQL = pgxdb.MustStatement(queryFS, "queries/set_installing_empty_database.sql")
	lockSchemaMigrationsSQL       = pgxdb.MustStatement(queryFS, "queries/lock_schema_migrations.sql")
	insertSchemaMigrationSQL      = pgxdb.MustStatement(queryFS, "queries/insert_schema_migration.sql")
	migrationStepTemplateSQL      = sqlutil.MustQuery(queryFS, "queries/migration_step.sql.tpl")
)
