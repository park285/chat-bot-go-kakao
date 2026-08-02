package main

import (
	"embed"

	"github.com/park285/shared-go/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	querySetLockTimeout      = sqlutil.MustQuery(queryFS, "queries/set_lock_timeout.sql")
	querySetStatementTimeout = sqlutil.MustQuery(queryFS, "queries/set_statement_timeout.sql")
)
