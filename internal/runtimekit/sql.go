package runtimekit

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	acquireWriterLeaseSQL = pgxdb.MustStatement(queryFS, "queries/acquire_writer_lease.sql")
	releaseWriterLeaseSQL = pgxdb.MustStatement(queryFS, "queries/release_writer_lease.sql")
	renewWriterLeaseSQL   = pgxdb.MustStatement(queryFS, "queries/renew_writer_lease.sql")
)
