package profile

import (
	"embed"

	"github.com/park285/shared-go/postgres/pgxdb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lookupProjectionSQL            = pgxdb.MustStatement(queryFS, "queries/lookup_projection.sql")
	negativeLookupSQL              = pgxdb.MustStatement(queryFS, "queries/negative_lookup.sql")
	lockProjectionSyncStateSQL     = pgxdb.MustStatement(queryFS, "queries/lock_projection_sync_state.sql")
	clearProjectionQueryScopeSQL   = pgxdb.MustStatement(queryFS, "queries/clear_projection_query_scope.sql")
	clearProjectionUserScopeSQL    = pgxdb.MustStatement(queryFS, "queries/clear_projection_user_scope.sql")
	insertProjectionEventsSQL      = pgxdb.MustStatement(queryFS, "queries/insert_projection_events.sql")
	upsertProjectionSyncStateSQL   = pgxdb.MustStatement(queryFS, "queries/upsert_projection_sync_state.sql")
	deleteNegativeQuerySQL         = pgxdb.MustStatement(queryFS, "queries/delete_negative_query.sql")
	upsertNegativeQuerySQL         = pgxdb.MustStatement(queryFS, "queries/upsert_negative_query.sql")
	purgeExpiredNegativeQueriesSQL = pgxdb.MustStatement(queryFS, "queries/purge_expired_negative_queries.sql")
	capNegativeQueriesSQL          = pgxdb.MustStatement(queryFS, "queries/cap_negative_queries.sql")
	advanceProjectionHeadSQL       = pgxdb.MustStatement(queryFS, "queries/advance_projection_head.sql")
	deleteNegativeQueriesByRoomSQL = pgxdb.MustStatement(queryFS, "queries/delete_negative_queries_by_room.sql")
)
