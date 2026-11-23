package observed

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	verifyObservedImportSQL = sqlutil.MustQuery(queryFS, "queries/verify_observed_import.sql")
	observedRecordExistsSQL = sqlutil.MustQuery(queryFS, "queries/observed_record_exists.sql")
	lockObservedStateSQL    = sqlutil.MustQuery(queryFS, "queries/lock_observed_state.sql")
	insertObservedSQL       = sqlutil.MustQuery(queryFS, "queries/insert_observed.sql")
	trimObservedSourcesSQL  = sqlutil.MustQuery(queryFS, "queries/trim_observed_sources.sql")
	getObservedSourcesSQL   = sqlutil.MustQuery(queryFS, "queries/get_observed_sources.sql")
	pruneObservedSQL        = sqlutil.MustQuery(queryFS, "queries/prune_observed.sql")
)
