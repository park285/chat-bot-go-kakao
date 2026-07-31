package profile

import (
	"cmp"
	"context"
	"fmt"
	"slices"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	maxWhoNicknameHistoryReplyRunes = 65536
	whoNicknameHistoryTruncatedNote = "\n\n메시지 길이 제한으로 일부 이력을 생략했습니다."

	whoLookupStageMembers = "members"
	whoLookupStageHistory = "history"
)

func (c Controller) HandleWhoTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.who.usage"), "send_who_usage_message_failed")
}

func (c Controller) HandleWhoCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	mentions := mentionTargets(c.Deps.Runtime, meta, parsed.Prompt)
	if len(mentions) == 0 {
		c.HandleWhoTipCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	if c.Deps.ProfileLookup == nil {
		c.sendWhoReply(ctx, meta, "bot.who.unavailable", "send_who_unavailable_message_failed")

		return
	}

	results, ok := c.lookupWhoMentionResults(ctx, meta, mentions)
	if !ok {
		return
	}

	for _, message := range renderWhoNicknameHistoryMessages(results, c.designatedNamesForRoom(meta.RoomID)) {
		if !c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, message, "send_who_nickname_history_message_failed") {
			return
		}
	}
}

func mentionTargets(rt Runtime, meta *types.MessageContext, prompt string) []types.IncomingMentionTarget {
	if meta == nil {
		return nil
	}

	return rt.MentionTargetsWithPromptNames(prompt, meta.Mentions)
}

func (c Controller) lookupWhoMentionResults(ctx context.Context, meta *types.MessageContext, mentions []types.IncomingMentionTarget) ([]NicknameLookupResult, bool) {
	members, ok := c.lookupWhoMentionMembers(ctx, meta, mentions)
	if !ok {
		return nil, false
	}

	results, ok := c.lookupWhoHistories(ctx, meta, members)
	if !ok {
		return nil, false
	}

	return results, true
}

func (c Controller) lookupWhoMentionMembers(ctx context.Context, meta *types.MessageContext, mentions []types.IncomingMentionTarget) ([]NicknameMember, bool) {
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

	members, err := c.Deps.ProfileLookup.ListMembersByUserID(ctx, meta.RoomID, userIDs)
	if err != nil {
		c.logWhoLookupFailure(meta, whoLookupStageMembers, err)
		c.sendWhoReply(ctx, meta, "bot.who.lookup_failed", "send_who_member_lookup_failure_message_failed")

		return nil, false
	}

	membersByUserID := make(map[string]NicknameMember, len(members))
	for i := range members {
		member := members[i]
		userID := strings.TrimSpace(member.UserID)

		if userID == "" {
			continue
		}

		membersByUserID[userID] = NicknameMember{
			UserID:   userID,
			Nickname: strings.TrimSpace(member.Nickname),
		}
	}

	resolved := make([]NicknameMember, 0, len(userIDs))
	for _, userID := range userIDs {
		member, ok := membersByUserID[userID]
		if !ok {
			continue
		}

		if member.Nickname == "" {
			if fallbackNickname := fallbackNicknames[userID]; fallbackNickname != "" {
				member.Nickname = fallbackNickname
			}
		}

		resolved = append(resolved, member)
	}

	if len(resolved) == 0 {
		c.sendWhoReply(ctx, meta, "bot.who.not_found", "send_who_not_found_message_failed")

		return nil, false
	}

	return resolved, true
}

func (c Controller) lookupWhoHistories(ctx context.Context, meta *types.MessageContext, members []NicknameMember) ([]NicknameLookupResult, bool) {
	results := make([]NicknameLookupResult, 0, len(members))
	for i := range members {
		member := members[i]
		userID := strings.TrimSpace(member.UserID)

		if userID == "" {
			continue
		}

		history, histErr := c.lookupNicknameHistory(ctx, meta, userID)
		if histErr != nil {
			c.logWhoLookupFailure(meta, whoLookupStageHistory, histErr)
			c.sendWhoReply(ctx, meta, "bot.who.lookup_failed", "send_who_history_lookup_failure_message_failed")

			return nil, false
		}

		results = append(results, NicknameLookupResult{
			UserID:   userID,
			Nickname: strings.TrimSpace(member.Nickname),
			History:  history,
		})
	}

	if len(results) == 0 {
		c.sendWhoReply(ctx, meta, "bot.who.not_found", "send_who_not_found_message_failed")

		return nil, false
	}

	return results, true
}

func (c Controller) lookupNicknameHistory(ctx context.Context, meta *types.MessageContext, userID string) ([]chatstats.NicknameHistoryEntry, error) {
	limit := c.nicknameHistoryDisplayLimit(meta.RoomID, userID)

	history, err := c.Deps.ProfileLookup.ListNicknameHistory(ctx, meta.RoomID, userID, limit)
	if err != nil {
		return nil, fmt.Errorf("lookup iris nickname history: %w", err)
	}

	return history, nil
}

func (c Controller) sendWhoReply(ctx context.Context, meta *types.MessageContext, key, failureLog string) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get(key), failureLog)
}

func renderWhoNicknameHistoryMessages(results []NicknameLookupResult, designatedNames map[string]string) []string {
	messages := make([]string, 0, len(results))
	for i := range results {
		designatedLine := DesignatedNameLine(results[i].UserID, results[i].Nickname, designatedNames)

		messages = append(messages, renderWhoNicknameHistoryMessage(whoResultTargetLabel(results[i]), designatedLine, results[i], i+1, len(results)))
	}

	return messages
}

func whoResultTargetLabel(result NicknameLookupResult) string {
	if nickname := displayNickname(result.Nickname); nickname != "" {
		return nickname
	}

	return "멘션 대상"
}

func DesignatedNameLine(userID, nickname string, designatedNames map[string]string) string {
	designated := displayNickname(designatedNames[strings.TrimSpace(userID)])
	if designated == "" || designated == displayNickname(nickname) {
		return ""
	}

	return "고정닉 : [" + designated + "]"
}

func renderWhoNicknameHistoryMessage(targetNickname, designatedLine string, result NicknameLookupResult, index, total int) string {
	entries := buildFullNicknameHistoryEntries(result.History)

	targetNickname = whoResultTargetLabel(NicknameLookupResult{Nickname: targetNickname})

	var builder strings.Builder

	if total > 1 {
		fmt.Fprintf(&builder, "닉네임 변경 이력 (%d/%d)", index, total)
	} else {
		builder.WriteString("닉네임 변경 이력")
	}

	builder.WriteString("\n대상: ")
	builder.WriteString(targetNickname)

	if designatedLine != "" {
		builder.WriteString("\n")
		builder.WriteString(designatedLine)
	}

	fmt.Fprintf(&builder, "\n총 %d건 · 최신순", len(entries))

	if len(entries) == 0 {
		builder.WriteString("\n\n변경 이력이 없습니다.")

		return truncateWhoNicknameHistoryReply(builder.String())
	}

	for i := range entries {
		entry := entries[i]
		fmt.Fprintf(&builder, "\n\n%d. ", i+1)

		if entry.Timestamp > 0 {
			builder.WriteString(FormatNicknameHistoryTimestamp(entry.Timestamp))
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

func buildFullNicknameHistoryEntries(history []chatstats.NicknameHistoryEntry) []chatstats.NicknameHistoryEntry {
	normalized := append([]chatstats.NicknameHistoryEntry(nil), history...)
	slices.SortStableFunc(normalized, func(a, b chatstats.NicknameHistoryEntry) int {
		return cmp.Compare(NormalizeEventTimestamp(b.Timestamp), NormalizeEventTimestamp(a.Timestamp))
	})

	entries := make([]chatstats.NicknameHistoryEntry, 0, len(normalized))
	for i := range normalized {
		if strings.TrimSpace(normalized[i].OldNickname) == "" && strings.TrimSpace(normalized[i].NewNickname) == "" {
			continue
		}

		entries = append(entries, normalized[i])
	}

	return entries
}
