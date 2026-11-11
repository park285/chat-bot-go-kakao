package adminchat

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	optionKeyRoomID = "roomId"
	optionKeyUserID = "userId"
	optionKeySince  = "since"
)

func (c Controller) HandleAdminCommand(ctx context.Context, meta *types.MessageContext, command *parse.AdminCommand) {
	if command == nil {
		c.replier.SendReplyWithPolicy(ctx, meta, c.adminInvalidMessage(), types.ReplyPolicy{FailureLog: "send_admin_invalid_message_failed"})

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
			c.logger.Warn("admin_chat_command_failed", slog.Any("error", err), slog.String("action", string(command.Action)), slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)))
		}

		c.replier.SendReplyWithPolicy(ctx, meta, err.Error(), types.ReplyPolicy{FailureLog: "send_admin_failure_message_failed"})

		return
	}

	if message == "" {
		message = c.adminUsageMessage()
	}

	c.replier.SendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: "send_admin_message_failed"})
}

func (c Controller) executeAdminCommand(ctx context.Context, principal admin.Principal, command *parse.AdminCommand) (string, error) {
	handlers := map[parse.AdminAction]func() (string, error){
		parse.AdminActionUsage:        func() (string, error) { return c.adminUsageMessage(), nil },
		parse.AdminActionStatus:       func() (string, error) { return c.handleAdminStatus(ctx, principal) },
		parse.AdminActionAudit:        func() (string, error) { return c.handleAdminAudit(ctx, principal, command) },
		parse.AdminActionSession:      func() (string, error) { return c.handleAdminSession(ctx, principal, command) },
		parse.AdminActionSessionReset: func() (string, error) { return c.handleAdminSessionReset(ctx, principal, command) },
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
	userID := strings.TrimSpace(command.Options[optionKeyUserID])

	if userID == "" {
		return "", errors.New("userId is required")
	}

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

	userID := lookupOption(command.Options, command.Positionals, optionKeyUserID, 2)
	if userID == "" {
		return "", errors.New("userId is required")
	}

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
			c.logger.Warn("admin_audit_append_failed", slog.Any("error", err), slog.String("action", "session_reset"))
		}
	}

	return fmt.Sprintf("세션 리셋 완료: room=%s thread=%s user=%s", roomID, threadID, userID), nil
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
