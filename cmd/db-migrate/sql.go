package main

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryTryAdvisoryLock = sqlutil.MustQuery(queryFS, "queries/try_advisory_lock.sql")
	queryAdvisoryUnlock  = sqlutil.MustQuery(queryFS, "queries/advisory_unlock.sql")
)
