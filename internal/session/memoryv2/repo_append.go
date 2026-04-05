package memoryv2

import (
	"context"
	"errors"
	"fmt"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

var (
	repoLuaAppendExec = valkey.NewLuaScript(LuaAppend)
	errAppendConflict = errors.New("append_conflict")
)

//nolint:gocritic // repository contract keeps append params as a value boundary.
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

//nolint:funlen,gocritic // Lua append arguments stay adjacent, and params keep the repository value boundary.
func (r *ValkeyRepository) appendExchangeAttempt(ctx context.Context, client valkey.Client, params AppendParams) (RecentMeta, error) {
	snapshot, err := r.LoadOrMigrate(ctx, params.SID)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("load session before append: %w", err)
	}

	userTurn, assistTurn := r.completeExchangeTurns(snapshot.RecentMeta, params)

	userJSON, err := jsonx.Marshal(userTurn)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("marshal user turn: %w", err)
	}

	assistJSON, err := jsonx.Marshal(assistTurn)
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
			params.SID,
			strconv.FormatInt(now.Unix(), 10),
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
			ActiveSessionKey(params.RoomID, params.UserID),
			SessionIndexKey(params.RoomID, params.UserID),
			strconv.FormatInt(now.UnixMilli(), 10),
		},
	)

	if respErr := resp.Error(); respErr != nil {
		return RecentMeta{}, fmt.Errorf("append exchange lua: %w", respErr)
	}

	recentMeta, err := r.loadRecentMeta(ctx, client, params.SID)
	if err != nil {
		return RecentMeta{}, fmt.Errorf("reload recent meta after append: %w", err)
	}

	return recentMeta, nil
}

//nolint:gocritic // append params와 recent meta는 값으로 받아 파생 turn 계산을 순수 함수 형태로 유지한다.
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
