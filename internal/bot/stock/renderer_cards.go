package stock

import (
	"fmt"
	"math"
	"time"

	"github.com/go-analyze/charts"
)

func (r *Renderer) renderSummary(snapshot Snapshot) ([]byte, error) {
	p := charts.NewPainter(charts.PainterOptions{
		Width: summaryWidth, Height: summaryHeight, OutputFormat: charts.ChartOutputPNG, Font: r.regular,
	})
	p.FilledRect(0, 0, summaryWidth, summaryHeight, cardTheme.summaryBackground, cardTheme.summaryBackground, 0)

	badgeLeft := drawBadgeRight(p, string(snapshot.MarketState), 705, 36, 59, 28, r.regular)
	r.textEllipsized(p, "요약 · "+snapshot.Name, 113, 51, badgeLeft-12, 21, cardTheme.primaryText)

	priceText := formatPrice(snapshot.PriceText, snapshot.Currency)
	priceStyle := r.font(34, cardTheme.primaryText, false)
	p.Text(priceText, 113, 117, 0, priceStyle)

	priceBox := p.MeasureText(priceText, 0, priceStyle)
	r.textFitSingle(p, formatChange(snapshot), 113+priceBox.Width()+35, 109, 590, 22, changeColor(snapshot.Change))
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

	badgeLeft := drawBadgeRight(p, string(snapshot.MarketState), 1091, 29, 73, 34, r.regular)
	r.textEllipsized(p, snapshot.Name, 108, 53, badgeLeft-12, 42, cardTheme.primaryText)

	priceText := formatPrice(snapshot.PriceText, snapshot.Currency)
	priceStyle := r.font(34, changeColor(snapshot.Change), false)
	p.Text(priceText, 108, 99, 0, priceStyle)

	priceBox := p.MeasureText(priceText, 0, priceStyle)
	r.textFitSingle(p, formatChange(snapshot), 108+priceBox.Width()+25, 99, 880, 22, changeColor(snapshot.Change))
	r.textRight(p, "toss · "+snapshot.PriceTimestamp.Format(time.TimeOnly)+" 기준", 1082, 100, 15, cardTheme.mutedText)

	r.text(p, "52주 최고 "+formatAmount(snapshot.FiftyTwoWeekHigh, snapshot.Currency), 107, 192, 19, cardTheme.secondaryText)
	r.text(p, "52주 최저 "+formatAmount(snapshot.FiftyTwoWeekLow, snapshot.Currency), 356, 192, 19, cardTheme.secondaryText)
	r.text(p, "1년 일봉", 595, 192, 16, cardTheme.mutedText)
	r.text(p, "MA20", 705, 192, 17, cardTheme.ma20)
	r.text(p, "MA60", 786, 192, 17, cardTheme.ma60)
	r.text(p, "BB(20,2)", 865, 192, 17, cardTheme.bollinger)

	display := snapshot.Candles[len(snapshot.Candles)-displaySessionCount:]
	priceMinimum, priceMaximum := priceRange(display, snapshot.Indicators.Bollinger, snapshot.Price)
	r.drawYAxis(p, priceMinimum, priceMaximum, 5, 237, 708, 96, formatAxisNumber)

	priceChart := p.Child(charts.PainterBoxOption(charts.NewBox(107, 237, 1104, 708)))
	r.drawPriceChart(priceChart, display, snapshot, priceMinimum, priceMaximum)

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

	badgeLeft := drawBadgeRight(p, string(snapshot.MarketState), 1276, 42, 73, 34, r.regular)
	r.textEllipsized(p, "지표(1년) · "+snapshot.Name, 69, 64, badgeLeft-12, 40, cardTheme.primaryText)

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
	displayMACD := macdValuesBetween(snapshot.Indicators.MACD, display[0].Time, display[len(display)-1].Time)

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
