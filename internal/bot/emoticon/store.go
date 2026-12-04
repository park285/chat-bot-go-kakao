package emoticon

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	randv2 "math/rand/v2"
	"os"
	"path/filepath"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

const (
	DefaultBaseDir           = "/app/state/emoticons"
	DefaultStatCheckInterval = 2 * time.Second
	PackPackcon              = "packcon"
	manifestFileName         = "manifest.json"
	maxImageBytes            = 10 << 20
	maxLastPickedEntries     = 512
)

var (
	ErrPackNotFound    = errors.New("emoticon pack not found")
	ErrNotFound        = errors.New("emoticon entry not found")
	ErrInvalidManifest = errors.New("emoticon manifest is invalid")
)

var reservedQueryTokens = []string{"목록", "리스트", "카테고리", "분류", "도움", "사용법"}

type Manifest struct {
	Version    int            `json:"version"`
	Pack       string         `json:"pack"`
	Command    string         `json:"command"`
	Categories []CategorySpec `json:"categories"`
	Items      []ItemSpec     `json:"items"`
}

type CategorySpec struct {
	Name        string   `json:"name"`
	Aliases     []string `json:"aliases,omitempty"`
	Description string   `json:"description,omitempty"`
}

type ItemSpec struct {
	Key      string `json:"key"`
	Category string `json:"category"`
	File     string `json:"file"`
	Text     string `json:"text,omitempty"`
}

type KeySummary struct {
	Key   string
	Count int
}

type CategorySummary struct {
	Command     string
	Name        string
	Aliases     []string
	Description string
	ImageCount  int
	Keys        []KeySummary
}

type CatalogSummary struct {
	Pack       string
	Command    string
	TotalCount int
	KeyCount   int
	Categories []CategorySummary
}

type SelectedImage struct {
	Pack        string
	Command     string
	Category    string
	Key         string
	File        string
	ContentType string
	Data        []byte
}

type PreparedSelection struct {
	pack       string
	loaded     *loadedPack
	candidates []ItemSpec
	scopeKind  string
	scopeVal   string
}

func (p PreparedSelection) Command() string {
	if p.loaded == nil {
		return ""
	}

	return p.loaded.command
}

type loadedPack struct {
	pack         string
	generation   uint64
	dir          string
	modTime      time.Time
	size         int64
	checkedAt    atomic.Int64
	command      string
	categories   []CategorySummary
	items        []ItemSpec
	catByToken   map[string]string
	itemsByCat   map[string][]ItemSpec
	itemsByKey   map[string][]ItemSpec
	summaryByCat map[string]CategorySummary
}

type imageLoadCall struct {
	done        chan struct{}
	data        []byte
	contentType string
	stored      bool
	err         error
}

type storeConfig struct {
	maxCacheBytes     int64
	maxCacheEntries   int
	observer          CacheObserver
	statCheckInterval time.Duration
	now               func() time.Time
}

type StoreOption func(*storeConfig)

func WithCacheMaxBytes(maxBytes int64) StoreOption {
	return func(cfg *storeConfig) {
		if maxBytes > 0 {
			cfg.maxCacheBytes = maxBytes
		}
	}
}

func WithCacheMaxEntries(maxEntries int) StoreOption {
	return func(cfg *storeConfig) {
		if maxEntries > 0 {
			cfg.maxCacheEntries = maxEntries
		}
	}
}

func WithCacheObserver(observer CacheObserver) StoreOption {
	return func(cfg *storeConfig) {
		cfg.observer = observer
	}
}

func WithStatCheckInterval(interval time.Duration) StoreOption {
	return func(cfg *storeConfig) {
		if interval >= 0 {
			cfg.statCheckInterval = interval
		}
	}
}

func withClock(now func() time.Time) StoreOption {
	return func(cfg *storeConfig) {
		if now != nil {
			cfg.now = now
		}
	}
}

type Store struct {
	baseDir  string
	randInt  func(int) int
	now      func() time.Time
	statTTL  time.Duration
	observer CacheObserver
	cache    *imageCache
	nextGen  atomic.Uint64

	packsMu  sync.RWMutex
	packs    map[string]*loadedPack
	reloadMu sync.Mutex

	lastPickedMu sync.Mutex
	lastPicked   map[string]string

	inflightMu sync.Mutex
	inflight   map[imageCacheKey]*imageLoadCall
}

func NewStore(baseDir string, opts ...StoreOption) *Store {
	cfg := storeConfig{
		maxCacheBytes:   DefaultMaxCacheBytes,
		maxCacheEntries: DefaultMaxCacheEntries,
		now:             time.Now,
	}

	for _, opt := range opts {
		if opt != nil {
			opt(&cfg)
		}
	}

	trimmed := strings.TrimSpace(baseDir)
	if trimmed == "" {
		trimmed = DefaultBaseDir
	}

	return &Store{
		baseDir:    filepath.Clean(trimmed),
		randInt:    randv2.IntN,
		now:        cfg.now,
		statTTL:    cfg.statCheckInterval,
		observer:   cfg.observer,
		cache:      newImageCache(cfg.maxCacheBytes, cfg.maxCacheEntries, cfg.observer),
		packs:      make(map[string]*loadedPack),
		lastPicked: make(map[string]string),
		inflight:   make(map[imageCacheKey]*imageLoadCall),
	}
}

func NewStoreWithCacheLimit(baseDir string, maxCacheBytes int64) *Store {
	return NewStore(baseDir, WithCacheMaxBytes(maxCacheBytes))
}

func (s *Store) BaseDir() string {
	if s == nil {
		return DefaultBaseDir
	}

	return s.baseDir
}

func (s *Store) CacheStats() (entries int, totalBytes int64) {
	if s == nil {
		return 0, 0
	}

	return s.cache.stats()
}

func (s *Store) CacheStatsSnapshot() CacheStatsSnapshot {
	if s == nil {
		return CacheStatsSnapshot{}
	}

	return s.cache.snapshot()
}

func (s *Store) WarmPack(ctx context.Context, pack string) (_ int, retErr error) {
	if s == nil {
		return 0, errors.New("emoticon store is nil")
	}

	if err := ctx.Err(); err != nil {
		return 0, fmt.Errorf("warm emoticon pack: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		if errors.Is(err, ErrPackNotFound) {
			return 0, nil
		}

		return 0, err
	}

	root, err := os.OpenRoot(loaded.dir)
	if err != nil {
		return 0, fmt.Errorf("open emoticon pack dir: %w", err)
	}

	defer func() {
		if closeErr := root.Close(); closeErr != nil {
			retErr = errors.Join(retErr, fmt.Errorf("close emoticon pack dir: %w", closeErr))
		}
	}()

	seen := make(map[string]struct{}, len(loaded.items))
	warmed := 0

	for _, item := range loaded.items {
		if err := ctx.Err(); err != nil {
			return warmed, fmt.Errorf("warm emoticon pack: %w", err)
		}

		if _, dup := seen[item.File]; dup {
			continue
		}

		seen[item.File] = struct{}{}

		if s.cache != nil && s.cache.isFull() {
			break
		}

		_, _, stored, err := s.loadImageWithPolicy(ctx, loaded, item.File, cachePathPrewarm, false, root)
		if err != nil {
			return warmed, fmt.Errorf("warm emoticon image %s: %w", item.File, err)
		}

		if !stored {
			continue
		}

		warmed++
	}

	return warmed, nil
}

func (s *Store) Prepare(ctx context.Context, pack, query string) (PreparedSelection, error) {
	if err := ctx.Err(); err != nil {
		return PreparedSelection{}, fmt.Errorf("prepare emoticon: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		return PreparedSelection{}, err
	}

	candidates, scopeKind, scopeVal, ok := resolveCandidates(loaded, query)
	if !ok || len(candidates) == 0 {
		return PreparedSelection{}, ErrNotFound
	}

	return PreparedSelection{
		pack:       loaded.pack,
		loaded:     loaded,
		candidates: candidates,
		scopeKind:  scopeKind,
		scopeVal:   scopeVal,
	}, nil
}

func (s *Store) PeekCommand(ctx context.Context, pack, query string) (string, error) {
	prepared, err := s.Prepare(ctx, pack, query)
	if err != nil {
		return "", err
	}

	return prepared.Command(), nil
}

func (s *Store) Select(ctx context.Context, pack, room, query string) (SelectedImage, error) {
	if err := ctx.Err(); err != nil {
		return SelectedImage{}, fmt.Errorf("select emoticon: %w", err)
	}

	prepared, err := s.Prepare(ctx, pack, query)
	if err != nil {
		return SelectedImage{}, err
	}

	return s.SelectPrepared(ctx, prepared, room)
}

func (s *Store) SelectPrepared(ctx context.Context, prepared PreparedSelection, room string) (SelectedImage, error) {
	if s == nil {
		return SelectedImage{}, errors.New("emoticon store is nil")
	}

	if err := ctx.Err(); err != nil {
		return SelectedImage{}, fmt.Errorf("select emoticon: %w", err)
	}

	if prepared.loaded == nil || len(prepared.candidates) == 0 {
		return SelectedImage{}, ErrNotFound
	}

	packName := prepared.loaded.pack
	if packName == "" {
		packName = prepared.pack
	}

	var chosen ItemSpec

	if len(prepared.candidates) == 1 {
		chosen = prepared.candidates[0]
	} else {
		scopeKey := packName + "\x00" + room + "\x00" + prepared.scopeKind + prepared.scopeVal

		var picked bool

		chosen, picked = s.pickCandidate(scopeKey, prepared.candidates)
		if !picked {
			return SelectedImage{}, ErrNotFound
		}
	}

	data, contentType, err := s.loadImage(ctx, prepared.loaded, chosen.File)
	if err != nil {
		return SelectedImage{}, fmt.Errorf("read emoticon image %s: %w", chosen.File, err)
	}

	return SelectedImage{
		Pack:        packName,
		Command:     prepared.loaded.command,
		Category:    chosen.Category,
		Key:         chosen.Key,
		File:        chosen.File,
		ContentType: contentType,
		Data:        bytes.Clone(data),
	}, nil
}

func (s *Store) Catalog(ctx context.Context, pack string) (CatalogSummary, error) {
	if err := ctx.Err(); err != nil {
		return CatalogSummary{}, fmt.Errorf("load emoticon catalog: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		return CatalogSummary{}, err
	}

	return buildCatalogSummary(loaded.pack, loaded), nil
}

func (s *Store) CategoryKeys(ctx context.Context, pack, categoryQuery string) (CategorySummary, bool, error) {
	if err := ctx.Err(); err != nil {
		return CategorySummary{}, false, fmt.Errorf("load emoticon category: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		return CategorySummary{}, false, err
	}

	token := normalizeToken(categoryQuery)
	if token == "" {
		return CategorySummary{}, false, nil
	}

	catName, ok := loaded.catByToken[token]
	if !ok {
		return CategorySummary{}, false, nil
	}

	summary, exists := loaded.summaryByCat[catName]
	if !exists {
		return CategorySummary{}, false, nil
	}

	return cloneCategorySummary(summary), true, nil
}

func (s *Store) pickCandidate(scopeKey string, candidates []ItemSpec) (ItemSpec, bool) {
	if len(candidates) == 0 {
		return ItemSpec{}, false
	}

	if len(candidates) == 1 {
		return candidates[0], true
	}

	s.lastPickedMu.Lock()
	defer s.lastPickedMu.Unlock()

	lastFile := s.lastPicked[scopeKey]

	randFn := s.randInt
	if randFn == nil {
		randFn = randv2.IntN
	}

	chosen := selectNonRepeatingCandidate(candidates, lastFile, randFn)

	if len(s.lastPicked) >= maxLastPickedEntries {
		clear(s.lastPicked)
	}

	s.lastPicked[scopeKey] = chosen.File

	return chosen, true
}

func selectNonRepeatingCandidate(candidates []ItemSpec, lastFile string, randFn func(int) int) ItemSpec {
	if lastFile == "" {
		return candidates[randFn(len(candidates))]
	}

	eligible := 0

	for i := range candidates {
		if candidates[i].File != lastFile {
			eligible++
		}
	}

	if eligible == 0 {
		return candidates[randFn(len(candidates))]
	}

	target := randFn(eligible)

	for i := range candidates {
		if candidates[i].File == lastFile {
			continue
		}

		if target == 0 {
			return candidates[i]
		}

		target--
	}

	return candidates[0]
}

func resolveCandidates(loaded *loadedPack, query string) ([]ItemSpec, string, string, bool) {
	token := normalizeToken(query)
	if token == "" {
		if len(loaded.items) == 0 {
			return nil, "", "", false
		}

		return loaded.items, "*", "", true
	}

	if catName, ok := loaded.catByToken[token]; ok {
		items := loaded.itemsByCat[catName]
		if len(items) == 0 {
			return nil, "", "", false
		}

		return items, "cat:", catName, true
	}

	if items, ok := loaded.itemsByKey[token]; ok && len(items) > 0 {
		return items, "key:", token, true
	}

	return nil, "", "", false
}
