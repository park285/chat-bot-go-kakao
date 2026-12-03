package emoticon

import (
	"bytes"
	"image"
	"image/color"
	"image/png"
	"math"
	"os"
	"path/filepath"
	"testing"
	"time"
)

func encodeOpaqueTestPNG(t *testing.T, width, height int) []byte {
	t.Helper()

	img := image.NewRGBA(image.Rect(0, 0, width, height))

	for y := range height {
		fy := float64(y)

		for x := range width {
			fx := float64(x)
			r := 128 + 100*math.Sin(fx/13.0)*math.Cos(fy/17.0) + 20*math.Sin((fx+fy)/5.0)
			g := 128 + 100*math.Cos(fx/19.0+fy/23.0) + 20*math.Cos((fx-fy)/7.0)
			b := 128 + 100*math.Sin((fx*fx+fy*fy)/1800.0)
			img.SetRGBA(x, y, color.RGBA{
				R: uint8(min(max(int(r), 0), 255)),
				G: uint8(min(max(int(g), 0), 255)),
				B: uint8(min(max(int(b), 0), 255)),
				A: 255,
			})
		}
	}

	var buf bytes.Buffer

	if err := png.Encode(&buf, img); err != nil {
		t.Fatalf("encode opaque png: %v", err)
	}

	return buf.Bytes()
}

func encodeTransparentTestPNG(t *testing.T, width, height int) []byte {
	t.Helper()

	img := image.NewNRGBA(image.Rect(0, 0, width, height))
	for y := range height {
		for x := range width {
			alpha := uint8(255)

			if (x+y)%5 == 0 {
				alpha = 0
			}

			img.SetNRGBA(x, y, color.NRGBA{
				R: uint8((x * 9) & 0xff),
				G: uint8((y * 9) & 0xff),
				B: 120,
				A: alpha,
			})
		}
	}

	var buf bytes.Buffer

	if err := png.Encode(&buf, img); err != nil {
		t.Fatalf("encode transparent png: %v", err)
	}

	return buf.Bytes()
}

func TestOptimizeImagePayloadConvertsOpaquePNGAndPreservesAlpha(t *testing.T) {
	opaqueRaw := encodeOpaqueTestPNG(t, 256, 256)
	optimized, contentType := optimizeImagePayload("image/png", opaqueRaw)

	if contentType != "image/jpeg" {
		t.Fatalf("opaque PNG contentType = %q, want image/jpeg", contentType)
	}

	if len(optimized) >= len(opaqueRaw) {
		t.Fatalf("optimized len = %d, want smaller than raw %d", len(optimized), len(opaqueRaw))
	}

	if cap(optimized) != len(optimized) {
		t.Fatalf("optimized slice must be tight: len=%d cap=%d", len(optimized), cap(optimized))
	}

	transparentRaw := encodeTransparentTestPNG(t, 128, 128)
	kept, keptType := optimizeImagePayload("image/png", transparentRaw)

	if keptType != "image/png" || !bytes.Equal(kept, transparentRaw) {
		t.Fatalf("transparent PNG must be preserved as image/png, got %q len=%d", keptType, len(kept))
	}
}

func TestStoreCacheServesFromMemoryEvictsLRUAndInvalidatesOnReload(t *testing.T) {
	baseDir := t.TempDir()
	manifest := sampleManifest()
	manifestPath := writeTestPack(t, baseDir, PackPackcon, manifest, sampleFiles())

	store := NewStore(baseDir)

	first, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어")
	if err != nil {
		t.Fatalf("first Select error = %v", err)
	}

	entries, cachedBytes := store.CacheStats()
	if entries != 1 || cachedBytes != int64(len(first.Data)) {
		t.Fatalf("cache stats after first select = (%d, %d), want (1, %d)", entries, cachedBytes, len(first.Data))
	}

	imgPath := filepath.Join(baseDir, PackPackcon, "images", "004.jpg")
	if removeErr := os.Remove(imgPath); removeErr != nil {
		t.Fatalf("remove backing image: %v", removeErr)
	}

	cachedHit, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어")
	if err != nil {
		t.Fatalf("expected cache hit after backing file removal, got error = %v", err)
	}

	if !bytes.Equal(cachedHit.Data, first.Data) {
		t.Fatal("cached image bytes mismatch")
	}

	cachedHit.Data[0] ^= 0xff

	secondHit, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어")
	if err != nil {
		t.Fatalf("second cache hit error = %v", err)
	}

	if !bytes.Equal(secondHit.Data, first.Data) {
		t.Fatal("caller mutation leaked into cache entry")
	}

	if writeErr := os.WriteFile(imgPath, sampleFiles()["images/004.jpg"], 0o600); writeErr != nil {
		t.Fatalf("restore backing image: %v", writeErr)
	}

	future := time.Now().Add(2 * time.Second)
	if chErr := os.Chtimes(manifestPath, future, future); chErr != nil {
		t.Fatalf("touch manifest: %v", chErr)
	}

	if _, err := store.Catalog(t.Context(), PackPackcon); err != nil {
		t.Fatalf("reload Catalog error = %v", err)
	}

	if entriesAfterReload, bytesAfterReload := store.CacheStats(); entriesAfterReload != 0 || bytesAfterReload != 0 {
		t.Fatalf("cache should evict on reload, got (%d, %d)", entriesAfterReload, bytesAfterReload)
	}
}

func TestStoreWarmPackRespectsBudgetAndSkipsMissingPack(t *testing.T) {
	emptyStore := NewStore(t.TempDir())
	if warmed, err := emptyStore.WarmPack(t.Context(), PackPackcon); err != nil || warmed != 0 {
		t.Fatalf("WarmPack missing pack = (%d, %v), want (0, nil)", warmed, err)
	}

	baseDir := t.TempDir()
	writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir)

	warmed, err := store.WarmPack(t.Context(), PackPackcon)
	if err != nil {
		t.Fatalf("WarmPack error = %v", err)
	}

	if warmed != 4 {
		t.Fatalf("warmed = %d, want 4", warmed)
	}

	entries, _ := store.CacheStats()
	if entries != 4 {
		t.Fatalf("cache entries = %d, want 4", entries)
	}

	tinyBudget := int64(len(minimalJPEGBytes) + 3)
	tinyStore := NewStoreWithCacheLimit(baseDir, tinyBudget)

	tinyWarmed, err := tinyStore.WarmPack(t.Context(), PackPackcon)
	if err != nil {
		t.Fatalf("tiny WarmPack error = %v", err)
	}

	tinyEntries, tinyBytes := tinyStore.CacheStats()
	if tinyWarmed != 1 || tinyEntries != 1 || tinyBytes > tinyBudget {
		t.Fatalf("tiny cache should stop after first fitting entry: warmed=%d entries=%d bytes=%d limit=%d", tinyWarmed, tinyEntries, tinyBytes, tinyBudget)
	}
}

func BenchmarkStoreSelectCached(b *testing.B) {
	baseDir := b.TempDir()
	writeTestPack(b, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir)
	if _, err := store.WarmPack(b.Context(), PackPackcon); err != nil {
		b.Fatalf("WarmPack error = %v", err)
	}

	b.ResetTimer()

	for b.Loop() {
		if _, err := store.Select(b.Context(), PackPackcon, "bench-room", "죽어"); err != nil {
			b.Fatalf("Select error = %v", err)
		}
	}
}
