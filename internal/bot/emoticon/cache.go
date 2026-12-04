package emoticon

import (
	"sync"
	"time"
)

const (
	DefaultMaxCacheBytes   int64 = 32 << 20
	DefaultMaxCacheEntries       = 512

	cachePathRequest = "request"
	cachePathPrewarm = "prewarm"

	cacheResultHit  = "hit"
	cacheResultMiss = "miss"

	cacheEvictionCount = "count"
	cacheEvictionBytes = "bytes"

	loadOutcomeHit       = "hit"
	loadOutcomeLoaded    = "loaded"
	loadOutcomeCoalesced = "coalesced"
	loadOutcomeError     = "error"
)

type CacheObserver interface {
	ObserveEmoticonCacheLookup(path, result string)
	ObserveEmoticonCacheEviction(reason string)
	ObserveEmoticonCacheState(entries int, totalBytes int64)
	ObserveEmoticonLoadDuration(path, outcome string, d time.Duration)
}

type CacheStatsSnapshot struct {
	Hits           uint64
	Misses         uint64
	EvictionsCount uint64
	EvictionsBytes uint64
	Entries        int
	Bytes          int64
}

func (s CacheStatsSnapshot) HitRatio() float64 {
	total := s.Hits + s.Misses
	if total == 0 {
		return 0
	}

	return float64(s.Hits) / float64(total)
}

type imageCacheKey struct {
	pack       string
	generation uint64
	relFile    string
}

type cachedImage struct {
	key         imageCacheKey
	data        []byte
	contentType string
	size        int64
	prev        *cachedImage
	next        *cachedImage
}

type imageCache struct {
	maxBytes   int64
	maxEntries int
	observer   CacheObserver

	mu             sync.Mutex
	curSize        int64
	head           *cachedImage
	tail           *cachedImage
	entries        map[imageCacheKey]*cachedImage
	byPack         map[string]map[imageCacheKey]struct{}
	hits           uint64
	misses         uint64
	evictionsCount uint64
	evictionsBytes uint64
}

func newImageCache(maxBytes int64, maxEntries int, observer CacheObserver) *imageCache {
	if maxBytes <= 0 {
		maxBytes = DefaultMaxCacheBytes
	}

	if maxEntries <= 0 {
		maxEntries = DefaultMaxCacheEntries
	}

	return &imageCache{
		maxBytes:   maxBytes,
		maxEntries: maxEntries,
		observer:   observer,
		entries:    make(map[imageCacheKey]*cachedImage),
		byPack:     make(map[string]map[imageCacheKey]struct{}),
	}
}

func (c *imageCache) has(key imageCacheKey, path string) bool {
	if c == nil {
		return false
	}

	c.mu.Lock()

	item, ok := c.entries[key]
	if !ok {
		c.misses++
		c.mu.Unlock()
		c.recordLookup(path, cacheResultMiss)

		return false
	}

	c.moveToFront(item)

	c.hits++
	c.mu.Unlock()
	c.recordLookup(path, cacheResultHit)

	return true
}

func (c *imageCache) get(key imageCacheKey, path string) ([]byte, string, bool) {
	return c.getMode(key, true, path)
}

func (c *imageCache) getQuiet(key imageCacheKey) ([]byte, string, bool) {
	return c.getMode(key, false, "")
}

func (c *imageCache) getMode(key imageCacheKey, track bool, path string) ([]byte, string, bool) {
	if c == nil {
		return nil, "", false
	}

	c.mu.Lock()

	item, ok := c.entries[key]
	if !ok {
		if track {
			c.misses++
		}

		c.mu.Unlock()

		if track {
			c.recordLookup(path, cacheResultMiss)
		}

		return nil, "", false
	}

	c.moveToFront(item)

	data := item.data
	contentType := item.contentType

	if track {
		c.hits++
	}

	c.mu.Unlock()

	if track {
		c.recordLookup(path, cacheResultHit)
	}

	return data, contentType, true
}

func (c *imageCache) put(key imageCacheKey, data []byte, contentType string) bool {
	return c.store(key, data, contentType, true)
}

func (c *imageCache) putIfFits(key imageCacheKey, data []byte, contentType string) bool {
	return c.store(key, data, contentType, false)
}

func (c *imageCache) store(key imageCacheKey, data []byte, contentType string, allowEvict bool) bool {
	if c == nil || len(data) == 0 || c.maxEntries <= 0 {
		return false
	}

	size := int64(len(data))
	if size > c.maxBytes {
		return false
	}

	var (
		evictedBytes int
		evictedCount int
	)

	c.mu.Lock()

	hadExisting := false

	if existing, ok := c.entries[key]; ok {
		c.removeEntryLocked(existing)

		hadExisting = true
	}

	if allowEvict {
		evictedBytes, evictedCount = c.evictForLocked(size)
	}

	if c.curSize+size > c.maxBytes || len(c.entries) >= c.maxEntries {
		if hadExisting || evictedBytes > 0 || evictedCount > 0 {
			c.recordState(len(c.entries), c.curSize)
		}

		c.mu.Unlock()
		c.recordEvictions(evictedBytes, evictedCount)

		return false
	}

	item := &cachedImage{
		key:         key,
		data:        data,
		contentType: contentType,
		size:        size,
	}

	c.pushFront(item)

	c.entries[key] = item

	c.curSize += size

	packKeys, ok := c.byPack[key.pack]
	if !ok {
		packKeys = make(map[imageCacheKey]struct{})
		c.byPack[key.pack] = packKeys
	}

	packKeys[key] = struct{}{}

	c.recordState(len(c.entries), c.curSize)
	c.mu.Unlock()

	c.recordEvictions(evictedBytes, evictedCount)

	return true
}

func (c *imageCache) evictForLocked(incomingBytes int64) (evictedBytes, evictedCount int) {
	for c.tail != nil {
		overBytes := c.curSize+incomingBytes > c.maxBytes
		overCount := len(c.entries) >= c.maxEntries

		if !overBytes && !overCount {
			break
		}

		c.removeEntryLocked(c.tail)

		if overBytes {
			c.evictionsBytes++

			evictedBytes++
		} else {
			c.evictionsCount++

			evictedCount++
		}
	}

	return evictedBytes, evictedCount
}

func (c *imageCache) evictPack(pack string) {
	if c == nil {
		return
	}

	c.mu.Lock()

	packKeys, ok := c.byPack[pack]
	if !ok {
		c.mu.Unlock()

		return
	}

	for key := range packKeys {
		if item, exists := c.entries[key]; exists {
			c.removeEntryLocked(item)
		}
	}

	delete(c.byPack, pack)
	c.recordState(len(c.entries), c.curSize)
	c.mu.Unlock()
}

func (c *imageCache) isFull() bool {
	if c == nil {
		return true
	}

	c.mu.Lock()
	defer c.mu.Unlock()

	return c.curSize >= c.maxBytes || len(c.entries) >= c.maxEntries
}

func (c *imageCache) stats() (entries int, bytes int64) {
	if c == nil {
		return 0, 0
	}

	c.mu.Lock()
	defer c.mu.Unlock()

	return len(c.entries), c.curSize
}

func (c *imageCache) snapshot() CacheStatsSnapshot {
	if c == nil {
		return CacheStatsSnapshot{}
	}

	c.mu.Lock()
	defer c.mu.Unlock()

	return CacheStatsSnapshot{
		Hits:           c.hits,
		Misses:         c.misses,
		EvictionsCount: c.evictionsCount,
		EvictionsBytes: c.evictionsBytes,
		Entries:        len(c.entries),
		Bytes:          c.curSize,
	}
}

func (c *imageCache) pushFront(item *cachedImage) {
	item.prev = nil
	item.next = c.head

	if c.head != nil {
		c.head.prev = item
	} else {
		c.tail = item
	}

	c.head = item
}

func (c *imageCache) moveToFront(item *cachedImage) {
	if item == c.head {
		return
	}

	c.unlink(item)
	c.pushFront(item)
}

func (c *imageCache) unlink(item *cachedImage) {
	if item.prev != nil {
		item.prev.next = item.next
	} else {
		c.head = item.next
	}

	if item.next != nil {
		item.next.prev = item.prev
	} else {
		c.tail = item.prev
	}

	item.prev = nil
	item.next = nil
}

func (c *imageCache) removeEntryLocked(item *cachedImage) {
	c.unlink(item)
	delete(c.entries, item.key)

	c.curSize -= item.size

	if packKeys, exists := c.byPack[item.key.pack]; exists {
		delete(packKeys, item.key)

		if len(packKeys) == 0 {
			delete(c.byPack, item.key.pack)
		}
	}
}

func (c *imageCache) recordLookup(path, result string) {
	if c == nil || c.observer == nil {
		return
	}

	if path == "" {
		path = cachePathRequest
	}

	c.observer.ObserveEmoticonCacheLookup(path, result)
}

func (c *imageCache) recordEvictions(evictedBytes, evictedCount int) {
	if c == nil || c.observer == nil {
		return
	}

	for range evictedBytes {
		c.observer.ObserveEmoticonCacheEviction(cacheEvictionBytes)
	}

	for range evictedCount {
		c.observer.ObserveEmoticonCacheEviction(cacheEvictionCount)
	}
}

func (c *imageCache) recordState(entries int, totalBytes int64) {
	if c == nil || c.observer == nil {
		return
	}

	c.observer.ObserveEmoticonCacheState(entries, totalBytes)
}
