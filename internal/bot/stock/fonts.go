package stock

import (
	_ "embed"
	"errors"
	"fmt"
	"sync"

	"github.com/go-analyze/charts"
	"github.com/golang/freetype/truetype"
)

const (
	regularFontFamily  = "chatbotgo-pretendard-regular"
	semiboldFontFamily = "chatbotgo-pretendard-semibold"
)

//go:embed assets/fonts/Pretendard-Regular.ttf
var regularFontData []byte

//go:embed assets/fonts/Pretendard-SemiBold.ttf
var semiboldFontData []byte

type fontSet struct {
	regular  *truetype.Font
	semibold *truetype.Font
}

var loadFonts = sync.OnceValues(func() (fontSet, error) {
	if err := charts.InstallFont(regularFontFamily, regularFontData); err != nil {
		return fontSet{}, fmt.Errorf("install regular Pretendard font: %w", err)
	}

	if err := charts.InstallFont(semiboldFontFamily, semiboldFontData); err != nil {
		return fontSet{}, fmt.Errorf("install semibold Pretendard font: %w", err)
	}

	fonts := fontSet{
		regular:  charts.GetFont(regularFontFamily),
		semibold: charts.GetFont(semiboldFontFamily),
	}
	if fonts.regular == nil || fonts.semibold == nil {
		return fontSet{}, errors.New("installed Pretendard font is unavailable")
	}

	return fonts, nil
})
