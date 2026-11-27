package memoryv2

import (
	"context"
	"database/sql"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strconv"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var (
	errRecentTooShort      = errors.New("recent_too_short")
	errPrefixFirstMismatch = errors.New("prefix_first_mismatch")
	errPrefixLastMismatch  = errors.New("prefix_last_mismatch")
	errVersionMismatch     = errors.New("session compaction version mismatch")
)

func (r *Repository) CommitCompaction(ctx context.Context, p CommitParams) error {
	if p.BatchTurns <= 0 || p.BatchTurns%2 != 0 || p.BatchExchanges != p.BatchTurns/2 || p.SegmentsMaxLen <= 0 || p.CompactedReplayTokens < 0 {
		return errRecentTooShort
	}

	return r.mutate(ctx, p.SID, func(tx *statedb.Tx) error {
		var owner bool

		if err := tx.QueryRowContext(ctx, commitCompactionSQL, p.SID).Scan(&owner); err != nil {
			return fmt.Errorf("check compaction owner: %w", err)
		}

		if !owner {
			return errContextOwner
		}

		if err := verifyCompactionPrefix(ctx, tx, &p); err != nil {
			return err
		}

		return r.applyCompaction(ctx, tx, &p)
	})
}

func verifyCompactionPrefix(ctx context.Context, tx *statedb.Tx, p *CommitParams) error {
	var (
		first, last string
		from, to    int64
	)

	err := tx.QueryRowContext(ctx, verifyCompactionPrefixSQL, p.SID, p.BatchTurns-1).Scan(&from, &first, &to, &last)

	if errors.Is(err, sql.ErrNoRows) {
		return errRecentTooShort
	}

	if err != nil {
		return fmt.Errorf("read compaction prefix: %w", err)
	}

	if first != p.ExpectedFirstRawJSON || from != p.FromTurnID {
		return errPrefixFirstMismatch
	}

	if last != p.ExpectedLastRawJSON || to != p.ToTurnID {
		return errPrefixLastMismatch
	}

	return nil
}

func (r *Repository) applyCompaction(ctx context.Context, tx *statedb.Tx, p *CommitParams) error {
	var meta memtypes.StateMeta

	if _, err := readMeta(ctx, tx, p.SID, "meta", &meta, true); err != nil {
		return err
	}

	if meta.SummaryVersion+1 != p.NextSummaryVersion || meta.SegmentSeq+1 != p.NextSegmentSeq {
		return errVersionMismatch
	}

	var recent memtypes.RecentMeta

	present, err := readMeta(ctx, tx, p.SID, "recent_meta", &recent, true)
	if err != nil {
		return err
	}

	if !present {
		return errUnsupportedSessionMemorySnapshot
	}

	recent.RecentTurnsExact -= p.BatchTurns
	recent.RecentExchangesExact -= p.BatchExchanges
	recent.RecentReplayTokensEst -= p.CompactedReplayTokens

	recent.OverflowFlag = false

	if recent.RecentTurnsExact < 0 || recent.RecentExchangesExact < 0 || recent.RecentReplayTokensEst < 0 {
		return errUnsupportedSessionMemorySnapshot
	}

	meta = memtypes.StateMeta{SummaryVersion: p.NextSummaryVersion, SegmentSeq: p.NextSegmentSeq, StateHash: p.StateHash, LastCompactedTurnID: p.ToTurnID, LastCompactedExchangeID: p.ToExchangeID, UpdatedAt: r.now().Truncate(time.Millisecond)}
	if err := savePart(ctx, tx, p.SID, "state", p.NewStateJSON); err != nil {
		return err
	}

	if err := saveJSONPart(ctx, tx, p.SID, "meta", &meta); err != nil {
		return err
	}

	if err := saveJSONPart(ctx, tx, p.SID, "recent_meta", &recent); err != nil {
		return err
	}

	if err := saveSegment(ctx, tx, p); err != nil {
		return err
	}

	if _, err := tx.ExecContext(ctx, deleteCompactedItemsSQL, p.SID, p.ToTurnID); err != nil {
		return fmt.Errorf("delete compacted items: %w", err)
	}

	if recent.RecentTurnsExact == 0 {
		if _, err := tx.ExecContext(ctx, deleteCompactedPartsSQL, p.SID); err != nil {
			return fmt.Errorf("delete compacted parts: %w", err)
		}
	}

	return refreshExpiry(ctx, tx, p.SID, p.TTLSeconds)
}

func saveSegment(ctx context.Context, tx *statedb.Tx, p *CommitParams) error {
	if err := savePart(ctx, tx, p.SID, "segments", ""); err != nil {
		return err
	}

	fields := map[string]string{"from_turn_id": strconv.FormatInt(p.FromTurnID, 10), "to_turn_id": strconv.FormatInt(p.ToTurnID, 10), "from_exchange_id": strconv.FormatInt(p.FromExchangeID, 10), "to_exchange_id": strconv.FormatInt(p.ToExchangeID, 10), "next_summary_version": strconv.FormatInt(p.NextSummaryVersion, 10), "segment_summary": p.SegmentSummary, "patch_json": p.PatchJSON, "state_hash": p.StateHash, "checkpoint_state_json": p.CheckpointStateJSON}

	raw, err := jsonv2.Marshal(fields, jsonv2.Deterministic(true))
	if err != nil {
		return errUnsupportedSessionMemorySnapshot
	}

	if _, err = tx.ExecContext(ctx, insertSegmentSQL, p.SID, "v:"+strconv.FormatInt(p.NextSummaryVersion, 10), p.NextSummaryVersion, string(raw)); err != nil {
		return fmt.Errorf("insert summary segment: %w", err)
	}

	_, err = tx.ExecContext(ctx, trimSegmentsSQL, p.SID, p.SegmentsMaxLen)
	if err != nil {
		return fmt.Errorf("trim summary segments: %w", err)
	}

	return nil
}
