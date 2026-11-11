package memoryv2

import (
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const defaultCatalogRefreshInterval = 30 * time.Second

func (r *ValkeyRepository) AppendExchange(ctx context.Context, params AppendParams) error {
	client, err := r.clientOrError()
	if err != nil {
		return fmt.Errorf("append repository client: %w", err)
	}

	r.sessionLocks.Lock(params.SID)
	defer r.sessionLocks.Unlock(params.SID)

	params.IdempotencyKey = strings.TrimSpace(params.IdempotencyKey)

	precheck, err := r.loadAppendPrecheck(ctx, client, params.SID, params.IdempotencyKey)
	if err != nil {
		return fmt.Errorf("load session before append: %w", err)
	}

	if precheck.applied {
		return nil
	}

	userTurn, assistTurn := r.completeExchangeTurns(precheck.recentMeta, params)

	userJSON, err := jsonv2.Marshal(userTurn)
	if err != nil {
		return fmt.Errorf("marshal user turn: %w", err)
	}

	assistJSON, err := jsonv2.Marshal(assistTurn)
	if err != nil {
		return fmt.Errorf("marshal assistant turn: %w", err)
	}

	now := r.now()

	recentLen, err := r.runAppendExchangeTransaction(ctx, client, params, userTurn, assistTurn, userJSON, assistJSON, now, precheck.pinned)
	if err != nil {
		return fmt.Errorf("run append exchange transaction: %w", err)
	}

	if recentLen > int64(r.recentEmergencyCeiling) {
		resp := client.Do(ctx, client.B().Hset().Key(RecentMetaKey(params.SID)).FieldValue().FieldValue("overflow_flag", "1").Build())
		if respErr := resp.Error(); respErr != nil {
			r.logAppendPostCommitError("session_append_overflow_flag_failed", params, respErr)
		}
	}

	r.refreshAppendCatalogKeys(ctx, client, params, now)

	return nil
}

type appendPrecheck struct {
	applied    bool
	recentMeta memtypes.RecentMeta
	pinned     bool
}

// loadAppendPrecheck는 멱등 marker, 순번, 번들 형태, pin 여부를 한 번의 왕복으로 읽는다.
// 멱등 판정은 process-local session lock과 단일 writer guard를 전제로 한다.
// 여러 writer가 생기면 원자적 compare-and-append 프로토콜로 다시 설계해야 한다.
func (r *ValkeyRepository) loadAppendPrecheck(ctx context.Context, client valkey.Client, sid, idempotencyKey string) (appendPrecheck, error) {
	commands := make([]valkey.Completed, 0, 5)

	if idempotencyKey != "" {
		commands = append(commands, client.B().Sismember().Key(AppliedExchangesKey(sid)).Member(idempotencyKey).Build())
	}

	commands = append(commands,
		client.B().Hgetall().Key(RecentMetaKey(sid)).Build(),
		client.B().Llen().Key(RecentKey(sid)).Build(),
		client.B().Exists().Key(StateKey(sid)).Build(),
		client.B().Exists().Key(PinnedKey(sid)).Build(),
	)

	results := client.DoMulti(ctx, commands...)
	if len(results) != len(commands) {
		return appendPrecheck{}, fmt.Errorf("validate append precheck responses: %w", resultCountError("append precheck", len(results), len(commands)))
	}

	if idempotencyKey == "" {
		return decodeAppendBundlePrecheck(results)
	}

	applied, err := results[0].AsBool()
	if err != nil {
		return appendPrecheck{}, fmt.Errorf("read applied exchanges: %w", err)
	}

	if applied {
		return appendPrecheck{applied: true}, nil
	}

	return decodeAppendBundlePrecheck(results[1:])
}

// decodeAppendBundlePrecheck는 state와 recent_meta 없이 recent만 있는 번들을 Load와 같은 기준으로 거절한다.
// 턴과 state 본문은 읽지 않으므로 그 손상은 Load가 잡는다.
func decodeAppendBundlePrecheck(results []valkey.ValkeyResult) (appendPrecheck, error) {
	recentMetaValues, err := results[0].AsStrMap()
	if err != nil && !valkey.IsValkeyNil(err) {
		return appendPrecheck{}, fmt.Errorf("load recent meta hash: %w", err)
	}

	recentMeta, err := decodeRecentMetaMap(recentMetaValues)
	if err != nil {
		return appendPrecheck{}, fmt.Errorf("decode recent meta hash: %w", err)
	}

	recentLen, err := results[1].AsInt64()
	if err != nil {
		return appendPrecheck{}, fmt.Errorf("load recent length: %w", err)
	}

	stateExists, err := results[2].AsInt64()
	if err != nil {
		return appendPrecheck{}, fmt.Errorf("load state key: %w", err)
	}

	if recentLen > 0 && stateExists == 0 && len(recentMetaValues) == 0 {
		return appendPrecheck{}, errUnsupportedSessionMemorySnapshot
	}

	pinned, err := results[3].AsInt64()
	if err != nil {
		return appendPrecheck{}, fmt.Errorf("load pinned key: %w", err)
	}

	return appendPrecheck{recentMeta: recentMeta, pinned: pinned > 0}, nil
}

func (r *ValkeyRepository) runAppendExchangeTransaction(
	ctx context.Context,
	client valkey.Client,
	params AppendParams,
	userTurn, assistTurn memtypes.Turn,
	userJSON, assistJSON []byte,
	now time.Time,
	pinned bool,
) (int64, error) {
	expectedResultCount := 0

	execResults, err := runTransaction(ctx, client, RecentKey(params.SID), func(builder valkey.Builder) []valkey.Completed {
		recentMetaKey := RecentMetaKey(params.SID)
		commands := []valkey.Completed{
			builder.Rpush().Key(RecentKey(params.SID)).Element(string(userJSON), string(assistJSON)).Build(),
			builder.Hset().Key(recentMetaKey).FieldValue().
				FieldValue("turn_seq", strconv.FormatInt(assistTurn.TurnID, 10)).
				FieldValue("exchange_seq", strconv.FormatInt(assistTurn.ExchangeID, 10)).
				FieldValue("last_request_input_tokens_actual", strconv.Itoa(params.Usage.InputTokens)).
				FieldValue("last_request_output_tokens_actual", strconv.Itoa(params.Usage.OutputTokens)).
				FieldValue("last_request_cached_input_tokens", strconv.Itoa(params.Usage.CachedInput)).
				FieldValue("last_model", params.Model).
				FieldValue("updated_at_ms", strconv.FormatInt(now.UnixMilli(), 10)).
				Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_turns_exact").Increment(2).Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_exchanges_exact").Increment(1).Build(),
			builder.Hincrby().Key(recentMetaKey).Field("recent_replay_tokens_est").Increment(int64(userTurn.ReplayTokensEst + assistTurn.ReplayTokensEst)).Build(),
		}

		if params.IdempotencyKey != "" {
			commands = append(commands, builder.Sadd().Key(AppliedExchangesKey(params.SID)).Member(params.IdempotencyKey).Build())
		}

		if !pinned {
			// 번들 일부만 갱신하면 CommitCompaction만 손대는 state/meta/segments가 먼저 만료되고,
			// Load가 그 세션을 압축된 적 없는 세션으로 읽어 오류 없이 빈 상태를 돌려준다.
			for _, key := range SessionBundleKeys(params.SID) {
				commands = append(commands, builder.Expire().Key(key).Seconds(int64(params.TTLSeconds)).Build())
			}
		}

		expectedResultCount = len(commands)

		return commands
	})
	if err != nil {
		return 0, fmt.Errorf("append exchange transaction: %w", err)
	}

	if len(execResults) != expectedResultCount || len(execResults) == 0 {
		return 0, fmt.Errorf("validate append exchange transaction: %w", resultCountError("append exchange transaction", len(execResults), expectedResultCount))
	}

	recentLen, err := execResults[0].AsInt64()
	if err != nil {
		return 0, fmt.Errorf("decode append length: %w", err)
	}

	return recentLen, nil
}

// append 본문은 이미 커밋된 뒤라 여기서 실패를 에러로 올리면 호출부가 append
// 실패로 오집계하고 managed metadata 증가를 스킵한다. 실패는 warn으로만 남기고,
// index score/active TTL은 다음 append가 같은 갱신을 재시도해 치유된다.
// 성공 시각만 기록해 interval 내 재호출을 건너뛴다(RTT 절감). 실패는 기록하지 않는다.
// 다음 append가 즉시 재시도하고, interval은 TTL/4를 넘지 않아 active
// pointer touch가 굶지 않는다.
func (r *ValkeyRepository) refreshAppendCatalogKeys(ctx context.Context, client valkey.Client, params AppendParams, now time.Time) {
	if !params.ManagedSession {
		return
	}

	throttleKey := params.RoomID + "\x00" + params.UserID + "\x00" + params.SID

	interval := r.catalogRefreshInterval
	if ttlQuarter := time.Duration(params.TTLSeconds) * time.Second / 4; ttlQuarter > 0 && ttlQuarter < interval {
		interval = ttlQuarter
	}

	if r.catalogRefreshLast.suppressed(throttleKey, now, interval) {
		return
	}

	activeKey := ActiveSessionKey(params.RoomID, params.UserID)
	results := client.DoMulti(ctx,
		client.B().Zadd().Key(SessionIndexKey(params.RoomID, params.UserID)).ScoreMember().ScoreMember(float64(now.Unix()), params.SID).Build(),
		client.B().Get().Key(activeKey).Build(),
	)

	if len(results) != 2 {
		r.logAppendCatalogRefreshError(params, resultCountError("append catalog refresh", len(results), 2))

		return
	}

	err := firstResultError(results...)
	if err == nil {
		activeSID, getErr := results[1].ToString()
		if getErr != nil && !valkey.IsValkeyNil(getErr) {
			err = fmt.Errorf("decode active session pointer: %w", getErr)
		} else if getErr == nil && activeSID == params.SID {
			// GET과 EXPIRE 사이 active pointer가 바뀌면 다른 live pointer TTL이 한 번 연장될 수 있다.
			err = client.Do(ctx, client.B().Expire().Key(activeKey).Seconds(int64(params.TTLSeconds)).Build()).Error()
		}
	}

	if err == nil {
		r.catalogRefreshLast.mark(throttleKey, now, interval)

		return
	}

	r.logAppendCatalogRefreshError(params, err)
}

func (r *ValkeyRepository) logAppendCatalogRefreshError(params AppendParams, err error) {
	r.logAppendPostCommitError("session_append_catalog_refresh_failed", params, err)
}

func (r *ValkeyRepository) logAppendPostCommitError(event string, params AppendParams, err error) {
	logger := r.logger
	if logger == nil {
		logger = slog.Default()
	}

	logger.Warn(event,
		slog.Any("error", err),
		slog.String("session_id_ref", privacylog.Ref(params.SID)),
		slog.String("room_id", params.RoomID),
		slog.String("user_id", privacylog.Ref(params.UserID)),
	)
}

func (r *ValkeyRepository) completeExchangeTurns(recentMeta memtypes.RecentMeta, params AppendParams) (memtypes.Turn, memtypes.Turn) {
	now := r.now()
	exchangeID := recentMeta.ExchangeSeq + 1
	userTurnID := recentMeta.TurnSeq + 1
	assistTurnID := recentMeta.TurnSeq + 2

	userTurn := params.UserTurn
	if userTurn.Role == "" {
		userTurn.Role = memtypes.RoleUser
	}

	userTurn.TurnID = userTurnID
	userTurn.ExchangeID = exchangeID

	if userTurn.CreatedAt.IsZero() {
		userTurn.CreatedAt = now
	}

	if userTurn.ReplayTokensEst <= 0 {
		userTurn.ReplayTokensEst = r.estimator.Estimate(userTurn.Content)
	}

	assistTurn := params.AssistTurn
	if assistTurn.Role == "" {
		assistTurn.Role = memtypes.RoleAssistant
	}

	assistTurn.TurnID = assistTurnID
	assistTurn.ExchangeID = exchangeID

	if assistTurn.CreatedAt.IsZero() {
		assistTurn.CreatedAt = now
	}

	if assistTurn.ReplayTokensEst <= 0 {
		assistTurn.ReplayTokensEst = r.estimator.Estimate(assistTurn.Content)
	}

	return userTurn, assistTurn
}

func (r *ValkeyRepository) sessionPinned(ctx context.Context, client valkey.Client, sid string) (bool, error) {
	resp := client.Do(ctx, client.B().Exists().Key(PinnedKey(sid)).Build())
	if err := resp.Error(); err != nil {
		return false, fmt.Errorf("load pinned key: %w", err)
	}

	exists, err := resp.AsInt64()
	if err != nil {
		return false, fmt.Errorf("decode pinned key: %w", err)
	}

	return exists > 0, nil
}
