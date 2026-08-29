package stock

import (
	"math"
	"slices"
	"strings"
	"time"

	"github.com/go-analyze/charts"
	"github.com/golang/freetype/truetype"
)

const badgeHorizontalPadding = 12

func drawBadgeRight(
	p *charts.Painter,
	text string,
	right, y, minimumWidth, height int,
	font *truetype.Font,
) int {
	style := charts.FontStyle{Font: font, FontSize: 15, FontColor: cardTheme.primaryText}
	box := p.MeasureText(text, 0, style)
	width := max(minimumWidth, box.Width()+badgeHorizontalPadding*2)
	x := right - width

	p.FilledRect(x, y, right, y+height, cardTheme.badge, cardTheme.badge, 0)
	p.Text(text, x+(width-box.Width())/2, y+(height+box.Height())/2-2, 0, style)

	return x
}

func (r *Renderer) text(p *charts.Painter, value string, x, y int, size float64, color charts.Color) {
	p.Text(value, x, y, 0, r.font(size, color, false))
}

func (r *Renderer) textEllipsized(
	p *charts.Painter,
	value string,
	x, y, right int,
	size float64,
	color charts.Color,
) string {
	style := r.font(size, color, true)
	return drawEllipsized(p, value, x, y, right, style)
}

func (r *Renderer) textRight(p *charts.Painter, value string, right, y int, size float64, color charts.Color) {
	style := r.font(size, color, false)
	box := p.MeasureText(value, 0, style)
	p.Text(value, right-box.Width(), y, 0, style)
}

func (r *Renderer) textFitSingle(
	p *charts.Painter,
	value string,
	x, y, right int,
	size float64,
	color charts.Color,
) string {
	for size > 12 {
		style := r.font(size, color, false)
		if x+p.MeasureText(value, 0, style).Width() <= right {
			p.Text(value, x, y, 0, style)

			return value
		}

		size--
	}

	return drawEllipsized(p, value, x, y, right, r.font(size, color, false))
}

func drawEllipsized(
	p *charts.Painter,
	value string,
	x, y, right int,
	style charts.FontStyle,
) string {
	if x+p.MeasureText(value, 0, style).Width() <= right {
		p.Text(value, x, y, 0, style)

		return value
	}

	runes := []rune(value)
	for end := len(runes) - 1; end > 0; end-- {
		fitted := strings.TrimSpace(string(runes[:end])) + "…"
		if x+p.MeasureText(fitted, 0, style).Width() <= right {
			p.Text(fitted, x, y, 0, style)

			return fitted
		}
	}

	p.Text("…", x, y, 0, style)

	return "…"
}

func (r *Renderer) font(size float64, color charts.Color, semibold bool) charts.FontStyle {
	font := r.regular

	if semibold {
		font = r.semibold
	}

	return charts.FontStyle{Font: font, FontSize: size, FontColor: color}
}

func closeRange(candles []CandlePoint) (float64, float64) {
	minimum, maximum := candles[0].Close, candles[0].Close
	for _, candle := range candles[1:] {
		minimum = min(minimum, candle.Close)
		maximum = max(maximum, candle.Close)
	}

	return paddedRange(minimum, maximum)
}

func priceRange(candles []CandlePoint, bands []BandPoint, currentPrice float64) (float64, float64) {
	minimum, maximum := min(candles[0].Low, currentPrice), max(candles[0].High, currentPrice)
	start, end := candles[0].Time, candles[len(candles)-1].Time

	for _, candle := range candles[1:] {
		minimum = min(minimum, candle.Low)
		maximum = max(maximum, candle.High)
	}

	for _, band := range bands {
		if !band.Time.Before(start) && !band.Time.After(end) {
			minimum = min(minimum, band.Lower)
			maximum = max(maximum, band.Upper)
		}
	}

	return paddedRange(minimum, maximum)
}

func maxVolume(candles []CandlePoint) float64 {
	maximum := 0.0

	for _, candle := range candles {
		maximum = max(maximum, candle.Volume)
	}

	return maximum
}

func macdRange(values []MACDPoint) (float64, float64) {
	minimum, maximum := 0.0, 0.0

	for _, point := range values {
		if point.HasSignal {
			minimum = min(minimum, point.MACD, point.Signal, point.Histogram)
			maximum = max(maximum, point.MACD, point.Signal, point.Histogram)
		}
	}

	if minimum == maximum {
		return -1, 1
	}

	return paddedRange(minimum, maximum)
}

func macdValuesBetween(values []MACDPoint, start, end time.Time) []MACDPoint {
	startIndex, _ := slices.BinarySearchFunc(values, start, func(point MACDPoint, target time.Time) int {
		return point.Time.Compare(target)
	})
	endIndex, found := slices.BinarySearchFunc(values, end, func(point MACDPoint, target time.Time) int {
		return point.Time.Compare(target)
	})

	if found {
		endIndex++
	}

	return values[startIndex:endIndex]
}

func paddedRange(minimum, maximum float64) (float64, float64) {
	if minimum == maximum {
		padding := max(1, math.Abs(minimum)*.05)
		return minimum - padding, maximum + padding
	}

	padding := (maximum - minimum) * .05

	return minimum - padding, maximum + padding
}

func valuePoints(count, width int, value func(int) float64, minimum, maximum float64, height int) []charts.Point {
	points := make([]charts.Point, count)
	for index := range count {
		x := int(math.Round(float64(index) / float64(max(1, count-1)) * float64(width)))

		points[index] = charts.Point{X: x, Y: mapY(value(index), minimum, maximum, height)}
	}

	return points
}

func mapY(value, minimum, maximum float64, height int) int {
	if maximum <= minimum {
		return height / 2
	}

	ratio := (value - minimum) / (maximum - minimum)

	ratio = min(1, max(0, ratio))

	return height - int(math.Round(ratio*float64(height)))
}
