package userprefs

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	getPreferencesSQL          = sqlutil.MustQuery(queryFS, "queries/get_preferences.sql")
	setThreadRepliesEnabledSQL = sqlutil.MustQuery(queryFS, "queries/set_thread_replies_enabled.sql")
	setPersonaIDSQL            = sqlutil.MustQuery(queryFS, "queries/set_persona_id.sql")
)
