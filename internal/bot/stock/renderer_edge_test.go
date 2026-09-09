package stock

import (
	"math"
	"strings"
	"testing"

	"github.com/go-analyze/charts"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestBadgeWidthsFitEveryMarketState(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	style := charts.FontStyle{Font: renderer.regular, FontSize: 15, FontColor: cardTheme.primaryText}

	for _, state := range []MarketState{
		MarketStateBeforeOpen,
		MarketStateDay,
		MarketStatePre,
		MarketStateRegular,
		MarketStateAfter,
		MarketStateClosed,
	} {
		t.Run(string(state), func(t *testing.T) {
			t.Parallel()

			painter := charts.NewPainter(charts.PainterOptions{Width: summaryWidth, Height: summaryHeight, Font: renderer.regular})
			right := 705
			left := drawBadgeRight(painter, string(state), right, 36, 59, 28, renderer.regular)
			textWidth := painter.MeasureText(string(state), 0, style).Width()

			assert.GreaterOrEqual(t, right-left, textWidth+badgeHorizontalPadding*2)
			assert.Greater(t, left, 113)

			snapshot := representativeSnapshot(t)

			snapshot.MarketState = state

			images, err := renderer.Render(snapshot)
			require.NoError(t, err)
			require.Len(t, images, 1)
		})
	}
}

func TestTextFitSingleEllipsizesAtMinimumSize(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	painter := charts.NewPainter(charts.PainterOptions{Width: 300, Height: 100, Font: renderer.regular})
	fitted := renderer.textFitSingle(
		painter,
		strings.Repeat("아주긴가격변동문자열", 20),
		20,
		40,
		180,
		22,
		cardTheme.positive,
	)

	assert.True(t, strings.HasSuffix(fitted, "…"))
	assert.LessOrEqual(t, 20+painter.MeasureText(fitted, 0, renderer.font(12, cardTheme.positive, false)).Width(), 180)
}

func TestRendererRejectsNonFiniteAndMalformedSnapshots(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name   string
		mutate func(*Snapshot)
		want   string
	}{
		{name: "non-finite current price", mutate: func(snapshot *Snapshot) { snapshot.Price = math.NaN() }, want: "price or currency is invalid"},
		{name: "negative volume", mutate: func(snapshot *Snapshot) { snapshot.Candles[0].Volume = -1 }, want: "candle values are invalid"},
		{name: "invalid OHLC", mutate: func(snapshot *Snapshot) { snapshot.Candles[0].High = snapshot.Candles[0].Close - 1 }, want: "candle values are invalid"},
		{name: "non-finite return", mutate: func(snapshot *Snapshot) { snapshot.Returns.Week = new(math.Inf(1)) }, want: "period return is invalid"},
		{name: "unsupported state", mutate: func(snapshot *Snapshot) { snapshot.MarketState = "unknown" }, want: "market metadata is invalid"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			snapshot := representativeSnapshot(t)
			test.mutate(&snapshot)

			err := validateRenderableSnapshot(snapshot)
			require.ErrorContains(t, err, test.want)
		})
	}
}

func TestMapYClampsValuesToChartBounds(t *testing.T) {
	t.Parallel()

	assert.Equal(t, 100, mapY(-1, 0, 10, 100))
	assert.Equal(t, 0, mapY(11, 0, 10, 100))
}
