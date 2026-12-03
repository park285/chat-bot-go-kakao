package emoticon

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io/fs"
	randv2 "math/rand/v2"
	"net/http"
	"os"
	"path/filepath"
	"slices"
	"strconv"
	"strings"
	"sync"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/core/stringutil"
)

const (
	DefaultBaseDir       = "/app/state/emoticons"
	PackPackcon          = "packcon"
	manifestFileName     = "manifest.json"
	maxImageBytes        = 10 << 20
	maxLastPickedEntries = 512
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

type loadedPack struct {
	generation   uint64
	dir          string
	modTime      time.Time
	size         int64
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

type Store struct {
	baseDir    string
	randInt    func(int) int
	cache      *imageCache
	nextGen    atomic.Uint64
	mu         sync.RWMutex
	packs      map[string]*loadedPack
	lastPicked map[string]string

	inflightMu sync.Mutex
	inflight   map[string]*imageLoadCall
}

func NewStore(baseDir string) *Store {
	return NewStoreWithCacheLimit(baseDir, DefaultMaxCacheBytes)
}

func NewStoreWithCacheLimit(baseDir string, maxCacheBytes int64) *Store {
	trimmed := strings.TrimSpace(baseDir)
	if trimmed == "" {
		trimmed = DefaultBaseDir
	}

	return &Store{
		baseDir:    filepath.Clean(trimmed),
		randInt:    randv2.IntN,
		cache:      newImageCache(maxCacheBytes),
		packs:      make(map[string]*loadedPack),
		lastPicked: make(map[string]string),
		inflight:   make(map[string]*imageLoadCall),
	}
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

func (s *Store) WarmPack(ctx context.Context, pack string) (int, error) {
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

		if _, cachedBytes := s.cache.stats(); s.cache != nil && cachedBytes >= s.cache.maxBytes {
			break
		}

		_, _, stored, err := s.loadImageWithPolicy(pack, loaded, item.File, false)
		if err != nil {
			return warmed, fmt.Errorf("warm emoticon image %s: %w", item.File, err)
		}

		if !stored {
			break
		}

		warmed++
	}

	return warmed, nil
}

func (s *Store) PeekCommand(ctx context.Context, pack, query string) (string, error) {
	if err := ctx.Err(); err != nil {
		return "", fmt.Errorf("peek emoticon: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		return "", err
	}

	candidates, _, ok := resolveCandidates(loaded, pack, "", query)
	if !ok || len(candidates) == 0 {
		return "", ErrNotFound
	}

	return loaded.command, nil
}

func (s *Store) Select(ctx context.Context, pack, room, query string) (SelectedImage, error) {
	if err := ctx.Err(); err != nil {
		return SelectedImage{}, fmt.Errorf("select emoticon: %w", err)
	}

	loaded, err := s.loadPack(pack)
	if err != nil {
		return SelectedImage{}, err
	}

	candidates, scopeKey, ok := resolveCandidates(loaded, pack, room, query)
	if !ok || len(candidates) == 0 {
		return SelectedImage{}, ErrNotFound
	}

	chosen, picked := s.pickCandidate(scopeKey, candidates)
	if !picked {
		return SelectedImage{}, ErrNotFound
	}

	data, contentType, err := s.loadImage(pack, loaded, chosen.File)
	if err != nil {
		return SelectedImage{}, fmt.Errorf("read emoticon image %s: %w", chosen.File, err)
	}

	return SelectedImage{
		Pack:        pack,
		Command:     loaded.command,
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

	return buildCatalogSummary(pack, loaded), nil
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

func (s *Store) loadImage(pack string, loaded *loadedPack, relFile string) ([]byte, string, error) {
	data, contentType, _, err := s.loadImageWithPolicy(pack, loaded, relFile, true)

	return data, contentType, err
}

func (s *Store) loadImageWithPolicy(pack string, loaded *loadedPack, relFile string, allowEvict bool) ([]byte, string, bool, error) {
	scopedFile := strconv.FormatUint(loaded.generation, 10) + "\x00" + relFile

	if data, contentType, ok := s.cache.get(pack, scopedFile); ok {
		return data, contentType, true, nil
	}

	callKey := pack + "\x00" + scopedFile

	s.inflightMu.Lock()

	if existing, ok := s.inflight[callKey]; ok {
		s.inflightMu.Unlock()
		<-existing.done

		return existing.data, existing.contentType, existing.stored, existing.err
	}

	call := &imageLoadCall{done: make(chan struct{})}

	s.inflight[callKey] = call
	s.inflightMu.Unlock()

	completed := false

	defer func() {
		if !completed && call.err == nil {
			call.err = errors.New("emoticon image load panicked")
		}

		s.inflightMu.Lock()
		delete(s.inflight, callKey)
		s.inflightMu.Unlock()
		close(call.done)
	}()

	raw, contentType, err := readPackImage(loaded.dir, relFile)
	if err != nil {
		call.err = err
		completed = true

		return nil, "", false, err
	}

	optimized, finalContentType := optimizeImagePayload(contentType, raw)
	stored := s.putIfCurrentGeneration(pack, loaded.generation, scopedFile, optimized, finalContentType, allowEvict)

	call.data = optimized
	call.contentType = finalContentType
	call.stored = stored
	completed = true

	return optimized, finalContentType, stored, nil
}

func (s *Store) putIfCurrentGeneration(pack string, generation uint64, scopedFile string, data []byte, contentType string, allowEvict bool) bool {
	s.mu.RLock()
	defer s.mu.RUnlock()

	current, ok := s.packs[pack]
	if !ok || current == nil || current.generation != generation {
		return false
	}

	if allowEvict {
		return s.cache.put(pack, scopedFile, data, contentType)
	}

	return s.cache.putIfFits(pack, scopedFile, data, contentType)
}

func (s *Store) loadPack(pack string) (*loadedPack, error) {
	if s == nil {
		return nil, errors.New("emoticon store is nil")
	}

	packName := strings.TrimSpace(pack)
	if !isSafePackName(packName) {
		return nil, fmt.Errorf("%w: invalid pack name %q", ErrPackNotFound, pack)
	}

	packDir := filepath.Join(s.baseDir, packName)
	manifestPath := filepath.Join(packDir, manifestFileName)

	info, err := os.Stat(manifestPath)
	if err != nil {
		if errors.Is(err, fs.ErrNotExist) {
			s.evictPack(packName)

			return nil, fmt.Errorf("%w: %s", ErrPackNotFound, packName)
		}

		return nil, fmt.Errorf("stat emoticon manifest %s: %w", packName, err)
	}

	if cached := s.cachedPack(packName, info.ModTime(), info.Size()); cached != nil {
		return cached, nil
	}

	return s.reloadPack(packName, packDir, info.ModTime(), info.Size())
}

func (s *Store) cachedPack(packName string, modTime time.Time, size int64) *loadedPack {
	s.mu.RLock()
	defer s.mu.RUnlock()

	cached, ok := s.packs[packName]
	if !ok || cached == nil {
		return nil
	}

	if !cached.modTime.Equal(modTime) || cached.size != size {
		return nil
	}

	return cached
}

func (s *Store) evictPack(packName string) {
	s.mu.Lock()
	defer s.mu.Unlock()

	delete(s.packs, packName)
	s.cache.evictPack(packName)
}

func (s *Store) reloadPack(packName, packDir string, modTime time.Time, size int64) (*loadedPack, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	if cached, ok := s.packs[packName]; ok && cached != nil && cached.modTime.Equal(modTime) && cached.size == size {
		return cached, nil
	}

	loaded, err := readAndCompilePack(packDir, modTime, size)
	if err != nil {
		delete(s.packs, packName)
		s.cache.evictPack(packName)

		return nil, err
	}

	loaded.generation = s.nextGen.Add(1)
	s.packs[packName] = loaded
	s.cache.evictPack(packName)

	return loaded, nil
}

func (s *Store) pickCandidate(scopeKey string, candidates []ItemSpec) (ItemSpec, bool) {
	if len(candidates) == 0 {
		return ItemSpec{}, false
	}

	if len(candidates) == 1 {
		return candidates[0], true
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	lastFile := s.lastPicked[scopeKey]
	pool := candidates

	if lastFile != "" {
		filtered := make([]ItemSpec, 0, len(candidates)-1)

		for _, item := range candidates {
			if item.File != lastFile {
				filtered = append(filtered, item)
			}
		}

		if len(filtered) > 0 {
			pool = filtered
		}
	}

	if len(pool) == 0 {
		return ItemSpec{}, false
	}

	randFn := s.randInt
	if randFn == nil {
		randFn = randv2.IntN
	}

	chosen := pool[randFn(len(pool))]

	if len(s.lastPicked) >= maxLastPickedEntries {
		clear(s.lastPicked)
	}

	s.lastPicked[scopeKey] = chosen.File

	return chosen, true
}

func resolveCandidates(loaded *loadedPack, pack, room, query string) ([]ItemSpec, string, bool) {
	token := normalizeToken(query)
	if token == "" {
		if len(loaded.items) == 0 {
			return nil, "", false
		}

		return loaded.items, pack + "\x00" + room + "\x00*", true
	}

	if catName, ok := loaded.catByToken[token]; ok {
		items := loaded.itemsByCat[catName]
		if len(items) == 0 {
			return nil, "", false
		}

		return items, pack + "\x00" + room + "\x00cat:" + catName, true
	}

	if items, ok := loaded.itemsByKey[token]; ok && len(items) > 0 {
		return items, pack + "\x00" + room + "\x00key:" + token, true
	}

	return nil, "", false
}

func readAndCompilePack(packDir string, modTime time.Time, size int64) (_ *loadedPack, retErr error) {
	root, err := os.OpenRoot(packDir)
	if err != nil {
		return nil, fmt.Errorf("open emoticon pack dir: %w", err)
	}

	defer func() {
		if closeErr := root.Close(); closeErr != nil {
			retErr = errors.Join(retErr, fmt.Errorf("close emoticon pack dir: %w", closeErr))
		}
	}()

	raw, err := root.ReadFile(manifestFileName)
	if err != nil {
		return nil, fmt.Errorf("read emoticon manifest: %w", err)
	}

	var manifest Manifest

	if err := jsonv2.Unmarshal(raw, &manifest); err != nil {
		return nil, fmt.Errorf("%w: decode json: %w", ErrInvalidManifest, err)
	}

	return compileManifest(root, packDir, &manifest, modTime, size)
}

func readPackImage(packDir, relFile string) (_ []byte, _ string, retErr error) {
	if !filepath.IsLocal(relFile) {
		return nil, "", fmt.Errorf("%w: non-local image path %q", ErrInvalidManifest, relFile)
	}

	root, err := os.OpenRoot(packDir)
	if err != nil {
		return nil, "", fmt.Errorf("open pack root: %w", err)
	}

	defer func() {
		if closeErr := root.Close(); closeErr != nil {
			retErr = errors.Join(retErr, fmt.Errorf("close pack root: %w", closeErr))
		}
	}()

	info, err := root.Stat(relFile)
	if err != nil {
		return nil, "", fmt.Errorf("stat image: %w", err)
	}

	if !info.Mode().IsRegular() || info.Size() <= 0 || info.Size() > maxImageBytes {
		return nil, "", fmt.Errorf("%w: invalid image file %q", ErrInvalidManifest, relFile)
	}

	data, err := root.ReadFile(relFile)
	if err != nil {
		return nil, "", fmt.Errorf("read image: %w", err)
	}

	return data, detectImageContentType(relFile, data), nil
}

func detectImageContentType(relFile string, data []byte) string {
	switch strings.ToLower(filepath.Ext(relFile)) {
	case ".jpg", ".jpeg":
		return "image/jpeg"
	case ".png":
		return "image/png"
	case ".webp":
		return "image/webp"
	case ".gif":
		return "image/gif"
	default:
		detected := http.DetectContentType(data)
		if strings.HasPrefix(detected, "image/") {
			return detected
		}

		return "image/jpeg"
	}
}

func isSafePackName(name string) bool {
	if name == "" {
		return false
	}

	for _, r := range name {
		isLower := r >= 'a' && r <= 'z'
		isDigit := r >= '0' && r <= '9'
		isSep := r == '-' || r == '_'

		if !isLower && !isDigit && !isSep {
			return false
		}
	}

	return true
}

func normalizeToken(raw string) string {
	return stringutil.Normalize(strings.TrimSpace(raw))
}

func IsReservedToken(raw string) bool {
	return slices.Contains(reservedQueryTokens, normalizeToken(raw))
}
