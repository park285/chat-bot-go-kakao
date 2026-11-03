package dbmigrate

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	verifyRequiredSchemaSQL     = sqlutil.MustQuery(queryFS, "queries/verify_required_schema.sql")
	verifyMentionInboxSchemaSQL = sqlutil.MustQuery(queryFS, "queries/verify_mention_inbox_schema.sql")
	verifyInboxMetadataSQL      = sqlutil.MustQuery(queryFS, "queries/verify_inbox_metadata.sql")
)
