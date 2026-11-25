package memoryv2

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	contextPartsExistSQL         = pgxdb.MustStatement(queryFS, "queries/context_parts_exist.sql")
	sessionOwnerExistsSQL        = pgxdb.MustStatement(queryFS, "queries/session_owner_exists.sql")
	verifyCoverageSQL            = pgxdb.MustStatement(queryFS, "queries/verify_coverage.sql")
	importContextPartSQL         = pgxdb.MustStatement(queryFS, "queries/import_context_part.sql")
	verifyContextPartSQL         = pgxdb.MustStatement(queryFS, "queries/verify_context_part.sql")
	importContextItemsSQL        = pgxdb.MustStatement(queryFS, "queries/import_context_items.sql")
	countImportItemsSQL          = pgxdb.MustStatement(queryFS, "queries/count_import_items.sql")
	countContextItemsSQL         = pgxdb.MustStatement(queryFS, "queries/count_context_items.sql")
	readAppendWindowSQL          = pgxdb.MustStatement(queryFS, "queries/read_append_window.sql")
	insertRecentItemsSQL         = pgxdb.MustStatement(queryFS, "queries/insert_recent_items.sql")
	insertAppliedExchangeSQL     = pgxdb.MustStatement(queryFS, "queries/insert_applied_exchange.sql")
	touchSessionCatalogSQL       = pgxdb.MustStatement(queryFS, "queries/touch_session_catalog.sql")
	deleteAppliedExchangeItemSQL = pgxdb.MustStatement(queryFS, "queries/delete_applied_exchange_item.sql")
	deleteAppliedExchangePartSQL = pgxdb.MustStatement(queryFS, "queries/delete_applied_exchange_part.sql")
	commitCompactionSQL          = pgxdb.MustStatement(queryFS, "queries/commit_compaction.sql")
	verifyCompactionPrefixSQL    = pgxdb.MustStatement(queryFS, "queries/verify_compaction_prefix.sql")
	deleteCompactedItemsSQL      = pgxdb.MustStatement(queryFS, "queries/delete_compacted_items.sql")
	deleteCompactedPartsSQL      = pgxdb.MustStatement(queryFS, "queries/delete_compacted_parts.sql")
	insertSegmentSQL             = pgxdb.MustStatement(queryFS, "queries/insert_segment.sql")
	trimSegmentsSQL              = pgxdb.MustStatement(queryFS, "queries/trim_segments.sql")
	deleteSessionBundleSQL       = pgxdb.MustStatement(queryFS, "queries/delete_session_bundle.sql")
	loadSessionContextSQL        = pgxdb.MustStatement(queryFS, "queries/load_session_context.sql")
	readMetaSQL                  = pgxdb.MustStatement(queryFS, "queries/read_meta.sql")
	lockReplySessionSQL          = pgxdb.MustStatement(queryFS, "queries/lock_reply_session.sql")
	lockSessionPartsSQL          = pgxdb.MustStatement(queryFS, "queries/lock_session_parts.sql")
	deleteExpiredPartsSQL        = pgxdb.MustStatement(queryFS, "queries/delete_expired_parts.sql")
	savePartSQL                  = pgxdb.MustStatement(queryFS, "queries/save_part.sql")
	pruneContextPartsSQL         = pgxdb.MustStatement(queryFS, "queries/prune_context_parts.sql")
	refreshExpirySQL             = pgxdb.MustStatement(queryFS, "queries/refresh_expiry.sql")
)
