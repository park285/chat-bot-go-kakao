package emoticon

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"io/fs"
	"net/http"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"time"

	"github.com/park285/shared-go/core/stringutil"
)

func (s *Store) loadImage(ctx context.Context, loaded *loadedPack, relFile string) ([]byte, string, error) {
	data, contentType, _, err := s.loadImageWithPolicy(ctx, loaded, relFile, cachePathRequest, true, nil)

	return data, contentType, err
}

func (s *Store) loadImageWithPolicy(
	ctx context.Context,
	loaded *loadedPack,
	relFile string,
	path string,
	allowEvict bool,
	sharedRoot *os.Root,
) ([]byte, string, bool, error) {
	startedAt := time.Now()
	key := imageCacheKey{pack: loaded.pack, generation: loaded.generation, relFile: relFile}

	if path == cachePathPrewarm && !allowEvict {
		if s.cache.has(key, cachePathPrewarm) {
			s.observeLoadDuration(path, loadOutcomeHit, time.Since(startedAt))

			return nil, "", true, nil
		}
	} else if data, contentType, ok := s.cache.get(key, path); ok {
		s.observeLoadDuration(path, loadOutcomeHit, time.Since(startedAt))

		return data, contentType, true, nil
	}

	s.inflightMu.Lock()

	if existing, ok := s.inflight[key]; ok {
		s.inflightMu.Unlock()

		return s.awaitInflightLoad(ctx, existing, key, path, allowEvict, startedAt)
	}

	call := &imageLoadCall{done: make(chan struct{})}

	s.inflight[key] = call
	s.inflightMu.Unlock()

	return s.executeInflightLoad(call, key, loaded, path, allowEvict, sharedRoot, startedAt)
}

func (s *Store) awaitInflightLoad(
	ctx context.Context,
	existing *imageLoadCall,
	key imageCacheKey,
	path string,
	allowEvict bool,
	startedAt time.Time,
) ([]byte, string, bool, error) {
	select {
	case <-existing.done:
	case <-ctx.Done():
		s.observeLoadDuration(path, loadOutcomeError, time.Since(startedAt))

		return nil, "", false, fmt.Errorf("wait emoticon image %s: %w", key.relFile, ctx.Err())
	}

	if existing.err != nil {
		s.observeLoadDuration(path, loadOutcomeError, time.Since(startedAt))

		return nil, "", false, existing.err
	}

	stored := existing.stored
	if !stored && allowEvict {
		stored = s.putIfCurrentGeneration(key, existing.data, existing.contentType, true)
	}

	s.observeLoadDuration(path, loadOutcomeCoalesced, time.Since(startedAt))

	return existing.data, existing.contentType, stored, nil
}

func (s *Store) executeInflightLoad(
	call *imageLoadCall,
	key imageCacheKey,
	loaded *loadedPack,
	path string,
	allowEvict bool,
	sharedRoot *os.Root,
	startedAt time.Time,
) ([]byte, string, bool, error) {
	completed := false

	defer func() {
		if !completed && call.err == nil {
			call.err = errors.New("emoticon image load panicked")
		}

		s.inflightMu.Lock()
		delete(s.inflight, key)
		s.inflightMu.Unlock()
		close(call.done)
	}()

	if data, contentType, ok := s.cache.getQuiet(key); ok {
		call.data = data
		call.contentType = contentType
		call.stored = true
		completed = true

		s.observeLoadDuration(path, loadOutcomeHit, time.Since(startedAt))

		return data, contentType, true, nil
	}

	raw, contentType, err := readPackImageWithRoot(sharedRoot, loaded.dir, key.relFile)
	if err != nil {
		call.err = err
		completed = true

		s.observeLoadDuration(path, loadOutcomeError, time.Since(startedAt))

		return nil, "", false, err
	}

	optimized, finalContentType := optimizeImagePayload(contentType, raw)
	stored := s.putIfCurrentGeneration(key, optimized, finalContentType, allowEvict)

	call.data = optimized
	call.contentType = finalContentType
	call.stored = stored
	completed = true

	s.observeLoadDuration(path, loadOutcomeLoaded, time.Since(startedAt))

	return optimized, finalContentType, stored, nil
}

func (s *Store) observeLoadDuration(path, outcome string, d time.Duration) {
	if s == nil || s.observer == nil {
		return
	}

	s.observer.ObserveEmoticonLoadDuration(path, outcome, d)
}

func (s *Store) putIfCurrentGeneration(key imageCacheKey, data []byte, contentType string, allowEvict bool) bool {
	s.packsMu.RLock()
	defer s.packsMu.RUnlock()

	current, ok := s.packs[key.pack]
	if !ok || current == nil || current.generation != key.generation {
		return false
	}

	if allowEvict {
		return s.cache.put(key, data, contentType)
	}

	return s.cache.putIfFits(key, data, contentType)
}

func (s *Store) currentTime() time.Time {
	if s != nil && s.now != nil {
		return s.now()
	}

	return time.Now()
}

func (s *Store) loadPack(pack string) (*loadedPack, error) {
	if s == nil {
		return nil, errors.New("emoticon store is nil")
	}

	packName := strings.TrimSpace(pack)
	if !isSafePackName(packName) {
		return nil, fmt.Errorf("%w: invalid pack name %q", ErrPackNotFound, pack)
	}

	now := s.currentTime()
	if s.statTTL > 0 {
		if fresh := s.freshCachedPack(packName, now); fresh != nil {
			return fresh, nil
		}
	}

	packDir := filepath.Join(s.baseDir, packName)
	manifestPath := filepath.Join(packDir, manifestFileName)

	info, err := os.Stat(manifestPath)
	if err == nil {
		if cached := s.cachedPack(packName, info.ModTime(), info.Size()); cached != nil {
			cached.checkedAt.Store(now.UnixNano())

			return cached, nil
		}
	} else if !errors.Is(err, fs.ErrNotExist) {
		return nil, fmt.Errorf("stat emoticon manifest %s: %w", packName, err)
	}

	return s.reloadPack(packName, packDir)
}

func (s *Store) freshCachedPack(packName string, now time.Time) *loadedPack {
	s.packsMu.RLock()

	cached := s.packs[packName]
	s.packsMu.RUnlock()

	if cached == nil {
		return nil
	}

	elapsed := now.UnixNano() - cached.checkedAt.Load()
	if elapsed >= 0 && elapsed < int64(s.statTTL) {
		return cached
	}

	return nil
}

func (s *Store) cachedPack(packName string, modTime time.Time, size int64) *loadedPack {
	s.packsMu.RLock()
	defer s.packsMu.RUnlock()

	cached, ok := s.packs[packName]
	if !ok || cached == nil {
		return nil
	}

	if !cached.modTime.Equal(modTime) || cached.size != size {
		return nil
	}

	return cached
}

func (s *Store) evictPackLocked(packName string) {
	s.packsMu.Lock()
	delete(s.packs, packName)
	s.cache.evictPack(packName)
	s.packsMu.Unlock()
}

func (s *Store) reloadPack(packName, packDir string) (*loadedPack, error) {
	s.reloadMu.Lock()
	defer s.reloadMu.Unlock()

	manifestPath := filepath.Join(packDir, manifestFileName)

	info, err := os.Stat(manifestPath)
	if err != nil {
		if errors.Is(err, fs.ErrNotExist) {
			s.evictPackLocked(packName)

			return nil, fmt.Errorf("%w: %s", ErrPackNotFound, packName)
		}

		return nil, fmt.Errorf("stat emoticon manifest %s: %w", packName, err)
	}

	if cached := s.cachedPack(packName, info.ModTime(), info.Size()); cached != nil {
		cached.checkedAt.Store(s.currentTime().UnixNano())

		return cached, nil
	}

	loaded, err := readAndCompilePack(packDir, packName)
	if err != nil {
		s.evictPackLocked(packName)

		return nil, err
	}

	loaded.checkedAt.Store(s.currentTime().UnixNano())

	loaded.generation = s.nextGen.Add(1)

	s.packsMu.Lock()

	s.packs[packName] = loaded
	s.cache.evictPack(packName)
	s.packsMu.Unlock()

	return loaded, nil
}

func readAndCompilePack(packDir, packName string) (_ *loadedPack, retErr error) {
	root, err := os.OpenRoot(packDir)
	if err != nil {
		return nil, fmt.Errorf("open emoticon pack dir: %w", err)
	}

	defer func() {
		if closeErr := root.Close(); closeErr != nil {
			retErr = errors.Join(retErr, fmt.Errorf("close emoticon pack dir: %w", closeErr))
		}
	}()

	file, err := root.Open(manifestFileName)
	if err != nil {
		if errors.Is(err, fs.ErrNotExist) {
			return nil, fmt.Errorf("%w: %s", ErrPackNotFound, packName)
		}

		return nil, fmt.Errorf("open emoticon manifest: %w", err)
	}

	defer func() {
		if closeErr := file.Close(); closeErr != nil {
			retErr = errors.Join(retErr, fmt.Errorf("close emoticon manifest: %w", closeErr))
		}
	}()

	info, err := file.Stat()
	if err != nil {
		return nil, fmt.Errorf("stat emoticon manifest: %w", err)
	}

	raw, err := io.ReadAll(file)
	if err != nil {
		return nil, fmt.Errorf("read emoticon manifest: %w", err)
	}

	var manifest Manifest

	if err := jsonv2.Unmarshal(raw, &manifest); err != nil {
		return nil, fmt.Errorf("%w: decode json: %w", ErrInvalidManifest, err)
	}

	return compileManifest(root, packName, packDir, &manifest, info.ModTime(), info.Size())
}

func readPackImageWithRoot(sharedRoot *os.Root, packDir, relFile string) (_ []byte, _ string, retErr error) {
	if !filepath.IsLocal(relFile) {
		return nil, "", fmt.Errorf("%w: non-local image path %q", ErrInvalidManifest, relFile)
	}

	root := sharedRoot
	if root == nil {
		opened, err := os.OpenRoot(packDir)
		if err != nil {
			return nil, "", fmt.Errorf("open pack root: %w", err)
		}

		defer func() {
			if closeErr := opened.Close(); closeErr != nil {
				retErr = errors.Join(retErr, fmt.Errorf("close pack root: %w", closeErr))
			}
		}()

		root = opened
	}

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
