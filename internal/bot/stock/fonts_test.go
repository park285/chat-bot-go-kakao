package stock

import (
	"bytes"
	"image"
	_ "image/png"
	"strings"
	"testing"

	"github.com/go-analyze/charts"
	"github.com/golang/freetype/truetype"
)

func TestEmbeddedFontsSupportCardGlyphs(t *testing.T) {
	t.Parallel()

	fonts, err := loadFonts()
	if err != nil {
		t.Fatalf("loadFonts() error = %v", err)
	}

	const required = "삼성전자 아이렌 요약 지표 장 종료 가격 거래량 원 달러 주 최고 최저 년 일봉 시가총액 데이터 부족 … ₩$%+-.,:()0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"

	for _, test := range []struct {
		name string
		font *truetype.Font
	}{
		{name: "regular", font: fonts.regular},
		{name: "semibold", font: fonts.semibold},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			for _, r := range required {
				if strings.ContainsRune(" \t\n", r) {
					continue
				}

				if test.font.Index(r) == 0 {
					t.Errorf("font is missing glyph %q (U+%04X)", r, r)
				}
			}
		})
	}
}

func TestEmbeddedFontCandlestickPNG(t *testing.T) {
	t.Parallel()

	fonts, err := loadFonts()
	if err != nil {
		t.Fatalf("loadFonts() error = %v", err)
	}

	option := charts.NewCandlestickOptionWithData([]charts.OHLCData{
		{Open: 100, High: 112, Low: 97, Close: 108},
		{Open: 108, High: 111, Low: 101, Close: 103},
		{Open: 103, High: 116, Low: 102, Close: 114},
	})

	option.Title = charts.TitleOption{
		Text: "일봉 · 삼성전자",
		FontStyle: charts.FontStyle{
			Font:     fonts.semibold,
			FontSize: 20,
		},
	}
	option.XAxis.Labels = []string{"월", "화", "수"}

	painter := charts.NewPainter(charts.PainterOptions{
		OutputFormat: charts.ChartOutputPNG,
		Width:        600,
		Height:       400,
		Font:         fonts.regular,
	})

	if chartErr := painter.CandlestickChart(option); chartErr != nil {
		t.Fatalf("CandlestickChart() error = %v", chartErr)
	}

	pngData, err := painter.Bytes()
	if err != nil {
		t.Fatalf("Bytes() error = %v", err)
	}

	config, format, err := image.DecodeConfig(bytes.NewReader(pngData))
	if err != nil {
		t.Fatalf("DecodeConfig() error = %v", err)
	}

	if format != "png" {
		t.Fatalf("format = %q, want png", format)
	}

	if config.Width != 600 || config.Height != 400 {
		t.Fatalf("dimensions = %dx%d, want 600x400", config.Width, config.Height)
	}
}
