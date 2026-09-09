package stock

import (
	"image/color"
	"testing"

	"github.com/go-analyze/charts"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestMiniPriceColorsGainsAndLossesAcrossBaseline(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	for _, test := range []struct {
		name               string
		closes             []float64
		positive, negative bool
	}{
		{name: "crossings", closes: []float64{100, 120, 80, 110, 90}, positive: true, negative: true},
		{name: "touch baseline", closes: []float64{100, 120, 100, 80, 100}, positive: true, negative: true},
		{name: "rising", closes: []float64{100, 110, 120}, positive: true},
		{name: "falling", closes: []float64{100, 90, 80}, negative: true},
		{name: "flat", closes: []float64{100, 100, 100}},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			painter := charts.NewPainter(charts.PainterOptions{Width: 240, Height: 110, OutputFormat: charts.ChartOutputPNG, Font: renderer.regular})
			painter.FilledRect(0, 0, 240, 110, cardTheme.summaryBackground, cardTheme.summaryBackground, 0)
			renderer.drawMiniPrice(painter, candlesFromCloses(test.closes...))

			encoded, err := painter.Bytes()
			require.NoError(t, err)

			decoded := decodeImage(t, encoded)
			assert.Equal(t, test.positive, countColor(decoded, rgba(cardTheme.positive)) > 20)
			assert.Equal(t, test.negative, countColor(decoded, rgba(cardTheme.negative)) > 20)

			// 손익 양쪽을 오가는 자료의 기준선은 중앙에 있으며, 반대쪽에 색이 번지면 안 됩니다.
			if test.positive && test.negative {
				for y := range 110 {
					for x := range 240 {
						pixel := color.RGBAModel.Convert(decoded.At(x, y))
						if pixel == rgba(cardTheme.positive) {
							assert.LessOrEqual(t, y, 52)
						}

						if pixel == rgba(cardTheme.negative) {
							assert.GreaterOrEqual(t, y, 48)
						}
					}
				}
			}
		})
	}
}
