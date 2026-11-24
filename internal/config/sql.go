package config

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var requirePublicRuntimeSchemaSQL = sqlutil.MustQuery(queryFS, "queries/require_public_runtime_schema.sql")
