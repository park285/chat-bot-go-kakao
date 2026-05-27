package parse

import "strings"

func parseHelpCommand(rest string) ParsedCommand {
	switch strings.TrimSpace(rest) {
	case "", "질문":
		return ParsedCommand{Accepted: true, Kind: CommandAskUsage}
	default:
		return ParsedCommand{}
	}
}
