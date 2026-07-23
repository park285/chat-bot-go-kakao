package bot

import (
	"context"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
)

func mentionReplyCommand(meta *messageContext, canonicalNickname string) (ReplyCommand, bool) {
	target, ok := mentionTargetFromContext(meta, canonicalNickname)
	if !ok {
		return ReplyCommand{}, false
	}

	visibleNickname := strings.TrimSpace(plaintext.StripBidiControls(target.Nickname))
	if visibleNickname == "" {
		visibleNickname = "사용자"
	}

	cmd := replyCommand(meta, "@"+visibleNickname+" ")

	cmd.Mention = target

	return cmd, true
}

func prepareMentionedAnswer(ctx context.Context, s *Service, meta *messageContext, answer string) string {
	target, ok := mentionTargetFromContext(meta, canonicalSenderNickname(ctx, s.profileLookup, meta))
	if !ok {
		return answer
	}

	visibleNickname := strings.TrimSpace(plaintext.StripBidiControls(target.Nickname))
	if visibleNickname == "" || strings.ContainsAny(visibleNickname, "\r\n") {
		return answer
	}

	return "@" + visibleNickname + "\n\n" + answer
}

func mentionedAnswerTarget(meta *messageContext, answer string) (*MentionTarget, bool) {
	mentionLine, _, ok := strings.Cut(answer, "\n\n")
	if !ok || !strings.HasPrefix(mentionLine, "@") {
		return nil, false
	}

	nickname := strings.TrimPrefix(mentionLine, "@")
	if nickname == "" || strings.ContainsAny(nickname, "\r\n") {
		return nil, false
	}

	return mentionTargetFromContext(meta, nickname)
}

func mentionTargetFromContext(meta *messageContext, canonicalNickname string) (*MentionTarget, bool) {
	if meta == nil {
		return nil, false
	}

	userIDText := strings.TrimSpace(meta.UserID)
	nickname := strings.TrimSpace(canonicalNickname)

	if nickname == "" {
		nickname = strings.TrimSpace(meta.SenderName)
	}

	if userIDText == "" || nickname == "" {
		return nil, false
	}

	userID, err := strconv.ParseInt(userIDText, 10, 64)
	if err != nil || userID <= 0 {
		return nil, false
	}

	return &MentionTarget{UserID: userID, Nickname: nickname}, true
}

func (s *Service) sendResponseMention(ctx context.Context, meta *messageContext, failureLog string) {
	if s == nil || s.irisClient == nil {
		return
	}

	cmd, ok := mentionReplyCommand(meta, canonicalSenderNickname(ctx, s.profileLookup, meta))
	if !ok {
		return
	}

	if err := s.irisClient.SendReply(replyContext(ctx), cmd); err != nil && s.logger != nil {
		s.logger.Warn(failureLog, slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func canonicalSenderNickname(ctx context.Context, lookup profile.LookupClient, meta *messageContext) string {
	if lookup == nil || meta == nil {
		return ""
	}

	userID := strings.TrimSpace(meta.UserID)
	roomID := strings.TrimSpace(meta.RoomID)

	if userID == "" || roomID == "" {
		return ""
	}

	members, err := lookup.ListMembersByUserID(ctx, roomID, []string{userID})
	if err != nil {
		return ""
	}

	for i := range members {
		if strings.TrimSpace(members[i].UserID) == userID {
			return strings.TrimSpace(members[i].Nickname)
		}
	}

	return ""
}
