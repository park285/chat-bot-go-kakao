package session

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strings"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func firstNonEmptyString(values ...string) string {
	for _, value := range values {
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}
	}

	return ""
}

func countExchangeGroups(turns []memoryv2.Turn) int {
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
	snapshot *memoryv2.Snapshot,
	prefix []memoryv2.Turn,
	replay int,
	patch *memoryv2.Patch,
	nextState *memoryv2.CanonicalState,
	ttlSeconds int,
) (memoryv2.CommitParams, error) {
	stateJSON, err := jsonx.Marshal(nextState)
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

func marshalMemoryTurn(turn *memoryv2.Turn) (string, error) {
	raw, err := jsonx.Marshal(turn)
	if err != nil {
		return "", fmt.Errorf("marshal memory turn: %w", err)
	}

	return string(raw), nil
}

func marshalMemoryPatch(patch *memoryv2.Patch) (string, error) {
	raw, err := jsonx.Marshal(patch)
	if err != nil {
		return "", fmt.Errorf("marshal memory patch: %w", err)
	}

	return string(raw), nil
}
