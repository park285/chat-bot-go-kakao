package adminchat

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	optionKeyRoomID = "roomId"
	optionKeySince  = "since"
)

func (c Controller) HandleAdminCommand(ctx context.Context, meta *MessageMeta, command *parse.AdminCommand) {
	if command == nil {
		c.sendReplyWithPolicy(ctx, meta, c.adminInvalidMessage(), ReplyPolicy{FailureLog: "send admin invalid message failed"})

		return
	}

	if c.chat == nil || !c.chat.Enabled() {
		return
	}

	if !c.chat.RoomAllowed(meta.RoomID) {
		return
	}

	principal, _, ok := c.chat.AuthorizeUser(meta.UserID, admin.RoleViewer)
	if !ok {
		return
	}

	message, err := c.executeAdminCommand(ctx, principal, command)
	if err != nil {
		if c.logger != nil {
			c.logger.Warn("admin chat command failed", "error", err, "action", command.Action, "room", meta.RoomID, "user_id", meta.UserID)
		}

		c.sendReplyWithPolicy(ctx, meta, err.Error(), ReplyPolicy{FailureLog: "send admin failure message failed"})

		return
	}

	if message == "" {
		message = c.adminUsageMessage()
	}

	c.sendReplyWithPolicy(ctx, meta, message, ReplyPolicy{FailureLog: "send admin message failed"})
}

func (c Controller) executeAdminCommand(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	handlers := map[parse.AdminAction]func() (string, error){
		parse.AdminActionUsage:        func() (string, error) { return c.adminUsageMessage(), nil },
		parse.AdminActionStatus:       func() (string, error) { return c.handleAdminStatus(ctx, principal) },
		parse.AdminActionAudit:        func() (string, error) { return c.handleAdminAudit(ctx, principal, command) },
		parse.AdminActionSession:      func() (string, error) { return c.handleAdminSession(ctx, principal, command) },
		parse.AdminActionSessionReset: func() (string, error) { return c.handleAdminSessionReset(ctx, principal, command) },
		parse.AdminActionMemory:       func() (string, error) { return c.handleAdminMemoryList(ctx, principal, command) },
		parse.AdminActionMemoryDelete: func() (string, error) {
			return c.runOperatorIDAction(ctx, principal, command,
				func(id string) error { return c.chat.memory.DeleteMemory(ctx, principal.UserID, id) },
				"메모리 삭제 실패",
				"메모리 삭제 완료: id=%s",
			)
		},
		parse.AdminActionMemoryMigrate: func() (string, error) {
			return c.handleAdminMemoryMigrate(ctx, principal, command)
		},
		parse.AdminActionDLQ: func() (string, error) { return c.handleAdminDLQList(ctx, principal, command) },
		parse.AdminActionDLQRequeue: func() (string, error) {
			return c.runOperatorIDAction(ctx, principal, command,
				func(id string) error { return c.chat.memory.RequeueCaptureDLQ(ctx, principal.UserID, id) },
				"DLQ 재시도 실패",
				"DLQ 재시도 요청 완료: id=%s",
			)
		},
	}

	handler, ok := handlers[command.Action]
	if !ok {
		return c.adminUsageMessage(), nil
	}

	message, err := handler()
	if err != nil {
		return "", fmt.Errorf("admin %s command: %w", command.Action, err)
	}

	return message, nil
}

func (c Controller) handleAdminStatus(ctx context.Context, principal admin.Principal) (string, error) {
	if c.chat == nil || c.chat.dependencyStatus == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	deps, problems := c.chat.dependencyStatus(ctx)

	return admin.RenderStatusChat(principal, deps, problems, &c.chat.runtime), nil
}

func (c Controller) handleAdminAudit(ctx context.Context, _ admin.Principal, command *parse.AdminCommand) (string, error) {
	if c.chat == nil || c.chat.audit == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	offset, err := parseNonNegativeInt(command.Options, "offset", 0)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	since, err := parseRFC3339Option(command.Options, optionKeySince)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	page, err := c.chat.audit.List(ctx, audit.AuditListOptions{
		Limit:  limit,
		Offset: offset,
		Since:  since,
		Cursor: strings.TrimSpace(command.Options["cursor"]),
	})
	if err != nil {
		return "", fmt.Errorf("감사 로그 조회 실패: %w", err)
	}

	return audit.RenderAuditChat(page), nil
}

func (c Controller) handleAdminSession(ctx context.Context, _ admin.Principal, command *parse.AdminCommand) (string, error) {
	roomID := lookupOption(command.Options, command.Positionals, optionKeyRoomID, 0)
	if roomID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId is required", c.adminInvalidMessage())
	}

	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	offset, err := parseNonNegativeInt(command.Options, "offset", 0)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	since, err := parseRFC3339Option(command.Options, optionKeySince)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	threadID := strings.TrimSpace(command.Options["threadId"])
	userID := strings.TrimSpace(command.Options["userId"])

	sess, err := c.sessions.Load(ctx, roomID, threadID, userID)
	if err != nil {
		return "", fmt.Errorf("세션 조회 실패: %w", err)
	}

	return admin.RenderSessionChat(roomID, threadID, userID, sess, limit, offset, since), nil
}

func (c Controller) handleAdminSessionReset(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", c.adminErrorMessage("forbidden"))
	}

	roomID := lookupOption(command.Options, command.Positionals, optionKeyRoomID, 0)
	if roomID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId is required", c.adminInvalidMessage())
	}

	threadID := lookupOption(command.Options, command.Positionals, "threadId", 1)

	userID := lookupOption(command.Options, command.Positionals, "userId", 2)
	if err := c.sessions.Reset(ctx, roomID, threadID, userID); err != nil {
		return "", fmt.Errorf("세션 리셋 실패: %w", err)
	}

	if c.chat != nil && c.chat.audit != nil {
		if err := c.chat.audit.Append(ctx, &audit.AuditEntry{
			Action:      "session_reset",
			AdminUserID: principal.UserID,
			RoomID:      roomID,
			ThreadID:    threadID,
			UserID:      userID,
		}); err != nil && c.logger != nil {
			c.logger.Warn("append admin audit entry failed", "error", err, "action", "session_reset")
		}
	}

	return fmt.Sprintf("세션 리셋 완료: room=%s thread=%s user=%s", roomID, threadID, userID), nil
}

func (c Controller) handleAdminMemoryList(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	if c.chat == nil || c.chat.memory == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	roomID := strings.TrimSpace(command.Options[optionKeyRoomID])

	userID := strings.TrimSpace(command.Options["userId"])
	if roomID == "" && userID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId or userId is required", c.adminInvalidMessage())
	}

	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	result, err := c.chat.memory.ListMemories(ctx, principal.UserID, roomID, userID, limit)
	if err != nil {
		return "", fmt.Errorf("메모리 조회 실패: %w", err)
	}

	lines := []string{
		fmt.Sprintf("관리자 메모리: scope=%s count=%d", result.ScopeKey, len(result.Items)),
	}
	for i := range result.Items {
		item := result.Items[i]

		lines = append(lines, fmt.Sprintf("%d. id=%s importance=%.2f title=%s summary=%s body=%s", i+1, item.ID, item.Importance, item.Title, item.Summary, item.BodyPreview))
	}

	return strings.Join(lines, "\n"), nil
}

func (c Controller) handleAdminMemoryMigrate(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleAdmin) {
		return "", fmt.Errorf("%s", c.adminErrorMessage("forbidden"))
	}

	if c.chat == nil || c.chat.memory == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	roomID := lookupOption(command.Options, command.Positionals, optionKeyRoomID, 0)

	userID := lookupOption(command.Options, command.Positionals, "userId", 1)
	if roomID == "" || userID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId and userId are required", c.adminInvalidMessage())
	}

	result, err := c.chat.memory.MigrateMemoryScope(ctx, principal.UserID, roomID, userID)
	if err != nil {
		return "", fmt.Errorf("메모리 이관 실패: %w", err)
	}

	return fmt.Sprintf("메모리 이관 완료: from=%s to=%s processed=%d deleted=%d", result.FromScope, result.ToScope, result.Processed, result.Deleted), nil
}

func (c Controller) handleAdminDLQList(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", c.adminErrorMessage("forbidden"))
	}

	if c.chat == nil || c.chat.memory == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), c.adminInvalidMessage())
	}

	items, err := c.chat.memory.ListCaptureDLQ(ctx, principal.UserID, limit)
	if err != nil {
		return "", fmt.Errorf("DLQ 조회 실패: %w", err)
	}

	lines := []string{fmt.Sprintf("DLQ 조회: count=%d", len(items))}
	for i := range items {
		item := items[i]

		lines = append(lines, fmt.Sprintf("%d. id=%s attempts=%d room=%s user=%s error=%s prompt=%s", i+1, item.ID, item.Attempts, item.RoomID, item.UserID, item.LastError, item.PromptPreview))
	}

	return strings.Join(lines, "\n"), nil
}

func (c Controller) runOperatorIDAction(_ context.Context, principal admin.Principal, command *parse.AdminCommand, action func(id string) error, failureMessage, successFormat string) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", c.adminErrorMessage("forbidden"))
	}

	if c.chat == nil || c.chat.memory == nil {
		return c.adminErrorMessage("unavailable"), nil
	}

	id := lookupOption(command.Options, command.Positionals, "id", 0)
	if id == "" {
		return "", fmt.Errorf("%s\n%s", "id is required", c.adminInvalidMessage())
	}

	if err := action(id); err != nil {
		return "", fmt.Errorf("%s: %w", failureMessage, err)
	}

	return fmt.Sprintf(successFormat, id), nil
}

func (c Controller) adminUsageMessage() string {
	return c.adminMessage("usage")
}

func (c Controller) adminInvalidMessage() string {
	return c.adminMessage("errors.invalid", messageprovider.P("usage", c.adminUsageMessage()))
}

func (c Controller) adminErrorMessage(key string) string {
	return c.adminMessage("errors." + key)
}

func (c Controller) adminMessage(key string, params ...messageprovider.Param) string {
	if c.messages == nil {
		return "bot.admin." + key
	}

	return c.messages.Get("bot.admin."+key, params...)
}
