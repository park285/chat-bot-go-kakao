package bot

import (
	"context"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

var markdownMentionEscaper = strings.NewReplacer(
	"\\", "\\\\",
	"*", "\\*",
	"_", "\\_",
	"[", "\\[",
	"]", "\\]",
	"(", "\\(",
	")", "\\)",
	"<", "\\<",
	">", "\\>",
	"#", "\\#",
	"+", "\\+",
	"-", "\\-",
	".", "\\.",
	"!", "\\!",
	"|", "\\|",
	"{", "\\{",
	"}", "\\}",
	"`", "\\`",
	"~", "\\~",
)

func mentionReplyCommand(meta *types.MessageContext, canonicalNickname string) (types.ReplyCommand, bool) {
	target, ok := mentionTargetFromContext(meta, canonicalNickname)
	if !ok {
		return types.ReplyCommand{}, false
	}

	visibleNickname := strings.TrimSpace(plaintext.StripBidiControls(target.Nickname))
	if visibleNickname == "" {
		visibleNickname = "사용자"
	}

	cmd := replyCommand(meta, "@"+visibleNickname+" ")

	cmd.Mention = target

	return cmd, true
}

func prepareMentionedAnswer(ctx context.Context, s *Service, meta *types.MessageContext, answer string) string {
	target, ok := mentionTargetFromContext(meta, canonicalSenderNickname(ctx, s.profileLookup, meta))
	if !ok {
		return answer
	}

	visibleNickname := strings.TrimSpace(plaintext.StripBidiControls(target.Nickname))
	if visibleNickname == "" || strings.ContainsAny(visibleNickname, "\r\n") {
		return answer
	}

	return "@" + markdownMentionEscaper.Replace(visibleNickname) + "\n\n" + answer
}

func mentionedAnswerTarget(meta *types.MessageContext, answer string) (*types.MentionTarget, bool) {
	mentionLine, _, ok := strings.Cut(answer, "\n\n")
	if !ok || !strings.HasPrefix(mentionLine, "@") {
		return nil, false
	}

	nickname := unescapeMarkdownMentionText(strings.TrimPrefix(mentionLine, "@"))
	if nickname == "" || strings.ContainsAny(nickname, "\r\n") {
		return nil, false
	}

	return mentionTargetFromContext(meta, nickname)
}

func unescapeMarkdownMentionText(value string) string {
	var builder strings.Builder

	builder.Grow(len(value))

	for i := 0; i < len(value); i++ {
		if value[i] == '\\' && i+1 < len(value) && strings.ContainsRune(`\\`+"`*_{}[]()<>#+-.!|~", rune(value[i+1])) {
			i++
		}

		builder.WriteByte(value[i])
	}

	return builder.String()
}

func mentionTargetFromContext(meta *types.MessageContext, canonicalNickname string) (*types.MentionTarget, bool) {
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

	return &types.MentionTarget{UserID: userID, Nickname: nickname}, true
}

func (s *Service) sendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	if s == nil || s.irisClient == nil {
		return
	}

	cmd, ok := mentionReplyCommand(meta, canonicalSenderNickname(ctx, s.profileLookup, meta))
	if !ok {
		return
	}

	outcome, err := s.irisClient.SendReplyConfirmed(replyContext(ctx), cmd)
	if err == nil {
		err = requireConfirmedDelivery(outcome)
	}

	if err != nil && s.logger != nil {
		s.logger.Warn(failureLog, slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func canonicalSenderNickname(ctx context.Context, lookup profile.LookupClient, meta *types.MessageContext) string {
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
