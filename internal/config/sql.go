package config

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var requirePublicRuntimeSchemaSQL = pgxdb.MustStatement(queryFS, "queries/require_public_runtime_schema.sql")
