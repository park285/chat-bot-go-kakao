package session

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertMetadataSQL          = sqlutil.MustQuery(queryFS, "queries/upsert_metadata.sql")
	getMetadataBySessionIDsSQL = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_session_ids.sql")
	resolveThreadSQL           = sqlutil.MustQuery(queryFS, "queries/resolve_thread.sql")
	bindThreadSQL              = sqlutil.MustQuery(queryFS, "queries/bind_thread.sql")
	deleteThreadBindingSQL     = sqlutil.MustQuery(queryFS, "queries/delete_thread_binding.sql")
	getMetadataBySeqSQL        = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_seq.sql")
	deleteMetadataSQL          = sqlutil.MustQuery(queryFS, "queries/delete_metadata.sql")
	setPinnedSQL               = sqlutil.MustQuery(queryFS, "queries/set_pinned.sql")
	nextSeqSQL                 = sqlutil.MustQuery(queryFS, "queries/next_seq.sql")
	incrementTurnCountOnceSQL  = sqlutil.MustQuery(queryFS, "queries/increment_turn_count_once.sql")
	resetTurnCountSQL          = sqlutil.MustQuery(queryFS, "queries/reset_turn_count.sql")
	countPinnedSQL             = sqlutil.MustQuery(queryFS, "queries/count_pinned.sql")
	pruneTurnApplicationsSQL   = sqlutil.MustQuery(queryFS, "queries/prune_turn_applications_before.sql")
)
