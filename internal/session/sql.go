package session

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
	queryUpsertMetadata          = mustQuery("queries/upsert_metadata.sql")
	queryGetMetadataByIDs        = mustQuery("queries/get_metadata_by_session_ids.sql")
	queryGetLatestByThread       = mustQuery("queries/get_latest_metadata_by_thread.sql")
	queryResolveMetadataByThread = mustQuery("queries/resolve_metadata_by_thread.sql")
	queryGetMetadataBySeq        = mustQuery("queries/get_metadata_by_seq.sql")
	queryDeleteMetadata          = mustQuery("queries/delete_metadata.sql")
	querySetPinned               = mustQuery("queries/set_pinned.sql")
	queryNextSeq                 = mustQuery("queries/next_seq.sql")
	queryUpdateModel             = mustQuery("queries/update_model.sql")
	queryUpdateTemperature       = mustQuery("queries/update_temperature.sql")
	queryIncrementTurnCount      = mustQuery("queries/increment_turn_count.sql")
	queryIncrementTurnCountOnce  = mustQuery("queries/increment_turn_count_once.sql")
	queryUpdateSummary           = mustQuery("queries/update_summary.sql")
	queryResetTurnCount          = mustQuery("queries/reset_turn_count.sql")
	queryCountPinned             = mustQuery("queries/count_pinned.sql")
	queryBindThread              = mustQuery("queries/bind_thread.sql")
	queryUnbindThread            = mustQuery("queries/unbind_thread.sql")
)
