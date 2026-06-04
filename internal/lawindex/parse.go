package lawindex

import (
	"bufio"
	"bytes"
	"fmt"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
)

// LoadIndex는 지정 디렉토리에서 인덱스 파일들을 로드한다.
// Master 파일은 필수이며, alias/route 파일 로드 실패는 경고만 남긴다.
func LoadIndex(dir string) (*Index, error) {
	masterPaths, err := filepath.Glob(filepath.Join(dir, "01_MASTER*.md"))
	if err != nil {
		return nil, fmt.Errorf("glob master files: %w", err)
	}

	if len(masterPaths) == 0 {
		return nil, fmt.Errorf("master index file not found in %q", dir)
	}

	master, err := parseMasterFile(masterPaths[0])
	if err != nil {
		return nil, fmt.Errorf("parse master file %q: %w", masterPaths[0], err)
	}

	aliases := make(map[string][]string)

	aliasPaths, err := filepath.Glob(filepath.Join(dir, "02_ALIAS*.md"))
	if err != nil {
		slog.Warn("lawindex_alias_glob_failed", slog.String("dir", dir), slog.Any("error", err))
	} else {
		for _, path := range aliasPaths {
			parsed, parseErr := parseAliasFile(path)
			if parseErr != nil {
				slog.Warn("lawindex_alias_parse_failed", slog.String("path", path), slog.Any("error", parseErr))

				continue
			}

			mergeStringSliceMap(aliases, parsed)
		}
	}

	signals := make(map[string][]string)

	routePaths, err := filepath.Glob(filepath.Join(dir, "0[3-9]_*.md"))
	if err != nil {
		slog.Warn("lawindex_route_glob_failed", slog.String("dir", dir), slog.Any("error", err))
	} else {
		for _, path := range routePaths {
			parsed, parseErr := parseRouteFile(path)
			if parseErr != nil {
				slog.Warn("lawindex_route_parse_failed", slog.String("path", path), slog.Any("error", parseErr))

				continue
			}

			mergeStringSliceMap(signals, parsed)
		}
	}

	return &Index{
		Aliases: aliases,
		Signals: signals,
		Master:  master,
	}, nil
}

// parseMasterFile은 01_MASTER 파일을 파싱한다.
func parseMasterFile(path string) (map[string]DocInfo, error) {
	scanner, err := newIndexScanner(path)
	if err != nil {
		return nil, fmt.Errorf("load master file %q: %w", path, err)
	}

	result, err := parseMasterScanner(scanner)
	if err != nil {
		return nil, fmt.Errorf("parse master file %q: %w", path, err)
	}

	return result, nil
}

func parseMasterScanner(scanner *bufio.Scanner) (map[string]DocInfo, error) {
	state := masterDocState{
		result: make(map[string]DocInfo),
	}

	lineNo := 0

	for scanner.Scan() {
		lineNo++

		line := strings.TrimSpace(scanner.Text())
		if lineNo == 1 || line == "" {
			continue
		}

		if rest, ok := strings.CutPrefix(line, "# "); ok {
			state.start(strings.TrimSpace(rest))

			continue
		}

		if rest, ok := strings.CutPrefix(line, "m:"); ok {
			state.setMinistry(rest)

			continue
		}

		if rest, ok := strings.CutPrefix(line, "d:"); ok {
			state.addDoc(rest)

			continue
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan file: %w", err)
	}

	state.flush()

	return state.result, nil
}

// parseAliasFile은 02_ALIAS 파일을 파싱한다.
func parseAliasFile(path string) (map[string][]string, error) {
	scanner, err := newIndexScanner(path)
	if err != nil {
		return nil, fmt.Errorf("load alias file %q: %w", path, err)
	}

	result, err := parseAliasScanner(scanner)
	if err != nil {
		return nil, fmt.Errorf("parse alias file %q: %w", path, err)
	}

	return result, nil
}

func parseAliasScanner(scanner *bufio.Scanner) (map[string][]string, error) {
	result := make(map[string][]string)

	var currentSlug string

	lineNo := 0

	for scanner.Scan() {
		lineNo++

		line := strings.TrimSpace(scanner.Text())
		if lineNo == 1 || line == "" {
			continue
		}

		if rest, ok := strings.CutPrefix(line, "# "); ok {
			currentSlug = strings.TrimSpace(rest)
			continue
		}

		if rest, ok := strings.CutPrefix(line, "q:"); ok {
			if currentSlug == "" {
				continue
			}

			terms := splitPipeValues(rest)

			for _, term := range terms {
				result[term] = append(result[term], currentSlug)
			}
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan file: %w", err)
	}

	return result, nil
}

// parseRouteFile은 03~05 라우트 파일을 파싱한다.
func parseRouteFile(path string) (map[string][]string, error) {
	scanner, err := newIndexScanner(path)
	if err != nil {
		return nil, fmt.Errorf("load route file %q: %w", path, err)
	}

	result, err := parseRouteScanner(scanner)
	if err != nil {
		return nil, fmt.Errorf("parse route file %q: %w", path, err)
	}

	return result, nil
}

func parseRouteScanner(scanner *bufio.Scanner) (map[string][]string, error) {
	result := make(map[string][]string)

	var pendingSignals []string

	lineNo := 0

	for scanner.Scan() {
		lineNo++

		line := strings.TrimSpace(scanner.Text())
		if lineNo == 1 || line == "" || isRouteMetaLine(line) {
			continue
		}

		switch {
		case strings.HasPrefix(line, "# "):
			pendingSignals = nil
		default:
			if rest, ok := strings.CutPrefix(line, "s:"); ok {
				pendingSignals = splitPipeValues(rest)
				continue
			}

			if rest, ok := strings.CutPrefix(line, "q:"); ok {
				pendingSignals = flushSignals(result, pendingSignals, rest)
				continue
			}
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan file: %w", err)
	}

	return result, nil
}

func newIndexScanner(path string) (*bufio.Scanner, error) {
	data, err := os.ReadFile(filepath.Clean(path))
	if err != nil {
		return nil, fmt.Errorf("read file: %w", err)
	}

	return bufio.NewScanner(bytes.NewReader(data)), nil
}

type masterDocState struct {
	result          map[string]DocInfo
	currentSlug     string
	currentMinistry string
	currentName     string
	fallbackName    string
	hasLawDoc       bool
}

func (s *masterDocState) start(slug string) {
	s.flush()

	s.currentSlug = slug
	s.currentMinistry = ""
	s.currentName = ""
	s.fallbackName = ""
	s.hasLawDoc = false
}

func (s *masterDocState) setMinistry(raw string) {
	if s.currentSlug == "" {
		return
	}

	s.currentMinistry = strings.TrimSpace(raw)
}

func (s *masterDocState) addDoc(raw string) {
	if s.currentSlug == "" {
		return
	}

	parts := strings.SplitN(raw, "|", 3)
	if len(parts) < 2 {
		return
	}

	docType := strings.TrimSpace(parts[0])
	docName := strings.TrimSpace(parts[1])

	if docName == "" {
		return
	}

	if s.fallbackName == "" {
		s.fallbackName = docName
	}

	if docType == "L" && !s.hasLawDoc {
		s.currentName = docName
		s.hasLawDoc = true
	}
}

func (s *masterDocState) flush() {
	if s.currentSlug == "" {
		return
	}

	name := s.currentName
	if name == "" {
		name = s.fallbackName
	}

	if name == "" {
		return
	}

	s.result[s.currentSlug] = DocInfo{
		Name:     name,
		Ministry: s.currentMinistry,
	}
}

// isRouteMetaLine은 라우트 파일에서 무시할 메타 접두사인지 판별한다.
func isRouteMetaLine(line string) bool {
	return strings.HasPrefix(line, "t:") ||
		strings.HasPrefix(line, "i:") ||
		strings.HasPrefix(line, "r:")
}

// flushSignals는 보류 중인 시그널을 q: 라인의 slug와 매핑하여 result에 기록한다.
// 기록 후 pendingSignals를 nil로 초기화하여 반환한다.
func flushSignals(result map[string][]string, pending []string, qLineRest string) []string {
	if len(pending) == 0 {
		return nil
	}

	slugs := splitPipeValues(qLineRest)

	for _, signal := range pending {
		result[signal] = append(result[signal], slugs...)
	}

	return nil
}

func splitPipeValues(raw string) []string {
	parts := strings.Split(raw, "|")
	result := make([]string, 0, len(parts))

	for _, part := range parts {
		value := strings.TrimSpace(part)
		if value == "" {
			continue
		}

		result = append(result, value)
	}

	return result
}

func mergeStringSliceMap(dst, src map[string][]string) {
	for key, values := range src {
		dst[key] = append(dst[key], values...)
	}
}
