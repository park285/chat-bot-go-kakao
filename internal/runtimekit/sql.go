package runtimekit

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	acquireWriterLeaseSQL = sqlutil.MustQuery(queryFS, "queries/acquire_writer_lease.sql")
	releaseWriterLeaseSQL = sqlutil.MustQuery(queryFS, "queries/release_writer_lease.sql")
	renewWriterLeaseSQL   = sqlutil.MustQuery(queryFS, "queries/renew_writer_lease.sql")
)
