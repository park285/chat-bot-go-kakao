package session

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertMetadataSQL             = sqlutil.MustQuery(queryFS, "queries/upsert_metadata.sql")
	getMetadataBySessionIDsSQL    = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_session_ids.sql")
	resolveThreadSQL              = sqlutil.MustQuery(queryFS, "queries/resolve_thread.sql")
	bindThreadSQL                 = sqlutil.MustQuery(queryFS, "queries/bind_thread.sql")
	getMetadataBySeqSQL           = sqlutil.MustQuery(queryFS, "queries/get_metadata_by_seq.sql")
	deleteMetadataSQL             = sqlutil.MustQuery(queryFS, "queries/delete_metadata.sql")
	nextSeqSQL                    = sqlutil.MustQuery(queryFS, "queries/next_seq.sql")
	incrementTurnCountOnceSQL     = sqlutil.MustQuery(queryFS, "queries/increment_turn_count_once.sql")
	resetTurnCountSQL             = sqlutil.MustQuery(queryFS, "queries/reset_turn_count.sql")
	countPinnedSQL                = sqlutil.MustQuery(queryFS, "queries/count_pinned.sql")
	pruneTurnApplicationsSQL      = sqlutil.MustQuery(queryFS, "queries/prune_turn_applications_before.sql")
	touchSessionCatalogSQL        = sqlutil.MustQuery(queryFS, "queries/touch_session_catalog.sql")
	listSessionsSQL               = sqlutil.MustQuery(queryFS, "queries/list_sessions.sql")
	getActiveSessionSQL           = sqlutil.MustQuery(queryFS, "queries/get_active_session.sql")
	deleteSessionSQL              = sqlutil.MustQuery(queryFS, "queries/delete_session.sql")
	setPinnedSQL                  = sqlutil.MustQuery(queryFS, "queries/set_pinned.sql")
	refreshPinnedContextExpirySQL = sqlutil.MustQuery(queryFS, "queries/refresh_pinned_context_expiry.sql")
	lockReplySessionSQL           = sqlutil.MustQuery(queryFS, "queries/lock_reply_session.sql")
	pruneCatalogActiveSQL         = sqlutil.MustQuery(queryFS, "queries/prune_catalog_active.sql")
	pruneCatalogIndexSQL          = sqlutil.MustQuery(queryFS, "queries/prune_catalog_index.sql")
	expirePinsSQL                 = sqlutil.MustQuery(queryFS, "queries/expire_pins.sql")
	catalogStateExistsSQL         = sqlutil.MustQuery(queryFS, "queries/catalog_state_exists.sql")
	catalogImportCountsSQL        = sqlutil.MustQuery(queryFS, "queries/catalog_import_counts.sql")
	selectPinExpirySQL            = sqlutil.MustQuery(queryFS, "queries/select_pin_expiry.sql")
	importPinExpirySQL            = sqlutil.MustQuery(queryFS, "queries/import_pin_expiry.sql")
	importActiveMarkerSQL         = sqlutil.MustQuery(queryFS, "queries/import_active_marker.sql")
	activeMarkerExistsSQL         = sqlutil.MustQuery(queryFS, "queries/active_marker_exists.sql")
	importCatalogScoresSQL        = sqlutil.MustQuery(queryFS, "queries/import_catalog_scores.sql")
	countImportedScoresSQL        = sqlutil.MustQuery(queryFS, "queries/count_imported_scores.sql")
)
