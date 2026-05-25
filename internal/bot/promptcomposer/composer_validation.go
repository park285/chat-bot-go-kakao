package promptcomposer

import (
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

type ValidationError struct {
	cause error
}

func (e *ValidationError) Error() string { return e.cause.Error() }
func (e *ValidationError) Unwrap() error { return e.cause }

func (c *Composer) validatePromptBundle(messages []cliproxy.Message) error {
	if len(messages) == 0 {
		return nil
	}

	parts := make([]string, 0, len(messages))
	for i, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		if role == messageRoleAssistant {
			continue
		}

		if i == 0 && role == messageRoleSystem {
			continue
		}

		if trimmed := strings.TrimSpace(message.Content); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}

	if len(parts) == 0 {
		return nil
	}

	if err := c.guard.EnsureSafeFrom(strings.Join(parts, "\n\n"), "bundle"); err != nil {
		return fmt.Errorf("validate prompt bundle: %w", err)
	}

	return nil
}

func (c *Composer) ValidationCause(err error) error {
	var validationErr *ValidationError

	if errors.As(err, &validationErr) {
		return validationErr.cause
	}

	return nil
}

func (c *Composer) filterSafeMemories(hits []memcapture.Hit, memories []memcapture.Record) ([]memcapture.Hit, []memcapture.Record) {
	if len(memories) == 0 {
		return hits, memories
	}

	result := c.safeMemoryPromptRecords(memories)
	if len(result.filteredRecords) == len(memories) {
		return hits, memories
	}

	filteredHits := filterMemoryHitsByID(hits, result.safeIDs)

	return filteredHits, result.filteredRecords
}

type safeMemoryPromptRecordsResult struct {
	filteredRecords []memcapture.Record
	safeIDs         map[string]struct{}
}

func (c *Composer) safeMemoryPromptRecords(memories []memcapture.Record) safeMemoryPromptRecordsResult {
	safeIDs := make(map[string]struct{}, len(memories))

	filteredRecords := make([]memcapture.Record, 0, len(memories))
	for i := range memories {
		text := memoryPromptText(&memories[i])
		if strings.TrimSpace(text) == "" {
			continue
		}

		if err := c.guard.EnsureSafeFrom(text, "memory_record"); err != nil {
			if c.logger != nil {
				c.logger.Warn("memory_record_blocked", slog.String("memory_id", memories[i].ID), slog.Any("error", err))
			}

			continue
		}

		filteredRecords = append(filteredRecords, memories[i])
		safeIDs[memories[i].ID] = struct{}{}
	}

	return safeMemoryPromptRecordsResult{filteredRecords: filteredRecords, safeIDs: safeIDs}
}

func filterMemoryHitsByID(hits []memcapture.Hit, safeIDs map[string]struct{}) []memcapture.Hit {
	filteredHits := make([]memcapture.Hit, 0, len(hits))
	for _, hit := range hits {
		if _, ok := safeIDs[hit.ID]; ok {
			filteredHits = append(filteredHits, hit)
		}
	}

	return filteredHits
}

func memoryPromptText(record *memcapture.Record) string {
	parts := []string{strings.TrimSpace(record.Title), strings.TrimSpace(record.Summary), strings.TrimSpace(record.Body)}

	filtered := make([]string, 0, len(parts))
	for _, part := range parts {
		if part == "" {
			continue
		}

		filtered = append(filtered, part)
	}

	return strings.Join(filtered, "\n")
}
