package abuse

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	recordViolationSQL    = sqlitedb.MustQuery(queryFS, "queries/record_violation.sql")
	recordMessageCountSQL = sqlitedb.MustQuery(queryFS, "queries/record_message_count.sql")
	recordMuteSQL         = sqlitedb.MustQuery(queryFS, "queries/record_mute.sql")
	clearViolationsSQL    = sqlitedb.MustQuery(queryFS, "queries/clear_violations.sql")
	mutedSQL              = sqlitedb.MustQuery(queryFS, "queries/muted.sql")
	pruneAbuseStateSQL    = sqlitedb.MustQuery(queryFS, "queries/prune_abuse_state.sql")
)
