package app

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

const defaultMemoryContextLimit = 3

//nolint:interfacebloat // app 어댑터 경계가 bot 메모리 배선을 위해 agentmemory.Store를 미러링한다.
type agentMemoryStore interface {
	Recall(ctx context.Context, scope agentmemory.Scope, query string, limit int) ([]agentmemory.Record, error)
	Reset(ctx context.Context, roomID, userID string) error
	IsMemoryEnabled(ctx context.Context, userID string) (bool, error)
	SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error
	ThreadRepliesEnabled(ctx context.Context, userID string) (bool, error)
	SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error
	GetChatSettings(ctx context.Context, userID string) (agentmemory.ChatSettings, error)
	SetChatSettings(ctx context.Context, userID string, settings agentmemory.ChatSettings) error
	List(ctx context.Context, scope agentmemory.Scope, limit int) ([]agentmemory.Record, error)
	Delete(ctx context.Context, id string) error
	Upsert(ctx context.Context, record agentmemory.Record) error
	UpsertBatch(ctx context.Context, records []agentmemory.Record) error
	CaptureCompleted(ctx context.Context, captureID string) (bool, error)
	ApplyCapture(ctx context.Context, captureID string, scope agentmemory.Scope, records []agentmemory.Record) (bool, error)
}

type botMemoryContextClient struct {
	store    agentMemoryStore
	limit    int
	disabled bool
}

func (c *botMemoryContextClient) LoadContext(ctx context.Context, roomID, threadID, userID, query string) (memcapture.Context, error) {
	if c == nil || c.disabled {
		return memcapture.Context{}, nil
	}

	if c.store == nil {
		return memcapture.Context{}, errors.New("agent memory store unavailable")
	}

	limit := c.limit
	if limit <= 0 {
		limit = defaultMemoryContextLimit
	}

	records, err := c.store.Recall(ctx, agentmemory.Scope{RoomID: roomID, UserID: userID, ThreadID: threadID}, query, limit)
	if err != nil {
		return memcapture.Context{}, fmt.Errorf("load bot memory context: %w", err)
	}

	return memcapture.Context{
		PersonalRecords: mapAgentMemoryRecords(records),
	}, nil
}

func (c *botMemoryContextClient) ResetMemory(ctx context.Context, roomID, userID string) error {
	if c == nil || c.disabled {
		return nil
	}

	if c.store == nil {
		return errors.New("agent memory store unavailable")
	}

	if err := c.store.Reset(ctx, roomID, userID); err != nil {
		return fmt.Errorf("reset bot memory: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) IsMemoryEnabled(ctx context.Context, userID string) (bool, error) {
	if c == nil || c.store == nil {
		return true, nil
	}

	enabled, err := c.store.IsMemoryEnabled(ctx, userID)
	if err != nil {
		return true, fmt.Errorf("get memory preference: %w", err)
	}

	return enabled, nil
}

func (c *botMemoryContextClient) SetMemoryEnabled(ctx context.Context, userID string, enabled bool) error {
	if c == nil || c.store == nil {
		return errors.New("agent memory store unavailable")
	}

	if err := c.store.SetMemoryEnabled(ctx, userID, enabled); err != nil {
		return fmt.Errorf("set memory preference: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) ThreadRepliesEnabled(ctx context.Context, userID string) (bool, error) {
	if c == nil || c.store == nil {
		return true, nil
	}

	enabled, err := c.store.ThreadRepliesEnabled(ctx, userID)
	if err != nil {
		return true, fmt.Errorf("get thread reply preference: %w", err)
	}

	return enabled, nil
}

func (c *botMemoryContextClient) SetThreadRepliesEnabled(ctx context.Context, userID string, enabled bool) error {
	if c == nil || c.store == nil {
		return errors.New("agent memory store unavailable")
	}

	if err := c.store.SetThreadRepliesEnabled(ctx, userID, enabled); err != nil {
		return fmt.Errorf("set thread reply preference: %w", err)
	}

	return nil
}

func (c *botMemoryContextClient) GetChatSettings(ctx context.Context, userID string) (bot.UserChatSettings, error) {
	if c == nil || c.store == nil {
		return bot.UserChatSettings{}, nil
	}

	settings, err := c.store.GetChatSettings(ctx, userID)
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("get chat settings: %w", err)
	}

	return toBotChatSettings(settings), nil
}

func (c *botMemoryContextClient) SetChatSettings(ctx context.Context, userID string, patch bot.UserChatSettingsPatch) (bot.UserChatSettings, error) {
	if c == nil || c.store == nil {
		return bot.UserChatSettings{}, errors.New("agent memory store unavailable")
	}

	current, err := c.store.GetChatSettings(ctx, userID)
	if err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("set chat settings: %w", err)
	}

	next := current

	if patch.ClearModel {
		next.Model = ""
	}

	if patch.Model != nil {
		next.Model = strings.TrimSpace(*patch.Model)
	}

	if patch.ClearTemperature {
		next.Temperature = nil
	}

	if patch.Temperature != nil {
		next.Temperature = patch.Temperature
	}

	if err := c.store.SetChatSettings(ctx, userID, next); err != nil {
		return bot.UserChatSettings{}, fmt.Errorf("set chat settings: %w", err)
	}

	return toBotChatSettings(next), nil
}

type botAdminMemoryClient struct {
	store agentMemoryStore
}

func (c *botAdminMemoryClient) ListMemories(ctx context.Context, adminUserID, roomID, userID string, limit int) (bot.AdminMemoryListResult, error) {
	_ = adminUserID

	if c == nil || c.store == nil {
		return bot.AdminMemoryListResult{}, errors.New("memory admin client unavailable")
	}

	scope := agentmemory.Scope{RoomID: roomID, UserID: userID}

	records, err := c.store.List(ctx, scope, limit)
	if err != nil {
		return bot.AdminMemoryListResult{}, fmt.Errorf("list admin memories: %w", err)
	}

	return bot.AdminMemoryListResult{ScopeKey: scope.Key(), Items: mapAgentMemoryAdminItems(records)}, nil
}

func (c *botAdminMemoryClient) DeleteMemory(ctx context.Context, adminUserID, id string) error {
	_ = adminUserID

	if c == nil || c.store == nil {
		return errors.New("memory admin client unavailable")
	}

	if err := c.store.Delete(ctx, id); err != nil {
		return fmt.Errorf("delete admin memory: %w", err)
	}

	return nil
}

func toBotChatSettings(settings agentmemory.ChatSettings) bot.UserChatSettings {
	return bot.UserChatSettings{
		Model:       settings.Model,
		Temperature: settings.Temperature,
	}
}

func mapAgentMemoryRecords(records []agentmemory.Record) []memcapture.Record {
	if len(records) == 0 {
		return nil
	}

	out := make([]memcapture.Record, 0, len(records))
	for i := range records {
		out = append(out, records[i].ToMemcaptureRecord())
	}

	return out
}

func mapAgentMemoryAdminItems(records []agentmemory.Record) []bot.AdminMemoryItem {
	if len(records) == 0 {
		return nil
	}

	items := make([]bot.AdminMemoryItem, 0, len(records))
	for i := range records {
		bodyPreview, _ := admin.PreviewText(records[i].Body, 160)

		items = append(items, bot.AdminMemoryItem{
			ID:          records[i].ID,
			ScopeKey:    records[i].ScopeKey,
			RoomID:      records[i].RoomID,
			UserID:      records[i].UserID,
			ThreadID:    records[i].ThreadID,
			Title:       records[i].Title,
			Summary:     records[i].Summary,
			BodyPreview: bodyPreview,
			BodyLength:  utf8.RuneCountInString(records[i].Body),
			Tags:        append([]string(nil), records[i].Tags...),
			Importance:  records[i].Importance,
			SourceKind:  records[i].SourceKind,
			CreatedAt:   records[i].CreatedAt,
			UpdatedAt:   records[i].UpdatedAt,
		})
	}

	return items
}
