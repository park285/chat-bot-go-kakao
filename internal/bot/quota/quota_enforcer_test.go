package quota

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type stubRepo struct {
	usage      int
	usageCalls int
}

func (s *stubRepo) GetUsage(context.Context, string, time.Time) (int, error) {
	s.usageCalls++

	return s.usage, nil
}

func TestKstToday(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		inputUTC time.Time
		wantDate [3]int
	}{
		{
			name:     "UTC 23:30 is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 23, 30, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 16},
		},
		{
			name:     "UTC 14:59 is same day in KST",
			inputUTC: time.Date(2024, time.March, 15, 14, 59, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 15},
		},
		{
			name:     "UTC 15:00 exact boundary is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 15, 0, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 16},
		},
		{
			name:     "KST midnight boundary from UTC 14:59:59",
			inputUTC: time.Date(2024, time.March, 15, 14, 59, 59, 0, time.UTC),
			wantDate: [3]int{2024, 3, 15},
		},
		{
			name:     "year boundary: UTC Dec 31 23:30 becomes Jan 1 KST",
			inputUTC: time.Date(2023, time.December, 31, 23, 30, 0, 0, time.UTC),
			wantDate: [3]int{2024, 1, 1},
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := kstToday(tc.inputUTC)

			assert.Equal(t, tc.wantDate[0], got.Year(), "year")
			assert.Equal(t, time.Month(tc.wantDate[1]), got.Month(), "month")
			assert.Equal(t, tc.wantDate[2], got.Day(), "day")
			assert.Equal(t, 0, got.Hour(), "hour must be 0")
			assert.Equal(t, 0, got.Minute(), "minute must be 0")
			assert.Equal(t, 0, got.Second(), "second must be 0")
			assert.Equal(t, bottypes.KSTZone, got.Location(), "location must be KST")
		})
	}
}

func TestExceededError(t *testing.T) {
	t.Parallel()

	t.Run("errors.Is matches ErrExceeded", func(t *testing.T) {
		t.Parallel()

		err := &ExceededError{Used: 5, Limit: 5}

		assert.ErrorIs(t, err, ErrExceeded)
	})

	t.Run("errors.As extracts Used and Limit", func(t *testing.T) {
		t.Parallel()

		original := &ExceededError{Used: 3, Limit: 10}

		var target *ExceededError

		require.ErrorAs(t, original, &target)
		assert.Equal(t, 3, target.Used)
		assert.Equal(t, 10, target.Limit)
	})

	t.Run("errors.Is via wrapped error", func(t *testing.T) {
		t.Parallel()

		inner := &ExceededError{Used: 5, Limit: 5}
		wrapped := errors.Join(errors.New("outer"), inner)

		assert.ErrorIs(t, wrapped, ErrExceeded)
	})

	t.Run("Error message format", func(t *testing.T) {
		t.Parallel()

		err := &ExceededError{Used: 4, Limit: 7}

		assert.Equal(t, "image quota exceeded: used 4 of 7", err.Error())
	})
}

func TestEnforcerLimit(t *testing.T) {
	t.Parallel()

	e := NewEnforcer(&stubRepo{}, nil, 7)

	assert.Equal(t, 7, e.Limit())
}
