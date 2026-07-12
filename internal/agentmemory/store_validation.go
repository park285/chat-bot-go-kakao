package agentmemory

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

func normalizeMemoryDocument(record *Record) error {
	record.Title = strings.TrimSpace(record.Title)
	record.Summary = strings.TrimSpace(record.Summary)
	record.Body = strings.TrimSpace(record.Body)

	if err := memcapture.ValidateGuardDocument(memcapture.GuardDocument{
		Title:   record.Title,
		Summary: record.Summary,
		Body:    record.Body,
		Tags:    record.Tags,
	}); err != nil {
		return fmt.Errorf("validate normalized memory document: %w", err)
	}

	return nil
}
