package memoryv2

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"math"
	"strconv"
	"strings"
	"time"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var errContextOwner = errors.New("session context owner unavailable")

func (r *Repository) AppendExchange(ctx context.Context, p AppendParams) error {
	p.IdempotencyKey = strings.TrimSpace(p.IdempotencyKey)

	return r.mutate(ctx, p.SID, func(tx *statedb.Tx) error {
		meta, applied, err := readAppendWindow(ctx, tx, &p)
		if err != nil || applied {
			return err
		}

		return r.appendWindow(ctx, tx, &p, meta)
	})
}

func readAppendWindow(ctx context.Context, tx *statedb.Tx, p *AppendParams) (memtypes.RecentMeta, bool, error) {
	var (
		owner, applied, recent bool
		compactParts           int
		first, last            int64
		raw                    []byte
		meta                   memtypes.RecentMeta
	)

	err := tx.QueryRowContext(ctx, readAppendWindowSQL,
		p.SID, p.RoomID, p.UserID, p.IdempotencyKey).Scan(&owner, &applied, &raw, &recent, &compactParts, &first, &last)
	if err != nil {
		return meta, false, fmt.Errorf("read append window: %w", err)
	}

	if !owner {
		return meta, false, errContextOwner
	}

	if applied {
		return meta, true, nil
	}

	if raw == nil {
		if recent || compactParts != 0 {
			return meta, false, errUnsupportedSessionMemorySnapshot
		}

		return meta, false, nil
	}

	if err := jsonv2.Unmarshal(raw, &meta, jsonv2.RejectUnknownMembers(true)); err != nil || !validRecentCounters(&meta) ||
		!matchesWindow(&meta, recent, compactParts, first, last) {
		return meta, false, errUnsupportedSessionMemorySnapshot
	}

	return meta, false, nil
}

func matchesWindow(meta *memtypes.RecentMeta, recent bool, compactParts int, first, last int64) bool {
	compacted := meta.TurnSeq - int64(meta.RecentTurnsExact)
	if (compacted == 0 && compactParts != 0) || (compacted > 0 && compactParts != 3) {
		return false
	}

	if meta.RecentTurnsExact == 0 {
		return !recent && first == 0 && last == 0
	}

	return recent && first == compacted+1 && last == meta.TurnSeq
}

func (r *Repository) appendWindow(ctx context.Context, tx *statedb.Tx, p *AppendParams, meta memtypes.RecentMeta) error {
	user, assist := r.completeExchangeTurns(&meta, p)
	if !validAppendPair(&meta, &user, &assist, &p.Usage) {
		return errUnsupportedSessionMemorySnapshot
	}

	userJSON, writeErr := jsonv2.Marshal(&user)
	if writeErr != nil {
		return errUnsupportedSessionMemorySnapshot
	}

	assistJSON, writeErr := jsonv2.Marshal(&assist)
	if writeErr != nil {
		return errUnsupportedSessionMemorySnapshot
	}

	meta.TurnSeq = assist.TurnID
	meta.ExchangeSeq = assist.ExchangeID

	meta.RecentTurnsExact += 2
	meta.RecentExchangesExact++

	meta.RecentReplayTokensEst += user.ReplayTokensEst + assist.ReplayTokensEst

	meta.LastRequestInputTokens = p.Usage.InputTokens
	meta.LastRequestOutputTokens = p.Usage.OutputTokens
	meta.LastRequestCachedInputTokens = p.Usage.CachedInput
	meta.LastModel = p.Model

	now := r.now()

	meta.UpdatedAt = now.Truncate(time.Millisecond)
	meta.OverflowFlag = meta.OverflowFlag || meta.RecentTurnsExact > r.recentEmergencyCeiling

	if err := saveJSONPart(ctx, tx, p.SID, "recent_meta", &meta); err != nil {
		return err
	}

	if err := savePart(ctx, tx, p.SID, "recent", ""); err != nil {
		return err
	}

	_, writeErr = tx.ExecContext(ctx, insertRecentItemsSQL, p.SID, strconv.FormatInt(user.TurnID, 10), user.TurnID, string(userJSON), strconv.FormatInt(assist.TurnID, 10), assist.TurnID, string(assistJSON))
	if writeErr != nil {
		return fmt.Errorf("insert recent turns: %w", writeErr)
	}

	if p.IdempotencyKey != "" {
		if err := savePart(ctx, tx, p.SID, "applied_exchanges", ""); err != nil {
			return err
		}

		if _, writeErr = tx.ExecContext(ctx, insertAppliedExchangeSQL, p.SID, p.IdempotencyKey); writeErr != nil {
			return fmt.Errorf("insert applied exchange: %w", writeErr)
		}
	}

	return finishAppend(ctx, tx, p, now)
}

func finishAppend(ctx context.Context, tx *statedb.Tx, p *AppendParams, now time.Time) error {
	if err := refreshExpiry(ctx, tx, p.SID, p.TTLSeconds); err != nil {
		return err
	}

	touched, err := TouchSessionCatalog(ctx, tx, CatalogTouch{
		RoomID: p.RoomID, UserID: p.UserID, SessionID: p.SID,
		Activity: float64(now.Unix()), TTL: time.Duration(p.TTLSeconds) * time.Second,
	})
	if err != nil {
		return err
	}

	if !touched {
		return errContextOwner
	}

	return nil
}

func validAppendPair(meta *memtypes.RecentMeta, user, assist *memtypes.Turn, usage *memtypes.RequestUsage) bool {
	return user.Role == memtypes.RoleUser && assist.Role == memtypes.RoleAssistant && meta.TurnSeq <= math.MaxInt64-2 &&
		usage.InputTokens >= 0 && usage.OutputTokens >= 0 && usage.CachedInput >= 0 &&
		user.ReplayTokensEst >= 0 && assist.ReplayTokensEst >= 0 &&
		user.ReplayTokensEst <= math.MaxInt-meta.RecentReplayTokensEst-assist.ReplayTokensEst
}

func saveJSONPart(ctx context.Context, tx *statedb.Tx, sid, part string, value any) error {
	raw, err := jsonv2.Marshal(value)
	if err != nil {
		return errUnsupportedSessionMemorySnapshot
	}

	return savePart(ctx, tx, sid, part, string(raw))
}

func (r *Repository) completeExchangeTurns(recentMeta *memtypes.RecentMeta, params *AppendParams) (memtypes.Turn, memtypes.Turn) {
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
