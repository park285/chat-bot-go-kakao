package image

func directChatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	return chatAnchorMetaPair("DirectChat", "")
}

func chatAnchorMetaPair(roomType, roomLinkID string) (*MessageMeta, *MessageMeta) {
	commandMeta := &MessageMeta{
		RoomID:      captureTestRoomID,
		UserID:      "user-1",
		ChatLogID:   "anchor-1",
		ThreadID:    "anchor-1",
		ThreadScope: 2,
		RoomType:    roomType,
		RoomLinkID:  roomLinkID,
	}
	imageMeta := &MessageMeta{
		RoomID:           captureTestRoomID,
		UserID:           "user-1",
		ObservedThreadID: "anchor-1",
		ChatLogID:        "image-log-1",
		RoomType:         roomType,
		RoomLinkID:       roomLinkID,
	}

	return commandMeta, imageMeta
}
