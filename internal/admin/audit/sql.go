package audit

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lockAdminAuditSQL           = sqlutil.MustQuery(queryFS, "queries/lock_admin_audit.sql")
	insertAdminAuditSQL         = sqlutil.MustQuery(queryFS, "queries/insert_admin_audit.sql")
	trimAdminAuditSQL           = sqlutil.MustQuery(queryFS, "queries/trim_admin_audit.sql")
	listAdminAuditSQL           = sqlutil.MustQuery(queryFS, "queries/list_admin_audit.sql")
	pruneAdminAuditSQL          = sqlutil.MustQuery(queryFS, "queries/prune_admin_audit.sql")
	adminAuditExistsSQL         = sqlutil.MustQuery(queryFS, "queries/admin_audit_exists.sql")
	importAdminAuditSQL         = sqlutil.MustQuery(queryFS, "queries/import_admin_audit.sql")
	deleteAdminAuditByExpirySQL = sqlutil.MustQuery(queryFS, "queries/delete_admin_audit_by_expiry.sql")
	countAdminAuditSQL          = sqlutil.MustQuery(queryFS, "queries/count_admin_audit.sql")
)
