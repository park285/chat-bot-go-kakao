package userprefs

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getPreferencesSQL          = sqlitedb.MustQuery(queryFS, "queries/get_preferences.sql")
	setThreadRepliesEnabledSQL = sqlitedb.MustQuery(queryFS, "queries/set_thread_replies_enabled.sql")
	setPersonaIDSQL            = sqlitedb.MustQuery(queryFS, "queries/set_persona_id.sql")
)
