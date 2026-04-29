package bot

import (
	"strings"
	"unicode"
)

type CommandKind string

const (
	CommandUnknown           CommandKind = ""
	CommandAskUsage          CommandKind = "ask_usage"
	CommandAsk               CommandKind = "ask"
	CommandAskImage          CommandKind = "ask_image"
	CommandAskImageTip       CommandKind = "ask_image_tip"
	CommandDrawImage         CommandKind = "draw_image"
	CommandDrawImageEdit     CommandKind = "draw_image_edit"
	CommandDrawImageTip      CommandKind = "draw_image_tip"
	CommandProfile           CommandKind = "profile"
	CommandProfileTip        CommandKind = "profile_tip"
	CommandWho               CommandKind = "who"
	CommandWhoTip            CommandKind = "who_tip"
	CommandReset             CommandKind = "reset"
	CommandResetMemory       CommandKind = "reset_memory"
	CommandMemoryOff         CommandKind = "memory_off"
	CommandMemoryOn          CommandKind = "memory_on"
	CommandSim               CommandKind = "sim_help"
	CommandSimStart          CommandKind = "sim_start"
	CommandSimAction         CommandKind = "sim_action"
	CommandSimSave           CommandKind = "sim_save"
	CommandSimResume         CommandKind = "sim_resume"
	CommandSimReset          CommandKind = "sim_reset"
	CommandAdmin             CommandKind = "admin"
	CommandHangang           CommandKind = "hangang"
	CommandChatSummary       CommandKind = "chat_summary"
	CommandChatVolume        CommandKind = "chat_volume"
	CommandLaw               CommandKind = "law"
	CommandLawTip            CommandKind = "law_tip"
	CommandConvert           CommandKind = "convert"
	CommandConvertTip        CommandKind = "convert_tip"
	CommandSessionList       CommandKind = "session_list"
	CommandSessionLoad       CommandKind = "session_load"
	CommandSessionNew        CommandKind = "session_new"
	CommandSessionDelete     CommandKind = "session_delete"
	CommandSessionPin        CommandKind = "session_pin"
	CommandSessionUnpin      CommandKind = "session_unpin"
	CommandSessionModel      CommandKind = "session_model"
	CommandSessionModelSet   CommandKind = "session_model_set"
	CommandSessionModelReset CommandKind = "session_model_reset"
)

type AdminAction string

const (
	AdminActionUsage         AdminAction = "usage"
	AdminActionStatus        AdminAction = "status"
	AdminActionAudit         AdminAction = "audit"
	AdminActionSession       AdminAction = "session"
	AdminActionSessionReset  AdminAction = "session_reset"
	AdminActionMemory        AdminAction = "memory"
	AdminActionMemoryDelete  AdminAction = "memory_delete"
	AdminActionMemoryMigrate AdminAction = "memory_migrate"
	AdminActionDLQ           AdminAction = "dlq"
	AdminActionDLQRequeue    AdminAction = "dlq_requeue"
)

type AdminCommand struct {
	Action      AdminAction
	Options     map[string]string
	Positionals []string
}

type ParsedCommand struct {
	Accepted bool
	Kind     CommandKind
	Prompt   string
	Admin    *AdminCommand
}

type parsedAdminArgs struct {
	options     map[string]string
	positionals []string
}

//nolint:gocognit,gocyclo,funlen,maintidx // 명령별 분기 수가 많지만 접두사 기반 파싱 흐름이 가장 읽기 쉽다.
func ParseCommand(raw string) ParsedCommand {
	if rest, ok := parseCommandRest(raw, "!그림"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandDrawImageTip}
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandDrawImage,
			Prompt:   prompt,
		}
	}

	if rest, ok := parseCommandRest(raw, "!이미지"); ok {
		prompt := strings.TrimSpace(rest)
		if prompt == "" {
			return ParsedCommand{Accepted: true, Kind: CommandAskImageTip}
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandAskImage,
			Prompt:   prompt,
		}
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

	if rest, ok := parseCommandRest(raw, "!세션"); ok {
		return parseSessionSubcommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!모델"); ok {
		return parseModelCommand(rest)
	}

	if rest, ok := parseCommandRest(raw, "!질문"); ok {
		return parseQuestionCommand(rest)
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

func parseQuestionCommand(rest string) ParsedCommand {
	prompt := strings.TrimSpace(rest)
	if prompt == "" {
		return ParsedCommand{Accepted: true, Kind: CommandAskUsage}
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

func parseResetSubcommand(rest string) ParsedCommand {
	switch strings.TrimSpace(rest) {
	case "":
		return ParsedCommand{Accepted: true, Kind: CommandReset}
	case "메모리":
		return ParsedCommand{Accepted: true, Kind: CommandResetMemory}
	case "메모리끄기":
		return ParsedCommand{Accepted: true, Kind: CommandMemoryOff}
	case "메모리켜기":
		return ParsedCommand{Accepted: true, Kind: CommandMemoryOn}
	default:
		return ParsedCommand{}
	}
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

func isPositiveIntegerArg(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	for _, ch := range trimmed {
		if ch < '0' || ch > '9' {
			return false
		}
	}

	return true
}

func parseCommandRest(raw, command string) (string, bool) {
	if !strings.HasPrefix(raw, command) {
		return "", false
	}

	if len(raw) == len(command) {
		return "", true
	}

	if next := rune(raw[len(command)]); !unicode.IsSpace(next) {
		return "", false
	}

	return raw[len(command):], true
}

func parseAdminCommand(raw string) (*AdminCommand, bool) {
	rest, ok := parseCommandRest(raw, "!관리자")
	if !ok {
		return nil, false
	}

	return parseAdminRest(rest), true
}

func parseAdminRest(rest string) *AdminCommand {
	tokens := strings.Fields(strings.TrimSpace(rest))
	if len(tokens) == 0 {
		return &AdminCommand{Action: AdminActionUsage, Options: map[string]string{}}
	}

	args := parseAdminArgs(tokens[1:])

	return &AdminCommand{
		Action:      normalizeAdminAction(tokens[0]),
		Options:     args.options,
		Positionals: args.positionals,
	}
}

func parseAdminArgs(tokens []string) parsedAdminArgs {
	options := make(map[string]string, len(tokens))

	positionals := make([]string, 0, len(tokens))
	for _, token := range tokens {
		key, value, ok := strings.Cut(token, "=")
		if !ok {
			positionals = append(positionals, token)
			continue
		}

		key = strings.TrimSpace(key)

		value = strings.TrimSpace(value)
		if key == "" || value == "" {
			positionals = append(positionals, token)
			continue
		}

		options[key] = value
	}

	return parsedAdminArgs{options: options, positionals: positionals}
}

func normalizeAdminAction(raw string) AdminAction {
	switch strings.TrimSpace(raw) {
	case "상태":
		return AdminActionStatus
	case "감사":
		return AdminActionAudit
	case "세션":
		return AdminActionSession
	case "세션리셋", "세션초기화":
		return AdminActionSessionReset
	case "메모리":
		return AdminActionMemory
	case "메모리삭제":
		return AdminActionMemoryDelete
	case "메모리이관":
		return AdminActionMemoryMigrate
	case "dlq", "DLQ":
		return AdminActionDLQ
	case "dlq재시도", "DLQ재시도", "dlq재큐", "DLQ재큐":
		return AdminActionDLQRequeue
	default:
		return AdminActionUsage
	}
}
