package profile

import (
	"embed"

	"github.com/park285/shared-go/v2/pkg/sqlutil"
)

//go:embed queries/*.sql
var queryFS embed.FS

var (
	queryObserveRoom                 = sqlutil.MustQuery(queryFS, "queries/observe_room.sql")
	queryLookupProjection            = sqlutil.MustQuery(queryFS, "queries/lookup_projection.sql")
	queryNegativeLookup              = sqlutil.MustQuery(queryFS, "queries/negative_lookup.sql")
	queryLockProjectionSyncState     = sqlutil.MustQuery(queryFS, "queries/lock_projection_sync_state.sql")
	queryClearProjectionQueryScope   = sqlutil.MustQuery(queryFS, "queries/clear_projection_query_scope.sql")
	queryClearProjectionUserScope    = sqlutil.MustQuery(queryFS, "queries/clear_projection_user_scope.sql")
	queryInsertProjectionEvents      = sqlutil.MustQuery(queryFS, "queries/insert_projection_events.sql")
	queryUpsertProjectionSyncState   = sqlutil.MustQuery(queryFS, "queries/upsert_projection_sync_state.sql")
	queryDeleteNegativeQuery         = sqlutil.MustQuery(queryFS, "queries/delete_negative_query.sql")
	queryUpsertNegativeQuery         = sqlutil.MustQuery(queryFS, "queries/upsert_negative_query.sql")
	queryPurgeExpiredNegative        = sqlutil.MustQuery(queryFS, "queries/purge_expired_negative_queries.sql")
	queryCapNegativeQueries          = sqlutil.MustQuery(queryFS, "queries/cap_negative_queries.sql")
	queryAdvanceProjectionHead       = sqlutil.MustQuery(queryFS, "queries/advance_projection_head.sql")
	queryDeleteNegativeQueriesByRoom = sqlutil.MustQuery(queryFS, "queries/delete_negative_queries_by_room.sql")
)
