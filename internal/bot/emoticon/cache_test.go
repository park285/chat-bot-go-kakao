package emoticon

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"image"
	"image/color"
	"image/png"
	"math"
	"os"
	"path/filepath"
	"sync"
	"testing"
	"time"
)

const testImage004 = "images/004.jpg"

func encodeOpaqueTestPNG(tb testing.TB, width, height int) []byte {
	tb.Helper()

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
		tb.Fatalf("encode opaque png: %v", err)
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

	if writeErr := os.WriteFile(imgPath, sampleFiles()[testImage004], 0o600); writeErr != nil {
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

type recordingObserver struct {
	mu          sync.Mutex
	lookups     map[string]int
	evictions   map[string]int
	outcomes    map[string]int
	lastEntries int
	lastBytes   int64
}

func newRecordingObserver() *recordingObserver {
	return &recordingObserver{
		lookups:   make(map[string]int),
		evictions: make(map[string]int),
		outcomes:  make(map[string]int),
	}
}

func (o *recordingObserver) ObserveEmoticonCacheLookup(path, result string) {
	o.mu.Lock()

	o.lookups[path+":"+result]++
	o.mu.Unlock()
}

func (o *recordingObserver) ObserveEmoticonCacheEviction(reason string) {
	o.mu.Lock()

	o.evictions[reason]++
	o.mu.Unlock()
}

func (o *recordingObserver) ObserveEmoticonCacheState(entries int, totalBytes int64) {
	o.mu.Lock()

	o.lastEntries = entries
	o.lastBytes = totalBytes
	o.mu.Unlock()
}

func (o *recordingObserver) ObserveEmoticonLoadDuration(path, outcome string, _ time.Duration) {
	o.mu.Lock()

	o.outcomes[path+":"+outcome]++
	o.mu.Unlock()
}

func TestImageCacheEntryCountAndByteLimitsAndLRUOrder(t *testing.T) {
	t.Parallel()

	obs := newRecordingObserver()
	cache := newImageCache(250, 2, obs)
	keyA := imageCacheKey{pack: "p", generation: 1, relFile: "a"}
	keyB := imageCacheKey{pack: "p", generation: 1, relFile: "b"}
	keyC := imageCacheKey{pack: "p", generation: 1, relFile: "c"}
	keyD := imageCacheKey{pack: "p", generation: 1, relFile: "d"}

	if !cache.put(keyA, bytes.Repeat([]byte{'A'}, 80), "image/jpeg") {
		t.Fatal("expected put a to succeed")
	}

	if !cache.put(keyB, bytes.Repeat([]byte{'B'}, 80), "image/jpeg") {
		t.Fatal("expected put b to succeed")
	}

	if !cache.has(keyA, cachePathPrewarm) {
		t.Fatal("expected a to be cached and promoted to MRU")
	}

	if !cache.put(keyC, bytes.Repeat([]byte{'C'}, 80), "image/jpeg") {
		t.Fatal("expected put c to evict LRU b")
	}

	if cache.has(keyB, cachePathPrewarm) {
		t.Fatal("expected b to be evicted")
	}

	if _, _, ok := cache.get(keyA, cachePathRequest); !ok {
		t.Fatal("expected a to remain cached")
	}

	if _, _, ok := cache.get(keyC, cachePathRequest); !ok {
		t.Fatal("expected c to remain cached")
	}

	if !cache.put(keyD, bytes.Repeat([]byte{'D'}, 200), "image/jpeg") {
		t.Fatal("expected put d to evict both a and c by byte limit")
	}

	assertImageCacheLimitsStats(t, cache, obs)
}

func assertImageCacheLimitsStats(t *testing.T, cache *imageCache, obs *recordingObserver) {
	t.Helper()

	snap := cache.snapshot()
	if snap.Entries != 1 || snap.Bytes != 200 {
		t.Fatalf("snapshot = %+v, want entries=1 bytes=200", snap)
	}

	if snap.EvictionsCount != 1 || snap.EvictionsBytes != 2 {
		t.Fatalf("evictions = (count=%d, bytes=%d), want (1, 2)", snap.EvictionsCount, snap.EvictionsBytes)
	}

	if snap.HitRatio() <= 0 {
		t.Fatalf("HitRatio = %v, want > 0", snap.HitRatio())
	}

	obs.mu.Lock()
	defer obs.mu.Unlock()

	if obs.evictions[cacheEvictionCount] != 1 || obs.evictions[cacheEvictionBytes] != 2 {
		t.Fatalf("observer evictions = %v, want count=1 bytes=2", obs.evictions)
	}

	if obs.lastEntries != 1 || obs.lastBytes != 200 {
		t.Fatalf("observer state = (%d, %d), want (1, 200)", obs.lastEntries, obs.lastBytes)
	}
}

func TestStoreWarmPackContinuesPastOversizedFile(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	manifest := Manifest{
		Version: 1,
		Pack:    PackPackcon,
		Command: "팩콘",
		Categories: []CategorySpec{
			{Name: "기본"},
		},
		Items: []ItemSpec{
			{Key: "큰거", Category: "기본", File: "images/big.jpg"},
			{Key: "작은거", Category: "기본", File: "images/small.jpg"},
		},
	}
	files := map[string][]byte{
		"images/big.jpg":   append(append([]byte{}, minimalJPEGBytes...), bytes.Repeat([]byte{1}, 500)...),
		"images/small.jpg": append(append([]byte{}, minimalJPEGBytes...), 2),
	}
	writeTestPack(t, baseDir, PackPackcon, manifest, files)

	store := NewStore(baseDir, WithCacheMaxBytes(128))

	warmed, err := store.WarmPack(t.Context(), PackPackcon)
	if err != nil {
		t.Fatalf("WarmPack error = %v", err)
	}

	if warmed != 1 {
		t.Fatalf("warmed = %d, want 1 (skip oversized first item and warm smaller second)", warmed)
	}

	entries, totalBytes := store.CacheStats()
	if entries != 1 || totalBytes != int64(len(files["images/small.jpg"])) {
		t.Fatalf("cache stats = (%d, %d), want (1, %d)", entries, totalBytes, len(files["images/small.jpg"]))
	}
}

func TestStoreObserverSeparatesRequestAndPrewarmPaths(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	obs := newRecordingObserver()
	store := NewStore(baseDir, WithCacheObserver(obs))

	if warmed, err := store.WarmPack(t.Context(), PackPackcon); err != nil || warmed != 4 {
		t.Fatalf("cold WarmPack = (%d, %v), want (4, nil)", warmed, err)
	}

	if warmed, err := store.WarmPack(t.Context(), PackPackcon); err != nil || warmed != 4 {
		t.Fatalf("warm WarmPack = (%d, %v), want (4, nil)", warmed, err)
	}

	if _, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어"); err != nil {
		t.Fatalf("warm Select error = %v", err)
	}

	obs.mu.Lock()
	defer obs.mu.Unlock()

	if obs.lookups["prewarm:miss"] != 4 || obs.lookups["prewarm:hit"] != 4 {
		t.Fatalf("prewarm lookups = %v, want miss=4 hit=4", obs.lookups)
	}

	if obs.lookups["request:hit"] != 1 || obs.lookups["request:miss"] != 0 {
		t.Fatalf("request lookups = %v, want hit=1 miss=0", obs.lookups)
	}

	if obs.outcomes["prewarm:loaded"] != 4 || obs.outcomes["prewarm:hit"] != 4 || obs.outcomes["request:hit"] != 1 {
		t.Fatalf("outcomes = %v", obs.outcomes)
	}
}

func TestStoreStatCheckIntervalSkipsStatUntilTTLAndReloadsAfter(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	manifestPath := writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	now := time.Date(2026, time.December, 4, 9, 0, 0, 0, time.UTC)
	store := NewStore(baseDir, WithStatCheckInterval(5*time.Second), withClock(func() time.Time { return now }))

	if _, err := store.Select(t.Context(), PackPackcon, "room-1", "신규"); !errors.Is(err, ErrNotFound) {
		t.Fatalf("initial Select(신규) error = %v, want ErrNotFound", err)
	}

	updated := sampleManifest()

	updated.Items = append(updated.Items, ItemSpec{Key: "신규", Category: "협박", File: testImage004})

	raw, err := jsonv2.Marshal(updated)
	if err != nil {
		t.Fatalf("marshal updated manifest: %v", err)
	}

	if writeErr := os.WriteFile(manifestPath, raw, 0o600); writeErr != nil {
		t.Fatalf("write updated manifest: %v", writeErr)
	}

	future := time.Now().Add(2 * time.Second)
	if chErr := os.Chtimes(manifestPath, future, future); chErr != nil {
		t.Fatalf("chtimes manifest: %v", chErr)
	}

	now = now.Add(2 * time.Second)

	if _, selectErr := store.Select(t.Context(), PackPackcon, "room-1", "신규"); !errors.Is(selectErr, ErrNotFound) {
		t.Fatalf("within stat TTL Select(신규) error = %v, want cached ErrNotFound", selectErr)
	}

	now = now.Add(4 * time.Second)

	got, err := store.Select(t.Context(), PackPackcon, "room-1", "신규")
	if err != nil || got.Key != "신규" {
		t.Fatalf("after stat TTL Select(신규) = (%+v, %v), want key 신규", got, err)
	}
}

func TestStoreInflightWaitRespectsContextCancel(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir)

	loaded, err := store.loadPack(PackPackcon)
	if err != nil {
		t.Fatalf("loadPack error = %v", err)
	}

	relFile := testImage004
	callKey := imageCacheKey{pack: PackPackcon, generation: loaded.generation, relFile: relFile}
	blocked := &imageLoadCall{done: make(chan struct{})}

	store.inflightMu.Lock()

	store.inflight[callKey] = blocked
	store.inflightMu.Unlock()

	defer func() {
		store.inflightMu.Lock()
		delete(store.inflight, callKey)
		store.inflightMu.Unlock()
		close(blocked.done)
	}()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, _, _, waitErr := store.loadImageWithPolicy(ctx, loaded, relFile, cachePathRequest, true, nil)
	if !errors.Is(waitErr, context.Canceled) {
		t.Fatalf("loadImageWithPolicy error = %v, want context.Canceled", waitErr)
	}
}

func TestStoreNormalizesWhitespacePackNameForCache(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir)
	paddedPack := "  " + PackPackcon + "  "

	warmed, err := store.WarmPack(t.Context(), paddedPack)
	if err != nil || warmed != 4 {
		t.Fatalf("WarmPack(%q) = (%d, %v), want (4, nil)", paddedPack, warmed, err)
	}

	prepared, err := store.Prepare(t.Context(), paddedPack, "죽어")
	if err != nil || prepared.Command() != "팩콘" {
		t.Fatalf("Prepare(%q) = (%q, %v), want (팩콘, nil)", paddedPack, prepared.Command(), err)
	}

	selected, err := store.SelectPrepared(t.Context(), prepared, "room-1")
	if err != nil || selected.Pack != PackPackcon {
		t.Fatalf("SelectPrepared = (%+v, %v), want Pack=%q", selected, err, PackPackcon)
	}

	catalog, err := store.Catalog(t.Context(), paddedPack)
	if err != nil || catalog.Pack != PackPackcon {
		t.Fatalf("Catalog(%q) = (%+v, %v), want Pack=%q", paddedPack, catalog, err, PackPackcon)
	}

	snap := store.CacheStatsSnapshot()
	if snap.Entries != 4 || snap.Hits < 1 {
		t.Fatalf("cache snapshot = %+v, want entries=4 hits>=1", snap)
	}
}

func TestStoreMaxEntriesOptionAndNilReceiverSelectPrepared(t *testing.T) {
	t.Parallel()

	var nilStore *Store

	if _, err := nilStore.SelectPrepared(t.Context(), PreparedSelection{}, "room-1"); err == nil {
		t.Fatal("expected nil Store.SelectPrepared to return error")
	}

	baseDir := t.TempDir()
	writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir, WithCacheMaxEntries(2))

	for _, key := range []string{"vb", "죽어", "썰스"} {
		prepared, err := store.Prepare(t.Context(), PackPackcon, key)
		if err != nil {
			t.Fatalf("Prepare(%q) error = %v", key, err)
		}

		if _, err := store.SelectPrepared(t.Context(), prepared, "room-1"); err != nil {
			t.Fatalf("SelectPrepared(%q) error = %v", key, err)
		}
	}

	snap := store.CacheStatsSnapshot()
	if snap.Entries != 2 || snap.EvictionsCount != 1 {
		t.Fatalf("store snapshot = %+v, want entries=2 evictionsCount=1", snap)
	}
}

func TestStoreConcurrentReloadAndDeleteDoesNotResurrect(t *testing.T) {
	t.Parallel()

	baseDir := t.TempDir()
	manifestPath := writeTestPack(t, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir)

	if _, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어"); err != nil {
		t.Fatalf("initial Select error = %v", err)
	}

	var wg sync.WaitGroup

	errCh := make(chan error, 8)

	for i := range 4 {
		wg.Go(func() {
			for step := range 25 {
				if _, selectErr := store.Select(t.Context(), PackPackcon, "room-1", "죽어"); selectErr != nil {
					errCh <- selectErr

					return
				}

				if i == 0 {
					future := time.Now().Add(time.Duration(step+2) * time.Second)
					if chErr := os.Chtimes(manifestPath, future, future); chErr != nil {
						errCh <- chErr

						return
					}
				}
			}
		})
	}

	wg.Wait()
	close(errCh)

	for runErr := range errCh {
		t.Fatalf("concurrent reload failed: %v", runErr)
	}

	if err := os.Remove(manifestPath); err != nil {
		t.Fatalf("remove manifest: %v", err)
	}

	if _, err := store.Select(t.Context(), PackPackcon, "room-1", "죽어"); !errors.Is(err, ErrPackNotFound) {
		t.Fatalf("Select after manifest removal = %v, want ErrPackNotFound", err)
	}

	if entries, totalBytes := store.CacheStats(); entries != 0 || totalBytes != 0 {
		t.Fatalf("cache after manifest removal = (%d, %d), want (0, 0)", entries, totalBytes)
	}
}

func BenchmarkStoreSelectCachedWithStatTTL(b *testing.B) {
	baseDir := b.TempDir()
	writeTestPack(b, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir, WithStatCheckInterval(DefaultStatCheckInterval))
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

func BenchmarkStorePrepareAndSelectPrepared(b *testing.B) {
	baseDir := b.TempDir()
	writeTestPack(b, baseDir, PackPackcon, sampleManifest(), sampleFiles())

	store := NewStore(baseDir, WithStatCheckInterval(DefaultStatCheckInterval))
	if _, err := store.WarmPack(b.Context(), PackPackcon); err != nil {
		b.Fatalf("WarmPack error = %v", err)
	}

	b.ResetTimer()

	for b.Loop() {
		prepared, err := store.Prepare(b.Context(), PackPackcon, "썰스")
		if err != nil {
			b.Fatalf("Prepare error = %v", err)
		}

		if _, err := store.SelectPrepared(b.Context(), prepared, "bench-room"); err != nil {
			b.Fatalf("SelectPrepared error = %v", err)
		}
	}
}

func BenchmarkOptimizeImagePayloadOpaquePNG(b *testing.B) {
	raw := encodeOpaqueTestPNG(b, 256, 256)

	b.ResetTimer()

	for b.Loop() {
		optimized, contentType := optimizeImagePayload("image/png", raw)
		if contentType != "image/jpeg" || len(optimized) == 0 {
			b.Fatalf("unexpected optimize result: %q len=%d", contentType, len(optimized))
		}
	}
}

func BenchmarkImageCacheLRU(b *testing.B) {
	cache := newImageCache(DefaultMaxCacheBytes, DefaultMaxCacheEntries, nil)
	payload := bytes.Repeat([]byte{'X'}, 1024)
	keys := make([]imageCacheKey, 64)

	for i := range keys {
		keys[i] = imageCacheKey{
			pack:       PackPackcon,
			generation: 1,
			relFile:    filepath.Join("images", string(rune('a'+(i%26)))+string(rune('0'+(i/26)))+".jpg"),
		}
		cache.put(keys[i], payload, "image/jpeg")
	}

	idx := 0

	b.ResetTimer()

	for b.Loop() {
		key := keys[idx%len(keys)]
		idx++

		if _, _, ok := cache.get(key, cachePathRequest); !ok {
			b.Fatalf("missing key %+v", key)
		}
	}
}
