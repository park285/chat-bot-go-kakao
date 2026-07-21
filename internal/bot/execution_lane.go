package bot

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type executionLane string

const (
	executionLaneStandard executionLane = "standard"
	executionLaneDraw     executionLane = "draw"
)

func executionLaneForMessage(text string) executionLane {
	return executionLaneForCommand(parse.ParseCommand(text).Kind)
}

func executionLaneForCommand(kind parse.CommandKind) executionLane {
	switch kind {
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		return executionLaneDraw
	default:
		return executionLaneStandard
	}
}

func executionPartitionKey(userID string, lane executionLane) (string, bool) {
	userID = strings.TrimSpace(userID)
	if userID == "" || (lane != executionLaneStandard && lane != executionLaneDraw) {
		return "", false
	}

	return userID + "\x1f" + string(lane), true
}
