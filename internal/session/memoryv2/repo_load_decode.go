package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func decodeSnapshot(sid, stateRaw string, metaResp valkey.ValkeyResult, recentValues []string, recentMetaResp valkey.ValkeyResult) (memtypes.Snapshot, error) {
	state := memtypes.CanonicalState{}
	if err := jsonv2.Unmarshal([]byte(stateRaw), &state); err != nil {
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

	recentMeta, err := decodeRecentMetaMap(recentMetaValues)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent meta: %w", err)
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
		RecentMeta: recentMeta,
	}, nil
}

func decodeRecentTurns(values []string) ([]memtypes.Turn, error) {
	turns := make([]memtypes.Turn, 0, len(values))
	for _, value := range values {
		var turn memtypes.Turn

		if err := jsonv2.Unmarshal([]byte(value), &turn); err != nil {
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

	decoder := persistedMetaDecoder{values: values}
	meta := memtypes.StateMeta{
		SchemaVersion:           decoder.intValue("schema_version"),
		SummaryVersion:          decoder.int64Value("summary_version"),
		SegmentSeq:              decoder.int64Value("segment_seq"),
		LastCompactedTurnID:     decoder.int64Value("last_compacted_turn_id"),
		LastCompactedExchangeID: decoder.int64Value("last_compacted_exchange_id"),
		StateHash:               values["state_hash"],
		MergeVersion:            decoder.intValue("merge_version"),
		RendererVersion:         decoder.intValue("renderer_version"),
		MigrationState:          values["migration_state"],
		UpdatedAt:               decoder.unixMillisValue("updated_at_ms"),
	}

	if decoder.err != nil {
		return memtypes.StateMeta{}, decoder.err
	}

	return meta, nil
}

func decodeRecentMeta(resp valkey.ValkeyResult) (memtypes.RecentMeta, error) {
	values, err := resp.AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.RecentMeta{}, fmt.Errorf("read recent meta hash: %w", err)
	}

	meta, err := decodeRecentMetaMap(values)
	if err != nil {
		return memtypes.RecentMeta{}, fmt.Errorf("decode recent meta map: %w", err)
	}

	return meta, nil
}

func decodeRecentMetaMap(values map[string]string) (memtypes.RecentMeta, error) {
	decoder := persistedMetaDecoder{values: values}
	meta := memtypes.RecentMeta{
		TurnSeq:                      decoder.int64Value("turn_seq"),
		ExchangeSeq:                  decoder.int64Value("exchange_seq"),
		RecentTurnsExact:             decoder.intValue("recent_turns_exact"),
		RecentExchangesExact:         decoder.intValue("recent_exchanges_exact"),
		RecentReplayTokensEst:        decoder.intValue("recent_replay_tokens_est"),
		LastRequestInputTokens:       decoder.intValue("last_request_input_tokens_actual"),
		LastRequestOutputTokens:      decoder.intValue("last_request_output_tokens_actual"),
		LastRequestCachedInputTokens: decoder.intValue("last_request_cached_input_tokens"),
		LastModel:                    values["last_model"],
		OverflowFlag:                 values["overflow_flag"] == "1",
		UpdatedAt:                    decoder.unixMillisValue("updated_at_ms"),
	}

	if decoder.err != nil {
		return memtypes.RecentMeta{}, decoder.err
	}

	return meta, nil
}

type persistedMetaDecoder struct {
	values map[string]string
	err    error
}

func (d *persistedMetaDecoder) intValue(field string) int {
	if d.err != nil {
		return 0
	}

	value, present := d.values[field]
	if !present {
		return 0
	}

	out, err := strconv.Atoi(value)
	if err != nil {
		d.err = fmt.Errorf("persisted field %s must be an integer", field)

		return 0
	}

	return out
}

func (d *persistedMetaDecoder) int64Value(field string) int64 {
	if d.err != nil {
		return 0
	}

	value, present := d.values[field]
	if !present {
		return 0
	}

	out, err := strconv.ParseInt(value, 10, 64)
	if err != nil {
		d.err = fmt.Errorf("persisted field %s must be an int64", field)

		return 0
	}

	return out
}

func (d *persistedMetaDecoder) unixMillisValue(field string) time.Time {
	if d.err != nil {
		return time.Time{}
	}

	value, present := d.values[field]
	if !present {
		return time.Time{}
	}

	ms, err := strconv.ParseInt(value, 10, 64)
	if err != nil {
		d.err = fmt.Errorf("persisted field %s must be Unix milliseconds", field)

		return time.Time{}
	}

	return time.UnixMilli(ms).UTC()
}
