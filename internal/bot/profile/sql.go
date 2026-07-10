package profile

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed queries/*.sql
var queryFS embed.FS

func mustQuery(name string) string {
	b, err := queryFS.ReadFile(name)
	if err != nil {
		panic(fmt.Sprintf("missing SQL asset %s: %v", name, err))
	}

	q := strings.TrimSpace(string(b))
	if q == "" {
		panic(fmt.Sprintf("empty SQL asset %s", name))
	}

	return q
}

var (
	queryObserveRoom                 = mustQuery("queries/observe_room.sql")
	queryLookupProjection            = mustQuery("queries/lookup_projection.sql")
	queryNegativeLookup              = mustQuery("queries/negative_lookup.sql")
	queryLockProjectionSyncState     = mustQuery("queries/lock_projection_sync_state.sql")
	queryClearProjectionQueryScope   = mustQuery("queries/clear_projection_query_scope.sql")
	queryClearProjectionUserScope    = mustQuery("queries/clear_projection_user_scope.sql")
	queryInsertProjectionEvents      = mustQuery("queries/insert_projection_events.sql")
	queryUpsertProjectionSyncState   = mustQuery("queries/upsert_projection_sync_state.sql")
	queryDeleteNegativeQuery         = mustQuery("queries/delete_negative_query.sql")
	queryUpsertNegativeQuery         = mustQuery("queries/upsert_negative_query.sql")
	queryPurgeExpiredNegative        = mustQuery("queries/purge_expired_negative_queries.sql")
	queryCapNegativeQueries          = mustQuery("queries/cap_negative_queries.sql")
	queryAdvanceProjectionHead       = mustQuery("queries/advance_projection_head.sql")
	queryDeleteNegativeQueriesByRoom = mustQuery("queries/delete_negative_queries_by_room.sql")
)
