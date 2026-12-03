package emoticon

import (
	"bytes"
	"image"
	"image/jpeg"
	"image/png"
	"slices"
)

const (
	optimizedJPEGQuality        = 88
	minOptimizationSavingsRatio = 9
	optimizationRatioDenom      = 10
	maxOptimizeDimension        = 4096
	maxOptimizePixels           = 8 << 20
)

func optimizeImagePayload(contentType string, raw []byte) ([]byte, string) {
	if contentType != "image/png" || len(raw) == 0 {
		return raw, contentType
	}

	cfg, err := png.DecodeConfig(bytes.NewReader(raw))
	if err != nil || cfg.Width <= 0 || cfg.Height <= 0 {
		return raw, contentType
	}

	if cfg.Width > maxOptimizeDimension || cfg.Height > maxOptimizeDimension || int64(cfg.Width)*int64(cfg.Height) > maxOptimizePixels {
		return raw, contentType
	}

	img, err := png.Decode(bytes.NewReader(raw))
	if err != nil {
		return raw, contentType
	}

	if !isOpaqueImage(img) {
		return raw, contentType
	}

	var buf bytes.Buffer

	if err := jpeg.Encode(&buf, img, &jpeg.Options{Quality: optimizedJPEGQuality}); err != nil {
		return raw, contentType
	}

	encoded := buf.Bytes()
	if len(encoded) == 0 || len(encoded)*optimizationRatioDenom >= len(raw)*minOptimizationSavingsRatio {
		return raw, contentType
	}

	return slices.Clip(bytes.Clone(encoded)), "image/jpeg"
}

type opaqueChecker interface {
	Opaque() bool
}

func isOpaqueImage(img image.Image) bool {
	if checker, ok := img.(opaqueChecker); ok {
		return checker.Opaque()
	}

	bounds := img.Bounds()
	for y := bounds.Min.Y; y < bounds.Max.Y; y++ {
		for x := bounds.Min.X; x < bounds.Max.X; x++ {
			c := img.At(x, y)
			if c == nil {
				return false
			}

			_, _, _, alpha := c.RGBA()
			if alpha != 0xffff {
				return false
			}
		}
	}

	return true
}
