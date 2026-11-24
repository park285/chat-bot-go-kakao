package abuse

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	abuseStateExistsSQL   = sqlutil.MustQuery(queryFS, "queries/abuse_state_exists.sql")
	importAbuseStateSQL   = sqlutil.MustQuery(queryFS, "queries/import_abuse_state.sql")
	countAbuseStateSQL    = sqlutil.MustQuery(queryFS, "queries/count_abuse_state.sql")
	recordViolationSQL    = sqlutil.MustQuery(queryFS, "queries/record_violation.sql")
	recordMessageCountSQL = sqlutil.MustQuery(queryFS, "queries/record_message_count.sql")
	recordMuteSQL         = sqlutil.MustQuery(queryFS, "queries/record_mute.sql")
	clearViolationsSQL    = sqlutil.MustQuery(queryFS, "queries/clear_violations.sql")
	mutedSQL              = sqlutil.MustQuery(queryFS, "queries/muted.sql")
	pruneAbuseStateSQL    = sqlutil.MustQuery(queryFS, "queries/prune_abuse_state.sql")
)
