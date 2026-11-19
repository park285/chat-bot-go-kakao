package dbmigrate

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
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
)
