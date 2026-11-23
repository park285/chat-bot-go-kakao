package memoryv2

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	contextPartsExistSQL         = sqlutil.MustQuery(queryFS, "queries/context_parts_exist.sql")
	sessionOwnerExistsSQL        = sqlutil.MustQuery(queryFS, "queries/session_owner_exists.sql")
	verifyCoverageSQL            = sqlutil.MustQuery(queryFS, "queries/verify_coverage.sql")
	importContextPartSQL         = sqlutil.MustQuery(queryFS, "queries/import_context_part.sql")
	verifyContextPartSQL         = sqlutil.MustQuery(queryFS, "queries/verify_context_part.sql")
	importContextItemsSQL        = sqlutil.MustQuery(queryFS, "queries/import_context_items.sql")
	countImportItemsSQL          = sqlutil.MustQuery(queryFS, "queries/count_import_items.sql")
	countContextItemsSQL         = sqlutil.MustQuery(queryFS, "queries/count_context_items.sql")
	readAppendWindowSQL          = sqlutil.MustQuery(queryFS, "queries/read_append_window.sql")
	insertRecentItemsSQL         = sqlutil.MustQuery(queryFS, "queries/insert_recent_items.sql")
	insertAppliedExchangeSQL     = sqlutil.MustQuery(queryFS, "queries/insert_applied_exchange.sql")
	touchSessionCatalogSQL       = sqlutil.MustQuery(queryFS, "queries/touch_session_catalog.sql")
	deleteAppliedExchangeItemSQL = sqlutil.MustQuery(queryFS, "queries/delete_applied_exchange_item.sql")
	deleteAppliedExchangePartSQL = sqlutil.MustQuery(queryFS, "queries/delete_applied_exchange_part.sql")
	commitCompactionSQL          = sqlutil.MustQuery(queryFS, "queries/commit_compaction.sql")
	verifyCompactionPrefixSQL    = sqlutil.MustQuery(queryFS, "queries/verify_compaction_prefix.sql")
	deleteCompactedItemsSQL      = sqlutil.MustQuery(queryFS, "queries/delete_compacted_items.sql")
	deleteCompactedPartsSQL      = sqlutil.MustQuery(queryFS, "queries/delete_compacted_parts.sql")
	insertSegmentSQL             = sqlutil.MustQuery(queryFS, "queries/insert_segment.sql")
	trimSegmentsSQL              = sqlutil.MustQuery(queryFS, "queries/trim_segments.sql")
	deleteSessionBundleSQL       = sqlutil.MustQuery(queryFS, "queries/delete_session_bundle.sql")
	loadSessionContextSQL        = sqlutil.MustQuery(queryFS, "queries/load_session_context.sql")
	readMetaSQL                  = sqlutil.MustQuery(queryFS, "queries/read_meta.sql")
	lockReplySessionSQL          = sqlutil.MustQuery(queryFS, "queries/lock_reply_session.sql")
	lockSessionPartsSQL          = sqlutil.MustQuery(queryFS, "queries/lock_session_parts.sql")
	deleteExpiredPartsSQL        = sqlutil.MustQuery(queryFS, "queries/delete_expired_parts.sql")
	savePartSQL                  = sqlutil.MustQuery(queryFS, "queries/save_part.sql")
	pruneContextPartsSQL         = sqlutil.MustQuery(queryFS, "queries/prune_context_parts.sql")
	refreshExpirySQL             = sqlutil.MustQuery(queryFS, "queries/refresh_expiry.sql")
)
