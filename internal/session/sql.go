package session

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	upsertMetadataSQL              = sqlitedb.MustQuery(queryFS, "queries/upsert_metadata.sql")
	getMetadataBySessionIDsSQL     = sqlitedb.MustQuery(queryFS, "queries/get_metadata_by_session_ids.sql")
	resolveThreadSQL               = sqlitedb.MustQuery(queryFS, "queries/resolve_thread.sql")
	bindThreadStateSQL             = sqlitedb.MustQuery(queryFS, "queries/bind_thread_state.sql")
	evictThreadBindingsSQL         = sqlitedb.MustQuery(queryFS, "queries/evict_thread_bindings.sql")
	insertThreadBindingSQL         = sqlitedb.MustQuery(queryFS, "queries/insert_thread_binding.sql")
	deleteImplicitThreadBindingSQL = sqlitedb.MustQuery(queryFS, "queries/delete_implicit_thread_binding.sql")
	promoteThreadBindingSQL        = sqlitedb.MustQuery(queryFS, "queries/promote_thread_binding.sql")
	getMetadataBySeqSQL            = sqlitedb.MustQuery(queryFS, "queries/get_metadata_by_seq.sql")
	deleteMetadataSQL              = sqlitedb.MustQuery(queryFS, "queries/delete_metadata.sql")
	nextSeqSQL                     = sqlitedb.MustQuery(queryFS, "queries/next_seq.sql")
	turnTargetExistsSQL            = sqlitedb.MustQuery(queryFS, "queries/turn_target_exists.sql")
	insertTurnApplicationSQL       = sqlitedb.MustQuery(queryFS, "queries/insert_turn_application.sql")
	incrementTurnCountSQL          = sqlitedb.MustQuery(queryFS, "queries/increment_turn_count.sql")
	resetTurnCountSQL              = sqlitedb.MustQuery(queryFS, "queries/reset_turn_count.sql")
	countPinnedSQL                 = sqlitedb.MustQuery(queryFS, "queries/count_pinned.sql")
	pruneTurnApplicationsSQL       = sqlitedb.MustQuery(queryFS, "queries/prune_turn_applications_before.sql")
	listSessionsSQL                = sqlitedb.MustQuery(queryFS, "queries/list_sessions.sql")
	getActiveSessionSQL            = sqlitedb.MustQuery(queryFS, "queries/get_active_session.sql")
	deleteSessionOwnerSQL          = sqlitedb.MustQuery(queryFS, "queries/delete_session_owner.sql")
	deleteSessionPartsSQL          = sqlitedb.MustQuery(queryFS, "queries/delete_session_parts.sql")
	deleteSessionActiveSQL         = sqlitedb.MustQuery(queryFS, "queries/delete_session_active.sql")
	deleteSessionIndexSQL          = sqlitedb.MustQuery(queryFS, "queries/delete_session_index.sql")
	setPinnedSQL                   = sqlitedb.MustQuery(queryFS, "queries/set_pinned.sql")
	deleteExpiredContextSQL        = sqlitedb.MustQuery(queryFS, "queries/delete_expired_context.sql")
	refreshPinnedContextExpirySQL  = sqlitedb.MustQuery(queryFS, "queries/refresh_pinned_context_expiry.sql")
	pruneCatalogActiveSQL          = sqlitedb.MustQuery(queryFS, "queries/prune_catalog_active.sql")
	pruneCatalogIndexSQL           = sqlitedb.MustQuery(queryFS, "queries/prune_catalog_index.sql")
	expirePinsSQL                  = sqlitedb.MustQuery(queryFS, "queries/expire_pins.sql")
)
