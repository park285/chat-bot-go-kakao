package hangang

import (
	"context"
	"errors"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type stubFetcher struct {
	report Report
	err    error
}

func (s stubFetcher) Fetch(_ context.Context) (Report, error) {
	if s.err != nil {
		return Report{}, s.err
	}

	return s.report, nil
}

func TestReporter_Report(t *testing.T) {
	t.Parallel()

	comments, err := NewCommentPickerFromYAML([]byte("common:\n  - \"심장이 멈추기 딱 좋은 온도입니다\"\n"))
	require.NoError(t, err)

	reporter := NewReporter(stubFetcher{report: Report{Stations: []StationTemp{{
		Name:       "선유",
		Temp:       9.6,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "안양천",
		Temp:       10.8,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "중랑천",
		Temp:       10.7,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "탄천",
		Temp:       11.6,
		LastUpdate: "2026-03-19 04:00:00",
	}}}}, comments)

	result, reportErr := reporter.Report(t.Context())
	require.NoError(t, reportErr)

	checks := []string{
		"선유 9.6°C",
		"안양천 10.8°C",
		"중랑천 10.7°C",
		"탄천 11.6°C",
		"(04:00 기준)",
		"심장이 멈추기 딱 좋은 온도입니다",
	}

	for _, want := range checks {
		if !strings.Contains(result, want) {
			t.Fatalf("report should contain %q, got %q", want, result)
		}
	}
}

func TestReporter_Report_FetchError(t *testing.T) {
	t.Parallel()

	expectedErr := errors.New("fetch failed")
	reporter := NewReporter(stubFetcher{err: expectedErr}, nil)

	_, err := reporter.Report(t.Context())
	require.Error(t, err)
	assert.ErrorIs(t, err, expectedErr)
}

func TestFormatReport(t *testing.T) {
	t.Parallel()

	report := Report{Stations: []StationTemp{{
		Name:       "선유",
		Temp:       9.6,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "안양천",
		Temp:       10.8,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "중랑천",
		Temp:       10.7,
		LastUpdate: "2026-03-19 04:00:00",
	}, {
		Name:       "탄천",
		Temp:       11.6,
		LastUpdate: "2026-03-19 04:00:00",
	}}}

	result := formatReport(report, "심장이 멈추기 딱 좋은 온도입니다")
	assert.Equal(t, "[한강 수온]\n선유 9.6°C / 안양천 10.8°C\n중랑천 10.7°C / 탄천 11.6°C\n(04:00 기준)\n\n\"심장이 멈추기 딱 좋은 온도입니다\"", result)
}

func TestFormatReport_SingleStation(t *testing.T) {
	t.Parallel()

	report := Report{Stations: []StationTemp{{
		Name:       "탄천",
		Temp:       14.9,
		LastUpdate: "20260319 19:00",
	}}}

	result := formatReport(report, "뛰어들기 딱 좋은 온도입니다")
	assert.Equal(t, "[한강 수온]\n탄천 14.9°C\n(19:00 기준)\n\n\"뛰어들기 딱 좋은 온도입니다\"", result)
}

func TestAverageTemp(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		stations []StationTemp
		want     float64
	}{
		{
			name:     "empty",
			stations: nil,
			want:     0,
		},
		{
			name: "single",
			stations: []StationTemp{{
				Name: "탄천",
				Temp: 14.9,
			}},
			want: 14.9,
		},
		{
			name: "multiple",
			stations: []StationTemp{{
				Name: "선유",
				Temp: 9.6,
			}, {
				Name: "안양천",
				Temp: 10.8,
			}, {
				Name: "중랑천",
				Temp: 10.7,
			}, {
				Name: "탄천",
				Temp: 11.6,
			}},
			want: 10.675,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			assert.InDelta(t, tc.want, averageTemp(tc.stations), 1e-9)
		})
	}
}
