package parse

import (
	"strings"
)

//nolint:gocognit,gocyclo,maintidx // 명령별 분기 수가 많지만 접두사 기반 파싱 흐름이 가장 읽기 쉽다.
func ParseCommand(raw string) ParsedCommand {
	if raw == "" || raw[0] != '!' {
		return ParsedCommand{}
	}

	if rest, ok := parseCommandRest(raw, "!룸아이디"); ok {
		if strings.TrimSpace(rest) == "" {
			return ParsedCommand{Accepted: true, Kind: CommandRoomID}
		}

		return ParsedCommand{}
	}

	if rest, ok := parseCommandRest(raw, "!내아이디"); ok {
		if strings.TrimSpace(rest) == "" {
			return ParsedCommand{Accepted: true, Kind: CommandUserID}
		}

		return ParsedCommand{}
	}

	if parsed, ok := parseDrawCommand(raw); ok {
		return parsed
	}

	if rest, ok := parseCommandRest(raw, "!프로필"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandProfileTip}
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandProfile,
			Prompt:   prompt,
		}
	}

	if rest, ok := parseCommandRest(raw, "!누구"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandWhoTip}
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandWho,
			Prompt:   prompt,
		}
	}

	if rest, ok := parseCommandRest(raw, "!닉검색"); ok {
		query := strings.TrimSpace(rest)
		if query == "" {
			return ParsedCommand{Accepted: true, Kind: CommandNickSearchTip}
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandNickSearch,
			Prompt:   query,
		}
	}

	if rest, ok := parseCommandRest(raw, "!고정닉"); ok {
		if query := strings.TrimSpace(rest); query != "" {
			return ParsedCommand{Accepted: true, Kind: CommandDesignatedSearch, Prompt: query}
		}

		return ParsedCommand{Accepted: true, Kind: CommandDesignatedList}
	}

	if rest, ok := parseCommandRest(raw, "!세션"); ok {
		return parseSessionSubcommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!질문"); ok {
		return parseQuestionCommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!도움"); ok {
		return parseHelpCommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!리셋"); ok {
		return parseResetSubcommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!시뮬"); ok {
		return parseSimSubcommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!변환"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandConvertTip}
		}

		return ParsedCommand{Accepted: true, Kind: CommandConvert, Prompt: prompt}
	}

	if _, ok := parseCommandRest(raw, "!한강"); ok {
		return ParsedCommand{Accepted: true, Kind: CommandHangang}
	}

	if rest, ok := parseCommandRest(raw, "!주식"); ok {
		query := strings.TrimSpace(rest)
		if query == "" {
			return ParsedCommand{Accepted: true, Kind: CommandStockTip}
		}

		return ParsedCommand{Accepted: true, Kind: CommandStock, Prompt: query}
	}

	if rest, ok := parseCommandRest(raw, "!요약"); ok {
		if strings.TrimSpace(rest) == "" {
			return ParsedCommand{Accepted: true, Kind: CommandChatSummary}
		}

		return ParsedCommand{}
	}

	if rest, ok := parseCommandRest(raw, "!채팅량"); ok {
		if strings.TrimSpace(rest) == "" {
			return ParsedCommand{Accepted: true, Kind: CommandChatVolume}
		}

		return ParsedCommand{}
	}

	if rest, ok := parseCommandRest(raw, "!채팅"); ok {
		return ParsedCommand{Accepted: true, Kind: CommandChatStats, Prompt: strings.TrimSpace(rest)}
	}

	if rest, ok := parseCommandRest(raw, "!법령"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandLawTip}
		}

		return ParsedCommand{Accepted: true, Kind: CommandLaw, Prompt: prompt}
	}

	if admin, ok := parseAdminCommand(raw); ok {
		return ParsedCommand{Accepted: true, Kind: CommandAdmin, Admin: admin}
	}

	return ParsedCommand{}
}

// IsDrawWork는 durable admission에서 draw execution lane만 판정하는 경량 경로다.
// 실제 ParseCommand 결과를 사용해 !질문 이미지 생성 별칭도 같은 lane으로 보낸다.
func IsDrawWork(raw string) bool {
	if raw == "" || raw[0] != '!' {
		return false
	}

	parsed := ParseCommand(raw)

	return parsed.Accepted && parsed.Kind == CommandDrawImage
}

func parseDrawCommand(raw string) (ParsedCommand, bool) {
	rest, ok := parseCommandRest(raw, "!그림")
	if !ok {
		return ParsedCommand{}, false
	}

	prompt := strings.TrimSpace(rest)
	if prompt == "" {
		return ParsedCommand{Accepted: true, Kind: CommandDrawImageTip}, true
	}

	return ParsedCommand{
		Accepted: true,
		Kind:     CommandDrawImage,
		Prompt:   prompt,
	}, true
}
