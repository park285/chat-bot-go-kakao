package session

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertMetadataSQL             = pgxdb.MustStatement(queryFS, "queries/upsert_metadata.sql")
	getMetadataBySessionIDsSQL    = pgxdb.MustStatement(queryFS, "queries/get_metadata_by_session_ids.sql")
	resolveThreadSQL              = pgxdb.MustStatement(queryFS, "queries/resolve_thread.sql")
	bindThreadSQL                 = pgxdb.MustStatement(queryFS, "queries/bind_thread.sql")
	getMetadataBySeqSQL           = pgxdb.MustStatement(queryFS, "queries/get_metadata_by_seq.sql")
	deleteMetadataSQL             = pgxdb.MustStatement(queryFS, "queries/delete_metadata.sql")
	nextSeqSQL                    = pgxdb.MustStatement(queryFS, "queries/next_seq.sql")
	incrementTurnCountOnceSQL     = pgxdb.MustStatement(queryFS, "queries/increment_turn_count_once.sql")
	resetTurnCountSQL             = pgxdb.MustStatement(queryFS, "queries/reset_turn_count.sql")
	countPinnedSQL                = pgxdb.MustStatement(queryFS, "queries/count_pinned.sql")
	pruneTurnApplicationsSQL      = pgxdb.MustStatement(queryFS, "queries/prune_turn_applications_before.sql")
	touchSessionCatalogSQL        = pgxdb.MustStatement(queryFS, "queries/touch_session_catalog.sql")
	listSessionsSQL               = pgxdb.MustStatement(queryFS, "queries/list_sessions.sql")
	getActiveSessionSQL           = pgxdb.MustStatement(queryFS, "queries/get_active_session.sql")
	deleteSessionSQL              = pgxdb.MustStatement(queryFS, "queries/delete_session.sql")
	setPinnedSQL                  = pgxdb.MustStatement(queryFS, "queries/set_pinned.sql")
	refreshPinnedContextExpirySQL = pgxdb.MustStatement(queryFS, "queries/refresh_pinned_context_expiry.sql")
	lockReplySessionSQL           = pgxdb.MustStatement(queryFS, "queries/lock_reply_session.sql")
	pruneCatalogActiveSQL         = pgxdb.MustStatement(queryFS, "queries/prune_catalog_active.sql")
	pruneCatalogIndexSQL          = pgxdb.MustStatement(queryFS, "queries/prune_catalog_index.sql")
	expirePinsSQL                 = pgxdb.MustStatement(queryFS, "queries/expire_pins.sql")
	catalogStateExistsSQL         = pgxdb.MustStatement(queryFS, "queries/catalog_state_exists.sql")
	catalogImportCountsSQL        = pgxdb.MustStatement(queryFS, "queries/catalog_import_counts.sql")
	selectPinExpirySQL            = pgxdb.MustStatement(queryFS, "queries/select_pin_expiry.sql")
	importPinExpirySQL            = pgxdb.MustStatement(queryFS, "queries/import_pin_expiry.sql")
	importActiveMarkerSQL         = pgxdb.MustStatement(queryFS, "queries/import_active_marker.sql")
	activeMarkerExistsSQL         = pgxdb.MustStatement(queryFS, "queries/active_marker_exists.sql")
	importCatalogScoresSQL        = pgxdb.MustStatement(queryFS, "queries/import_catalog_scores.sql")
	countImportedScoresSQL        = pgxdb.MustStatement(queryFS, "queries/count_imported_scores.sql")
)
