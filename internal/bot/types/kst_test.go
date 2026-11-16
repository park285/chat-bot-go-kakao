package types

import (
	"testing"
	"time"
)

func TestKSTDate(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		inputUTC time.Time
		want     time.Time
	}{
		{
			name:     "UTC 23:30 is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 23, 30, 0, 0, time.UTC),
			want:     time.Date(2024, time.March, 16, 0, 0, 0, 0, KSTZone),
		},
		{
			name:     "UTC 14:59:59 is same day in KST",
			inputUTC: time.Date(2024, time.March, 15, 14, 59, 59, 0, time.UTC),
			want:     time.Date(2024, time.March, 15, 0, 0, 0, 0, KSTZone),
		},
		{
			name:     "UTC 15:00 exact boundary is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 15, 0, 0, 0, time.UTC),
			want:     time.Date(2024, time.March, 16, 0, 0, 0, 0, KSTZone),
		},
		{
			name:     "year boundary: UTC Dec 31 23:30 becomes Jan 1 KST",
			inputUTC: time.Date(2023, time.December, 31, 23, 30, 0, 0, time.UTC),
			want:     time.Date(2024, time.January, 1, 0, 0, 0, 0, KSTZone),
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := KSTDate(tc.inputUTC)
			if !got.Equal(tc.want) || got.Location() != KSTZone {
				t.Fatalf("KSTDate(%v) = %v (%v), want %v in KSTZone", tc.inputUTC, got, got.Location(), tc.want)
			}
		})
	}
}
