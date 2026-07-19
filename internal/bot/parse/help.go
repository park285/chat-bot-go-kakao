package parse

import "strings"

func parseHelpCommand(rest string) ParsedCommand {
	switch strings.TrimSpace(rest) {
	case "", "질문":
		return ParsedCommand{Accepted: true, Kind: CommandAskUsage}
	case "질문 텍스트":
		return ParsedCommand{Accepted: true, Kind: CommandAskUsageText}
	default:
		return ParsedCommand{}
	}
}
