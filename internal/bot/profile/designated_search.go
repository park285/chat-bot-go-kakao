package profile

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (c Controller) HandleDesignatedSearchCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	query := strings.TrimSpace(parsed.Prompt)
	if query == "" {
		c.HandleDesignatedListCommand(ctx, meta, parse.ParsedCommand{})

		return
	}

	roomNames := c.designatedNamesForRoom(meta.RoomID)
	if len(roomNames) == 0 {
		c.sendNickSearchReply(ctx, meta, "bot.designated.empty", "send_designated_empty_message_failed")

		return
	}

	userIDs := c.reverseDesignatedLookupForRoom(meta.RoomID, query)
	if len(userIDs) == 0 {
		c.sendNickSearchReply(ctx, meta, "bot.designated.not_found", "send_designated_search_not_found_message_failed")

		return
	}

	currentByID := c.lookupCurrentNicknamesByUserID(ctx, meta, userIDs)

	message := renderDesignatedSearch(query, userIDs, currentByID)
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, message, "send_designated_search_result_message_failed")
}

func renderDesignatedSearch(query string, userIDs []string, currentByID map[string]string) string {
	var builder strings.Builder

	fmt.Fprintf(&builder, "🔎 고정닉 '%s' → 지금 누구?", designatedDisplayName(query))
	fmt.Fprintf(&builder, "\n검색 결과 %d명", len(userIDs))

	for i, userID := range userIDs {
		currentNick := displayNickname(currentByID[userID])
		if currentNick == "" {
			currentNick = "(현재 닉 불명)"
		}

		builder.WriteString("\n\n")
		fmt.Fprintf(&builder, "%d. %s", i+1, currentNick)
	}

	return builder.String()
}
