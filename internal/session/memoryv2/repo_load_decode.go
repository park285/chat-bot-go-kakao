package memoryv2

import (
	"fmt"
	"strconv"
	"time"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func decodeStateMeta(values map[string]string) (memtypes.StateMeta, error) {
	decoder := persistedMetaDecoder{values: values}
	meta := memtypes.StateMeta{
		SummaryVersion:          decoder.int64Value("summary_version"),
		SegmentSeq:              decoder.int64Value("segment_seq"),
		LastCompactedTurnID:     decoder.int64Value("last_compacted_turn_id"),
		LastCompactedExchangeID: decoder.int64Value("last_compacted_exchange_id"),
		StateHash:               values["state_hash"],
		UpdatedAt:               decoder.unixMillisValue("updated_at_ms"),
	}

	if decoder.err != nil {
		return memtypes.StateMeta{}, decoder.err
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
