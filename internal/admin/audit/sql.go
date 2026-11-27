package audit

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	insertAdminAuditSQL = sqlitedb.MustQuery(queryFS, "queries/insert_admin_audit.sql")
	trimAdminAuditSQL   = sqlitedb.MustQuery(queryFS, "queries/trim_admin_audit.sql")
	listAdminAuditSQL   = sqlitedb.MustQuery(queryFS, "queries/list_admin_audit.sql")
	pruneAdminAuditSQL  = sqlitedb.MustQuery(queryFS, "queries/prune_admin_audit.sql")
)
