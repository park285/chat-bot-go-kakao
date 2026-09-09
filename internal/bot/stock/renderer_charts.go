package stock

import (
	"math"
	"slices"

	"github.com/go-analyze/charts"
)

func (r *Renderer) drawMiniPrice(p *charts.Painter, candles []CandlePoint) {
	minValue, maxValue := closeRange(candles)
	points := valuePoints(len(candles), p.Width(), func(index int) float64 { return candles[index].Close }, minValue, maxValue, p.Height()-10)
	area := append(slices.Clone(points), charts.Point{X: p.Width(), Y: p.Height()}, charts.Point{X: 0, Y: p.Height()}, points[0])
	line := changeColor(candles[len(candles)-1].Close - candles[0].Close)
	fill := line

	fill.A = 20
	p.FillArea(area, fill)
	p.LineStroke(points, line, 3)
}

func drawRangeBar(p *charts.Painter, snapshot Snapshot, x, y, width, height int) {
	p.FilledRect(x, y, x+width, y+height, cardTheme.rangeTrack, cardTheme.rangeTrack, 0)

	rangeWidth := snapshot.FiftyTwoWeekHigh - snapshot.FiftyTwoWeekLow
	ratio := 0.0

	if rangeWidth > 0 {
		ratio = (snapshot.Price - snapshot.FiftyTwoWeekLow) / rangeWidth
	}

	ratio = min(1, max(0, ratio))
	p.FilledRect(x, y, x+int(math.Round(float64(width)*ratio)), y+height, cardTheme.positive, cardTheme.positive, 0)
}
