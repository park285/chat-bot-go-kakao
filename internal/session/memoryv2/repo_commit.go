package memoryv2

import (
	"context"
	"errors"
	"fmt"
	"strconv"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var (
	errRecentTooShort      = errors.New("recent_too_short")
	errPrefixFirstMismatch = errors.New("prefix_first_mismatch")
	errPrefixLastMismatch  = errors.New("prefix_last_mismatch")
)

//nolint:maintidx // compaction commit은 prefix 검증과 Valkey transaction 구성이 한 불변식이라 한 흐름으로 유지한다.
func (r *ValkeyRepository) CommitCompaction(ctx context.Context, params CommitParams) (memtypes.Snapshot, error) {
	client, err := r.clientOrError()
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("commit repository client: %w", err)
	}

	r.sessionLocks.Lock(params.SID)
	defer r.sessionLocks.Unlock(params.SID)

	if prefixErr := r.verifyCommitPrefix(ctx, client, params); prefixErr != nil {
		return memtypes.Snapshot{}, fmt.Errorf("verify commit prefix: %w", prefixErr)
	}

	pinned, err := r.sessionPinned(ctx, client, params.SID)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("load pinned state before commit: %w", err)
	}

	now := r.now()

	if _, txErr := runTransaction(ctx, client, RecentKey(params.SID), func(builder valkey.Builder) []valkey.Completed {
		recentMetaKey := RecentMetaKey(params.SID)
		stateMetaKey := MetaKey(params.SID)
		commands := []valkey.Completed{
			builder.Set().Key(StateKey(params.SID)).Value(params.NewStateJSON).Build(),
			builder.Hset().Key(stateMetaKey).FieldValue().
				FieldValue("summary_version", strconv.FormatInt(params.NextSummaryVersion, 10)).
				FieldValue("segment_seq", strconv.FormatInt(params.NextSegmentSeq, 10)).
				FieldValue("state_hash", params.StateHash).
				FieldValue("last_compacted_turn_id", strconv.FormatInt(params.ToTurnID, 10)).
				FieldValue("last_compacted_exchange_id", strconv.FormatInt(params.ToExchangeID, 10)).
				FieldValue("updated_at_ms", strconv.FormatInt(now.UnixMilli(), 10)).
				Build(),
			builder.Xadd().Key(SegmentsKey(params.SID)).Maxlen().Almost().Threshold(strconv.Itoa(params.SegmentsMaxLen)).Id("*").FieldValue().
				FieldValue("from_turn_id", strconv.FormatInt(params.FromTurnID, 10)).
				FieldValue("to_turn_id", strconv.FormatInt(params.ToTurnID, 10)).
				FieldValue("from_exchange_id", strconv.FormatInt(params.FromExchangeID, 10)).
				FieldValue("to_exchange_id", strconv.FormatInt(params.ToExchangeID, 10)).
				FieldValue("next_summary_version", strconv.FormatInt(params.NextSummaryVersion, 10)).
				FieldValue("segment_summary", params.SegmentSummary).
				FieldValue("patch_json", params.PatchJSON).
				FieldValue("state_hash", params.StateHash).
				FieldValue("checkpoint_state_json", params.CheckpointStateJSON).
				Build(),
			builder.Ltrim().Key(RecentKey(params.SID)).Start(int64(params.BatchTurns)).Stop(-1).Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_turns_exact").Increment(-int64(params.BatchTurns)).Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_exchanges_exact").Increment(-int64(params.BatchExchanges)).Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_replay_tokens_est").Increment(-int64(params.CompactedReplayTokens)).Build(),
			builder.Hdel().Key(recentMetaKey).Field("overflow_flag").Build(),
		}

		if !pinned {
			commands = append(commands,
				builder.Expire().Key(RecentKey(params.SID)).Seconds(int64(params.TTLSeconds)).Build(),
				builder.Expire().Key(recentMetaKey).Seconds(int64(params.TTLSeconds)).Build(),
				builder.Expire().Key(StateKey(params.SID)).Seconds(int64(params.TTLSeconds)).Build(),
				builder.Expire().Key(stateMetaKey).Seconds(int64(params.TTLSeconds)).Build(),
				builder.Expire().Key(SegmentsKey(params.SID)).Seconds(int64(params.TTLSeconds)).Build(),
				builder.Expire().Key(AppliedExchangesKey(params.SID)).Seconds(int64(params.TTLSeconds)).Build(),
			)
		}

		return commands
	}); txErr != nil {
		return memtypes.Snapshot{}, fmt.Errorf("commit compaction transaction: %w", txErr)
	}

	snapshot, err := r.LoadOrMigrate(ctx, params.SID)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("reload snapshot after commit: %w", err)
	}

	return snapshot, nil
}

func (r *ValkeyRepository) verifyCommitPrefix(ctx context.Context, client valkey.Client, params CommitParams) error {
	results := client.DoMulti(ctx,
		client.B().Lindex().Key(RecentKey(params.SID)).Index(0).Build(),
		client.B().Lindex().Key(RecentKey(params.SID)).Index(int64(params.BatchTurns-1)).Build(),
	)
	if len(results) != 2 {
		return fmt.Errorf("load commit prefix: %w", resultCountError("commit prefix", len(results), 2))
	}

	if err := firstResultError(results...); err != nil {
		return fmt.Errorf("load commit prefix: %w", err)
	}

	first, firstErr := results[0].ToString()
	last, lastErr := results[1].ToString()

	if valkey.IsValkeyNil(firstErr) || valkey.IsValkeyNil(lastErr) {
		return errRecentTooShort
	}

	if firstErr != nil {
		return fmt.Errorf("decode commit first prefix: %w", firstErr)
	}

	if lastErr != nil {
		return fmt.Errorf("decode commit last prefix: %w", lastErr)
	}

	if first != params.ExpectedFirstRawJSON {
		return errPrefixFirstMismatch
	}

	if last != params.ExpectedLastRawJSON {
		return errPrefixLastMismatch
	}

	return nil
}
