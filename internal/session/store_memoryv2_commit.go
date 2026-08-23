package session

import (
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func firstNonEmptyString(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func countExchangeGroups(turns []memtypes.Turn) int {
	if len(turns) == 0 {
		return 0
	}

	count := 1
	current := turns[0].ExchangeID

	for i := 1; i < len(turns); i++ {
		if turns[i].ExchangeID == current {
			continue
		}

		count++

		current = turns[i].ExchangeID
	}

	return count
}

func hashStateJSON(raw []byte) string {
	sum := sha256.Sum256(raw)
	return hex.EncodeToString(sum[:])
}

func sessionScopeID(roomID, threadID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(threadID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return strings.Join(parts, ":")
}

func buildMemoryV2CommitParams(
	sid string,
	snapshot *memtypes.Snapshot,
	prefix []memtypes.Turn,
	replay int,
	patch *memtypes.Patch,
	nextState *memtypes.CanonicalState,
	ttlSeconds int,
) (memoryv2.CommitParams, error) {
	stateJSON, err := jsonv2.Marshal(nextState, jsonv2.Deterministic(true))
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal compacted state: %w", err)
	}

	firstRaw, err := marshalMemoryTurn(&prefix[0])
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal first compacted turn: %w", err)
	}

	lastRaw, err := marshalMemoryTurn(&prefix[len(prefix)-1])
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal last compacted turn: %w", err)
	}

	patchJSON, err := marshalMemoryPatch(patch)
	if err != nil {
		return memoryv2.CommitParams{}, fmt.Errorf("marshal compacted patch: %w", err)
	}

	return memoryv2.CommitParams{
		SID:                   sid,
		NewStateJSON:          string(stateJSON),
		StateHash:             hashStateJSON(stateJSON),
		NextSummaryVersion:    snapshot.StateMeta.SummaryVersion + 1,
		NextSegmentSeq:        snapshot.StateMeta.SegmentSeq + 1,
		BatchTurns:            len(prefix),
		BatchExchanges:        countExchangeGroups(prefix),
		CompactedReplayTokens: replay,
		ExpectedFirstRawJSON:  firstRaw,
		ExpectedLastRawJSON:   lastRaw,
		FromTurnID:            prefix[0].TurnID,
		ToTurnID:              prefix[len(prefix)-1].TurnID,
		FromExchangeID:        prefix[0].ExchangeID,
		ToExchangeID:          prefix[len(prefix)-1].ExchangeID,
		PatchJSON:             patchJSON,
		SegmentSummary:        patch.SegmentSummary,
		TTLSeconds:            ttlSeconds,
		SegmentsMaxLen:        256,
	}, nil
}

func marshalMemoryTurn(turn *memtypes.Turn) (string, error) {
	raw, err := jsonv2.Marshal(turn)
	if err != nil {
		return "", fmt.Errorf("marshal memory turn: %w", err)
	}

	return string(raw), nil
}

func marshalMemoryPatch(patch *memtypes.Patch) (string, error) {
	raw, err := jsonv2.Marshal(patch)
	if err != nil {
		return "", fmt.Errorf("marshal memory patch: %w", err)
	}

	return string(raw), nil
}
