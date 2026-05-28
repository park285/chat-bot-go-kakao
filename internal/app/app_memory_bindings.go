package app

import (
	"context"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
	"github.com/kapu/chat-bot-go-kakao/internal/memory/queue"
	"github.com/kapu/chat-bot-go-kakao/internal/memory/transport"
)

type botMemoryContextClient struct {
	client *memoryhttp.Client
}

func (c *botMemoryContextClient) LoadContext(ctx context.Context, roomID, threadID, userID, query string) (memcapture.Context, error) {
	resp, err := c.client.LoadContext(ctx, transport.ContextRequest{
		RoomID:   roomID,
		ThreadID: threadID,
		UserID:   userID,
		Query:    query,
	})
	if err != nil {
		return memcapture.Context{}, fmt.Errorf("load bot memory context: %w", err)
	}

	return memcapture.Context{
		PersonalHits:    mapHits(resp.Personal.Hits),
		PersonalRecords: mapRecords(resp.Personal.Records),
	}, nil
}

func (c *botMemoryContextClient) ResetMemory(ctx context.Context, roomID, userID string) error {
	_, err := c.client.ResetMemory(ctx, transport.ResetRequest{
		RoomID: roomID,
		UserID: userID,
	})
	if err != nil {
		return fmt.Errorf("reset bot memory: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	resp, err := c.client.GetMemoryPreference(ctx, transport.PreferenceRequest{
		UserID: userID,
	})
	if err != nil {
		return true, fmt.Errorf("get memory preference: %w", err)
	}

	return resp.MemoryEnabled, nil
}

func (c *botMemoryContextClient) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	_, err := c.client.SetMemoryPreference(ctx, transport.SetPreferenceRequest{
		UserID:        userID,
		MemoryEnabled: enabled,
	})
	if err != nil {
		return fmt.Errorf("set memory preference: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) GetChatSettings(ctx context.Context, userID string) (bot.UserChatSettings, error) {
	resp, err := c.client.GetChatSettings(ctx, transport.ChatSettingsRequest{
		UserID: userID,
	})
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("get chat settings: %w", err)
	}

	return bot.UserChatSettings{
		Model:       resp.Model,
		Temperature: resp.Temperature,
	}, nil
}

func (c *botMemoryContextClient) SetChatSettings(ctx context.Context, userID string, patch bot.UserChatSettingsPatch) (bot.UserChatSettings, error) {
	resp, err := c.client.SetChatSettings(ctx, transport.SetChatSettingsRequest{
		UserID:           userID,
		Model:            patch.Model,
		Temperature:      patch.Temperature,
		ClearModel:       patch.ClearModel,
		ClearTemperature: patch.ClearTemperature,
	})
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("set chat settings: %w", err)
	}

	return bot.UserChatSettings{
		Model:       resp.Model,
		Temperature: resp.Temperature,
	}, nil
}

type botAdminMemoryClient struct {
	client     *memoryhttp.Client
	adminToken string
}

func (c *botAdminMemoryClient) ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (bot.AdminMemoryListResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryListResult{}, errors.New("memory admin client unavailable")
	}

	resp, err := c.client.ListAdminMemories(ctx, c.adminToken, adminUserID, roomID, userID, limit)
	if err != nil {
		return bot.AdminMemoryListResult{}, fmt.Errorf("list admin memories: %w", err)
	}

	items := append([]bot.AdminMemoryItem(nil), resp.Items...)

	return bot.AdminMemoryListResult{ScopeKey: resp.ScopeKey, Items: items}, nil
}

func (c *botAdminMemoryClient) DeleteMemory(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.DeleteAdminMemory(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("delete admin memory: %w", err)
	}

	return nil
}

func (c *botAdminMemoryClient) MigrateMemoryScope(ctx context.Context, adminUserID, roomID, userID string) (bot.AdminMemoryMigrationResult, error) {
	if c == nil || c.client == nil {
		return bot.AdminMemoryMigrationResult{}, errors.New("memory admin client unavailable")
	}

	resp, err := c.client.MigrateAdminMemoryScope(ctx, c.adminToken, adminUserID, roomID, userID)
	if err != nil {
		return bot.AdminMemoryMigrationResult{}, fmt.Errorf("migrate admin memory scope: %w", err)
	}

	return bot.AdminMemoryMigrationResult{
		FromScope: resp.FromScope,
		ToScope:   resp.ToScope,
		Processed: resp.Processed,
		Deleted:   resp.Deleted,
	}, nil
}

func (c *botAdminMemoryClient) ListCaptureDLQ(ctx context.Context, adminUserID string, limit int) ([]bot.AdminDLQItem, error) {
	if c == nil || c.client == nil {
		return nil, errors.New("memory admin client unavailable")
	}

	items, err := c.client.ListAdminCaptureDLQ(ctx, c.adminToken, adminUserID, limit)
	if err != nil {
		return nil, fmt.Errorf("list admin capture dlq: %w", err)
	}

	out := make([]bot.AdminDLQItem, 0, len(items))
	for i := range items {
		item := items[i]

		out = append(out, bot.AdminDLQItem{
			ID:            item.ID,
			RoomID:        item.RoomID,
			UserID:        item.UserID,
			ThreadID:      item.ThreadID,
			PromptPreview: item.PromptPreview,
			PromptLength:  item.PromptLength,
			AnswerPreview: item.AnswerPreview,
			AnswerLength:  item.AnswerLength,
			Attempts:      item.Attempts,
			LastError:     item.LastError,
			FailedAt:      item.FailedAt,
		})
	}

	return out, nil
}

func (c *botAdminMemoryClient) RequeueCaptureDLQ(ctx context.Context, adminUserID, id string) error {
	if c == nil || c.client == nil {
		return errors.New("memory admin client unavailable")
	}

	if err := c.client.RequeueAdminCaptureDLQ(ctx, c.adminToken, adminUserID, id); err != nil {
		return fmt.Errorf("requeue admin capture dlq: %w", err)
	}

	return nil
}

type capturePublisherAdapter struct {
	publisher *queue.Publisher
}

func (p *capturePublisherAdapter) Publish(ctx context.Context, input *memcapture.CaptureRequest) error {
	task := queue.CaptureTask{}

	task.CaptureID = input.CaptureID
	task.RoomID = input.RoomID
	task.UserID = input.UserID
	task.ThreadID = input.ThreadID
	task.Prompt = input.Prompt
	task.Answer = input.Answer
	task.ModelAnswer = input.ModelAnswer
	task.Model = input.Model
	task.When = input.When

	if err := p.publisher.Publish(ctx, task); err != nil {
		return fmt.Errorf("publish memory capture task: %w", err)
	}

	return nil
}

type disabledCapturePublisher struct{}

func (disabledCapturePublisher) Publish(context.Context, *memcapture.CaptureRequest) error {
	return nil
}

func mapHits(hits []transport.SearchHit) []memcapture.Hit {
	if len(hits) == 0 {
		return nil
	}

	out := make([]memcapture.Hit, 0, len(hits))
	for _, hit := range hits {
		out = append(out, memcapture.Hit{ID: hit.ID, Score: hit.Score})
	}

	return out
}

func mapRecords(records []transport.Record) []memcapture.Record {
	if len(records) == 0 {
		return nil
	}

	out := make([]memcapture.Record, 0, len(records))
	for i := range records {
		out = append(out, memcapture.Record{
			ID:         records[i].ID,
			Title:      records[i].Title,
			Summary:    records[i].Summary,
			Body:       records[i].Body,
			Tags:       records[i].Tags,
			Importance: records[i].Importance,
			CreatedAt:  records[i].CreatedAt,
			UpdatedAt:  records[i].UpdatedAt,
		})
	}

	return out
}
