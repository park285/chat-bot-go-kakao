package bot

import (
	"cmp"
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"unicode/utf8"
)

const (
	maxWhoNicknameHistoryReplyRunes = 65536
	whoNicknameHistoryTruncatedNote = "\n\n메시지 길이 제한으로 일부 이력을 생략했습니다."
)

func (s whoController) handleWhoTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.who.usage"), replyPolicy{
		failureLog: "send who usage message failed",
	})
}

func (s whoController) handleWhoCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	mentions := whoMentionTargets(meta, parsed.Prompt)
	if len(mentions) == 0 {
		s.handleWhoTipCommand(ctx, meta, ParsedCommand{})

		return
	}

	if s.profileLookup == nil {
		s.sendWhoReply(ctx, meta, "bot.who.unavailable", "send who unavailable message failed")

		return
	}

	results, ok := s.lookupWhoMentionResults(ctx, meta, mentions)
	if !ok {
		return
	}

	for _, message := range renderWhoNicknameHistoryMessages(results) {
		if !s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{
			failureLog: "send who nickname history message failed",
		}) {
			return
		}
	}
}

func whoMentionTargets(meta *messageContext, prompt string) []IncomingMentionTarget {
	if meta == nil {
		return nil
	}

	return incomingMentionTargetsWithPromptNames(prompt, meta.mentions)
}

func (s whoController) lookupWhoMentionResults(ctx context.Context, meta *messageContext, mentions []IncomingMentionTarget) ([]nicknameLookupResult, bool) {
	members, ok := s.lookupWhoMentionMembers(ctx, meta, mentions)
	if !ok {
		return nil, false
	}

	results, ok := s.lookupWhoHistories(ctx, meta, members)
	if !ok {
		return nil, false
	}

	return results, true
}

func (s whoController) lookupWhoMentionMembers(ctx context.Context, meta *messageContext, mentions []IncomingMentionTarget) ([]nicknameMember, bool) {
	userIDs := make([]string, 0, len(mentions))
	fallbackNicknames := make(map[string]string, len(mentions))
	for i := range mentions {
		userID := strings.TrimSpace(mentions[i].UserID)
		if userID == "" {
			continue
		}

		userIDs = append(userIDs, userID)
		if nickname := strings.TrimSpace(mentions[i].Nickname); nickname != "" {
			fallbackNicknames[userID] = nickname
		}
	}

	members, err := s.profileLookup.ListMembersByUserID(ctx, meta.roomID, userIDs)
	if err != nil {
		s.logWhoLookupFailure(meta, "", strings.Join(userIDs, ","), err)
		s.sendWhoReply(ctx, meta, "bot.who.lookup_failed", "send who member lookup failure message failed")

		return nil, false
	}

	membersByUserID := make(map[string]nicknameMember, len(members))
	for i := range members {
		member := members[i]
		userID := strings.TrimSpace(member.UserID)
		if userID == "" {
			continue
		}

		membersByUserID[userID] = nicknameMember{
			UserID:   userID,
			Nickname: strings.TrimSpace(member.Nickname),
		}
	}

	resolved := make([]nicknameMember, 0, len(userIDs))
	for _, userID := range userIDs {
		member, ok := membersByUserID[userID]
		if !ok {
			member = nicknameMember{UserID: userID}
		}
		if fallbackNickname := fallbackNicknames[userID]; fallbackNickname != "" {
			member.Nickname = fallbackNickname
		}

		resolved = append(resolved, member)
	}

	if len(resolved) == 0 {
		s.sendWhoReply(ctx, meta, "bot.who.not_found", "send who not found message failed")

		return nil, false
	}

	return resolved, true
}

func (s whoController) lookupWhoHistories(ctx context.Context, meta *messageContext, members []nicknameMember) ([]nicknameLookupResult, bool) {
	results := make([]nicknameLookupResult, 0, len(members))
	for i := range members {
		member := members[i]
		userID := strings.TrimSpace(member.UserID)

		if userID == "" {
			continue
		}

		history, histErr := s.lookupNicknameHistory(ctx, meta, userID)
		if histErr != nil {
			s.logWhoLookupFailure(meta, strings.TrimSpace(member.Nickname), userID, histErr)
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

func (s whoController) lookupNicknameHistory(ctx context.Context, meta *messageContext, userID string) ([]NicknameHistoryEntry, error) {
	if s.nicknameHistoryStore != nil {
		history, err := s.nicknameHistoryStore.ListNicknameHistory(ctx, meta.roomID, userID, 0)
		if err != nil {
			return nil, fmt.Errorf("lookup stored nickname history: %w", err)
		}

		if len(history) > 0 {
			return history, nil
		}
	}

	history, err := s.profileLookup.ListNicknameHistory(ctx, meta.roomID, userID, 0)
	if err != nil {
		return nil, fmt.Errorf("lookup iris nickname history: %w", err)
	}

	return history, nil
}

func (s whoController) sendWhoReply(ctx context.Context, meta *messageContext, key, failureLog string) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(key), replyPolicy{
		failureLog: failureLog,
	})
}

type nicknameLookupResult struct {
	UserID   string
	Nickname string
	History  []NicknameHistoryEntry
}

func renderWhoNicknameHistoryMessages(results []nicknameLookupResult) []string {
	messages := make([]string, 0, len(results))
	for i := range results {
		messages = append(messages, renderWhoNicknameHistoryMessage(whoResultTargetLabel(results[i]), results[i], i+1, len(results)))
	}

	return messages
}

func whoResultTargetLabel(result nicknameLookupResult) string {
	if nickname := strings.TrimSpace(result.Nickname); nickname != "" {
		return nickname
	}

	return "멘션 대상"
}

func renderWhoNicknameHistoryMessage(targetNickname string, result nicknameLookupResult, index, total int) string {
	entries := buildFullNicknameHistoryEntries(result.History)

	var builder strings.Builder

	if total > 1 {
		fmt.Fprintf(&builder, "닉네임 변경 이력 (%d/%d)", index, total)
	} else {
		builder.WriteString("닉네임 변경 이력")
	}

	builder.WriteString("\n대상: ")
	builder.WriteString(strings.TrimSpace(targetNickname))

	fmt.Fprintf(&builder, "\n총 %d건 · 최신순", len(entries))

	if len(entries) == 0 {
		builder.WriteString("\n\n변경 이력이 없습니다.")

		return truncateWhoNicknameHistoryReply(builder.String())
	}

	for i := range entries {
		entry := entries[i]
		fmt.Fprintf(&builder, "\n\n%d. ", i+1)

		if entry.Timestamp > 0 {
			builder.WriteString(formatNicknameHistoryTimestamp(entry.Timestamp))
		} else {
			builder.WriteString("시간 정보 없음")
		}

		builder.WriteString(formatNicknameHistoryTransition(entry.OldNickname, entry.NewNickname))
	}

	return truncateWhoNicknameHistoryReply(builder.String())
}

func formatNicknameHistoryTransition(oldNickname, newNickname string) string {
	oldDisplay := nicknameHistoryDisplayValue(oldNickname, "(이전 없음)")
	newDisplay := nicknameHistoryDisplayValue(newNickname, "(현재 없음)")

	if shouldSplitNicknameHistoryTransition(oldDisplay, newDisplay) {
		return "\n   " + oldDisplay + "\n   → " + newDisplay
	}

	return "\n   " + oldDisplay + " → " + newDisplay
}

func nicknameHistoryDisplayValue(value, placeholder string) string {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return placeholder
	}

	return trimmed
}

func shouldSplitNicknameHistoryTransition(oldDisplay, newDisplay string) bool {
	if strings.ContainsAny(oldDisplay, "\r\n") || strings.ContainsAny(newDisplay, "\r\n") {
		return true
	}

	if strings.Contains(oldDisplay, "://") || strings.Contains(newDisplay, "://") {
		return true
	}

	const compactTransitionRuneLimit = 36

	return utf8.RuneCountInString(oldDisplay)+utf8.RuneCountInString(newDisplay) > compactTransitionRuneLimit
}

func buildFullNicknameHistoryEntries(history []NicknameHistoryEntry) []NicknameHistoryEntry {
	normalized := append([]NicknameHistoryEntry(nil), history...)
	slices.SortStableFunc(normalized, func(a, b NicknameHistoryEntry) int {
		return cmp.Compare(normalizeEventTimestamp(b.Timestamp), normalizeEventTimestamp(a.Timestamp))
	})

	entries := make([]NicknameHistoryEntry, 0, len(normalized))
	for i := range normalized {
		if strings.TrimSpace(normalized[i].OldNickname) == "" && strings.TrimSpace(normalized[i].NewNickname) == "" {
			continue
		}

		entries = append(entries, normalized[i])
	}

	return entries
}

func mergeNicknameHistories(histories ...[]NicknameHistoryEntry) []NicknameHistoryEntry {
	type historyKey struct {
		timestamp   int64
		oldNickname string
		newNickname string
	}

	seen := make(map[historyKey]struct{})
	merged := make([]NicknameHistoryEntry, 0)

	for _, history := range histories {
		for i := range history {
			entry := history[i]
			key := historyKey{
				timestamp:   normalizeEventTimestamp(entry.Timestamp),
				oldNickname: strings.TrimSpace(entry.OldNickname),
				newNickname: strings.TrimSpace(entry.NewNickname),
			}

			if _, ok := seen[key]; ok {
				continue
			}

			seen[key] = struct{}{}

			merged = append(merged, entry)
		}
	}

	slices.SortStableFunc(merged, func(a, b NicknameHistoryEntry) int {
		return cmp.Compare(normalizeEventTimestamp(b.Timestamp), normalizeEventTimestamp(a.Timestamp))
	})

	return merged
}

func mergeNicknameLookupResults(resultSets ...[]nicknameLookupResult) []nicknameLookupResult {
	indexByUserID := make(map[string]int)
	merged := make([]nicknameLookupResult, 0)

	for _, results := range resultSets {
		for i := range results {
			result := results[i]

			userID := strings.TrimSpace(result.UserID)
			if userID == "" || userID == "0" {
				continue
			}

			result.UserID = userID
			result.Nickname = strings.TrimSpace(result.Nickname)

			if index, ok := indexByUserID[userID]; ok {
				existing := &merged[index]
				if existing.Nickname == "" {
					existing.Nickname = result.Nickname
				}

				existing.History = mergeNicknameHistories(existing.History, result.History)

				continue
			}

			result.History = mergeNicknameHistories(result.History)
			indexByUserID[userID] = len(merged)
			merged = append(merged, result)
		}
	}

	slices.SortStableFunc(merged, func(a, b nicknameLookupResult) int {
		return cmp.Compare(latestLookupResultTimestamp(b.History), latestLookupResultTimestamp(a.History))
	})

	return merged
}

func latestLookupResultTimestamp(history []NicknameHistoryEntry) int64 {
	var latest int64

	for i := range history {
		if ts := normalizeEventTimestamp(history[i].Timestamp); ts > latest {
			latest = ts
		}
	}

	return latest
}

func truncateWhoNicknameHistoryReply(message string) string {
	if utf8.RuneCountInString(message) <= maxWhoNicknameHistoryReplyRunes {
		return message
	}

	runes := []rune(message)

	noteRunes := []rune(whoNicknameHistoryTruncatedNote)
	if len(noteRunes) >= maxWhoNicknameHistoryReplyRunes {
		return string(noteRunes[:maxWhoNicknameHistoryReplyRunes])
	}

	limit := maxWhoNicknameHistoryReplyRunes - len(noteRunes)

	return string(runes[:limit]) + whoNicknameHistoryTruncatedNote
}

func (s whoController) logWhoLookupFailure(meta *messageContext, targetNickname, targetUserID string, err error) {
	if s.Service == nil || s.logger == nil {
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
