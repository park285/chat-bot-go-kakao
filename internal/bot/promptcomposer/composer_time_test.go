package promptcomposer

import (
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var promptComposerClockTestMu sync.Mutex

func TestCurrentTimeInKSTNowReturnsKSTTimezone(t *testing.T) {
	t.Parallel()
	lockPromptComposerClock(t)

	got := CurrentTimeInKSTNow()
	name, offset := got.Zone()

	assert.Equal(t, "KST", name)
	assert.Equal(t, 9*60*60, offset)
}

func TestSetCurrentTimeInKSTReplacesAndRestoresClock(t *testing.T) {
	t.Parallel()
	lockPromptComposerClock(t)

	base := time.Date(2026, time.March, 14, 18, 11, 18, 0, time.UTC)
	firstRestore := SetCurrentTimeInKST(func() time.Time { return base })
	t.Cleanup(firstRestore)

	replacement := time.Date(2026, time.April, 2, 7, 8, 9, 0, time.UTC)
	restore := SetCurrentTimeInKST(func() time.Time { return replacement })
	require.NotNil(t, restore)

	assert.Equal(t, replacement, CurrentTimeInKSTNow())

	restore()

	assert.Equal(t, base, CurrentTimeInKSTNow())
}

func TestPromptTimeContextLayoutIncludesKSTDate(t *testing.T) {
	t.Parallel()

	value := time.Date(2026, time.July, 19, 8, 9, 0, 0, bottypes.KSTZone)

	assert.Equal(t, "2026-07-19 08:09", value.Format(promptTimeContextLayout))
}

func lockPromptComposerClock(t *testing.T) {
	t.Helper()

	promptComposerClockTestMu.Lock()
	t.Cleanup(promptComposerClockTestMu.Unlock)
}
