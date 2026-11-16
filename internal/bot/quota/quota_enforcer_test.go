package quota

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type stubRepo struct {
	usage      int
	usageCalls int
}

func (s *stubRepo) GetUsage(context.Context, string, time.Time) (int, error) {
	s.usageCalls++

	return s.usage, nil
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
