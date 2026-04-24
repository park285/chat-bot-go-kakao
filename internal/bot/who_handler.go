package bot

import (
	"context"
	"fmt"
	"log/slog"
	"sort"
	"strings"
)

func (s *Service) handleWhoTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.who.usage"), replyPolicy{
		failureLog: "send who usage message failed",
	})
}

func (s *Service) handleWhoCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	targetNickname := strings.TrimSpace(parsed.Prompt)
	if targetNickname == "" {
		s.handleWhoTipCommand(ctx, meta, ParsedCommand{})

		return
	}

	if s.profileLookup == nil {
		s.sendWhoReply(ctx, meta, "bot.who.unavailable", "send who unavailable message failed")

		return
	}

	members, ok := s.lookupWhoMembers(ctx, meta, targetNickname)
	if !ok {
		return
	}

	results, ok := s.lookupWhoHistories(ctx, meta, targetNickname, members)
	if !ok {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, renderWhoNicknameHistory(targetNickname, results), replyPolicy{
		failureLog: "send who nickname history message failed",
	})
}

func (s *Service) lookupWhoMembers(ctx context.Context, meta *messageContext, targetNickname string) ([]nicknameMember, bool) {
	members, err := s.profileLookup.ListMembersByNickname(ctx, meta.roomID, targetNickname)
	if err != nil {
		s.logWhoLookupFailure(meta, targetNickname, "", err)
		s.sendWhoReply(ctx, meta, "bot.who.lookup_failed", "send who member lookup failure message failed")

		return nil, false
	}

	if len(members) == 0 {
		s.sendWhoReply(ctx, meta, "bot.who.not_found", "send who not found message failed")

		return nil, false
	}

	return members, true
}

func (s *Service) lookupWhoHistories(ctx context.Context, meta *messageContext, targetNickname string, members []nicknameMember) ([]nicknameLookupResult, bool) {
	results := make([]nicknameLookupResult, 0, len(members))
	for i := range members {
		member := members[i]
		userID := strings.TrimSpace(member.UserID)

		if userID == "" {
			continue
		}

		history, histErr := s.lookupNicknameHistory(ctx, meta, targetNickname, userID)
		if histErr != nil {
			s.logWhoLookupFailure(meta, targetNickname, userID, histErr)
			s.sendWhoReply(ctx, meta, "bot.who.lookup_failed", "send who history lookup failure message failed")

			return nil, false
		}

		results = append(results, nicknameLookupResult{
			UserID:   userID,
			Nickname: strings.TrimSpace(member.Nickname),
			History:  history,
		})
	}

	if len(results) == 0 {
		s.sendWhoReply(ctx, meta, "bot.who.not_found", "send who not found message failed")

		return nil, false
	}

	return results, true
}

func (s *Service) lookupNicknameHistory(ctx context.Context, meta *messageContext, targetNickname, userID string) ([]NicknameHistoryEntry, error) {
	if s.nicknameHistoryStore != nil {
		history, err := s.nicknameHistoryStore.ListNicknameHistory(ctx, meta.roomID, userID, 0)
		if err == nil && len(history) > 0 {
			return history, nil
		}

		if err != nil && s.logger != nil {
			s.logger.Warn("nickname_history_store_lookup_failed",
				slog.String("room", meta.roomID),
				slog.String("user_id", meta.userID),
				slog.String("target_nickname", strings.TrimSpace(targetNickname)),
				slog.String("target_user_id", strings.TrimSpace(userID)),
				slog.Any("error", err),
			)
		}
	}

	history, err := s.profileLookup.ListNicknameHistory(ctx, meta.roomID, userID, 0)
	if err != nil {
		return nil, fmt.Errorf("lookup iris nickname history: %w", err)
	}

	s.backfillNicknameHistory(ctx, meta, userID, history)

	return history, nil
}

func (s *Service) backfillNicknameHistory(ctx context.Context, meta *messageContext, userID string, history []NicknameHistoryEntry) {
	if s == nil || s.nicknameHistoryStore == nil || len(history) == 0 {
		return
	}

	for i := range history {
		if err := s.nicknameHistoryStore.SaveNicknameHistory(ctx, meta.roomID, userID, history[i]); err != nil && s.logger != nil {
			s.logger.Warn("nickname_history_backfill_failed",
				slog.String("room", meta.roomID),
				slog.String("target_user_id", strings.TrimSpace(userID)),
				slog.Any("error", err),
			)
		}
	}
}

func (s *Service) sendWhoReply(ctx context.Context, meta *messageContext, key, failureLog string) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), replyPolicy{
		failureLog: failureLog,
	})
}

type nicknameLookupResult struct {
	UserID   string
	Nickname string
	History  []NicknameHistoryEntry
}

func renderWhoNicknameHistory(targetNickname string, results []nicknameLookupResult) string {
	var builder strings.Builder

	builder.WriteString("닉네임 변경 이력: ")
	builder.WriteString(strings.TrimSpace(targetNickname))

	showUserIDs := len(results) > 1
	for i := range results {
		result := results[i]

		if showUserIDs {
			if i == 0 {
				builder.WriteString("\n")
			} else {
				builder.WriteString("\n\n")
			}

			builder.WriteString(formatWhoNicknameHeader(result))
			builder.WriteString("\n")
		} else {
			builder.WriteString("\n")
		}

		lines := buildFullNicknameHistoryLines(result.History)
		if len(lines) == 0 {
			builder.WriteString("ㄴ 변경 이력이 없습니다.")
		} else {
			builder.WriteString(strings.Join(lines, "\n"))
		}
	}

	return builder.String()
}

func formatWhoNicknameHeader(result nicknameLookupResult) string {
	nickname := strings.TrimSpace(result.Nickname)
	if nickname == "" {
		nickname = "알 수 없는 닉네임"
	}

	return fmt.Sprintf("%s (%s)", nickname, strings.TrimSpace(result.UserID))
}

func buildFullNicknameHistoryLines(history []NicknameHistoryEntry) []string {
	normalized := append([]NicknameHistoryEntry(nil), history...)
	sort.SliceStable(normalized, func(i, j int) bool {
		return normalized[i].Timestamp > normalized[j].Timestamp
	})

	lines := make([]string, 0, len(normalized))
	for i := range normalized {
		change := formatNicknameChange(normalized[i].OldNickname, normalized[i].NewNickname)
		if change == "" {
			continue
		}

		if normalized[i].Timestamp > 0 {
			lines = append(lines, fmt.Sprintf("ㄴ[%s] %s", formatNicknameHistoryTimestamp(normalized[i].Timestamp), change))
		} else {
			lines = append(lines, "ㄴ "+change)
		}
	}

	return lines
}

func formatNicknameChange(oldNickname, newNickname string) string {
	oldNickname = strings.TrimSpace(oldNickname)
	newNickname = strings.TrimSpace(newNickname)

	switch {
	case oldNickname != "" && newNickname != "":
		return oldNickname + " -> " + newNickname
	case newNickname != "":
		return newNickname
	case oldNickname != "":
		return oldNickname
	default:
		return ""
	}
}

func (s *Service) logWhoLookupFailure(meta *messageContext, targetNickname, targetUserID string, err error) {
	if s == nil || s.logger == nil {
		return
	}

	s.logger.Warn("who_nickname_history_lookup_failed",
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("target_nickname", strings.TrimSpace(targetNickname)),
		slog.String("target_user_id", strings.TrimSpace(targetUserID)),
		slog.Any("error", err),
	)
}
