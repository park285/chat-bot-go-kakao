package profile

import (
	"cmp"
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (c Controller) HandleDesignatedListCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	roomNames := c.designatedNamesForRoom(meta.RoomID)
	if len(roomNames) == 0 {
		c.sendNickSearchReply(ctx, meta, "bot.designated.empty", "send_designated_empty_message_failed")

		return
	}

	currentByID := c.lookupDesignatedCurrentNicknames(ctx, meta, roomNames)

	message := renderDesignatedList(roomNames, currentByID)
	c.Deps.Runtime.SendReplyWithLog(ctx, meta, message, "send_designated_list_message_failed")
}

func (c Controller) lookupDesignatedCurrentNicknames(ctx context.Context, meta *types.MessageContext, roomNames map[string]string) map[string]string {
	userIDs := make([]string, 0, len(roomNames))
	for userID := range roomNames {
		if trimmed := strings.TrimSpace(userID); trimmed != "" {
			userIDs = append(userIDs, trimmed)
		}
	}

	return c.lookupCurrentNicknamesByUserID(ctx, meta, userIDs)
}

func (c Controller) lookupCurrentNicknamesByUserID(ctx context.Context, meta *types.MessageContext, userIDs []string) map[string]string {
	resolved := make(map[string]string)

	if c.Deps.ProfileLookup == nil || len(userIDs) == 0 {
		return resolved
	}

	members, err := c.Deps.ProfileLookup.ListMembersByUserID(ctx, meta.RoomID, userIDs)
	if err != nil {
		c.logDesignatedListFailure(meta, err)

		return resolved
	}

	for i := range members {
		userID := strings.TrimSpace(members[i].UserID)
		nickname := strings.TrimSpace(members[i].Nickname)

		if userID != "" && nickname != "" {
			resolved[userID] = nickname
		}
	}

	return resolved
}

type designatedListEntry struct {
	name        string
	userID      string
	currentNick string
}

func renderDesignatedList(designatedNames, currentByID map[string]string) string {
	entries := make([]designatedListEntry, 0, len(designatedNames))
	for userID, name := range designatedNames {
		trimmedUserID := strings.TrimSpace(userID)

		entries = append(entries, designatedListEntry{
			name:        displayNickname(name),
			userID:      trimmedUserID,
			currentNick: displayNickname(currentByID[trimmedUserID]),
		})
	}

	slices.SortFunc(entries, func(a, b designatedListEntry) int {
		if byName := cmp.Compare(a.name, b.name); byName != 0 {
			return byName
		}

		return cmp.Compare(a.userID, b.userID)
	})

	var builder strings.Builder

	fmt.Fprintf(&builder, "고정닉 목록 — %d명", len(entries))

	for i := range entries {
		builder.WriteString("\n• ")
		builder.WriteString(designatedDisplayName(entries[i].name))

		if entries[i].currentNick != "" && entries[i].currentNick != entries[i].name {
			builder.WriteString(" — 현재: ")
			builder.WriteString(entries[i].currentNick)
		}
	}

	return builder.String()
}

func designatedDisplayName(name string) string {
	if trimmed := displayNickname(name); trimmed != "" {
		return trimmed
	}

	return "(이름 없음)"
}

func (c Controller) logDesignatedListFailure(meta *types.MessageContext, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn("designated_list_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(meta.UserID)),
		slog.Any("error", err),
	)
}
