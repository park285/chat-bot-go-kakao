package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/parse"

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
