package types

import (
	"strings"

	"github.com/park285/iris-client-go/v6/webhook"
)

func IsOpenChatContext(meta *MessageContext) bool {
	if meta == nil {
		return false
	}

	roomType := strings.TrimSpace(meta.RoomType)
	if roomType != "" && strings.HasPrefix(strings.ToUpper(roomType), webhook.OpenChatRoomTypePrefix) {
		return true
	}

	return strings.TrimSpace(meta.RoomLinkID) != ""
}
