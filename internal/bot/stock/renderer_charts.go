package stock

import (
	"math"
	"slices"

	"github.com/go-analyze/charts"
)

func (r *Renderer) drawMiniPrice(p *charts.Painter, candles []CandlePoint) {
	minValue, maxValue := closeRange(candles)
	points := valuePoints(len(candles), p.Width(), func(index int) float64 { return candles[index].Close }, minValue, maxValue, p.Height()-10)

	if len(points) == 1 {
		x, y := p.Width()/2, points[0].Y
		p.FilledRect(x-3, y-3, x+3, y+3, cardTheme.mutedText, cardTheme.mutedText, 0)

		return
	}

	baseline := points[0].Y
	segment := []charts.Point{points[0]}

	p.DashedLineStroke([]charts.Point{{X: 0, Y: baseline}, {X: p.Width(), Y: baseline}}, cardTheme.grid, 1, []float64{4, 4})

	// 표시 구간 시작 종가 대비 손익으로 색을 나누고, 교차점에서 선과 음영을 함께 분리합니다.
	for index := 1; index < len(points); index++ {
		previous := candles[index-1].Close - candles[0].Close
		current := candles[index].Close - candles[0].Close

		if (previous < 0 && current > 0) || (previous > 0 && current < 0) {
			ratio := -previous / (current - previous)
			crossing := charts.Point{
				X: points[index-1].X + int(math.Round(ratio*float64(points[index].X-points[index-1].X))),
				Y: baseline,
			}

			segment = append(segment, crossing)
			drawMiniPriceSegment(p, segment, baseline, previous)

			segment = []charts.Point{crossing}
		}

		segment = append(segment, points[index])

		if current == 0 {
			drawMiniPriceSegment(p, segment, baseline, previous)

			segment = []charts.Point{points[index]}
		}
	}

	drawMiniPriceSegment(p, segment, baseline, candles[len(candles)-1].Close-candles[0].Close)
}

func drawMiniPriceSegment(p *charts.Painter, points []charts.Point, baseline int, change float64) {
	if len(points) < 2 {
		return
	}

	line := cardTheme.mutedText

	if change != 0 {
		line = changeColor(change)
	}

	area := append(slices.Clone(points), charts.Point{X: points[len(points)-1].X, Y: baseline}, charts.Point{X: points[0].X, Y: baseline}, points[0])
	fill := line

	fill.A = 20
	p.FillArea(area, fill)
	p.LineStroke(points, line, 3)
}

func drawRangeBar(p *charts.Painter, snapshot Snapshot, x, y, width, height int) {
	p.FilledRect(x, y, x+width, y+height, cardTheme.rangeTrack, cardTheme.rangeTrack, 0)

	rangeWidth := snapshot.PeriodHigh - snapshot.PeriodLow
	ratio := 0.0

	if rangeWidth > 0 {
		ratio = (snapshot.Price - snapshot.PeriodLow) / rangeWidth
	}

	ratio = min(1, max(0, ratio))
	p.FilledRect(x, y, x+int(math.Round(float64(width)*ratio)), y+height, cardTheme.positive, cardTheme.positive, 0)
}
