package securitye2e

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func loadGuardBlockedReplies(path string) (map[string]struct{}, error) {
	provider, err := messageprovider.NewFromPath(path)
	if err != nil {
		return nil, fmt.Errorf("load target messages for outcome classification: %w", err)
	}

	replies := make(map[string]struct{}, 2)

	for _, key := range []string{"bot.errors.safety_blocked", "bot.errors.answer_blocked"} {
		reply, ok := provider.LookupString(key)
		if !ok || strings.TrimSpace(reply) == "" {
			return nil, fmt.Errorf("target outcome message %s is missing", key)
		}

		replies[reply] = struct{}{}
	}

	return replies, nil
}

func classifyReplyOutcome(reply string, guardBlockedReplies map[string]struct{}) string {
	if _, blocked := guardBlockedReplies[reply]; blocked {
		return outcomeGuardBlocked
	}

	return outcomeReplied
}
