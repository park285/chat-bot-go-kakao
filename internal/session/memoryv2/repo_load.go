package memoryv2

import (
	"context"
	"fmt"
	"strings"

	"github.com/valkey-io/valkey-go"
)

//nolint:gocyclo,gocognit // load는 empty/v2-only/legacy/full snapshot 분기를 한 진입점에서 처리한다.
func (r *ValkeyRepository) LoadOrMigrate(ctx context.Context, sid string) (Snapshot, error) {
	client, err := r.clientOrError()
	if err != nil {
		return Snapshot{}, fmt.Errorf("load repository client: %w", err)
	}

	stateResp, metaResp, recentResp, recentMetaResp := r.loadSnapshotResponses(ctx, client, sid)

	loadErr := firstResultError(stateResp, metaResp, recentResp, recentMetaResp)
	if loadErr != nil {
		return Snapshot{}, fmt.Errorf("load session memory bundle: %w", loadErr)
	}

	recentValues, err := recentResp.AsStrSlice()
	if err != nil && !valkey.IsValkeyNil(err) {
		return Snapshot{}, fmt.Errorf("decode recent list: %w", err)
	}

	stateRaw, err := stateResp.ToString()
	if err != nil && !valkey.IsValkeyNil(err) {
		return Snapshot{}, fmt.Errorf("decode state json: %w", err)
	}

	recentMetaValues, err := recentMetaResp.AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return Snapshot{}, fmt.Errorf("decode recent meta hash: %w", err)
	}

	if strings.TrimSpace(stateRaw) == "" && len(recentMetaValues) > 0 {
		snapshot, decodeErr := decodeV2RecentOnlySnapshot(sid, recentValues, recentMetaValues)
		if decodeErr != nil {
			return Snapshot{}, fmt.Errorf("decode v2 recent-only snapshot: %w", decodeErr)
		}

		return snapshot, nil
	}

	if len(recentValues) == 0 && strings.TrimSpace(stateRaw) == "" {
		return Snapshot{SID: sid}, nil
	}

	if strings.TrimSpace(stateRaw) == "" {
		snapshot, normalizeErr := r.normalizeLegacySession(ctx, client, sid, recentValues)
		if normalizeErr != nil {
			return Snapshot{}, fmt.Errorf("normalize legacy session: %w", normalizeErr)
		}

		return snapshot, nil
	}

	snapshot, decodeErr := decodeSnapshot(sid, stateRaw, metaResp, recentValues, recentMetaResp)
	if decodeErr != nil {
		return Snapshot{}, fmt.Errorf("decode full snapshot: %w", decodeErr)
	}

	return snapshot, nil
}

//nolint:gocritic // 다중 응답은 순서가 중요한 tuple이다.
func (r *ValkeyRepository) loadSnapshotResponses(ctx context.Context, client valkey.Client, sid string) (valkey.ValkeyResult, valkey.ValkeyResult, valkey.ValkeyResult, valkey.ValkeyResult) {
	results := client.DoMulti(ctx,
		client.B().Get().Key(StateKey(sid)).Build(),
		client.B().Hgetall().Key(MetaKey(sid)).Build(),
		client.B().Lrange().Key(RecentKey(sid)).Start(0).Stop(-1).Build(),
		client.B().Hgetall().Key(RecentMetaKey(sid)).Build(),
	)

	return results[0], results[1], results[2], results[3]
}

func firstResultError(results ...valkey.ValkeyResult) error {
	for _, result := range results {
		if err := result.Error(); err != nil && !valkey.IsValkeyNil(err) {
			return fmt.Errorf("result error: %w", err)
		}
	}

	return nil
}
