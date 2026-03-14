package bot

import (
	"context"
	"fmt"
	"net/http"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func (s *Service) handleAdmin(ctx context.Context, meta messageContext, command *AdminCommand) {
	if command == nil {
		_ = s.sendReply(ctx, meta, s.adminInvalidMessage())
		return
	}
	if s.admin == nil || !s.admin.enabled() {
		_ = s.sendReply(ctx, meta, s.adminErrorMessage("disabled"))
		return
	}
	if !s.admin.roomAllowed(meta.roomID) {
		_ = s.sendReply(ctx, meta, s.adminErrorMessage("room_only"))
		return
	}
	principal, status, ok := s.admin.authorizeUser(meta.userID, admin.RoleViewer)
	if !ok {
		_ = s.sendReply(ctx, meta, s.adminAuthorizationMessage(status))
		return
	}

	message, err := s.executeAdminCommand(ctx, principal, command)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("admin chat command failed", "error", err, "action", command.Action, "room", meta.roomID, "user_id", meta.userID)
		}
		_ = s.sendReply(ctx, meta, err.Error())
		return
	}
	if message == "" {
		message = s.adminUsageMessage()
	}
	if err := s.sendReply(ctx, meta, message); err != nil && s.logger != nil {
		s.logger.Error("send admin message failed", "error", err, "room", meta.roomID)
	}
}

func (s *Service) executeAdminCommand(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	switch command.Action {
	case AdminActionUsage:
		return s.adminUsageMessage(), nil
	case AdminActionStatus:
		return s.handleAdminStatus(ctx, principal)
	case AdminActionAudit:
		return s.handleAdminAudit(ctx, principal, command)
	case AdminActionSession:
		return s.handleAdminSession(ctx, principal, command)
	case AdminActionSessionReset:
		return s.handleAdminSessionReset(ctx, principal, command)
	case AdminActionMemory:
		return s.handleAdminMemoryList(ctx, principal, command)
	case AdminActionMemoryDelete:
		return s.handleAdminMemoryDelete(ctx, principal, command)
	case AdminActionMemoryMigrate:
		return s.handleAdminMemoryMigrate(ctx, principal, command)
	case AdminActionDLQ:
		return s.handleAdminDLQList(ctx, principal, command)
	case AdminActionDLQRequeue:
		return s.handleAdminDLQRequeue(ctx, principal, command)
	default:
		return s.adminUsageMessage(), nil
	}
}

func (s *Service) handleAdminStatus(ctx context.Context, principal admin.Principal) (string, error) {
	if s.admin == nil || s.admin.dependencyStatus == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	deps, problems := s.admin.dependencyStatus(ctx)
	return admin.RenderStatusChat(principal, deps, problems, s.admin.runtime), nil
}

func (s *Service) handleAdminAudit(ctx context.Context, _ admin.Principal, command *AdminCommand) (string, error) {
	if s.admin == nil || s.admin.audit == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	offset, err := parseNonNegativeInt(command.Options, "offset", 0)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	since, err := parseRFC3339Option(command.Options, "since")
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	page, err := s.admin.audit.List(ctx, admin.AuditListOptions{
		Limit:  limit,
		Offset: offset,
		Since:  since,
		Cursor: strings.TrimSpace(command.Options["cursor"]),
	})
	if err != nil {
		return "", fmt.Errorf("감사 로그 조회 실패: %w", err)
	}
	return admin.RenderAuditChat(page), nil
}

func (s *Service) handleAdminSession(ctx context.Context, _ admin.Principal, command *AdminCommand) (string, error) {
	roomID := lookupOption(command.Options, command.Positionals, "roomId", 0)
	if roomID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId is required", s.adminInvalidMessage())
	}
	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	offset, err := parseNonNegativeInt(command.Options, "offset", 0)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	since, err := parseRFC3339Option(command.Options, "since")
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	threadID := strings.TrimSpace(command.Options["threadId"])
	userID := strings.TrimSpace(command.Options["userId"])
	sess, err := s.sessions.Load(ctx, roomID, threadID, userID)
	if err != nil {
		return "", fmt.Errorf("세션 조회 실패: %w", err)
	}
	return admin.RenderSessionChat(roomID, threadID, userID, sess, limit, offset, since), nil
}

func (s *Service) handleAdminSessionReset(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", s.adminErrorMessage("forbidden"))
	}
	roomID := lookupOption(command.Options, command.Positionals, "roomId", 0)
	if roomID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId is required", s.adminInvalidMessage())
	}
	threadID := lookupOption(command.Options, command.Positionals, "threadId", 1)
	userID := lookupOption(command.Options, command.Positionals, "userId", 2)
	if err := s.sessions.Reset(ctx, roomID, threadID, userID); err != nil {
		return "", fmt.Errorf("세션 리셋 실패: %w", err)
	}
	if s.admin != nil && s.admin.audit != nil {
		_ = s.admin.audit.Append(ctx, admin.AuditEntry{
			Action:      "session_reset",
			AdminUserID: principal.UserID,
			RoomID:      roomID,
			ThreadID:    threadID,
			UserID:      userID,
		})
	}
	return fmt.Sprintf("세션 리셋 완료: room=%s thread=%s user=%s", roomID, threadID, userID), nil
}

func (s *Service) handleAdminMemoryList(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	if s.admin == nil || s.admin.memory == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	roomID := strings.TrimSpace(command.Options["roomId"])
	userID := strings.TrimSpace(command.Options["userId"])
	if roomID == "" && userID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId or userId is required", s.adminInvalidMessage())
	}
	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	result, err := s.admin.memory.ListMemories(ctx, principal.UserID, roomID, userID, limit)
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

func (s *Service) handleAdminMemoryDelete(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	return s.runOperatorIDAction(
		ctx,
		principal,
		command,
		func(id string) error { return s.admin.memory.DeleteMemory(ctx, principal.UserID, id) },
		"메모리 삭제 실패",
		"메모리 삭제 완료: id=%s",
	)
}

func (s *Service) handleAdminMemoryMigrate(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleAdmin) {
		return "", fmt.Errorf("%s", s.adminErrorMessage("forbidden"))
	}
	if s.admin == nil || s.admin.memory == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	roomID := lookupOption(command.Options, command.Positionals, "roomId", 0)
	userID := lookupOption(command.Options, command.Positionals, "userId", 1)
	if roomID == "" || userID == "" {
		return "", fmt.Errorf("%s\n%s", "roomId and userId are required", s.adminInvalidMessage())
	}
	result, err := s.admin.memory.MigrateMemoryScope(ctx, principal.UserID, roomID, userID)
	if err != nil {
		return "", fmt.Errorf("메모리 이관 실패: %w", err)
	}
	return fmt.Sprintf("메모리 이관 완료: from=%s to=%s processed=%d deleted=%d", result.FromScope, result.ToScope, result.Processed, result.Deleted), nil
}

func (s *Service) handleAdminDLQList(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", s.adminErrorMessage("forbidden"))
	}
	if s.admin == nil || s.admin.memory == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	limit, err := parsePositiveInt(command.Options, "limit", 10, 50)
	if err != nil {
		return "", fmt.Errorf("%s\n%s", err.Error(), s.adminInvalidMessage())
	}
	items, err := s.admin.memory.ListCaptureDLQ(ctx, principal.UserID, limit)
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

func (s *Service) handleAdminDLQRequeue(ctx context.Context, principal admin.Principal, command *AdminCommand) (string, error) {
	return s.runOperatorIDAction(
		ctx,
		principal,
		command,
		func(id string) error { return s.admin.memory.RequeueCaptureDLQ(ctx, principal.UserID, id) },
		"DLQ 재시도 실패",
		"DLQ 재시도 요청 완료: id=%s",
	)
}

func (s *Service) runOperatorIDAction(ctx context.Context, principal admin.Principal, command *AdminCommand, action func(id string) error, failureMessage, successFormat string) (string, error) {
	if !principal.Role.Allows(admin.RoleOperator) {
		return "", fmt.Errorf("%s", s.adminErrorMessage("forbidden"))
	}
	if s.admin == nil || s.admin.memory == nil {
		return s.adminErrorMessage("unavailable"), nil
	}
	id := lookupOption(command.Options, command.Positionals, "id", 0)
	if id == "" {
		return "", fmt.Errorf("%s\n%s", "id is required", s.adminInvalidMessage())
	}
	if err := action(id); err != nil {
		return "", fmt.Errorf("%s: %w", failureMessage, err)
	}
	return fmt.Sprintf(successFormat, id), nil
}

func (s *Service) adminUsageMessage() string {
	return s.adminMessage("usage")
}

func (s *Service) adminInvalidMessage() string {
	return s.adminMessage("errors.invalid", messageprovider.P("usage", s.adminUsageMessage()))
}

func (s *Service) adminErrorMessage(key string) string {
	return s.adminMessage("errors." + key)
}

func (s *Service) adminAuthorizationMessage(status int) string {
	switch status {
	case http.StatusTooManyRequests:
		return s.adminErrorMessage("rate_limited")
	case http.StatusForbidden:
		return s.adminErrorMessage("forbidden")
	default:
		return s.adminErrorMessage("forbidden")
	}
}

func (s *Service) adminMessage(key string, params ...messageprovider.Param) string {
	if s == nil || s.messages == nil {
		return "bot.admin." + key
	}
	return s.messages.Get("bot.admin."+key, params...)
}
