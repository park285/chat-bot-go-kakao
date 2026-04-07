package memoryv2

import (
	"context"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func (r *ValkeyRepository) normalizeLegacySession(ctx context.Context, client valkey.Client, sid string, recentValues []string) (Snapshot, error) {
	ttlSeconds, err := loadSessionTTLSeconds(ctx, client, RecentKey(sid))
	if err != nil {
		return Snapshot{}, fmt.Errorf("load legacy session ttl: %w", err)
	}

	legacyTurns, err := decodeLegacyTurns(recentValues)
	if err != nil {
		return Snapshot{}, fmt.Errorf("decode legacy recent turns: %w", err)
	}

	normalizeLegacyTurnOrder(legacyTurns)

	recent := backfillTurns(legacyTurns, r.estimator)
	recentMeta := buildRecentMeta(recent, RequestUsage{}, "", r.now())
	state := CanonicalState{SchemaVersion: 1}
	stateMeta := StateMeta{
		SchemaVersion:   1,
		MergeVersion:    1,
		RendererVersion: 1,
		MigrationState:  "normalized",
		UpdatedAt:       r.now(),
	}

	if err := r.rewriteNormalizedSession(ctx, client, sid, state, stateMeta, recent, recentMeta, ttlSeconds); err != nil {
		return Snapshot{}, fmt.Errorf("rewrite normalized session: %w", err)
	}

	return Snapshot{
		SID:        sid,
		State:      state,
		StateMeta:  stateMeta,
		Recent:     recent,
		RecentMeta: recentMeta,
	}, nil
}

//nolint:gocritic // normalize rewrite는 값 snapshot을 받아 side-effect를 좁힌다.
func (r *ValkeyRepository) rewriteNormalizedSession(
	ctx context.Context,
	client valkey.Client,
	sid string,
	state CanonicalState,
	stateMeta StateMeta,
	recent []Turn,
	recentMeta RecentMeta,
	ttlSeconds int64,
) error {
	recentJSON := make([]string, 0, len(recent))
	for i := range recent {
		raw, err := jsonx.Marshal(recent[i])
		if err != nil {
			return fmt.Errorf("marshal normalized turn: %w", err)
		}

		recentJSON = append(recentJSON, string(raw))
	}

	stateJSON, err := jsonx.Marshal(state)
	if err != nil {
		return fmt.Errorf("marshal normalized state: %w", err)
	}

	builder := client.B()

	commands := []valkey.Completed{
		builder.Del().Key(RecentKey(sid)).Build(),
		builder.Rpush().Key(RecentKey(sid)).Element(recentJSON...).Build(),
		builder.Set().Key(StateKey(sid)).Value(string(stateJSON)).Build(),
		metaHset(builder, sid, stateMeta),
		recentMetaHset(builder, sid, recentMeta),
	}

	if ttlSeconds > 0 {
		for _, key := range []string{RecentKey(sid), StateKey(sid), MetaKey(sid), RecentMetaKey(sid)} {
			commands = append(commands, builder.Expire().Key(key).Seconds(ttlSeconds).Build())
		}
	}

	results := client.DoMulti(ctx, commands...)

	rewriteErr := firstResultError(results...)
	if rewriteErr != nil {
		return fmt.Errorf("apply normalized rewrite: %w", rewriteErr)
	}

	return nil
}

//nolint:gocritic // hash payload은 값으로 받아 builder call-site를 단순하게 유지한다.
func metaHset(builder valkey.Builder, sid string, stateMeta StateMeta) valkey.Completed {
	return builder.Hset().Key(MetaKey(sid)).FieldValue().
		FieldValue("schema_version", strconv.Itoa(stateMeta.SchemaVersion)).
		FieldValue("summary_version", strconv.FormatInt(stateMeta.SummaryVersion, 10)).
		FieldValue("segment_seq", strconv.FormatInt(stateMeta.SegmentSeq, 10)).
		FieldValue("last_compacted_turn_id", strconv.FormatInt(stateMeta.LastCompactedTurnID, 10)).
		FieldValue("last_compacted_exchange_id", strconv.FormatInt(stateMeta.LastCompactedExchangeID, 10)).
		FieldValue("state_hash", stateMeta.StateHash).
		FieldValue("merge_version", strconv.Itoa(stateMeta.MergeVersion)).
		FieldValue("renderer_version", strconv.Itoa(stateMeta.RendererVersion)).
		FieldValue("migration_state", stateMeta.MigrationState).
		FieldValue("updated_at_ms", strconv.FormatInt(stateMeta.UpdatedAt.UnixMilli(), 10)).
		Build()
}

//nolint:gocritic // hash payload은 값으로 받아 builder call-site를 단순하게 유지한다.
func recentMetaHset(builder valkey.Builder, sid string, recentMeta RecentMeta) valkey.Completed {
	command := builder.Hset().Key(RecentMetaKey(sid)).FieldValue().
		FieldValue("turn_seq", strconv.FormatInt(recentMeta.TurnSeq, 10)).
		FieldValue("exchange_seq", strconv.FormatInt(recentMeta.ExchangeSeq, 10)).
		FieldValue("recent_turns_exact", strconv.Itoa(recentMeta.RecentTurnsExact)).
		FieldValue("recent_exchanges_exact", strconv.Itoa(recentMeta.RecentExchangesExact)).
		FieldValue("recent_replay_tokens_est", strconv.Itoa(recentMeta.RecentReplayTokensEst)).
		FieldValue("last_request_input_tokens_actual", strconv.Itoa(recentMeta.LastRequestInputTokens)).
		FieldValue("last_request_output_tokens_actual", strconv.Itoa(recentMeta.LastRequestOutputTokens)).
		FieldValue("last_request_cached_input_tokens", strconv.Itoa(recentMeta.LastRequestCachedInputTokens)).
		FieldValue("last_model", recentMeta.LastModel).
		FieldValue("updated_at_ms", strconv.FormatInt(recentMeta.UpdatedAt.UnixMilli(), 10))
	if recentMeta.OverflowFlag {
		command = command.FieldValue("overflow_flag", "1")
	}

	return command.Build()
}

func normalizeLegacyTurnOrder(turns []legacyTurn) {
	slicesReverse(turns)
}

func backfillTurns(legacyTurns []legacyTurn, estimator TokenEstimator) []Turn {
	turns := make([]Turn, 0, len(legacyTurns))

	var exchangeID int64

	for i := range legacyTurns {
		turnID := int64(i + 1)
		if i%2 == 0 {
			exchangeID++
		}

		turns = append(turns, Turn{
			TurnID:          turnID,
			ExchangeID:      exchangeID,
			Role:            Role(strings.TrimSpace(legacyTurns[i].Role)),
			Content:         legacyTurns[i].Content,
			CreatedAt:       legacyTurns[i].CreatedAt,
			ReplayTokensEst: estimator.Estimate(legacyTurns[i].Content),
		})
	}

	return turns
}

func buildRecentMeta(recent []Turn, usage RequestUsage, model string, now time.Time) RecentMeta {
	meta := RecentMeta{
		RecentTurnsExact:             len(recent),
		RecentExchangesExact:         countRecentExchanges(recent),
		RecentReplayTokensEst:        sumReplayTokens(recent),
		LastRequestInputTokens:       usage.InputTokens,
		LastRequestOutputTokens:      usage.OutputTokens,
		LastRequestCachedInputTokens: usage.CachedInput,
		LastModel:                    model,
		UpdatedAt:                    now,
	}

	if len(recent) > 0 {
		meta.TurnSeq = recent[len(recent)-1].TurnID
		meta.ExchangeSeq = recent[len(recent)-1].ExchangeID
	}

	if len(recent) > DefaultRecentEmergencyCeiling {
		meta.OverflowFlag = true
	}

	return meta
}

func slicesReverse[T any](items []T) {
	for left, right := 0, len(items)-1; left < right; left, right = left+1, right-1 {
		items[left], items[right] = items[right], items[left]
	}
}

func loadSessionTTLSeconds(ctx context.Context, client valkey.Client, key string) (int64, error) {
	resp := client.Do(ctx, client.B().Ttl().Key(key).Build())
	if err := resp.Error(); err != nil {
		return 0, fmt.Errorf("ttl session key: %w", err)
	}

	ttlSeconds, err := resp.AsInt64()
	if err != nil {
		return 0, fmt.Errorf("decode session ttl: %w", err)
	}

	return ttlSeconds, nil
}
