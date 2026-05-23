package image

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func directChatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	return chatAnchorMetaPair("DirectChat", "")
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func chatAnchorMetaPair(roomType, roomLinkID string) (*MessageMeta, *MessageMeta) {
	commandMeta := &MessageMeta{
		RoomID:      "room-1",
		UserID:      "user-1",
		ChatLogID:   "anchor-1",
		ThreadID:    "anchor-1",
		ThreadScope: 2,
		RoomType:    roomType,
		RoomLinkID:  roomLinkID,
	}
	imageMeta := &MessageMeta{
		RoomID:           "room-1",
		UserID:           "user-1",
		ObservedThreadID: "anchor-1",
		ChatLogID:        "image-log-1",
		RoomType:         roomType,
		RoomLinkID:       roomLinkID,
	}

	return commandMeta, imageMeta
}
