package scripts

import (
	"os/exec"
	"testing"
)

const (
	testChatProviderSetting = "CHAT_PROVIDER"
	testOpenAISetting       = "OPENAI_API_KEY"
	testDeepSeekSetting     = "DEEPSEEK_API_KEY"
	redeployOpenAIValue     = "openai-compose-canary"
)

// 배포 명령이 실행한 후보의 Compose 환경을 확인하며 dotenv 해석을 재구현하지 않습니다.
func TestChatbotgoRedeployAIProviderPreflight(t *testing.T) {
	realDocker, err := exec.LookPath("docker")
	if err != nil {
		t.Skipf("Docker Compose CLI unavailable: %v", err)
	}

	if output, err := exec.CommandContext(t.Context(), "docker", "compose", "version").CombinedOutput(); err != nil {
		t.Fatalf("Docker Compose CLI required for rendering: %v\n%s", err, output)
	}

	for _, tc := range []valkeyRedeployCase{
		{
			name:        "native inline comment without direct keys",
			commonAIEnv: "CHATBOTGO_CHAT_PROVIDER=vertex # native chat\n",
			wantAIEnv: map[string]string{
				testChatProviderSetting: "vertex",
				testOpenAISetting:       "",
				testDeepSeekSetting:     "",
			},
		},
		{
			name: "provider and credential inline comments",
			commonAIEnv: "CHATBOTGO_CHAT_PROVIDER=deepseek # chat provider\n" +
				"OPENAI_API_KEY=openai-compose-canary # draw credential\n" +
				"DEEPSEEK_API_KEY=deepseek-compose-canary # chat credential\n",
			wantAIEnv: map[string]string{
				testChatProviderSetting: "deepseek",
				testOpenAISetting:       redeployOpenAIValue,
				testDeepSeekSetting:     "deepseek-compose-canary",
			},
		},
		{
			name: "dotenv provider and credential interpolation",
			commonAIEnv: "FIXTURE_PROVIDER=deepseek\nFIXTURE_OPENAI_KEY=openai-compose-canary\nFIXTURE_DEEPSEEK_KEY=deepseek-compose-canary\n" +
				"CHATBOTGO_CHAT_PROVIDER=${FIXTURE_PROVIDER}\nOPENAI_API_KEY=${FIXTURE_OPENAI_KEY}\nDEEPSEEK_API_KEY=${FIXTURE_DEEPSEEK_KEY}\n",
			wantAIEnv: map[string]string{
				testChatProviderSetting: "deepseek",
				testOpenAISetting:       redeployOpenAIValue,
				testDeepSeekSetting:     "deepseek-compose-canary",
			},
		},
		{
			name:        "shell overrides dotenv provider and key",
			commonAIEnv: "CHATBOTGO_CHAT_PROVIDER=vertex\nOPENAI_API_KEY=openai-compose-canary\nDEEPSEEK_API_KEY=deepseek-compose-canary\n",
			shellAIEnv:  []string{"CHATBOTGO_CHAT_PROVIDER=deepseek", "DEEPSEEK_API_KEY=shell-key-canary"},
			wantAIEnv: map[string]string{
				testChatProviderSetting: "deepseek",
				testOpenAISetting:       redeployOpenAIValue,
				testDeepSeekSetting:     "shell-key-canary",
			},
		},
		{
			name: "secret paths remain container paths",
			commonAIEnv: "CHATBOTGO_CHAT_PROVIDER=deepseek\n" +
				"OPENAI_API_KEY_FILE=/run/chatbotgo/secrets/openai-key # draw credential\n" +
				"DEEPSEEK_API_KEY_FILE=/run/chatbotgo/secrets/deepseek-key # chat credential\n",
			wantAIEnv: map[string]string{
				testChatProviderSetting: "deepseek",
				testOpenAISetting:       "",
				testDeepSeekSetting:     "",
				"OPENAI_API_KEY_FILE":   "/run/chatbotgo/secrets/openai-key",
				"DEEPSEEK_API_KEY_FILE": "/run/chatbotgo/secrets/deepseek-key",
			},
		},
		{
			name:        "candidate rejection precedes writer stop and infrastructure changes",
			commonAIEnv: "CHATBOTGO_CHAT_PROVIDER=openai\nOPENAI_API_KEY=openai-compose-canary\n",
			aiFailure:   true,
			wantError:   "candidate AI readiness rejected",
			wantAIEnv: map[string]string{
				testChatProviderSetting: "openai",
				testOpenAISetting:       redeployOpenAIValue,
			},
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			runValkeyRedeployCase(t, tc, realDocker)
		})
	}
}
