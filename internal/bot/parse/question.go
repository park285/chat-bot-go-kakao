package parse

import (
	"strings"
)

func parseQuestionCommand(rest string) ParsedCommand {
	prompt := strings.TrimSpace(rest)
	if prompt == "" {
		return ParsedCommand{Accepted: true, Kind: CommandAskUsage}
	}

	if enabled, ok := parseThreadReplyToggle(prompt); ok {
		kind := CommandThreadRepliesOff

		if enabled {
			kind = CommandThreadRepliesOn
		}

		return ParsedCommand{Accepted: true, Kind: kind}
	}

	if parsed, ok := parseQuestionPersonaSubcommand(prompt); ok {
		return parsed
	}

	if parsed, ok := parseQuestionMediaIntent(prompt); ok {
		return parsed
	}

	return ParsedCommand{
		Accepted: true,
		Kind:     CommandAsk,
		Prompt:   prompt,
	}
}

func parseThreadReplyToggle(prompt string) (bool, bool) {
	switch prompt {
	case "쓰레드 켜기", "스레드 켜기", "인쓰레드 켜기":
		return true, true
	case "쓰레드 끄기", "스레드 끄기", "인쓰레드 끄기":
		return false, true
	default:
		return false, false
	}
}

func parseQuestionPersonaSubcommand(prompt string) (ParsedCommand, bool) {
	rest, ok := parseCommandRest(prompt, "페르소나")
	if !ok {
		return ParsedCommand{}, false
	}

	name := strings.TrimSpace(rest)
	if name == "" {
		return ParsedCommand{Accepted: true, Kind: CommandPersonaStatus}, true
	}

	return ParsedCommand{Accepted: true, Kind: CommandPersonaSet, Prompt: name}, true
}

func parseQuestionMediaIntent(prompt string) (ParsedCommand, bool) {
	if parsed, ok := parseQuestionImageGenerationIntent(prompt); ok {
		return parsed, true
	}

	if parsed, ok := parseQuestionImagePrefixIntent(prompt); ok {
		return parsed, true
	}

	if parsed, ok := parseQuestionDrawPrefixIntent(prompt); ok {
		return parsed, true
	}

	return ParsedCommand{}, false
}

func parseQuestionImageGenerationIntent(prompt string) (ParsedCommand, bool) {
	rest, ok := parseCommandRest(prompt, "이미지")
	if !ok {
		return ParsedCommand{}, false
	}

	mediaPrompt := strings.TrimSpace(rest)
	if mediaPrompt == "" || isImageGenerationModelQuestion(mediaPrompt) {
		return ParsedCommand{}, false
	}

	drawPrompt, ok := trimImageGenerationRequest(mediaPrompt)
	if !ok {
		return ParsedCommand{}, false
	}

	if drawPrompt == "" {
		return ParsedCommand{Accepted: true, Kind: CommandDrawImageTip}, true
	}

	return ParsedCommand{Accepted: true, Kind: CommandDrawImage, Prompt: drawPrompt}, true
}

func trimImageGenerationRequest(prompt string) (string, bool) {
	for _, keyword := range []string{"생성해줘", "생성해 줘", "생성", "만들어줘", "만들어 줘", "그려줘", "그려 줘"} {
		rest, ok := parseCommandRest(prompt, keyword)
		if !ok {
			continue
		}

		return strings.TrimSpace(rest), true
	}

	return "", false
}

func parseQuestionImagePrefixIntent(prompt string) (ParsedCommand, bool) {
	if parsed, ok := parseQuestionImageKeywordIntent(prompt, "이미지", true); ok {
		return parsed, true
	}

	return parseQuestionImageKeywordIntent(prompt, "사진", false)
}

func parseQuestionImageKeywordIntent(prompt, keyword string, skipModelQuestion bool) (ParsedCommand, bool) {
	rest, ok := parseCommandRest(prompt, keyword)
	if !ok {
		return ParsedCommand{}, false
	}

	mediaPrompt := strings.TrimSpace(rest)
	if mediaPrompt == "" {
		return ParsedCommand{Accepted: true, Kind: CommandAskImageTip}, true
	}

	if skipModelQuestion && isImageGenerationModelQuestion(mediaPrompt) {
		return ParsedCommand{}, false
	}

	return ParsedCommand{Accepted: true, Kind: CommandAskImage, Prompt: mediaPrompt}, true
}

func parseQuestionDrawPrefixIntent(prompt string) (ParsedCommand, bool) {
	for _, keyword := range []string{"그림", "그려줘"} {
		rest, ok := parseCommandRest(prompt, keyword)
		if !ok {
			continue
		}

		drawPrompt := strings.TrimSpace(rest)
		if drawPrompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandDrawImageTip}, true
		}

		return ParsedCommand{Accepted: true, Kind: CommandDrawImage, Prompt: drawPrompt}, true
	}

	return ParsedCommand{}, false
}

func isImageGenerationModelQuestion(prompt string) bool {
	fields := strings.Fields(strings.TrimSpace(prompt))
	if len(fields) < 2 {
		return false
	}

	return fields[0] == "생성" && strings.HasPrefix(fields[1], "모델")
}
