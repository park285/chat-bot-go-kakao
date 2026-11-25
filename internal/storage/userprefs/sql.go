package userprefs

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getPreferencesSQL          = pgxdb.MustStatement(queryFS, "queries/get_preferences.sql")
	setThreadRepliesEnabledSQL = pgxdb.MustStatement(queryFS, "queries/set_thread_replies_enabled.sql")
	setPersonaIDSQL            = pgxdb.MustStatement(queryFS, "queries/set_persona_id.sql")
)
