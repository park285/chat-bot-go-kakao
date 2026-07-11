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
	seenInvariant := false
	seenDeveloper := false
	seenData := false

	for i, message := range messages {
		role := strings.ToLower(strings.TrimSpace(message.Role))
		switch role {
		case messageRoleSystem:
			if seenDeveloper || seenData {
				return fmt.Errorf("validate prompt bundle: invariant message at index %d appears after developer or data", i)
			}

			seenInvariant = true

			continue
		case messageRoleDeveloper:
			if !seenInvariant {
				return fmt.Errorf("validate prompt bundle: developer message at index %d appears before invariant", i)
			}

			if seenData {
				return fmt.Errorf("validate prompt bundle: developer message at index %d appears after data", i)
			}

			seenDeveloper = true

			continue
		case messageRoleAssistant:
			if !seenDeveloper {
				return fmt.Errorf("validate prompt bundle: data message at index %d appears before developer", i)
			}

			seenData = true

			continue
		default:
			if !seenDeveloper {
				return fmt.Errorf("validate prompt bundle: data message at index %d appears before developer", i)
			}

			seenData = true
		}

		if trimmed := strings.TrimSpace(message.Content); trimmed != "" {
			parts = append(parts, trimmed)
		}
	}

	if !seenInvariant {
		return errors.New("validate prompt bundle: missing invariant prefix")
	}

	if !seenDeveloper {
		return errors.New("validate prompt bundle: missing developer prefix")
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
