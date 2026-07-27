package session

import (
	"errors"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func filterMemoryV2CompactionTurns(guard memoryv2.Guard, logger *slog.Logger, turns []memtypes.Turn) (memoryv2.ChatLogFilterResult, error) {
	filtered, err := memoryv2.FilterChatLogForCompaction(guard, turns)
	if err != nil {
		return memoryv2.ChatLogFilterResult{}, fmt.Errorf("filter memoryv2 chat log: %w", err)
	}

	if filtered.RejectedMessages > 0 && logger != nil {
		logger.Warn("session_memoryv2_chat_content_omitted",
			slog.Int("rejected_messages", filtered.RejectedMessages),
		)
	}

	return filtered, nil
}

func filterMemoryV2PatchForPersistence(guard memoryv2.Guard, logger *slog.Logger, patch *memtypes.Patch) (memtypes.Patch, error) {
	filtered, err := memoryv2.FilterPatchForPersistence(guard, patch)
	if err != nil {
		return memtypes.Patch{}, fmt.Errorf("filter memoryv2 patch: %w", err)
	}

	if (filtered.RejectedFields > 0 || filtered.AggregateFallback) && logger != nil {
		logger.Warn("session_memoryv2_patch_content_omitted",
			slog.Int("rejected_fields", filtered.RejectedFields),
			slog.Int("rejected_items", filtered.RejectedItems),
			slog.Bool("aggregate_fallback", filtered.AggregateFallback),
		)
	}

	return filtered.Patch, nil
}

func memoryV2PatchValidationReason(err error) error {
	switch {
	case errors.Is(err, memoryv2.ErrInvalidPatchSchema):
		return memoryv2.ErrInvalidPatchSchema
	case errors.Is(err, memoryv2.ErrInvalidPatchEvidence):
		return memoryv2.ErrInvalidPatchEvidence
	case errors.Is(err, memoryv2.ErrInvalidPatchTarget):
		return memoryv2.ErrInvalidPatchTarget
	default:
		return memoryv2.ErrInvalidPatchSchema
	}
}
