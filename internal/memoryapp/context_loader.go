package memoryapp

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/memorytransport"
)

type contextLoader struct {
	personal *memory.Service
	store    *memory.Store
}

func (l *contextLoader) LoadContext(ctx context.Context, input memorytransport.ContextRequest) (memorytransport.ContextResponse, error) {
	var out memorytransport.ContextResponse

	if l.personal != nil {
		hits, records, err := l.personal.Retrieve(ctx, input.RoomID, input.UserID, input.Query)
		if err != nil {
			return out, fmt.Errorf("retrieve personal memory context: %w", err)
		}

		out.Personal = memorytransport.SearchBlock{Hits: mapHits(hits), Records: mapRecords(records)}
	}

	return out, nil
}

func (l *contextLoader) ResetMemory(ctx context.Context, input memorytransport.ResetRequest) (memorytransport.ResetResponse, error) {
	scopeKey := memory.LongTermScope(input.RoomID, input.UserID)

	deleted, err := l.store.DeleteByScope(ctx, scopeKey)
	if err != nil {
		return memorytransport.ResetResponse{}, fmt.Errorf("delete memory scope: %w", err)
	}

	return memorytransport.ResetResponse{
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

func (l *contextLoader) GetChatSettings(ctx context.Context, userID string) (memorytransport.ChatSettingsResponse, error) {
	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("get chat settings: %w", err)
	}

	return memorytransport.ChatSettingsResponse{
		UserID:      strings.TrimSpace(userID),
		Model:       strings.TrimSpace(settings.Model),
		Temperature: settings.Temperature,
	}, nil
}

func (l *contextLoader) SetChatSettings(ctx context.Context, input memorytransport.SetChatSettingsRequest) (memorytransport.ChatSettingsResponse, error) {
	userID := strings.TrimSpace(input.UserID)

	settings, err := l.store.GetChatSettings(ctx, userID)
	if err != nil {
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("get current chat settings: %w", err)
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
		return memorytransport.ChatSettingsResponse{}, fmt.Errorf("set chat settings: %w", err)
	}

	return memorytransport.ChatSettingsResponse{
		UserID:      userID,
		Model:       settings.Model,
		Temperature: settings.Temperature,
	}, nil
}

func mapHits(hits []memory.Hit) []memorytransport.SearchHit {
	if len(hits) == 0 {
		return nil
	}

	out := make([]memorytransport.SearchHit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, memorytransport.SearchHit{ID: hit.ID, Score: hit.Score})
	}

	return out
}

func mapRecords(records []memory.Record) []memorytransport.Record {
	if len(records) == 0 {
		return nil
	}

	out := make([]memorytransport.Record, 0, len(records))
	for i := range records {
		record := &records[i]

		out = append(out, memorytransport.Record{ID: record.ID, Title: record.Title, Summary: record.Summary, Body: record.Body, Tags: record.Tags, Importance: record.Importance, CreatedAt: record.CreatedAt, UpdatedAt: record.UpdatedAt})
	}

	return out
}
