package memoryv2

import (
	"context"
	"fmt"
	"strconv"

	"github.com/valkey-io/valkey-go"
)

var luaCommitExec = valkey.NewLuaScript(LuaCommit)

//nolint:gocritic // commit params는 boundary payload라 값으로 받아 호출부를 단순화한다.
func (r *ValkeyRepository) CommitCompaction(ctx context.Context, params CommitParams) (Snapshot, error) {
	client, err := r.clientOrError()
	if err != nil {
		return Snapshot{}, fmt.Errorf("commit repository client: %w", err)
	}

	resp := luaCommitExec.Exec(ctx, client,
		[]string{
			RecentKey(params.SID),
			RecentMetaKey(params.SID),
			StateKey(params.SID),
			MetaKey(params.SID),
			SegmentsKey(params.SID),
			PinnedKey(params.SID),
		},
		[]string{
			params.NewStateJSON,
			params.StateHash,
			strconv.FormatInt(params.NextSummaryVersion, 10),
			strconv.FormatInt(params.NextSegmentSeq, 10),
			strconv.Itoa(params.BatchTurns),
			strconv.Itoa(params.BatchExchanges),
			strconv.Itoa(params.CompactedReplayTokens),
			params.ExpectedFirstRawJSON,
			params.ExpectedLastRawJSON,
			strconv.FormatInt(params.FromTurnID, 10),
			strconv.FormatInt(params.ToTurnID, 10),
			strconv.FormatInt(params.FromExchangeID, 10),
			strconv.FormatInt(params.ToExchangeID, 10),
			params.PatchJSON,
			params.SegmentSummary,
			params.CheckpointStateJSON,
			strconv.Itoa(params.TTLSeconds),
			strconv.Itoa(params.SegmentsMaxLen),
			strconv.FormatInt(r.now().UnixMilli(), 10),
		},
	)

	commitErr := resp.Error()
	if commitErr != nil {
		return Snapshot{}, fmt.Errorf("commit compaction lua: %w", commitErr)
	}

	snapshot, err := r.LoadOrMigrate(ctx, params.SID)
	if err != nil {
		return Snapshot{}, fmt.Errorf("reload snapshot after commit: %w", err)
	}

	return snapshot, nil
}
