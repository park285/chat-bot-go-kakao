package profile

import (
	"embed"

	"github.com/park285/shared-go/sqlite/sqlitedb"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lookupProjectionSQL            = sqlitedb.MustQuery(queryFS, "queries/lookup_projection.sql")
	negativeLookupSQL              = sqlitedb.MustQuery(queryFS, "queries/negative_lookup.sql")
	readProjectionAsOfSQL          = sqlitedb.MustQuery(queryFS, "queries/read_projection_as_of.sql")
	clearProjectionQueryScopeSQL   = sqlitedb.MustQuery(queryFS, "queries/clear_projection_query_scope.sql")
	clearProjectionUserScopeSQL    = sqlitedb.MustQuery(queryFS, "queries/clear_projection_user_scope.sql")
	insertProjectionEventSQL       = sqlitedb.MustQuery(queryFS, "queries/insert_projection_event.sql")
	upsertProjectionSyncStateSQL   = sqlitedb.MustQuery(queryFS, "queries/upsert_projection_sync_state.sql")
	deleteNegativeQuerySQL         = sqlitedb.MustQuery(queryFS, "queries/delete_negative_query.sql")
	upsertNegativeQuerySQL         = sqlitedb.MustQuery(queryFS, "queries/upsert_negative_query.sql")
	purgeExpiredNegativeQueriesSQL = sqlitedb.MustQuery(queryFS, "queries/purge_expired_negative_queries.sql")
	capNegativeQueriesSQL          = sqlitedb.MustQuery(queryFS, "queries/cap_negative_queries.sql")
	advanceProjectionHeadSQL       = sqlitedb.MustQuery(queryFS, "queries/advance_projection_head.sql")
	deleteNegativeQueriesByRoomSQL = sqlitedb.MustQuery(queryFS, "queries/delete_negative_queries_by_room.sql")
)
