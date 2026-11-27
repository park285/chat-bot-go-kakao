package memoryv2

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	readAppendWindowSQL          = sqlitedb.MustQuery(queryFS, "queries/read_append_window.sql")
	insertRecentItemsSQL         = sqlitedb.MustQuery(queryFS, "queries/insert_recent_items.sql")
	insertAppliedExchangeSQL     = sqlitedb.MustQuery(queryFS, "queries/insert_applied_exchange.sql")
	deleteAppliedExchangeItemSQL = sqlitedb.MustQuery(queryFS, "queries/delete_applied_exchange_item.sql")
	deleteAppliedExchangePartSQL = sqlitedb.MustQuery(queryFS, "queries/delete_applied_exchange_part.sql")
	commitCompactionSQL          = sqlitedb.MustQuery(queryFS, "queries/commit_compaction.sql")
	verifyCompactionPrefixSQL    = sqlitedb.MustQuery(queryFS, "queries/verify_compaction_prefix.sql")
	deleteCompactedItemsSQL      = sqlitedb.MustQuery(queryFS, "queries/delete_compacted_items.sql")
	deleteCompactedPartsSQL      = sqlitedb.MustQuery(queryFS, "queries/delete_compacted_parts.sql")
	insertSegmentSQL             = sqlitedb.MustQuery(queryFS, "queries/insert_segment.sql")
	trimSegmentsSQL              = sqlitedb.MustQuery(queryFS, "queries/trim_segments.sql")
	deleteSessionBundleSQL       = sqlitedb.MustQuery(queryFS, "queries/delete_session_bundle.sql")
	loadSessionContextSQL        = sqlitedb.MustQuery(queryFS, "queries/load_session_context.sql")
	readMetaSQL                  = sqlitedb.MustQuery(queryFS, "queries/read_meta.sql")
	deleteExpiredPartsSQL        = sqlitedb.MustQuery(queryFS, "queries/delete_expired_parts.sql")
	savePartSQL                  = sqlitedb.MustQuery(queryFS, "queries/save_part.sql")
	pruneContextPartsSQL         = sqlitedb.MustQuery(queryFS, "queries/prune_context_parts.sql")
	refreshExpirySQL             = sqlitedb.MustQuery(queryFS, "queries/refresh_expiry.sql")
	catalogTouchOwnerSQL         = sqlitedb.MustQuery(queryFS, "queries/catalog_touch_owner.sql")
	catalogDropExpiredSQL        = sqlitedb.MustQuery(queryFS, "queries/catalog_drop_expired.sql")
	catalogUpsertIndexSQL        = sqlitedb.MustQuery(queryFS, "queries/catalog_upsert_index.sql")
	catalogTrimIndexSQL          = sqlitedb.MustQuery(queryFS, "queries/catalog_trim_index.sql")
	catalogActivateSQL           = sqlitedb.MustQuery(queryFS, "queries/catalog_activate.sql")
	catalogExtendActiveSQL       = sqlitedb.MustQuery(queryFS, "queries/catalog_extend_active.sql")
)
