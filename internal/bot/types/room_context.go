package types

import (
	"strings"

	"github.com/park285/iris-client-go/v4/webhook"
)

// IsOpenChatContext는 room type 또는 room link가 open chat을 나타내는지 판정한다. 인자가 nil이면 false다.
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
