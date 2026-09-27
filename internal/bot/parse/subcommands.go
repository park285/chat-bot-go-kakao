package parse

import (
	"strings"
	"unicode"
)

func parseResetSubcommand(rest string) ParsedCommand {
	trimmed := strings.TrimSpace(rest)
	if trimmed == "" {
		return ParsedCommand{Accepted: true, Kind: CommandReset}
	}

	return ParsedCommand{}
}

func parseSessionSubcommand(rest string) ParsedCommand {
	trimmed := strings.TrimLeftFunc(rest, unicode.IsSpace)
	if trimmed == "" {
		return ParsedCommand{Accepted: true, Kind: CommandSessionList}
	}

	if deleteRest, ok := parseCommandRest(trimmed, "삭제"); ok {
		return ParsedCommand{Accepted: true, Kind: CommandSessionDelete, Prompt: strings.TrimSpace(deleteRest)}
	}

	if unpinRest, ok := parseCommandRest(trimmed, "핀해제"); ok {
		return ParsedCommand{Accepted: true, Kind: CommandSessionUnpin, Prompt: strings.TrimSpace(unpinRest)}
	}

	if pinRest, ok := parseCommandRest(trimmed, "핀"); ok {
		return ParsedCommand{Accepted: true, Kind: CommandSessionPin, Prompt: strings.TrimSpace(pinRest)}
	}

	if newRest, ok := parseCommandRest(trimmed, "새로"); ok {
		if strings.TrimSpace(newRest) != "" {
			return ParsedCommand{}
		}

		return ParsedCommand{Accepted: true, Kind: CommandSessionNew}
	}

	if !isPositiveIntegerArg(trimmed) {
		return ParsedCommand{}
	}

	return ParsedCommand{Accepted: true, Kind: CommandSessionLoad, Prompt: strings.TrimSpace(trimmed)}
}
