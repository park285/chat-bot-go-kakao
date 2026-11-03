package config

import (
	"fmt"
	"os"
	"testing"
)

// 개발자 셸의 비밀 파일 설정이 테스트 로더에 영향을 주지 않도록 격리한다.
func failClosedEnvKeys() []struct {
	key            string
	inlineRejected bool
} {
	return []struct {
		key            string
		inlineRejected bool
	}{
		{key: "ADMIN_TOKEN", inlineRejected: true},
		{key: "CHATBOTGO_METRICS_AUTH_TOKEN", inlineRejected: true},
		{key: "VALKEY_URL"},
		{key: "VALKEY_PASSWORD", inlineRejected: true},
		{key: "VALKEY_SENTINEL_PASSWORD", inlineRejected: true},
		{key: "DATABASE_URL"},
		{key: "DATABASE_MIGRATION_URL"},
		{key: testOpenAIKeySetting},
		{key: "WEB_SEARCH_ANTHROPIC_API_KEY"},
		{key: "TOSSINVEST_CLIENT_ID"},
		{key: "TOSSINVEST_CLIENT_SECRET"},
		{key: "IRIS_WEBHOOK_TOKEN"},
		{key: "IRIS_BOT_TOKEN"},
		{key: envAdminUserIDs},
		{key: envAdminUserRoles},
		{key: envAdminRoomIDs},
		{key: envBannedUserIDs},
		{key: envBannedRoomIDs},
		{key: envDesignatedUserNames},
		{key: envNicknameHistoryDisplayLimits},
		{key: "IMAGE_QUOTA_EXEMPT_ROOM_IDS"},
		{key: "IMAGE_QUOTA_EXEMPT_USER_IDS"},
		{key: "MENTION_INBOX_DISABLED_ROOM_IDS"},
		{key: "MENTION_INBOX_DISABLED_USER_IDS"},
	}
}

func ambientEnvKeysClearedForTests() []string {
	specs := failClosedEnvKeys()
	keys := make([]string, 0, 2*len(specs))

	for _, spec := range specs {
		keys = append(keys, spec.key+"_FILE")

		if spec.inlineRejected {
			keys = append(keys, spec.key)
		}
	}

	return keys
}

func TestMain(m *testing.M) {
	keys := ambientEnvKeysClearedForTests()

	for _, key := range keys {
		if err := os.Unsetenv(key); err != nil {
			fmt.Fprintf(os.Stderr, "unset ambient %s: %v\n", key, err)
			os.Exit(1)
		}
	}

	os.Exit(m.Run())
}
