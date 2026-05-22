package parse

import (
	"strings"
)

type parsedAdminArgs struct {
	options     map[string]string
	positionals []string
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
