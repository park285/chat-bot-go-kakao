package memoryv2

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/valkey-io/valkey-go"
)

const defaultCatalogRefreshInterval = 30 * time.Second

var (
	repoLuaAppendExec               = valkey.NewLuaScript(LuaAppend)
	repoLuaAppendCatalogRefreshExec = valkey.NewLuaScript(LuaAppendCatalogRefresh)
	errAppendConflict               = errors.New("append_conflict")
)

func (r *ValkeyRepository) AppendExchange(ctx context.Context, params AppendParams) (RecentMeta, error) {
	client, err := r.clientOrError()
	if err != nil {
		return RecentMeta{}, fmt.Errorf("append repository client: %w", err)
	}

	const maxAppendAttempts = 5

	for range maxAppendAttempts {
		recentMeta, appendErr := r.appendExchangeAttempt(ctx, client, params)
		if appendErr == nil {
			return recentMeta, nil
		}

		if isAppendConflict(appendErr) {
			continue
		}

		return RecentMeta{}, fmt.Errorf("append exchange attempt: %w", appendErr)
	}

	return RecentMeta{}, errAppendConflict
}

func (r *ValkeyRepository) appendExchangeAttempt(ctx context.Context, client valkey.Client, params AppendParams) (RecentMeta, error) {
	snapshot, err := r.LoadOrMigrate(ctx, params.SID)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("load session before append: %w", err)
	}

	userTurn, assistTurn := r.completeExchangeTurns(snapshot.RecentMeta, params)

	userJSON, err := json.Marshal(userTurn)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("marshal user turn: %w", err)
	}

	assistJSON, err := json.Marshal(assistTurn)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("marshal assistant turn: %w", err)
	}

	now := r.now()
	if r.beforeAppendExec != nil {
		r.beforeAppendExec()
	}

	resp := repoLuaAppendExec.Exec(ctx, client,
		[]string{
			RecentKey(params.SID),
			RecentMetaKey(params.SID),
			PinnedKey(params.SID),
		},
		[]string{
			string(userJSON),
			string(assistJSON),
			strconv.Itoa(params.TTLSeconds),
			strconv.FormatInt(snapshot.RecentMeta.TurnSeq, 10),
			strconv.FormatInt(snapshot.RecentMeta.ExchangeSeq, 10),
			strconv.FormatInt(assistTurn.TurnID, 10),
			strconv.FormatInt(assistTurn.ExchangeID, 10),
			strconv.Itoa(userTurn.ReplayTokensEst),
			strconv.Itoa(assistTurn.ReplayTokensEst),
			strconv.Itoa(params.Usage.InputTokens),
			strconv.Itoa(params.Usage.OutputTokens),
			strconv.Itoa(params.Usage.CachedInput),
			params.Model,
			strconv.Itoa(r.recentEmergencyCeiling),
			strconv.FormatInt(now.UnixMilli(), 10),
		},
	)

	if respErr := resp.Error(); respErr != nil {
		return RecentMeta{}, fmt.Errorf("append exchange lua: %w", respErr)
	}

	r.refreshAppendCatalogKeys(ctx, client, params, now)

	recentMeta, err := r.loadRecentMeta(ctx, client, params.SID)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("reload recent meta after append: %w", err)
	}

	return recentMeta, nil
}

// append 본문은 이미 커밋된 뒤라 여기서 실패를 에러로 올리면 호출부가 append
// 실패로 오집계하고 managed metadata 증가를 스킵한다. 실패는 warn으로만 남기고,
// index score/active TTL은 다음 append가 같은 갱신을 재시도해 치유된다.
// 성공 시각만 기록해 interval 내 재호출을 건너뛴다(RTT 절감) — 실패는 기록하지
// 않으므로 다음 append가 즉시 재시도하고, interval은 TTL/4를 넘지 않아 active
// pointer touch가 굶지 않는다.
func (r *ValkeyRepository) refreshAppendCatalogKeys(ctx context.Context, client valkey.Client, params AppendParams, now time.Time) {
	throttleKey := params.RoomID + "\x00" + params.UserID + "\x00" + params.SID

	interval := r.catalogRefreshInterval
	if ttlQuarter := time.Duration(params.TTLSeconds) * time.Second / 4; ttlQuarter > 0 && ttlQuarter < interval {
		interval = ttlQuarter
	}

	if last, ok := r.catalogRefreshLast.Load(throttleKey); ok {
		if lastNano, isInt := last.(int64); isInt && now.Sub(time.Unix(0, lastNano)) < interval {
			return
		}
	}

	resp := repoLuaAppendCatalogRefreshExec.Exec(ctx, client,
		[]string{
			SessionIndexKey(params.RoomID, params.UserID),
			ActiveSessionKey(params.RoomID, params.UserID),
		},
		[]string{
			params.SID,
			strconv.FormatInt(now.Unix(), 10),
			strconv.Itoa(params.TTLSeconds),
		},
	)

	err := resp.Error()
	if err == nil {
		r.catalogRefreshLast.Store(throttleKey, now.UnixNano())
		return
	}

	logger := r.logger
	if logger == nil {
		logger = slog.Default()
	}

	logger.Warn("session_append_catalog_refresh_failed",
		slog.Any("error", err),
		slog.String("session_id", params.SID),
		slog.String("room_id", params.RoomID),
		slog.String("user_id", params.UserID),
	)
}

func (r *ValkeyRepository) completeExchangeTurns(recentMeta RecentMeta, params AppendParams) (Turn, Turn) {
	now := r.now()
	exchangeID := recentMeta.ExchangeSeq + 1
	userTurnID := recentMeta.TurnSeq + 1
	assistTurnID := recentMeta.TurnSeq + 2

	userTurn := params.UserTurn
	if userTurn.Role == "" {
		userTurn.Role = RoleUser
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
		assistTurn.Role = RoleAssistant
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

func (r *ValkeyRepository) loadRecentMeta(ctx context.Context, client valkey.Client, sid string) (RecentMeta, error) {
	resp := client.Do(ctx, client.B().Hgetall().Key(RecentMetaKey(sid)).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return RecentMeta{}, fmt.Errorf("load recent meta hash: %w", err)
	}

	meta, err := decodeRecentMeta(resp)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("decode recent meta hash: %w", err)
	}

	if meta.UpdatedAt.IsZero() {
		meta.UpdatedAt = time.Time{}
	}

	return meta, nil
}

func isAppendConflict(err error) bool {
	if err == nil {
		return false
	}

	return strings.Contains(err.Error(), errAppendConflict.Error())
}
