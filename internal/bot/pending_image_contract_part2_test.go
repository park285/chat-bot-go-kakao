package bot

import (
	"testing"
)

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func directChatAnchorMetaPair() (*messageContext, *messageContext) {
	return chatAnchorMetaPair("DirectChat", "")
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func chatAnchorMetaPair(roomType, roomLinkID string) (*messageContext, *messageContext) {
	commandMeta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    roomType,
		roomLinkID:  roomLinkID,
	}
	imageMeta := &messageContext{
		roomID:           "room-1",
		userID:           "user-1",
		observedThreadID: "anchor-1",
		chatLogID:        "image-log-1",
		roomType:         roomType,
		roomLinkID:       roomLinkID,
	}

	return commandMeta, imageMeta
}

func TestInMemoryPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newInMemoryPendingImageHarness)
}

func TestValkeyPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newValkeyPendingImageHarness)
}
