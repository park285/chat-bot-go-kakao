package profile

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	lookupProjectionSQL            = sqlutil.MustQuery(queryFS, "queries/lookup_projection.sql")
	negativeLookupSQL              = sqlutil.MustQuery(queryFS, "queries/negative_lookup.sql")
	lockProjectionSyncStateSQL     = sqlutil.MustQuery(queryFS, "queries/lock_projection_sync_state.sql")
	clearProjectionQueryScopeSQL   = sqlutil.MustQuery(queryFS, "queries/clear_projection_query_scope.sql")
	clearProjectionUserScopeSQL    = sqlutil.MustQuery(queryFS, "queries/clear_projection_user_scope.sql")
	insertProjectionEventsSQL      = sqlutil.MustQuery(queryFS, "queries/insert_projection_events.sql")
	upsertProjectionSyncStateSQL   = sqlutil.MustQuery(queryFS, "queries/upsert_projection_sync_state.sql")
	deleteNegativeQuerySQL         = sqlutil.MustQuery(queryFS, "queries/delete_negative_query.sql")
	upsertNegativeQuerySQL         = sqlutil.MustQuery(queryFS, "queries/upsert_negative_query.sql")
	purgeExpiredNegativeQueriesSQL = sqlutil.MustQuery(queryFS, "queries/purge_expired_negative_queries.sql")
	capNegativeQueriesSQL          = sqlutil.MustQuery(queryFS, "queries/cap_negative_queries.sql")
	advanceProjectionHeadSQL       = sqlutil.MustQuery(queryFS, "queries/advance_projection_head.sql")
	deleteNegativeQueriesByRoomSQL = sqlutil.MustQuery(queryFS, "queries/delete_negative_queries_by_room.sql")
)
