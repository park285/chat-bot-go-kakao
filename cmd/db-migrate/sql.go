package main

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	tryAdvisoryLockSQL  = pgxdb.MustStatement(queryFS, "queries/try_advisory_lock.sql")
	advisoryUnlockSQL   = pgxdb.MustStatement(queryFS, "queries/advisory_unlock.sql")
	installedRuntimeSQL = pgxdb.MustStatement(queryFS, "queries/installed_runtime.sql")
)
