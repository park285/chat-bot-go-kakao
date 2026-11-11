package draw

import (
	"context"
	"errors"
	"fmt"
	"math"
	"strconv"
	"time"

	"github.com/valkey-io/valkey-go"
)

// 인덱스 키는 상태 키와 같은 접두어 아래에 있지만 hash tag가 없어 SCAN 재구성 대상에서 빠진다.
const (
	drawStateIndexExpiryKey = drawStateKeyPrefix + "index:expiry"
	drawStateIndexBytesKey  = drawStateKeyPrefix + "index:bytes"
	drawStateIndexReadyKey  = drawStateKeyPrefix + "index:ready"
)

var errDrawStateIndexClusterMode = errors.New("draw state index requires a standalone or sentinel Valkey client")

// indexedUsage는 만료된 인덱스 항목을 지운 뒤 replacements를 뺀 전역·사용자별 사용량을 인덱스에서 읽는다.
// 호출자가 s.mu를 잡고 있어야 한다.
func (s *ValkeyDrawStateStore) indexedUsage(
	ctx context.Context,
	replacements map[string]struct{},
	userKey string,
	limits drawStateLimits,
	now time.Time,
) (drawStateUsage, error) {
	// 고정 인덱스 키와 room·user hash tag 상태 키를 한 MULTI에 묶으므로 cluster slot이 갈리는 client는 쓸 수 없다.
	if s.client.Mode() == valkey.ClientModeCluster {
		return drawStateUsage{}, errDrawStateIndexClusterMode
	}

	if err := s.ensureIndex(ctx, now); err != nil {
		return drawStateUsage{}, err
	}

	if err := s.pruneExpiredIndex(ctx, now); err != nil {
		return drawStateUsage{}, err
	}

	sizes, err := s.client.Do(ctx, s.client.B().Hgetall().Key(drawStateIndexBytesKey).Build()).AsIntMap()
	if err != nil {
		return drawStateUsage{}, fmt.Errorf("read draw state index: %w", err)
	}

	return drawStateUsageFromSizes(sizes, replacements, userKey, limits)
}

func drawStateUsageFromSizes(
	sizes map[string]int64,
	replacements map[string]struct{},
	userKey string,
	limits drawStateLimits,
) (drawStateUsage, error) {
	encodedUserKey := escapeDrawStateKeyPart(userKey)

	var usage drawStateUsage

	for key, rawBytes := range sizes {
		if _, replaced := replacements[key]; replaced {
			continue
		}

		if rawBytes > int64(limits.maxEncodedRecordBytes) {
			return drawStateUsage{}, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("existing encoded record bytes", int(rawBytes), limits.maxEncodedRecordBytes))
		}

		usage.records++

		usage.encodedBytes += int(rawBytes)

		if drawStateKeyUserPart(key) == encodedUserKey {
			usage.userRecords++

			usage.userBytes += int(rawBytes)
		}
	}

	if usage.records > limits.maxRecords {
		return drawStateUsage{}, fmt.Errorf("%w: %s", ErrDrawStateLimitExceeded, drawStateLimitDetail("existing global record count", usage.records, limits.maxRecords))
	}

	return usage, nil
}

func (s *ValkeyDrawStateStore) ensureIndex(ctx context.Context, now time.Time) error {
	ready, err := s.client.Do(ctx, s.client.B().Exists().Key(drawStateIndexReadyKey).Build()).AsInt64()
	if err != nil {
		return fmt.Errorf("check draw state index marker: %w", err)
	}

	if ready == 1 {
		return nil
	}

	return s.rebuildIndex(ctx, now)
}

// rebuildIndex는 배포 직후나 인덱스 유실 뒤 표식이 없을 때만 SCAN으로 인덱스를 한 번 다시 만들고 표식을 둔다.
// 단일 writer-guard 소유자가 s.mu 아래에서 부르므로 SCAN과 교체 사이에 다른 상태 쓰기가 끼지 않는다.
func (s *ValkeyDrawStateStore) rebuildIndex(ctx context.Context, now time.Time) error {
	keys, err := s.scanStateKeys(ctx)
	if err != nil {
		return fmt.Errorf("scan draw state keys: %w", err)
	}

	entries, err := s.measureStateKeys(ctx, keys, now)
	if err != nil {
		return err
	}

	builder := s.client.B()
	commands := []drawStateTransactionCommand{{
		command: builder.Del().Key(drawStateIndexExpiryKey, drawStateIndexBytesKey).Build(),
		subject: "draw state index reset",
	}}

	if len(entries) > 0 {
		expiries := builder.Zadd().Key(drawStateIndexExpiryKey).ScoreMember()
		sizes := builder.Hset().Key(drawStateIndexBytesKey).FieldValue()

		for _, entry := range entries {
			expiries = expiries.ScoreMember(entry.expiresAt, entry.key)
			sizes = sizes.FieldValue(entry.key, strconv.FormatInt(entry.bytes, 10))
		}

		commands = append(commands,
			drawStateTransactionCommand{command: expiries.Build(), subject: "draw state index expiry"},
			drawStateTransactionCommand{command: sizes.Build(), subject: "draw state index bytes"},
		)
	}

	commands = append(commands, drawStateTransactionCommand{
		command: builder.Set().Key(drawStateIndexReadyKey).Value("1").Build(),
		subject: "draw state index marker",
		wantOK:  true,
	})

	if err := s.runTransaction(ctx, commands); err != nil {
		return fmt.Errorf("rebuild draw state index: %w", err)
	}

	return nil
}

type drawStateIndexEntry struct {
	key       string
	expiresAt float64
	bytes     int64
}

// measureStateKeys는 SCAN 뒤 사라진 키를 빼고 남은 키의 만료 시각과 크기를 읽는다. TTL이 없는 키는 지워질 때까지
// 상한에 계속 세도록 만료 시각을 +Inf로 둔다.
func (s *ValkeyDrawStateStore) measureStateKeys(ctx context.Context, keys []string, now time.Time) ([]drawStateIndexEntry, error) {
	if len(keys) == 0 {
		return nil, nil
	}

	commands := make([]valkey.Completed, 0, 2*len(keys))
	for _, key := range keys {
		commands = append(commands, s.client.B().Pttl().Key(key).Build(), s.client.B().Strlen().Key(key).Build())
	}

	values := s.client.DoMulti(ctx, commands...)
	if len(values) != len(commands) {
		return nil, fmt.Errorf("draw state usage response count %d, want %d", len(values), len(commands))
	}

	entries := make([]drawStateIndexEntry, 0, len(keys))

	for i, key := range keys {
		remaining, ttlErr := values[2*i].AsInt64()
		if ttlErr != nil {
			return nil, fmt.Errorf("measure draw state record %q expiry: %w", key, ttlErr)
		}

		rawBytes, sizeErr := values[2*i+1].AsInt64()
		if sizeErr != nil {
			return nil, fmt.Errorf("measure draw state usage record %q: %w", key, sizeErr)
		}

		if remaining == -2 || rawBytes == 0 {
			continue
		}

		expiresAt := math.Inf(1)

		if remaining >= 0 {
			expiresAt = float64(now.UnixMilli() + remaining)
		}

		entries = append(entries, drawStateIndexEntry{key: key, expiresAt: expiresAt, bytes: rawBytes})
	}

	return entries, nil
}

func (s *ValkeyDrawStateStore) scanStateKeys(ctx context.Context) ([]string, error) {
	seen := make(map[string]struct{})
	keys := make([]string, 0)

	nodes := s.client.Nodes()
	if len(nodes) == 0 {
		nodes = map[string]valkey.Client{"default": s.client}
	}

	for nodeName, client := range nodes {
		var cursor uint64

		for {
			scan, err := client.Do(ctx, client.B().Scan().Cursor(cursor).Match(drawStateKeyPrefix+"*").Count(128).Build()).AsScanEntry()
			if err != nil {
				return nil, fmt.Errorf("scan draw state records on node %q: %w", nodeName, err)
			}

			for _, key := range scan.Elements {
				if !isTaggedDrawStateKey(key) {
					continue
				}

				if _, duplicate := seen[key]; duplicate {
					continue
				}

				seen[key] = struct{}{}
				keys = append(keys, key)
			}

			cursor = scan.Cursor
			if cursor == 0 {
				break
			}
		}
	}

	return keys, nil
}

// pruneExpiredIndex는 Valkey가 이미 만료시킨 상태 키의 인덱스 항목을 지운다. Valkey는 만료 시각과 같은 순간까지
// 키를 살려 두므로 만료 시각이 now보다 앞선 항목만 지운다.
func (s *ValkeyDrawStateStore) pruneExpiredIndex(ctx context.Context, now time.Time) error {
	expired, err := s.client.Do(ctx, s.client.B().Zrange().Key(drawStateIndexExpiryKey).
		Min("-inf").Max("("+strconv.FormatInt(now.UnixMilli(), 10)).Byscore().Build()).AsStrSlice()
	if err != nil {
		return fmt.Errorf("read expired draw state index entries: %w", err)
	}

	if len(expired) == 0 {
		return nil
	}

	if err := s.runTransaction(ctx, []drawStateTransactionCommand{
		{command: s.client.B().Zrem().Key(drawStateIndexExpiryKey).Member(expired...).Build(), subject: "draw state index expiry"},
		{command: s.client.B().Hdel().Key(drawStateIndexBytesKey).Field(expired...).Build(), subject: "draw state index bytes"},
	}); err != nil {
		return fmt.Errorf("prune expired draw state index entries: %w", err)
	}

	return nil
}

func (s *ValkeyDrawStateStore) runTransaction(ctx context.Context, commands []drawStateTransactionCommand) error {
	if err := s.client.Dedicated(func(client valkey.DedicatedClient) error {
		return runDrawStateTransaction(ctx, client, commands)
	}); err != nil {
		return fmt.Errorf("run draw state transaction on dedicated connection: %w", err)
	}

	return nil
}
