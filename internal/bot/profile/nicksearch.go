package profile

import (
	"cmp"
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const nickSearchMaxMatches = 50

func (c Controller) HandleNickSearchTipCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithLog(ctx, meta, c.Deps.Messages.Get("bot.nicksearch.usage"), "send_nicksearch_usage_message_failed")
}

func (c Controller) HandleNickSearchCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	query := strings.TrimSpace(parsed.Prompt)
	if query == "" {
		c.HandleNickSearchTipCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	if c.Deps.ProfileLookup == nil {
		c.sendNickSearchReply(ctx, meta, "bot.nicksearch.unavailable", "send_nicksearch_unavailable_message_failed")

		return
	}

	matches, ok := c.collectNickSearchMatches(ctx, meta, query)
	if !ok {
		return
	}

	if len(matches) == 0 {
		c.sendNickSearchReply(ctx, meta, "bot.nicksearch.not_found", "send_nicksearch_not_found_message_failed")

		return
	}

	message := renderNickSearchMessage(query, matches, c.designatedNamesForRoom(meta.RoomID))
	c.Deps.Runtime.SendReplyWithLog(ctx, meta, message, "send_nicksearch_result_message_failed")
}

func (c Controller) collectNickSearchMatches(ctx context.Context, meta *types.MessageContext, query string) ([]NickSearchMatch, bool) {
	matchByID := make(map[string]*NickSearchMatch)
	order := make([]string, 0)

	add := func(userID string, source NickSearchSource) *NickSearchMatch {
		userID = strings.TrimSpace(userID)
		if userID == "" {
			return nil
		}

		match, ok := matchByID[userID]
		if !ok {
			match = &NickSearchMatch{UserID: userID}
			matchByID[userID] = match
			order = append(order, userID)
		}

		if !slices.Contains(match.Sources, source) {
			match.Sources = append(match.Sources, source)
		}

		return match
	}

	for _, userID := range c.reverseDesignatedLookupForRoom(meta.RoomID, query) {
		add(userID, NickSearchSourceDesignated)
	}

	allMembers, err := c.Deps.ProfileLookup.ListMembers(ctx, meta.RoomID)
	if err != nil {
		c.logNickSearchFailure(meta, err)
		c.sendNickSearchReply(ctx, meta, "bot.nicksearch.lookup_failed", "send_nicksearch_member_lookup_failure_message_failed")

		return nil, false
	}

	memberNickByID := collectCurrentNickMatches(allMembers, query, add)

	pastResults, err := c.Deps.ProfileLookup.SearchNicknameByExact(ctx, meta.RoomID, query)
	if err != nil {
		c.logNickSearchFailure(meta, err)
		c.sendNickSearchReply(ctx, meta, "bot.nicksearch.lookup_failed", "send_nicksearch_past_lookup_failure_message_failed")

		return nil, false
	}

	for i := range pastResults {
		if match := add(pastResults[i].UserID, NickSearchSourcePast); match != nil {
			match.History = pastResults[i].History
		}
	}

	if len(order) == 0 {
		return nil, true
	}

	resolveNickSearchCurrentNicknames(matchByID, order, memberNickByID)

	matches := make([]NickSearchMatch, 0, len(order))
	for _, userID := range order {
		if match := matchByID[userID]; match != nil {
			matches = append(matches, *match)
		}
	}

	sortNickSearchMatches(matches)

	return matches, true
}

func collectCurrentNickMatches(allMembers []NicknameMember, query string, add func(string, NickSearchSource) *NickSearchMatch) map[string]string {
	trimmedQuery := strings.TrimSpace(query)
	memberNickByID := make(map[string]string, len(allMembers))

	for i := range allMembers {
		userID := strings.TrimSpace(allMembers[i].UserID)
		if userID == "" {
			continue
		}

		nickname := strings.TrimSpace(allMembers[i].Nickname)

		memberNickByID[userID] = nickname

		if nickname == trimmedQuery {
			if match := add(userID, NickSearchSourceCurrent); match != nil {
				match.CurrentNick = nickname
			}
		}
	}

	return memberNickByID
}

func resolveNickSearchCurrentNicknames(matchByID map[string]*NickSearchMatch, order []string, memberNickByID map[string]string) {
	for _, userID := range order {
		match := matchByID[userID]
		if match == nil {
			continue
		}

		if strings.TrimSpace(match.CurrentNick) != "" {
			continue
		}

		if nickname := strings.TrimSpace(memberNickByID[userID]); nickname != "" {
			match.CurrentNick = nickname

			continue
		}

		match.CurrentNick = confirmedCurrentNicknameFromHistory(match.History)
	}
}

// confirmedCurrentNicknameFromHistory는 최신 닉 변경 이벤트의 NewNickname만 현재 닉으로 신뢰한다.
// NewNickname이 비어 있으면(탈퇴·닉 삭제 등 old-only 이벤트) 현재 닉을 알 수 없으므로 빈 문자열을
// 반환해 과거 닉(OldNickname)이 현재 닉처럼 표기되는 것을 막는다. History는 SearchNicknameByExact가
// 최신순으로 정렬해 넘기므로 history[0]이 최신 이벤트다.
func confirmedCurrentNicknameFromHistory(history []chatstats.NicknameHistoryEntry) string {
	if len(history) == 0 {
		return ""
	}

	return strings.TrimSpace(history[0].NewNickname)
}

func reverseDesignatedLookup(designatedNames map[string]string, query string) []string {
	target := designated.SearchKey(query)
	if target == "" || len(designatedNames) == 0 {
		return nil
	}

	userIDs := make([]string, 0)

	for userID, name := range designatedNames {
		if designated.SearchKey(name) == target {
			if trimmed := strings.TrimSpace(userID); trimmed != "" {
				userIDs = append(userIDs, trimmed)
			}
		}
	}

	slices.Sort(userIDs)

	return userIDs
}

func sortNickSearchMatches(matches []NickSearchMatch) {
	slices.SortStableFunc(matches, func(a, b NickSearchMatch) int {
		if rank := cmp.Compare(nickSearchCurrentNickRank(a), nickSearchCurrentNickRank(b)); rank != 0 {
			return rank
		}

		if byTime := cmp.Compare(latestNicknameHistoryTimestamp(b.History), latestNicknameHistoryTimestamp(a.History)); byTime != 0 {
			return byTime
		}

		return cmp.Compare(a.UserID, b.UserID)
	})
}

func nickSearchCurrentNickRank(match NickSearchMatch) int {
	if displayNickname(match.CurrentNick) == "" {
		return 1
	}

	return 0
}

func renderNickSearchMessage(query string, matches []NickSearchMatch, designatedNames map[string]string) string {
	total := len(matches)

	var builder strings.Builder

	fmt.Fprintf(&builder, "🔎 '%s' → 지금 누구?", designatedDisplayName(query))
	fmt.Fprintf(&builder, "\n검색 결과 %d명", total)

	shown := matches
	if len(shown) > nickSearchMaxMatches {
		shown = shown[:nickSearchMaxMatches]
	}

	for i := range shown {
		builder.WriteString("\n\n")
		fmt.Fprintf(&builder, "%d. ", i+1)
		renderNickSearchMatch(&builder, query, shown[i], designatedNames)
	}

	if total > len(shown) {
		fmt.Fprintf(&builder, "\n\n외 %d명은 생략했습니다.", total-len(shown))
	}

	return builder.String()
}

func renderNickSearchMatch(builder *strings.Builder, query string, match NickSearchMatch, designatedNames map[string]string) {
	currentNick := displayNickname(match.CurrentNick)
	if currentNick == "" {
		currentNick = "(현재 닉 불명)"
	}

	builder.WriteString(currentNick)

	if designatedLine := DesignatedNameLine(match.UserID, match.CurrentNick, designatedNames); designatedLine != "" {
		builder.WriteString("\n   ")
		builder.WriteString(designatedLine)
	}

	builder.WriteString("\n   매칭: ")
	builder.WriteString(nickSearchSourceLabel(match.Sources, query))
}

func nickSearchSourceLabel(sources []NickSearchSource, query string) string {
	hasCurrent := slices.Contains(sources, NickSearchSourceCurrent)
	labels := make([]string, 0, len(sources))

	for _, source := range sources {
		switch source {
		case NickSearchSourceCurrent:
			labels = append(labels, "현재 닉")
		case NickSearchSourcePast:
			// 현재 닉으로도 매칭된 사용자에게 "이전 닉 '<현재닉>'"은 모순이므로 생략한다.
			if !hasCurrent {
				labels = append(labels, "이전 닉 '"+designatedDisplayName(query)+"'")
			}
		case NickSearchSourceDesignated:
			labels = append(labels, "고정닉 '"+designatedDisplayName(query)+"'")
		}
	}

	if len(labels) == 0 {
		return "알 수 없음"
	}

	return strings.Join(labels, ", ")
}

func (c Controller) sendNickSearchReply(ctx context.Context, meta *types.MessageContext, key, failureLog string) {
	c.Deps.Runtime.SendReplyWithLog(ctx, meta, c.Deps.Messages.Get(key), failureLog)
}

func (c Controller) logNickSearchFailure(meta *types.MessageContext, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn("nick_search_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.String("chat_log_id", meta.ChatLogID),
		slog.Any("error", err),
	)
}
