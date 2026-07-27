package memoryv2

import (
	"fmt"
	"strconv"
	"strings"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func decodeSnapshot(sid, stateRaw string, metaResp valkey.ValkeyResult, recentValues []string, recentMetaResp valkey.ValkeyResult) (memtypes.Snapshot, error) {
	state := memtypes.CanonicalState{}
	if err := json.Unmarshal([]byte(stateRaw), &state); err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("unmarshal state json: %w", err)
	}

	recent, err := decodeRecentTurns(recentValues)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent turns: %w", err)
	}

	stateMeta, err := decodeStateMeta(metaResp)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode state meta: %w", err)
	}

	recentMeta, err := decodeRecentMeta(recentMetaResp)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent meta: %w", err)
	}

	return memtypes.Snapshot{
		SID:        sid,
		State:      state,
		StateMeta:  stateMeta,
		Recent:     recent,
		RecentMeta: recentMeta,
	}, nil
}

func decodeV2RecentOnlySnapshot(sid string, recentValues []string, recentMetaValues map[string]string) (memtypes.Snapshot, error) {
	recent, err := decodeRecentTurns(recentValues)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent turns: %w", err)
	}

	return memtypes.Snapshot{
		SID: sid,
		State: memtypes.CanonicalState{
			SchemaVersion: 1,
		},
		StateMeta: memtypes.StateMeta{
			SchemaVersion:   1,
			MergeVersion:    1,
			RendererVersion: 1,
			MigrationState:  "append_only",
		},
		Recent:     recent,
		RecentMeta: decodeRecentMetaMap(recentMetaValues),
	}, nil
}

func decodeRecentTurns(values []string) ([]memtypes.Turn, error) {
	turns := make([]memtypes.Turn, 0, len(values))
	for _, value := range values {
		var turn memtypes.Turn

		if err := json.Unmarshal([]byte(value), &turn); err != nil {
			return nil, fmt.Errorf("unmarshal turn: %w", err)
		}

		turns = append(turns, turn)
	}

	return turns, nil
}

func decodeStateMeta(resp valkey.ValkeyResult) (memtypes.StateMeta, error) {
	values, err := resp.AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.StateMeta{}, fmt.Errorf("read state meta hash: %w", err)
	}

	return memtypes.StateMeta{
		SchemaVersion:           parseInt(values["schema_version"]),
		SummaryVersion:          int64(parseInt(values["summary_version"])),
		SegmentSeq:              int64(parseInt(values["segment_seq"])),
		LastCompactedTurnID:     int64(parseInt(values["last_compacted_turn_id"])),
		LastCompactedExchangeID: int64(parseInt(values["last_compacted_exchange_id"])),
		StateHash:               values["state_hash"],
		MergeVersion:            parseInt(values["merge_version"]),
		RendererVersion:         parseInt(values["renderer_version"]),
		MigrationState:          values["migration_state"],
		UpdatedAt:               parseUnixMillis(values["updated_at_ms"]),
	}, nil
}

func decodeRecentMeta(resp valkey.ValkeyResult) (memtypes.RecentMeta, error) {
	values, err := resp.AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.RecentMeta{}, fmt.Errorf("read recent meta hash: %w", err)
	}

	return decodeRecentMetaMap(values), nil
}

func decodeRecentMetaMap(values map[string]string) memtypes.RecentMeta {
	return memtypes.RecentMeta{
		TurnSeq:                      int64(parseInt(values["turn_seq"])),
		ExchangeSeq:                  int64(parseInt(values["exchange_seq"])),
		RecentTurnsExact:             parseInt(values["recent_turns_exact"]),
		RecentExchangesExact:         parseInt(values["recent_exchanges_exact"]),
		RecentReplayTokensEst:        parseInt(values["recent_replay_tokens_est"]),
		LastRequestInputTokens:       parseInt(values["last_request_input_tokens_actual"]),
		LastRequestOutputTokens:      parseInt(values["last_request_output_tokens_actual"]),
		LastRequestCachedInputTokens: parseInt(values["last_request_cached_input_tokens"]),
		LastModel:                    values["last_model"],
		OverflowFlag:                 values["overflow_flag"] == "1",
		UpdatedAt:                    parseUnixMillis(values["updated_at_ms"]),
	}
}

func parseInt(value string) int {
	if strings.TrimSpace(value) == "" {
		return 0
	}

	out, err := strconv.Atoi(value)
	if err != nil {
		return 0
	}

	return out
}

func parseUnixMillis(value string) time.Time {
	if strings.TrimSpace(value) == "" {
		return time.Time{}
	}

	ms, err := strconv.ParseInt(value, 10, 64)
	if err != nil {
		return time.Time{}
	}

	return time.UnixMilli(ms).UTC()
}
