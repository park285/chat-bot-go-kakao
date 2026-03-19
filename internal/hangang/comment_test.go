package hangang

import (
	"math/rand/v2"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestNewCommentPickerFromYAML(t *testing.T) {
	t.Parallel()

	raw := `
common:
  - "common1"
ranges:
  - max_temp: 5
    comments:
      - "cold"
  - min_temp: 5
    max_temp: 10
    comments:
      - "cool"
`
	picker, err := NewCommentPickerFromYAML([]byte(raw))
	require.NoError(t, err)
	assert.NotNil(t, picker)
}

func TestNewCommentPickerFromYAML_InvalidYAML(t *testing.T) {
	t.Parallel()

	_, err := NewCommentPickerFromYAML([]byte("{{invalid"))
	assert.Error(t, err)
}

func TestCommentPicker_Pick(t *testing.T) {
	t.Parallel()

	raw := `
common:
  - "common1"
ranges:
  - max_temp: 10
    comments:
      - "cold"
  - min_temp: 10
    comments:
      - "warm"
`
	picker, err := NewCommentPickerFromYAML([]byte(raw))
	require.NoError(t, err)

	tests := []struct {
		name string
		temp float64
		pool []string
	}{
		{"below range", -5, []string{"cold", "common1"}},
		{"boundary low", 0, []string{"cold", "common1"}},
		{"boundary exact 10", 10, []string{"warm", "common1"}},
		{"above range", 30, []string{"warm", "common1"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			rng := rand.New(rand.NewPCG(42, 0)) //nolint:gosec // Test uses deterministic pseudo-randomness to keep assertions stable.
			comment := picker.PickWith(tc.temp, rng)
			assert.Contains(t, tc.pool, comment)
		})
	}
}

func TestCommentPicker_Pick_CommonOnly(t *testing.T) {
	t.Parallel()

	picker, err := NewCommentPickerFromYAML([]byte("common:\n  - \"fallback\""))
	require.NoError(t, err)

	comment := picker.Pick(15.0)
	assert.Equal(t, "fallback", comment)
}

func TestCommentPicker_Pick_Empty(t *testing.T) {
	t.Parallel()

	picker, err := NewCommentPickerFromYAML([]byte("{}"))
	require.NoError(t, err)

	comment := picker.Pick(15.0)
	assert.Empty(t, comment)
}
