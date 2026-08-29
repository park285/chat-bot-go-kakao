package stock

import (
	"bytes"
	"errors"
	"fmt"
	"image"
	"image/color"
	"image/draw"
	"image/png"
	"math"
	"math/big"
	"os"
	"path/filepath"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/go-analyze/charts"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestRendererProducesOrderedReferenceCardGeometry(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	images, err := renderer.Render(representativeSnapshot(t))
	require.NoError(t, err)
	require.Len(t, images, 3)

	usImages, err := renderer.Render(representativeUSSnapshot(t))
	require.NoError(t, err)
	require.Len(t, usImages, 3)

	wants := []struct {
		name       string
		width      int
		height     int
		background charts.Color
	}{
		{name: "summary", width: summaryWidth, height: summaryHeight, background: cardTheme.summaryBackground},
		{name: "price", width: priceWidth, height: priceHeight, background: cardTheme.chartBackground},
		{name: "indicators", width: indicatorsWidth, height: indicatorsHeight, background: cardTheme.chartBackground},
	}
	for index, want := range wants {
		decoded, _, err := image.Decode(bytes.NewReader(images[index]))
		require.NoError(t, err, want.name)
		assert.Equal(t, image.Rect(0, 0, want.width, want.height), decoded.Bounds(), want.name)
		assert.Equal(t, rgba(want.background), color.RGBAModel.Convert(decoded.At(0, 0)), want.name)
		assert.Greater(t, countColor(decoded, rgba(cardTheme.positive)), 30, want.name+" positive token")
		assert.Zero(t, countNonOpaque(decoded), want.name+" opacity")

		usDecoded, _, err := image.Decode(bytes.NewReader(usImages[index]))
		require.NoError(t, err, "US "+want.name)
		assert.Equal(t, image.Rect(0, 0, want.width, want.height), usDecoded.Bounds(), "US "+want.name)
	}

	assert.Greater(t, countColor(decodeImage(t, images[1]), rgba(cardTheme.ma20)), 30)
	assert.Greater(t, countColor(decodeImage(t, images[1]), rgba(cardTheme.ma60)), 30)
	assert.Greater(t, countColor(decodeImage(t, images[2]), rgba(cardTheme.rsi)), 30)
	assert.Greater(t, countColor(decodeImage(t, images[2]), rgba(cardTheme.macd)), 30)

	if outputDirectory := os.Getenv("STOCK_RENDER_OUTPUT_DIR"); outputDirectory != "" {
		require.NoError(t, os.MkdirAll(outputDirectory, 0o750)) //nolint:gosec // 명시적인 테스트 artifact 경로입니다.

		for _, output := range []struct {
			prefix string
			images [][]byte
		}{
			{prefix: "samsung", images: images},
			{prefix: "iren", images: usImages},
		} {
			for index, name := range []string{"summary", "price", "indicators"} {
				require.NoError(t, os.WriteFile(filepath.Join(outputDirectory, output.prefix+"-"+name+".png"), output.images[index], 0o600)) //nolint:gosec // 명시적인 테스트 artifact 경로입니다.
			}
		}

		require.NoError(t, writeContactSheet(filepath.Join(outputDirectory, "contact-sheet.png"), images, usImages))
	}
}

func TestRendererIsSafeForConcurrentCalls(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	snapshot := representativeSnapshot(t)

	var wg sync.WaitGroup

	errorsByCall := make(chan error, 8)

	for range 8 {
		wg.Go(func() {
			images, err := renderer.Render(snapshot)
			if err == nil && len(images) != 3 {
				err = fmt.Errorf("got %d images", len(images))
			}

			errorsByCall <- err
		})
	}

	wg.Wait()
	close(errorsByCall)

	for err := range errorsByCall {
		require.NoError(t, err)
	}
}

func TestRendererEllipsizesLongTitlesWithinRightBoundary(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	painter := charts.NewPainter(charts.PainterOptions{Width: summaryWidth, Height: summaryHeight, Font: renderer.regular})

	const (
		left  = 113
		right = 610
	)

	fitted := renderer.textEllipsized(
		painter,
		"요약 · "+strings.Repeat("매우긴종목명", 20),
		left,
		51,
		right,
		21,
		cardTheme.primaryText,
	)

	assert.True(t, strings.HasSuffix(fitted, "…"))

	box := painter.MeasureText(fitted, 0, renderer.font(21, cardTheme.primaryText, true))
	assert.LessOrEqual(t, left+box.Width(), right)
}

func TestMACDRangeUsesOnlyDisplayedSessions(t *testing.T) {
	t.Parallel()

	base := time.Date(2025, time.January, 1, 0, 0, 0, 0, time.UTC)
	values := make([]MACDPoint, 300)

	for index := range values {
		value := float64(index%5) - 2

		values[index] = MACDPoint{
			Time: base.AddDate(0, 0, index), MACD: value, Signal: value / 2, Histogram: value / 2, HasSignal: true,
		}
	}

	values[0].MACD = 10000

	display := macdValuesBetween(
		values,
		values[len(values)-displaySessionCount].Time,
		values[len(values)-1].Time,
	)
	minimum, maximum := macdRange(display)

	assert.Len(t, display, displaySessionCount)
	assert.Less(t, maximum, 10.0)
	assert.Greater(t, minimum, -10.0)
}

func TestRendererRejectsIncompleteSnapshot(t *testing.T) {
	t.Parallel()

	renderer, err := NewRenderer()
	require.NoError(t, err)

	_, err = renderer.Render(Snapshot{})
	require.ErrorContains(t, err, "identity is missing")
}

func TestStockDisplayFormatting(t *testing.T) {
	t.Parallel()

	assert.Equal(t, "256,500원", formatPrice("256500", tossinvest.CurrencyKRW))
	assert.Equal(t, "$35.61", formatPrice("35.61", tossinvest.CurrencyUSD))
	assert.Equal(t, "1,502조 4,936억", formatMarketCap(big.NewRat(1_502_493_600_000_000, 1), tossinvest.CurrencyKRW))
	assert.Equal(t, "$12,345", formatMarketCap(big.NewRat(12_345, 1), tossinvest.CurrencyUSD))
	assert.Equal(t, "+0.00", formatSigned(0, 2))
	assert.Equal(t, "-29.24%", formatReturn(new(-29.24)))
}

func representativeSnapshot(t *testing.T) Snapshot {
	t.Helper()

	return representativeFixture(t, representativeOptions{
		symbol: testSamsungSymbol, name: testSamsungName, englishName: "Samsung Electronics",
		market: tossinvest.MarketKOSPI, currency: tossinvest.CurrencyKRW,
		priceText: "256500", price: 256_500, marketCap: big.NewRat(1_502_493_600_000_000, 1),
		trendStart: 70_000, trendStep: 650, wavePeriod: 11, waveAmplitude: 16_000,
		openAmplitude: 5_000, pricePadding: 5_000, volumeBase: 15_000_000, volumeAmplitude: 80_000_000,
	})
}

func representativeUSSnapshot(t *testing.T) Snapshot {
	t.Helper()

	return representativeFixture(t, representativeOptions{
		symbol: "IREN", name: "아이렌", englishName: "IREN Limited",
		market: tossinvest.MarketNASDAQ, currency: tossinvest.CurrencyUSD,
		priceText: "35.61", price: 35.61, marketCap: big.NewRat(12_345_678_900, 1),
		trendStart: 58, trendStep: -.065, wavePeriod: 12, waveAmplitude: 5,
		openAmplitude: 1.5, pricePadding: 1.4, volumeBase: 1_000_000, volumeAmplitude: 6_000_000,
	})
}

type representativeOptions struct {
	symbol, name, englishName                 string
	market                                    tossinvest.Market
	currency                                  tossinvest.Currency
	priceText                                 string
	price, trendStart, trendStep              float64
	wavePeriod, waveAmplitude, openAmplitude  float64
	pricePadding, volumeBase, volumeAmplitude float64
	marketCap                                 *big.Rat
}

func representativeFixture(t *testing.T, options representativeOptions) Snapshot {
	t.Helper()

	base := time.Date(2025, time.June, 1, 0, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	candles := make([]CandlePoint, minimumCandleCount)

	for index := range candles {
		trend := options.trendStart + float64(index)*options.trendStep
		wave := math.Sin(float64(index)/options.wavePeriod) * options.waveAmplitude
		closeValue := trend + wave
		openValue := closeValue - math.Sin(float64(index)/3)*options.openAmplitude

		candles[index] = CandlePoint{
			Time: base.AddDate(0, 0, index), Open: openValue,
			High: max(openValue, closeValue) + options.pricePadding, Low: min(openValue, closeValue) - options.pricePadding,
			Close: closeValue, Volume: options.volumeBase + math.Abs(math.Sin(float64(index)/8))*options.volumeAmplitude,
		}
	}

	indicators, err := calculateIndicators(candles)
	require.NoError(t, err)

	high, low, err := fiftyTwoWeekRange(candles)
	require.NoError(t, err)

	priceTime := time.Date(2026, time.August, 28, 19, 59, 59, 0, time.FixedZone("KST", 9*60*60))
	previous := candles[len(candles)-2].Close

	return Snapshot{
		Symbol: options.symbol, Name: options.name, EnglishName: options.englishName,
		Market: options.market, Currency: options.currency,
		PriceText: options.priceText, Price: options.price, PriceTimestamp: &priceTime,
		PreviousClose: previous, Change: options.price - previous, ChangePercent: (options.price/previous - 1) * 100,
		FiftyTwoWeekHigh: high, FiftyTwoWeekLow: low, Returns: calculateReturns(options.price, candles),
		MarketCapitalization: options.marketCap, MarketState: MarketStateClosed,
		Candles: candles, Indicators: indicators,
	}
}

func decodeImage(t *testing.T, encoded []byte) image.Image {
	t.Helper()

	decoded, _, err := image.Decode(bytes.NewReader(encoded))
	require.NoError(t, err)

	return decoded
}

func rgba(value charts.Color) color.RGBA {
	return color.RGBA{R: value.R, G: value.G, B: value.B, A: value.A}
}

func countColor(source image.Image, target color.RGBA) int {
	count := 0

	for y := source.Bounds().Min.Y; y < source.Bounds().Max.Y; y++ {
		for x := source.Bounds().Min.X; x < source.Bounds().Max.X; x++ {
			if color.RGBAModel.Convert(source.At(x, y)) == target {
				count++
			}
		}
	}

	return count
}

func countNonOpaque(source image.Image) int {
	count := 0

	for y := source.Bounds().Min.Y; y < source.Bounds().Max.Y; y++ {
		for x := source.Bounds().Min.X; x < source.Bounds().Max.X; x++ {
			pixel := source.At(x, y)
			if pixel == nil {
				count++

				continue
			}

			_, _, _, alpha := pixel.RGBA()
			if alpha != 0xffff {
				count++
			}
		}
	}

	return count
}

func writeContactSheet(path string, columns ...[][]byte) error {
	if len(columns) == 0 {
		return errors.New("contact sheet columns are missing")
	}

	decoded := make([][]image.Image, len(columns))
	columnWidth := 0
	totalHeight := 0

	for columnIndex, column := range columns {
		decoded[columnIndex] = make([]image.Image, len(column))

		columnHeight := 0

		for rowIndex, encoded := range column {
			item, err := png.Decode(bytes.NewReader(encoded))
			if err != nil {
				return fmt.Errorf("decode contact sheet image: %w", err)
			}

			decoded[columnIndex][rowIndex] = item
			columnWidth = max(columnWidth, item.Bounds().Dx())

			columnHeight += item.Bounds().Dy()
		}

		totalHeight = max(totalHeight, columnHeight)
	}

	canvas := image.NewRGBA(image.Rect(0, 0, columnWidth*len(columns), totalHeight))
	draw.Draw(canvas, canvas.Bounds(), &image.Uniform{C: color.RGBA{R: 8, G: 10, B: 14, A: 255}}, image.Point{}, draw.Src)

	for columnIndex, column := range decoded {
		y := 0

		for _, item := range column {
			destination := image.Rect(columnIndex*columnWidth, y, columnIndex*columnWidth+item.Bounds().Dx(), y+item.Bounds().Dy())
			draw.Draw(canvas, destination, item, item.Bounds().Min, draw.Src)

			y += item.Bounds().Dy()
		}
	}

	file, err := os.Create(path) //nolint:gosec // 테스트가 명시적으로 지정한 artifact 경로입니다.
	if err != nil {
		return fmt.Errorf("create contact sheet: %w", err)
	}

	return errors.Join(png.Encode(file, canvas), file.Close())
}
