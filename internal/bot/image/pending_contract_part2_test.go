package image

func directChatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	return chatAnchorMetaPair()
}

func chatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	commandMeta := &MessageMeta{
		RoomID:      captureTestRoomID,
		UserID:      "user-1",
		ChatLogID:   "anchor-1",
		ThreadID:    "anchor-1",
		ThreadScope: 2,
	}
	imageMeta := &MessageMeta{
		RoomID:           captureTestRoomID,
		UserID:           "user-1",
		ObservedThreadID: "anchor-1",
		ChatLogID:        "image-log-1",
	}

	return commandMeta, imageMeta
}
