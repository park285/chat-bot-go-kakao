package stock

import (
	"math"
	"slices"

	"github.com/go-analyze/charts"
)

func (r *Renderer) drawMiniPrice(p *charts.Painter, candles []CandlePoint) {
	minValue, maxValue := closeRange(candles)
	points := valuePoints(len(candles), p.Width(), func(index int) float64 { return candles[index].Close }, minValue, maxValue, p.Height()-10)
	area := append(slices.Clone(points), charts.Point{X: p.Width(), Y: p.Height()}, charts.Point{X: 0, Y: p.Height()})
	p.FillArea(area, charts.ColorFromHex("#ff2f5d35"))
	p.LineStroke(points, cardTheme.positive, 4)
}

func (r *Renderer) drawPriceChart(
	p *charts.Painter,
	candles []CandlePoint,
	snapshot Snapshot,
	minPrice, maxPrice float64,
) {
	drawHorizontalGrid(p, 5)

	bandUpper, bandLower := bandPointsForCandles(candles, snapshot.Indicators.Bollinger, p.Width(), p.Height(), minPrice, maxPrice)
	if len(bandUpper) > 0 {
		area := slices.Clone(bandUpper)

		for _, b := range slices.Backward(bandLower) {
			area = append(area, b)
		}

		p.FillArea(area, cardTheme.bollingerFill)
		p.LineStroke(bandUpper, cardTheme.bollinger, 1)
		p.LineStroke(bandLower, cardTheme.bollinger, 1)
	}

	drawCandles(p, candles, minPrice, maxPrice)
	drawIndicatorLine(p, candles, snapshot.Indicators.MA20, minPrice, maxPrice, cardTheme.ma20, 2)
	drawIndicatorLine(p, candles, snapshot.Indicators.MA60, minPrice, maxPrice, cardTheme.ma60, 2)

	y := mapY(snapshot.Price, minPrice, maxPrice, p.Height())
	p.DashedLineStroke([]charts.Point{{X: 0, Y: y}, {X: p.Width(), Y: y}}, cardTheme.positive, 1, []float64{5, 4})
}

func (r *Renderer) drawVolumeChart(p *charts.Painter, candles []CandlePoint) {
	drawHorizontalGrid(p, 3)

	maximum := maxVolume(candles)
	if maximum == 0 {
		return
	}

	step := float64(p.Width()) / float64(len(candles))
	barWidth := max(1, int(math.Ceil(step*.72)))

	for index, candle := range candles {
		x := int(math.Round((float64(index) + .5) * step))
		y := p.Height() - int(math.Round(candle.Volume/maximum*float64(p.Height()-4)))
		color := cardTheme.positive

		if candle.Close < candle.Open {
			color = cardTheme.negative
		}

		p.FilledRect(x-barWidth/2, y, x+barWidth/2, p.Height(), color, color, 0)
	}
}

func (r *Renderer) drawRSIChart(p *charts.Painter, candles []CandlePoint, values []ValuePoint) {
	drawHorizontalGrid(p, 5)

	y70 := mapY(70, 0, 100, p.Height())
	y30 := mapY(30, 0, 100, p.Height())
	p.FilledRect(0, y70, p.Width(), y30, cardTheme.rsiFill, cardTheme.rsiFill, 0)
	p.DashedLineStroke([]charts.Point{{X: 0, Y: y70}, {X: p.Width(), Y: y70}}, cardTheme.grid, 1, []float64{5, 4})
	p.DashedLineStroke([]charts.Point{{X: 0, Y: y30}, {X: p.Width(), Y: y30}}, cardTheme.grid, 1, []float64{5, 4})
	drawIndicatorLine(p, candles, values, 0, 100, cardTheme.rsi, 2.5)
}

func (r *Renderer) drawMACDChart(p *charts.Painter, candles []CandlePoint, values []MACDPoint) {
	lookup := make(map[int64]MACDPoint, len(values))
	for _, point := range values {
		lookup[point.Time.UnixNano()] = point
	}

	minValue, maxValue := macdRange(values)

	drawHorizontalGrid(p, 5)

	zeroY := mapY(0, minValue, maxValue, p.Height())
	p.LineStroke([]charts.Point{{X: 0, Y: zeroY}, {X: p.Width(), Y: zeroY}}, cardTheme.grid, 1)

	step := float64(p.Width()) / float64(max(1, len(candles)-1))
	macdPoints := make([]charts.Point, 0, len(candles))
	signalPoints := make([]charts.Point, 0, len(candles))
	barWidth := max(1, int(math.Ceil(step*.7)))

	for index, candle := range candles {
		point, ok := lookup[candle.Time.UnixNano()]
		if !ok {
			continue
		}

		x := int(math.Round(float64(index) * step))

		macdPoints = append(macdPoints, charts.Point{X: x, Y: mapY(point.MACD, minValue, maxValue, p.Height())})

		if point.HasSignal {
			signalPoints = append(signalPoints, charts.Point{X: x, Y: mapY(point.Signal, minValue, maxValue, p.Height())})

			y := mapY(point.Histogram, minValue, maxValue, p.Height())
			color := charts.ColorFromHex("#9d2849")

			if point.Histogram < 0 {
				color = charts.ColorFromHex("#0663b5")
			}

			p.FilledRect(x-barWidth/2, min(y, zeroY), x+barWidth/2, max(y, zeroY), color, color, 0)
		}
	}

	p.LineStroke(macdPoints, cardTheme.macd, 2.5)
	p.LineStroke(signalPoints, cardTheme.signal, 2)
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

func drawCandles(p *charts.Painter, candles []CandlePoint, minValue, maxValue float64) {
	step := float64(p.Width()) / float64(len(candles))
	bodyWidth := max(1, int(math.Ceil(step*.58)))

	for index, candle := range candles {
		x := int(math.Round((float64(index) + .5) * step))
		color := cardTheme.positive

		if candle.Close < candle.Open {
			color = cardTheme.negative
		}

		highY := mapY(candle.High, minValue, maxValue, p.Height())
		lowY := mapY(candle.Low, minValue, maxValue, p.Height())
		openY := mapY(candle.Open, minValue, maxValue, p.Height())
		closeY := mapY(candle.Close, minValue, maxValue, p.Height())
		p.LineStroke([]charts.Point{{X: x, Y: highY}, {X: x, Y: lowY}}, color, 1)

		if openY == closeY {
			p.LineStroke([]charts.Point{{X: x - bodyWidth/2, Y: openY}, {X: x + bodyWidth/2, Y: closeY}}, color, 1)
		} else {
			p.FilledRect(x-bodyWidth/2, min(openY, closeY), x+bodyWidth/2, max(openY, closeY), color, color, 0)
		}
	}
}

func drawIndicatorLine(
	p *charts.Painter,
	candles []CandlePoint,
	values []ValuePoint,
	minValue, maxValue float64,
	color charts.Color,
	width float64,
) {
	lookup := make(map[int64]float64, len(values))
	for _, point := range values {
		lookup[point.Time.UnixNano()] = point.Value
	}

	step := float64(p.Width()) / float64(max(1, len(candles)-1))
	points := make([]charts.Point, 0, len(candles))

	for index, candle := range candles {
		if value, ok := lookup[candle.Time.UnixNano()]; ok {
			points = append(points, charts.Point{X: int(math.Round(float64(index) * step)), Y: mapY(value, minValue, maxValue, p.Height())})
		}
	}

	p.LineStroke(points, color, width)
}

func bandPointsForCandles(
	candles []CandlePoint,
	bands []BandPoint,
	width, height int,
	minValue, maxValue float64,
) ([]charts.Point, []charts.Point) {
	lookup := make(map[int64]BandPoint, len(bands))
	for _, band := range bands {
		lookup[band.Time.UnixNano()] = band
	}

	step := float64(width) / float64(max(1, len(candles)-1))
	upper := make([]charts.Point, 0, len(candles))
	lower := make([]charts.Point, 0, len(candles))

	for index, candle := range candles {
		if band, ok := lookup[candle.Time.UnixNano()]; ok {
			x := int(math.Round(float64(index) * step))

			upper = append(upper, charts.Point{X: x, Y: mapY(band.Upper, minValue, maxValue, height)})
			lower = append(lower, charts.Point{X: x, Y: mapY(band.Lower, minValue, maxValue, height)})
		}
	}

	return upper, lower
}

func drawHorizontalGrid(p *charts.Painter, count int) {
	for index := range count {
		y := int(math.Round(float64(index) / float64(max(1, count-1)) * float64(p.Height())))
		p.DashedLineStroke([]charts.Point{{X: 0, Y: y}, {X: p.Width(), Y: y}}, cardTheme.grid, .7, []float64{2, 4})
	}
}

func (r *Renderer) drawDateTicks(p *charts.Painter, candles []CandlePoint, left, right, y int) {
	const count = 6

	for index := range count {
		candleIndex := int(math.Round(float64(index) / float64(count-1) * float64(len(candles)-1)))
		x := left + int(math.Round(float64(index)/float64(count-1)*float64(right-left)))
		text := candles[candleIndex].Time.Format("06-01")
		box := p.MeasureText(text, 0, r.font(14, cardTheme.secondaryText, false))
		r.text(p, text, x-box.Width()/2, y, 14, cardTheme.secondaryText)
	}
}

func (r *Renderer) drawYAxis(
	p *charts.Painter,
	minimum, maximum float64,
	count, top, bottom, right int,
	format func(float64) string,
) {
	for index := range count {
		ratio := float64(index) / float64(max(1, count-1))
		value := maximum - ratio*(maximum-minimum)
		y := top + int(math.Round(ratio*float64(bottom-top))) + 5
		r.textRight(p, format(value), right, y, 13, cardTheme.secondaryText)
	}
}
