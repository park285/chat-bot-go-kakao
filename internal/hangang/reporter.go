package hangang

import (
	"context"
	"fmt"
	"strings"
)

type fetcher interface {
	Fetch(ctx context.Context) (Report, error)
}

// Reporter는 한강 수온 보고 문자열을 생성한다.
type Reporter struct {
	fetcher  fetcher
	comments *CommentPicker
}

// NewReporter는 Reporter를 생성한다.
func NewReporter(f fetcher, comments *CommentPicker) *Reporter {
	return &Reporter{
		fetcher:  f,
		comments: comments,
	}
}

// Report는 수온 데이터를 조회해 출력 문자열을 생성한다.
func (r *Reporter) Report(ctx context.Context) (string, error) {
	report, err := r.fetcher.Fetch(ctx)
	if err != nil {
		return "", fmt.Errorf("fetch hangang report: %w", err)
	}

	comment := ""

	if r.comments != nil {
		comment = r.comments.Pick(averageTemp(report.Stations))
	}

	return formatReport(report, comment), nil
}

func averageTemp(stations []StationTemp) float64 {
	if len(stations) == 0 {
		return 0
	}

	var sum float64

	for _, station := range stations {
		sum += station.Temp
	}

	return sum / float64(len(stations))
}

func formatReport(report Report, comment string) string {
	var builder strings.Builder
	builder.WriteString("[한강 수온]\n")

	for idx, station := range report.Stations {
		if idx > 0 {
			if idx%2 == 0 {
				builder.WriteByte('\n')
			} else {
				builder.WriteString(" / ")
			}
		}

		_, _ = fmt.Fprintf(&builder, "%s %.1f°C", station.Name, station.Temp)
	}

	timeLabel := extractTime(report.Stations)
	if timeLabel != "" {
		builder.WriteByte('\n')
		builder.WriteString("(")
		builder.WriteString(timeLabel)
		builder.WriteString(" 기준)")
	}

	if comment == "" {
		return builder.String()
	}

	builder.WriteString("\n\n\"")
	builder.WriteString(comment)
	builder.WriteString("\"")

	return builder.String()
}

func extractTime(stations []StationTemp) string {
	if len(stations) == 0 {
		return ""
	}

	lastUpdate := strings.TrimSpace(stations[0].LastUpdate)
	if lastUpdate == "" {
		return ""
	}

	fields := strings.Fields(lastUpdate)
	if len(fields) == 0 {
		return ""
	}

	candidate := fields[len(fields)-1]
	if len(candidate) >= len("00:00") {
		return candidate[:len("00:00")]
	}

	return ""
}
