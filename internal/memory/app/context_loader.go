package memoryapp

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memory/transport"
)

type contextLoader struct {
	personal *memory.Service
	store    contextLoaderStore
}

type contextLoaderStore interface {
	DeleteByScope(ctx context.Context, scopeKey string) (int64, error)
	memory.PreferenceStore
}

func (l *contextLoader) LoadContext(ctx context.Context, input transport.ContextRequest) (transport.ContextResponse, error) {
	var out transport.ContextResponse

	if l.personal != nil {
		hits, records, err := l.personal.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, fmt.Errorf("retrieve personal memory context: %w", err)
		}

		out.Personal = transport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}

	return out, nil
}

func (l *contextLoader) ResetMemory(ctx context.Context, input transport.ResetRequest) (transport.ResetResponse, error) {
	scopeKey := memory.LongTermScope(input.RoomID, input.UserID)

	deleted, err := l.store.DeleteByScope(ctx, scopeKey)
	if err != nil {
		return transport.ResetResponse{}, fmt.Errorf("delete memory scope: %w", err)
	}

	return transport.ResetResponse{
		ScopeKey: scopeKey,
		Deleted:  deleted,
	}, nil
}

func (l *contextLoader) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	enabled, err := l.store.IsMemoryEnabled(ctx, userID)
	if err != nil {
		return false, fmt.Errorf("check memory enabled preference: %w", err)
	}

	return enabled, nil
}

func (l *contextLoader) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if err := l.store.SetMemoryEnabled(ctx, userID, enabled); err != nil {
		return fmt.Errorf("set memory enabled preference: %w", err)
	}

	return nil
}

func (l *contextLoader) GetChatSettings(ctx context.Context, userID string) (transport.ChatSettingsResponse, error) {
	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return transport.ChatSettingsResponse{}, fmt.Errorf("get chat settings: %w", err)
	}

	return transport.ChatSettingsResponse{
		UserID:      strings.TrimSpace(userID),
		Model:       strings.TrimSpace(settings.Model),
		Temperature: settings.Temperature,
	}, nil
}

func (l *contextLoader) SetChatSettings(ctx context.Context, input transport.SetChatSettingsRequest) (transport.ChatSettingsResponse, error) {
	userID := strings.TrimSpace(input.UserID)

	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return transport.ChatSettingsResponse{}, fmt.Errorf("get current chat settings: %w", err)
	}

	if input.ClearModel {
		settings.Model = ""
	}

	if input.Model != nil {
		settings.Model = strings.TrimSpace(*input.Model)
	}

	if input.ClearTemperature {
		settings.Temperature = nil
	}

	if input.Temperature != nil {
		temp := *input.Temperature

		settings.Temperature = &temp
	}

	if err := l.store.SetChatSettings(ctx, userID, settings); err != nil {
		return transport.ChatSettingsResponse{}, fmt.Errorf("set chat settings: %w", err)
	}

	return transport.ChatSettingsResponse{
		UserID:      userID,
		Model:       settings.Model,
		Temperature: settings.Temperature,
	}, nil
}

func mapHits(hits []memory.Hit) []transport.SearchHit {
	if len(hits) == 0 {
		return nil
	}

	out := make([]transport.SearchHit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, transport.SearchHit{ID: hit.ID, Score: hit.Score})
	}

	return out
}

func mapRecords(records []memory.Record) []transport.Record {
	if len(records) == 0 {
		return nil
	}

	out := make([]transport.Record, 0, len(records))
	for i := range records {
		record := &records[i]

		out = append(out, transport.Record{ID: record.ID, Title: record.Title, Summary: record.Summary, Body: record.Body, Tags: record.Tags, Importance: record.Importance, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}

	return out
}
