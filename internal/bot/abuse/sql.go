package abuse

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	recordViolationSQL    = pgxdb.MustStatement(queryFS, "queries/record_violation.sql")
	recordMessageCountSQL = pgxdb.MustStatement(queryFS, "queries/record_message_count.sql")
	recordMuteSQL         = pgxdb.MustStatement(queryFS, "queries/record_mute.sql")
	clearViolationsSQL    = pgxdb.MustStatement(queryFS, "queries/clear_violations.sql")
	mutedSQL              = pgxdb.MustStatement(queryFS, "queries/muted.sql")
	pruneAbuseStateSQL    = pgxdb.MustStatement(queryFS, "queries/prune_abuse_state.sql")
)
