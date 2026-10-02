package stock

import (
	"fmt"

	"github.com/go-analyze/charts"
)

func (r *Renderer) renderSummary(snapshot Snapshot) ([]byte, error) {
	p := charts.NewPainter(charts.PainterOptions{
		Width: summaryWidth, Height: summaryHeight, OutputFormat: charts.ChartOutputPNG, Font: r.regular,
	})
	p.FilledRect(0, 0, summaryWidth, summaryHeight, cardTheme.summaryBackground, cardTheme.summaryBackground, 0)

	badgeLeft := drawBadgeRight(p, string(snapshot.MarketState), 832, 35, 72, 30, r.regular)
	r.textEllipsized(p, snapshot.Name, 48, 62, badgeLeft-20, 26, cardTheme.primaryText)
	r.text(p, snapshot.Symbol, 48, 90, 15, cardTheme.mutedText)
	r.textFitSingle(p, formatPrice(snapshot.PriceText, snapshot.Currency), 48, 145, 832, 42, cardTheme.primaryText)
	r.textFitSingle(p, formatChange(snapshot), 48, 181, 530, 21, returnColor(snapshot.Change))
	r.textRight(p, "토스증권 · "+snapshot.PriceTimestamp.Format("01/02 15:04")+" 기준", 832, 181, 14, cardTheme.mutedText)

	drawRangeBar(p, snapshot, 48, 214, 784, 8)

	rangeLabel := priceRangeLabel(snapshot.Candles)
	r.text(p, rangeLabel+" 최저 "+formatAmount(snapshot.PeriodLow, snapshot.Currency), 48, 250, 16, cardTheme.mutedText)
	r.textRight(p, rangeLabel+" 최고 "+formatAmount(snapshot.PeriodHigh, snapshot.Currency), 832, 250, 16, cardTheme.mutedText)

	returnLabels := []string{"1주", "1달", "3달", "1년"}
	returnValues := []*float64{snapshot.Returns.Week, snapshot.Returns.Month, snapshot.Returns.Quarter, snapshot.Returns.Year}

	for index := range returnLabels {
		y := 300 + index*38
		r.text(p, returnLabels[index], 48, y, 17, cardTheme.secondaryText)
		r.textRight(p, formatReturn(returnValues[index]), 290, y, 18, returnColor(returnValues[index]))
	}

	r.text(p, miniChartLabel(snapshot.Candles), 384, 293, 15, cardTheme.mutedText)

	mini := p.Child(charts.PainterBoxOption(charts.NewBox(384, 312, 832, 428)))
	r.drawMiniPrice(mini, snapshot.Candles[max(0, len(snapshot.Candles)-63):])

	p.LineStroke([]charts.Point{{X: 48, Y: 456}, {X: 832, Y: 456}}, cardTheme.grid, 1)

	latest := snapshot.Candles[len(snapshot.Candles)-1]
	daily := fmt.Sprintf("%s 일봉 · 시가 %s   고가 %s   저가 %s", latest.Time.Format("01/02"),
		formatAmount(latest.Open, snapshot.Currency), formatAmount(latest.High, snapshot.Currency), formatAmount(latest.Low, snapshot.Currency))
	r.textFitSingle(p, daily, 48, 490, 832, 15, cardTheme.secondaryText)
	r.textFitSingle(p, "시가총액 "+formatMarketCap(snapshot.MarketCapitalization, snapshot.Currency), 48, 524, 832, 16, cardTheme.secondaryText)

	encoded, err := p.Bytes()
	if err != nil {
		return nil, fmt.Errorf("encode summary card PNG: %w", err)
	}

	return encoded, nil
}

func priceRangeLabel(candles []CandlePoint) string {
	if len(candles) < 252 {
		return "조회기간"
	}

	return "52주"
}

func miniChartLabel(candles []CandlePoint) string {
	if len(candles) < 63 {
		return fmt.Sprintf("%s–%s · %d거래일", candles[0].Time.Format("01/02"), candles[len(candles)-1].Time.Format("01/02"), len(candles))
	}

	return "최근 3개월 · 시작가 대비"
}
