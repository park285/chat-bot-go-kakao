package session

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryUpsertMetadata         = sqlutil.MustQuery(queryFS, "queries/upsert_metadata.sql")
	queryGetMetadataByIDs       = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_session_ids.sql")
	queryResolveThread          = sqlutil.MustQuery(queryFS, "queries/resolve_thread.sql")
	queryBindThread             = sqlutil.MustQuery(queryFS, "queries/bind_thread.sql")
	queryDeleteThreadBinding    = sqlutil.MustQuery(queryFS, "queries/delete_thread_binding.sql")
	queryGetMetadataBySeq       = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_seq.sql")
	queryDeleteMetadata         = sqlutil.MustQuery(queryFS, "queries/delete_metadata.sql")
	querySetPinned              = sqlutil.MustQuery(queryFS, "queries/set_pinned.sql")
	queryNextSeq                = sqlutil.MustQuery(queryFS, "queries/next_seq.sql")
	queryIncrementTurnCountOnce = sqlutil.MustQuery(queryFS, "queries/increment_turn_count_once.sql")
	queryUpdateSummary          = sqlutil.MustQuery(queryFS, "queries/update_summary.sql")
	queryResetTurnCount         = sqlutil.MustQuery(queryFS, "queries/reset_turn_count.sql")
	queryCountPinned            = sqlutil.MustQuery(queryFS, "queries/count_pinned.sql")
)
