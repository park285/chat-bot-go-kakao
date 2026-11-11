package memoryv2

import (
	"context"
	"errors"
	"fmt"
	"strings"

	"github.com/valkey-io/valkey-go"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

var errUnsupportedSessionMemorySnapshot = errors.New("unsupported session memory snapshot")

func (r *ValkeyRepository) Load(ctx context.Context, sid string) (memtypes.Snapshot, error) {
	client, err := r.clientOrError()
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("load repository client: %w", err)
	}

	stateResp, metaResp, recentResp, recentMetaResp, err := r.loadSnapshotResponses(ctx, client, sid)
	if err != nil {
		return memtypes.Snapshot{}, fmt.Errorf("load session memory responses: %w", err)
	}

	loadErr := firstResultError(stateResp, metaResp, recentResp, recentMetaResp)
	if loadErr != nil {
		return memtypes.Snapshot{}, fmt.Errorf("load session memory bundle: %w", loadErr)
	}

	recentValues, err := recentResp.AsStrSlice()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent list: %w", err)
	}

	stateRaw, err := stateResp.ToString()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.Snapshot{}, fmt.Errorf("decode state json: %w", err)
	}

	recentMetaValues, err := recentMetaResp.AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return memtypes.Snapshot{}, fmt.Errorf("decode recent meta hash: %w", err)
	}

	if strings.TrimSpace(stateRaw) == "" && len(recentMetaValues) > 0 {
		snapshot, decodeErr := decodeV2RecentOnlySnapshot(sid, recentValues, recentMetaValues)
		if decodeErr != nil {
			return memtypes.Snapshot{}, fmt.Errorf("decode v2 recent-only snapshot: %w", decodeErr)
		}

		return snapshot, nil
	}

	if len(recentValues) == 0 && strings.TrimSpace(stateRaw) == "" {
		return memtypes.Snapshot{SID: sid}, nil
	}

	if strings.TrimSpace(stateRaw) == "" {
		return memtypes.Snapshot{}, errUnsupportedSessionMemorySnapshot
	}

	snapshot, decodeErr := decodeSnapshot(sid, stateRaw, metaResp, recentValues, recentMetaResp)
	if decodeErr != nil {
		return memtypes.Snapshot{}, fmt.Errorf("decode full snapshot: %w", decodeErr)
	}

	return snapshot, nil
}

// LoadRecentMeta는 압축 판정에 쓰는 recent_meta 해시만 읽는다. 번들 형태와 본문은 검증하지 않으며 그 검증은 Load가 맡는다.
func (r *ValkeyRepository) LoadRecentMeta(ctx context.Context, sid string) (memtypes.RecentMeta, error) {
	client, err := r.clientOrError()
	if err != nil {
		return memtypes.RecentMeta{}, fmt.Errorf("load recent meta repository client: %w", err)
	}

	resp := client.Do(ctx, client.B().Hgetall().Key(RecentMetaKey(sid)).Build())
	if respErr := resp.Error(); respErr != nil && !valkey.IsValkeyNil(respErr) {
		return memtypes.RecentMeta{}, fmt.Errorf("load recent meta hash: %w", respErr)
	}

	meta, err := decodeRecentMeta(resp)
	if err != nil {
		return memtypes.RecentMeta{}, fmt.Errorf("decode recent meta hash: %w", err)
	}

	return meta, nil
}

func (r *ValkeyRepository) loadSnapshotResponses(ctx context.Context, client valkey.Client, sid string) (valkey.ValkeyResult, valkey.ValkeyResult, valkey.ValkeyResult, valkey.ValkeyResult, error) {
	results := client.DoMulti(ctx,
		client.B().Get().Key(StateKey(sid)).Build(),
		client.B().Hgetall().Key(MetaKey(sid)).Build(),
		client.B().Lrange().Key(RecentKey(sid)).Start(0).Stop(-1).Build(),
		client.B().Hgetall().Key(RecentMetaKey(sid)).Build(),
	)
	if len(results) != 4 {
		return valkey.ValkeyResult{}, valkey.ValkeyResult{}, valkey.ValkeyResult{}, valkey.ValkeyResult{}, fmt.Errorf("validate load snapshot responses: %w", resultCountError("load snapshot", len(results), 4))
	}

	return results[0], results[1], results[2], results[3], nil
}

func resultCountError(operation string, got, want int) error {
	return fmt.Errorf("%s result count = %d, want %d", operation, got, want)
}

func firstResultError(results ...valkey.ValkeyResult) error {
	for _, result := range results {
		if err := result.Error(); err != nil && !valkey.IsValkeyNil(err) {
			return fmt.Errorf("result error: %w", err)
		}
	}

	return nil
}
