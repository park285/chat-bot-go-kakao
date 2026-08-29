package stock

import (
	"errors"
	"fmt"
	"math"
	"slices"
	"strings"
	"time"

	"github.com/go-analyze/charts"
	"github.com/golang/freetype/truetype"
)

const displaySessionCount = 252

type Renderer struct {
	regular  *truetype.Font
	semibold *truetype.Font
}

func NewRenderer() (*Renderer, error) {
	fonts, err := loadFonts()
	if err != nil {
		return nil, fmt.Errorf("load stock card fonts: %w", err)
	}

	return &Renderer{regular: fonts.regular, semibold: fonts.semibold}, nil
}

func (r *Renderer) Render(snapshot Snapshot) ([][]byte, error) {
	if err := validateRenderableSnapshot(snapshot); err != nil {
		return nil, fmt.Errorf("validate stock card snapshot: %w", err)
	}

	renders := []func(Snapshot) ([]byte, error){r.renderSummary, r.renderPrice, r.renderIndicators}
	images := make([][]byte, len(renders))

	for index, render := range renders {
		image, err := render(snapshot)
		if err != nil {
			return nil, fmt.Errorf("render stock card %d: %w", index+1, err)
		}

		images[index] = image
	}

	return images, nil
}

func validateRenderableSnapshot(snapshot Snapshot) error {
	if strings.TrimSpace(snapshot.Name) == "" || strings.TrimSpace(snapshot.Symbol) == "" {
		return errors.New("stock identity is missing")
	}

	if !supportedCurrency(snapshot.Currency) || snapshot.Price <= 0 || snapshot.PreviousClose <= 0 {
		return errors.New("stock price or currency is invalid")
	}

	if snapshot.PriceTimestamp == nil || snapshot.PriceTimestamp.IsZero() {
		return errors.New("stock price timestamp is missing")
	}

	if snapshot.MarketState == "" || snapshot.MarketCapitalization == nil {
		return errors.New("stock market metadata is missing")
	}

	if len(snapshot.Candles) < displaySessionCount || len(snapshot.Indicators.RSI) == 0 || len(snapshot.Indicators.MACD) == 0 {
		return errors.New("stock chart history is insufficient")
	}

	for index, candle := range snapshot.Candles {
		if index > 0 && !snapshot.Candles[index-1].Time.Before(candle.Time) {
			return errors.New("stock candles are not strictly ordered")
		}
	}

	return nil
}

func (r *Renderer) renderSummary(snapshot Snapshot) ([]byte, error) {
	p := charts.NewPainter(charts.PainterOptions{
		Width: summaryWidth, Height: summaryHeight, OutputFormat: charts.ChartOutputPNG, Font: r.regular,
	})
	p.FilledRect(0, 0, summaryWidth, summaryHeight, cardTheme.summaryBackground, cardTheme.summaryBackground, 0)
	r.textEllipsized(p, "요약 · "+snapshot.Name, 113, 51, 610, 21, cardTheme.primaryText)

	priceText := formatPrice(snapshot.PriceText, snapshot.Currency)
	priceStyle := r.font(34, cardTheme.primaryText, false)
	p.Text(priceText, 113, 117, 0, priceStyle)

	priceBox := p.MeasureText(priceText, 0, priceStyle)
	r.textFitSingle(p, formatChange(snapshot), 113+priceBox.Width()+35, 109, 590, 22, changeColor(snapshot.Change))
	drawBadge(p, string(snapshot.MarketState), 646, 36, 59, 28, r.regular)
	r.text(p, "toss · "+snapshot.PriceTimestamp.Format(time.TimeOnly), 616, 91, 13, cardTheme.mutedText)

	drawRangeBar(p, snapshot, 112, 166, 742, 14)
	r.text(p, "52주 최저 "+formatAmount(snapshot.FiftyTwoWeekLow, snapshot.Currency), 113, 207, 16, cardTheme.mutedText)

	highText := "52주 최고 " + formatAmount(snapshot.FiftyTwoWeekHigh, snapshot.Currency)
	r.textRight(p, highText, 854, 207, 16, cardTheme.mutedText)

	returnLabels := []string{"1주", "1달", "3달", "1년"}
	returnValues := []*float64{snapshot.Returns.Week, snapshot.Returns.Month, snapshot.Returns.Quarter, snapshot.Returns.Year}

	for index := range returnLabels {
		y := 256 + index*48
		r.text(p, returnLabels[index], 115, y, 16, cardTheme.secondaryText)
		r.text(p, formatReturn(returnValues[index]), 304, y, 16, returnColor(returnValues[index]))
	}

	mini := p.Child(charts.PainterBoxOption(charts.NewBox(464, 231, 862, 443)))
	r.drawMiniPrice(mini, snapshot.Candles[max(0, len(snapshot.Candles)-63):])
	r.text(p, "최근 3달", 640, 247, 15, cardTheme.mutedText)

	latest := snapshot.Candles[len(snapshot.Candles)-1]
	asOf := latest.Time.Format("01/02") + " 기준"
	daily := fmt.Sprintf("%s  ·  시가 %s  고가 %s  저가 %s", asOf,
		formatAmount(latest.Open, snapshot.Currency), formatAmount(latest.High, snapshot.Currency), formatAmount(latest.Low, snapshot.Currency))
	r.text(p, daily, 113, 485, 15, cardTheme.secondaryText)

	r.text(p, "시가총액 "+formatMarketCap(snapshot.MarketCapitalization, snapshot.Currency), 113, 533, 15, cardTheme.secondaryText)

	encoded, err := p.Bytes()
	if err != nil {
		return nil, fmt.Errorf("encode summary card PNG: %w", err)
	}

	return encoded, nil
}

func (r *Renderer) renderPrice(snapshot Snapshot) ([]byte, error) {
	p := charts.NewPainter(charts.PainterOptions{
		Width: priceWidth, Height: priceHeight, OutputFormat: charts.ChartOutputPNG, Font: r.regular,
	})
	p.FilledRect(0, 0, priceWidth, priceHeight, cardTheme.chartBackground, cardTheme.chartBackground, 0)
	r.textEllipsized(p, snapshot.Name, 108, 53, 980, 42, cardTheme.primaryText)

	priceText := formatPrice(snapshot.PriceText, snapshot.Currency)
	priceStyle := r.font(34, changeColor(snapshot.Change), false)
	p.Text(priceText, 108, 99, 0, priceStyle)

	priceBox := p.MeasureText(priceText, 0, priceStyle)
	r.textFitSingle(p, formatChange(snapshot), 108+priceBox.Width()+25, 99, 880, 22, changeColor(snapshot.Change))
	drawBadge(p, string(snapshot.MarketState), 1018, 29, 73, 34, r.regular)
	r.textRight(p, "toss · "+snapshot.PriceTimestamp.Format(time.TimeOnly)+" 기준", 1082, 100, 15, cardTheme.mutedText)

	r.text(p, "52주 최고 "+formatAmount(snapshot.FiftyTwoWeekHigh, snapshot.Currency), 107, 192, 19, cardTheme.secondaryText)
	r.text(p, "52주 최저 "+formatAmount(snapshot.FiftyTwoWeekLow, snapshot.Currency), 356, 192, 19, cardTheme.secondaryText)
	r.text(p, "1년 일봉", 595, 192, 16, cardTheme.mutedText)
	r.text(p, "MA20", 705, 192, 17, cardTheme.ma20)
	r.text(p, "MA60", 786, 192, 17, cardTheme.ma60)
	r.text(p, "BB(20,2)", 865, 192, 17, cardTheme.bollinger)

	display := snapshot.Candles[len(snapshot.Candles)-displaySessionCount:]
	priceMinimum, priceMaximum := priceRange(display, snapshot.Indicators.Bollinger)
	r.drawYAxis(p, priceMinimum, priceMaximum, 5, 237, 708, 96, formatAxisNumber)

	priceChart := p.Child(charts.PainterBoxOption(charts.NewBox(107, 237, 1104, 708)))
	r.drawPriceChart(priceChart, display, snapshot)

	volumeMaximum := maxVolume(display)
	r.drawYAxis(p, 0, volumeMaximum, 3, 719, 877, 96, formatAxisCompact)

	volumeChart := p.Child(charts.PainterBoxOption(charts.NewBox(107, 719, 1104, 877)))
	r.drawVolumeChart(volumeChart, display)
	r.drawDateTicks(p, display, 107, 1104, 907)
	p.Text("가격", 24, 500, -math.Pi/2, r.font(15, cardTheme.secondaryText, false))
	p.Text("거래량", 47, 837, -math.Pi/2, r.font(15, cardTheme.secondaryText, false))

	encoded, err := p.Bytes()
	if err != nil {
		return nil, fmt.Errorf("encode price card PNG: %w", err)
	}

	return encoded, nil
}

func (r *Renderer) renderIndicators(snapshot Snapshot) ([]byte, error) {
	p := charts.NewPainter(charts.PainterOptions{
		Width: indicatorsWidth, Height: indicatorsHeight, OutputFormat: charts.ChartOutputPNG, Font: r.regular,
	})
	p.FilledRect(0, 0, indicatorsWidth, indicatorsHeight, cardTheme.chartBackground, cardTheme.chartBackground, 0)
	r.textEllipsized(p, "지표(1년) · "+snapshot.Name, 69, 64, 1165, 40, cardTheme.primaryText)
	drawBadge(p, string(snapshot.MarketState), 1203, 42, 73, 34, r.regular)

	latestRSI := snapshot.Indicators.RSI[len(snapshot.Indicators.RSI)-1].Value
	latestMACD := snapshot.Indicators.MACD[len(snapshot.Indicators.MACD)-1].MACD

	r.text(p, fmt.Sprintf("RSI: %.1f", latestRSI), 69, 121, 20, cardTheme.rsi)
	r.text(p, fmt.Sprintf("MACD: %s", formatSigned(latestMACD, 2)), 216, 121, 20, cardTheme.macd)

	labels := []string{"1주", "1달", "3달", "1년"}
	values := []*float64{snapshot.Returns.Week, snapshot.Returns.Month, snapshot.Returns.Quarter, snapshot.Returns.Year}
	xs := []int{546, 736, 950, 1143}

	for index := range labels {
		value := "데이터 부족"

		if values[index] != nil {
			value = formatSigned(*values[index], 2) + "%"
		}

		r.text(p, labels[index]+" "+value, xs[index], 181, 19, returnColor(values[index]))
	}

	display := snapshot.Candles[len(snapshot.Candles)-displaySessionCount:]
	displayMACD := macdValuesSince(snapshot.Indicators.MACD, display[0].Time)

	r.drawYAxis(p, 0, 100, 6, 275, 539, 59, formatAxisNumber)

	rsiChart := p.Child(charts.PainterBoxOption(charts.NewBox(69, 275, 1293, 539)))
	r.drawRSIChart(rsiChart, display, snapshot.Indicators.RSI)

	macdMinimum, macdMaximum := macdRange(displayMACD)
	r.drawYAxis(p, macdMinimum, macdMaximum, 5, 572, 828, 59, formatAxisNumber)

	macdChart := p.Child(charts.PainterBoxOption(charts.NewBox(69, 572, 1293, 828)))
	r.drawMACDChart(macdChart, display, displayMACD)
	r.drawDateTicks(p, display, 69, 1293, 853)
	r.text(p, "RSI", 1258, 301, 14, cardTheme.secondaryText)
	r.text(p, "MACD", 1233, 592, 14, cardTheme.secondaryText)
	r.text(p, "Signal", 1233, 615, 14, cardTheme.secondaryText)
	p.LineStroke([]charts.Point{{X: 1215, Y: 296}, {X: 1247, Y: 296}}, cardTheme.rsi, 2)
	p.LineStroke([]charts.Point{{X: 1190, Y: 587}, {X: 1222, Y: 587}}, cardTheme.macd, 2)
	p.LineStroke([]charts.Point{{X: 1190, Y: 610}, {X: 1222, Y: 610}}, cardTheme.signal, 2)

	encoded, err := p.Bytes()
	if err != nil {
		return nil, fmt.Errorf("encode indicator card PNG: %w", err)
	}

	return encoded, nil
}

func (r *Renderer) drawMiniPrice(p *charts.Painter, candles []CandlePoint) {
	minValue, maxValue := closeRange(candles)
	points := valuePoints(len(candles), p.Width(), func(index int) float64 { return candles[index].Close }, minValue, maxValue, p.Height()-10)
	area := append(slices.Clone(points), charts.Point{X: p.Width(), Y: p.Height()}, charts.Point{X: 0, Y: p.Height()})
	p.FillArea(area, charts.ColorFromHex("#ff2f5d35"))
	p.LineStroke(points, cardTheme.positive, 4)
}

func (r *Renderer) drawPriceChart(p *charts.Painter, candles []CandlePoint, snapshot Snapshot) {
	minPrice, maxPrice := priceRange(candles, snapshot.Indicators.Bollinger)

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

func drawBadge(p *charts.Painter, text string, x, y, width, height int, font *truetype.Font) {
	p.FilledRect(x, y, x+width, y+height, cardTheme.badge, cardTheme.badge, 0)

	style := charts.FontStyle{Font: font, FontSize: 15, FontColor: cardTheme.primaryText}
	box := p.MeasureText(text, 0, style)
	p.Text(text, x+(width-box.Width())/2, y+(height+box.Height())/2-2, 0, style)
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
) {
	for size > 12 {
		style := r.font(size, color, false)
		if x+p.MeasureText(value, 0, style).Width() <= right {
			p.Text(value, x, y, 0, style)

			return
		}

		size--
	}

	p.Text(value, x, y, 0, r.font(size, color, false))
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

func priceRange(candles []CandlePoint, bands []BandPoint) (float64, float64) {
	minimum, maximum := candles[0].Low, candles[0].High
	start := candles[0].Time

	for _, candle := range candles[1:] {
		minimum = min(minimum, candle.Low)
		maximum = max(maximum, candle.High)
	}

	for _, band := range bands {
		if !band.Time.Before(start) {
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

func macdValuesSince(values []MACDPoint, start time.Time) []MACDPoint {
	index, _ := slices.BinarySearchFunc(values, start, func(point MACDPoint, target time.Time) int {
		return point.Time.Compare(target)
	})

	return values[index:]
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

	return height - int(math.Round(ratio*float64(height)))
}
