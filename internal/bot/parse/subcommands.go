package parse

import (
	"strings"
	"unicode"
)

func parseResetSubcommand(rest string) ParsedCommand {
	trimmed := strings.TrimSpace(rest)
	switch trimmed {
	case "":
		return ParsedCommand{Accepted: true, Kind: CommandReset}
	case "메모리":
		return ParsedCommand{Accepted: true, Kind: CommandResetMemory}
	case "메모리끄기":
		return ParsedCommand{Accepted: true, Kind: CommandMemoryOff}
	case "메모리켜기":
		return ParsedCommand{Accepted: true, Kind: CommandMemoryOn}
	}

	parts := strings.Fields(trimmed)
	if len(parts) == 2 && parts[0] == "메모리" {
		switch parts[1] {
		case "끄기":
			return ParsedCommand{Accepted: true, Kind: CommandMemoryOff}
		case "켜기":
			return ParsedCommand{Accepted: true, Kind: CommandMemoryOn}
		}
	}

	return ParsedCommand{}
}

func parseSimSubcommand(rest string) ParsedCommand {
	trimmed := strings.TrimLeftFunc(rest, unicode.IsSpace)
	if trimmed == "" {
		return ParsedCommand{Accepted: true, Kind: CommandSim}
	}

	switch trimmed {
	case "시작":
		return ParsedCommand{Accepted: true, Kind: CommandSimStart}
	case "재개":
		return ParsedCommand{Accepted: true, Kind: CommandSimResume}
	case "저장":
		return ParsedCommand{Accepted: true, Kind: CommandSimSave}
	case "리셋":
		return ParsedCommand{Accepted: true, Kind: CommandSimReset}
	}

	if _, ok := parseCommandRest(trimmed, "시작"); ok {
		return ParsedCommand{}
	}

	if _, ok := parseCommandRest(trimmed, "재개"); ok {
		return ParsedCommand{}
	}

	if _, ok := parseCommandRest(trimmed, "저장"); ok {
		return ParsedCommand{}
	}

	if _, ok := parseCommandRest(trimmed, "리셋"); ok {
		return ParsedCommand{}
	}

	if _, ok := parseCommandRest(trimmed, "불러오기"); ok {
		return ParsedCommand{}
	}

	return ParsedCommand{
		Accepted: true,
		Kind:     CommandSimAction,
		Prompt:   strings.TrimSpace(trimmed),
	}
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

func parseModelCommand(rest string) ParsedCommand {
	switch strings.TrimSpace(rest) {
	case "":
		return ParsedCommand{Accepted: true, Kind: CommandSessionModel}
	case "리셋":
		return ParsedCommand{Accepted: true, Kind: CommandSessionModelReset}
	default:
		return ParsedCommand{Accepted: true, Kind: CommandSessionModelSet, Prompt: strings.TrimSpace(rest)}
	}
}
