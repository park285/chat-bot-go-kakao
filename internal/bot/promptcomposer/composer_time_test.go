package promptcomposer

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// fixedTestClock은 Compose 결과 전체를 비교하는 테스트가 분 경계 통과로 흔들리지 않도록 고정한 시계다.
func fixedTestClock() time.Time {
	return time.Date(2026, time.July, 19, 8, 9, 0, 0, bottypes.KSTZone)
}

func TestComposerDefaultClockReturnsKSTTimezone(t *testing.T) {
	t.Parallel()

	got := NewStructuredComposer(nil, nil, nil, nil).currentTime()
	name, offset := got.Zone()

	assert.Equal(t, "KST", name)
	assert.Equal(t, 9*60*60, offset)
}

func TestComposerWithClockReplacesClock(t *testing.T) {
	t.Parallel()

	replacement := time.Date(2026, time.April, 2, 7, 8, 9, 0, time.UTC)
	composer := NewStructuredComposer(nil, nil, nil, nil).WithClock(func() time.Time { return replacement })

	assert.Equal(t, replacement, composer.currentTime())
	assert.NotEqual(t, replacement, NewStructuredComposer(nil, nil, nil, nil).currentTime())
}

func TestPromptTimeContextLayoutIncludesKSTDate(t *testing.T) {
	t.Parallel()

	value := time.Date(2026, time.July, 19, 8, 9, 0, 0, bottypes.KSTZone)

	assert.Equal(t, "2026-07-19 08:09", value.Format(promptTimeContextLayout))
}
