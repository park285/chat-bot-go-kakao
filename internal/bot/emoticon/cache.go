package emoticon

import (
	"container/list"
	"sync"
)

const DefaultMaxCacheBytes int64 = 32 << 20

type cachedImage struct {
	pack        string
	key         string
	data        []byte
	contentType string
	size        int64
}

type imageCache struct {
	maxBytes int64

	mu      sync.Mutex
	curSize int64
	order   *list.List
	entries map[string]*list.Element
	byPack  map[string]map[string]struct{}
}

func newImageCache(maxBytes int64) *imageCache {
	if maxBytes <= 0 {
		maxBytes = DefaultMaxCacheBytes
	}

	return &imageCache{
		maxBytes: maxBytes,
		order:    list.New(),
		entries:  make(map[string]*list.Element),
		byPack:   make(map[string]map[string]struct{}),
	}
}

func imageCacheKey(pack, relFile string) string {
	return pack + "\x00" + relFile
}

func (c *imageCache) get(pack, relFile string) ([]byte, string, bool) {
	if c == nil {
		return nil, "", false
	}

	key := imageCacheKey(pack, relFile)

	c.mu.Lock()
	defer c.mu.Unlock()

	elem, ok := c.entries[key]
	if !ok {
		return nil, "", false
	}

	c.order.MoveToFront(elem)

	item, ok := elem.Value.(*cachedImage)
	if !ok || item == nil {
		return nil, "", false
	}

	return item.data, item.contentType, true
}

func (c *imageCache) put(pack, relFile string, data []byte, contentType string) bool {
	return c.store(pack, relFile, data, contentType, true)
}

func (c *imageCache) putIfFits(pack, relFile string, data []byte, contentType string) bool {
	return c.store(pack, relFile, data, contentType, false)
}

func (c *imageCache) store(pack, relFile string, data []byte, contentType string, allowEvict bool) bool {
	if c == nil || len(data) == 0 {
		return false
	}

	size := int64(len(data))
	if size > c.maxBytes {
		return false
	}

	key := imageCacheKey(pack, relFile)

	c.mu.Lock()
	defer c.mu.Unlock()

	if existing, ok := c.entries[key]; ok {
		c.removeElementLocked(existing)
	}

	if allowEvict {
		for c.curSize+size > c.maxBytes {
			oldest := c.order.Back()
			if oldest == nil {
				break
			}

			c.removeElementLocked(oldest)
		}
	}

	if c.curSize+size > c.maxBytes {
		return false
	}

	item := &cachedImage{
		pack:        pack,
		key:         key,
		data:        data,
		contentType: contentType,
		size:        size,
	}

	elem := c.order.PushFront(item)

	c.entries[key] = elem

	c.curSize += size

	packKeys, ok := c.byPack[pack]
	if !ok {
		packKeys = make(map[string]struct{})
		c.byPack[pack] = packKeys
	}

	packKeys[key] = struct{}{}

	return true
}

func (c *imageCache) evictPack(pack string) {
	if c == nil {
		return
	}

	c.mu.Lock()
	defer c.mu.Unlock()

	packKeys, ok := c.byPack[pack]
	if !ok {
		return
	}

	for key := range packKeys {
		if elem, exists := c.entries[key]; exists {
			c.removeElementLocked(elem)
		}
	}

	delete(c.byPack, pack)
}

func (c *imageCache) stats() (entries int, bytes int64) {
	if c == nil {
		return 0, 0
	}

	c.mu.Lock()
	defer c.mu.Unlock()

	return len(c.entries), c.curSize
}

func (c *imageCache) removeElementLocked(elem *list.Element) {
	c.order.Remove(elem)

	item, ok := elem.Value.(*cachedImage)
	if !ok || item == nil {
		return
	}

	delete(c.entries, item.key)

	c.curSize -= item.size

	if packKeys, exists := c.byPack[item.pack]; exists {
		delete(packKeys, item.key)

		if len(packKeys) == 0 {
			delete(c.byPack, item.pack)
		}
	}
}
