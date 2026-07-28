package app

import (
	"os"
	"path/filepath"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func TestRepoQueueFullMessagesMatchDurableRetryContract(t *testing.T) {
	t.Parallel()

	root := filepath.Join("..", "..")
	provider, err := messageprovider.NewFromPath(filepath.Join(root, "configs", "messages.ko.yml"))
	require.NoError(t, err)

	for _, key := range []string{"bot.errors.queue_full", "bot.draw.queue_full"} {
		message := provider.Get(key)
		require.Contains(t, message, "자동으로 다시 처리")
		require.NotContains(t, message, "다시 시도해")
	}

	runbook, err := os.ReadFile(filepath.Join(root, "docs", "current", "runbooks", "webhook-inbox.md")) //nolint:gosec // 저장소의 고정 runbook 경로다.
	require.NoError(t, err)
	require.Contains(t, string(runbook), "Queue rejection remains retryable")
	require.Contains(t, string(runbook), "queueFullNoticeSuppressWindow")
	require.NotContains(t, string(runbook), "Queue rejection after a user-visible downstream overload response is terminal")
}

func TestRepoImageTimeoutRunbookMatchesCumulativeBudget(t *testing.T) {
	t.Parallel()

	runbook, err := os.ReadFile(filepath.Join("..", "..", "docs", "current", "runbooks", "webhook-inbox.md"))
	require.NoError(t, err)
	require.Contains(t, string(runbook), "30s cumulative referenced image download + IMAGE_VISION_TIMEOUT + 15s execution margin")
	require.NotContains(t, string(runbook), "10 * referenced image download timeout + IMAGE_VISION_TIMEOUT")
}
