package audit

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lockAdminAuditSQL           = pgxdb.MustStatement(queryFS, "queries/lock_admin_audit.sql")
	insertAdminAuditSQL         = pgxdb.MustStatement(queryFS, "queries/insert_admin_audit.sql")
	trimAdminAuditSQL           = pgxdb.MustStatement(queryFS, "queries/trim_admin_audit.sql")
	listAdminAuditSQL           = pgxdb.MustStatement(queryFS, "queries/list_admin_audit.sql")
	pruneAdminAuditSQL          = pgxdb.MustStatement(queryFS, "queries/prune_admin_audit.sql")
	adminAuditExistsSQL         = pgxdb.MustStatement(queryFS, "queries/admin_audit_exists.sql")
	importAdminAuditSQL         = pgxdb.MustStatement(queryFS, "queries/import_admin_audit.sql")
	deleteAdminAuditByExpirySQL = pgxdb.MustStatement(queryFS, "queries/delete_admin_audit_by_expiry.sql")
	countAdminAuditSQL          = pgxdb.MustStatement(queryFS, "queries/count_admin_audit.sql")
)
