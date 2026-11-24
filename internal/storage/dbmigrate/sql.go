package dbmigrate

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql queries/*.sql.tpl
var queryFS embed.FS

var (
	constraintModesSQL              = sqlutil.MustQuery(queryFS, "queries/constraint_modes.sql")
	installationCatalogSQL          = sqlutil.MustQuery(queryFS, "queries/installation_catalog.sql")
	installationLineageSQL          = sqlutil.MustQuery(queryFS, "queries/installation_lineage.sql")
	installedReceiptSQL             = sqlutil.MustQuery(queryFS, "queries/installed_receipt.sql")
	baselineInstallationContractSQL = sqlutil.MustQuery(queryFS, "queries/verify_installation_contract.sql")
	baselineRequiredQueries         = [...]string{
		sqlutil.MustQuery(queryFS, "queries/verify_required_schema.sql"),
		sqlutil.MustQuery(queryFS, "queries/verify_mention_inbox_schema.sql"),
		sqlutil.MustQuery(queryFS, "queries/verify_inbox_metadata.sql"),
	}
	tryMigrationLockSQL           = sqlutil.MustQuery(queryFS, "queries/try_migration_lock.sql")
	setRuntimeRoleSQL             = sqlutil.MustQuery(queryFS, "queries/set_runtime_role.sql")
	setMigrationSearchPathSQL     = sqlutil.MustQuery(queryFS, "queries/set_migration_search_path.sql")
	loadReceiptsSQL               = sqlutil.MustQuery(queryFS, "queries/load_receipts.sql")
	setInstallingEmptyDatabaseSQL = sqlutil.MustQuery(queryFS, "queries/set_installing_empty_database.sql")
	lockSchemaMigrationsSQL       = sqlutil.MustQuery(queryFS, "queries/lock_schema_migrations.sql")
	insertSchemaMigrationSQL      = sqlutil.MustQuery(queryFS, "queries/insert_schema_migration.sql")
	migrationStepTemplateSQL      = sqlutil.MustQuery(queryFS, "queries/migration_step.sql.tpl")
)
