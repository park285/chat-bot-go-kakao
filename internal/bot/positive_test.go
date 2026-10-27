package bot

import (
	"testing"
	"time"
)

func TestPositiveDuration(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		value    time.Duration
		fallback time.Duration
		want     time.Duration
	}{
		{
			name:     "positive returns value",
			value:    5 * time.Second,
			fallback: 10 * time.Second,
			want:     5 * time.Second,
		},
		{
			name:     "zero returns fallback",
			value:    0,
			fallback: 10 * time.Second,
			want:     10 * time.Second,
		},
		{
			name:     "negative returns fallback",
			value:    -1 * time.Second,
			fallback: 10 * time.Second,
			want:     10 * time.Second,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := positiveDuration(tt.value, tt.fallback)
			if got != tt.want {
				t.Fatalf("positiveDuration(%v, %v) = %v, want %v", tt.value, tt.fallback, got, tt.want)
			}
		})
	}
}
