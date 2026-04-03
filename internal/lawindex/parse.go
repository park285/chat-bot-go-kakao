package lawindex

import (
	"bufio"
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
		slog.Warn("failed to glob alias files", "dir", dir, "error", err)
	} else {
		for _, path := range aliasPaths {
			parsed, parseErr := parseAliasFile(path)
			if parseErr != nil {
				slog.Warn("failed to parse alias file", "path", path, "error", parseErr)
				continue
			}

			mergeStringSliceMap(aliases, parsed)
		}
	}

	signals := make(map[string][]string)

	routePaths, err := filepath.Glob(filepath.Join(dir, "0[3-9]_*.md"))
	if err != nil {
		slog.Warn("failed to glob route files", "dir", dir, "error", err)
	} else {
		for _, path := range routePaths {
			parsed, parseErr := parseRouteFile(path)
			if parseErr != nil {
				slog.Warn("failed to parse route file", "path", path, "error", parseErr)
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
//
//nolint:funlen,gocognit,gocyclo,maintidx // 상태 기반 파싱 로직을 분리하면 오히려 문맥 추적이 어려워진다.
func parseMasterFile(path string) (map[string]DocInfo, error) {
	//nolint:gosec // 경로는 호출자가 선택한 로컬 인덱스 디렉터리에서 온다.
	file, err := os.Open(path)
	if err != nil {
		return nil, fmt.Errorf("open file: %w", err)
	}

	defer func() {
		//nolint:errcheck,gosec // 읽기 전용 테스트/인덱스 파일이라 close 실패를 별도로 처리할 가치가 없다.
		file.Close()
	}()

	result := make(map[string]DocInfo)
	scanner := bufio.NewScanner(file)

	var (
		currentSlug     string
		currentMinistry string
		currentName     string
		fallbackName    string
		hasLawDoc       bool
	)

	lineNo := 0
	flush := func() {
		if currentSlug == "" {
			return
		}

		name := currentName
		if name == "" {
			name = fallbackName
		}

		if name == "" {
			return
		}

		result[currentSlug] = DocInfo{
			Name:     name,
			Ministry: currentMinistry,
		}
	}

	for scanner.Scan() {
		lineNo++

		line := strings.TrimSpace(scanner.Text())
		if lineNo == 1 || line == "" {
			continue
		}

		switch {
		case strings.HasPrefix(line, "# "):
			flush()

			currentSlug = strings.TrimSpace(strings.TrimPrefix(line, "# "))
			currentMinistry = ""
			currentName = ""
			fallbackName = ""
			hasLawDoc = false
		case strings.HasPrefix(line, "m:"):
			if currentSlug == "" {
				continue
			}

			currentMinistry = strings.TrimSpace(strings.TrimPrefix(line, "m:"))
		case strings.HasPrefix(line, "d:"):
			if currentSlug == "" {
				continue
			}

			parts := strings.Split(strings.TrimPrefix(line, "d:"), "|")
			if len(parts) < 2 {
				continue
			}

			docType := strings.TrimSpace(parts[0])

			docName := strings.TrimSpace(parts[1])
			if docName == "" {
				continue
			}

			if fallbackName == "" {
				fallbackName = docName
			}

			if docType == "L" && !hasLawDoc {
				currentName = docName
				hasLawDoc = true
			}
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan file: %w", err)
	}

	flush()

	return result, nil
}

// parseAliasFile은 02_ALIAS 파일을 파싱한다.
func parseAliasFile(path string) (map[string][]string, error) {
	//nolint:gosec // 경로는 호출자가 선택한 로컬 인덱스 디렉터리에서 온다.
	file, err := os.Open(path)
	if err != nil {
		return nil, fmt.Errorf("open file: %w", err)
	}

	defer func() {
		//nolint:errcheck,gosec // 읽기 전용 테스트/인덱스 파일이라 close 실패를 별도로 처리할 가치가 없다.
		file.Close()
	}()

	result := make(map[string][]string)
	scanner := bufio.NewScanner(file)

	var currentSlug string

	lineNo := 0

	for scanner.Scan() {
		lineNo++

		line := strings.TrimSpace(scanner.Text())
		if lineNo == 1 || line == "" {
			continue
		}

		switch {
		case strings.HasPrefix(line, "# "):
			currentSlug = strings.TrimSpace(strings.TrimPrefix(line, "# "))
		case strings.HasPrefix(line, "q:"):
			if currentSlug == "" {
				continue
			}

			terms := splitPipeValues(strings.TrimPrefix(line, "q:"))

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
	//nolint:gosec // 경로는 호출자가 선택한 로컬 인덱스 디렉터리에서 온다.
	file, err := os.Open(path)
	if err != nil {
		return nil, fmt.Errorf("open file: %w", err)
	}

	defer func() {
		//nolint:errcheck,gosec // 읽기 전용 테스트/인덱스 파일이라 close 실패를 별도로 처리할 가치가 없다.
		file.Close()
	}()

	result := make(map[string][]string)
	scanner := bufio.NewScanner(file)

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
		case strings.HasPrefix(line, "s:"):
			pendingSignals = splitPipeValues(strings.TrimPrefix(line, "s:"))
		case strings.HasPrefix(line, "q:"):
			pendingSignals = flushSignals(result, pendingSignals, line)
		}
	}

	if err := scanner.Err(); err != nil {
		return nil, fmt.Errorf("scan file: %w", err)
	}

	return result, nil
}

// isRouteMetaLine은 라우트 파일에서 무시할 메타 접두사인지 판별한다.
func isRouteMetaLine(line string) bool {
	return strings.HasPrefix(line, "t:") ||
		strings.HasPrefix(line, "i:") ||
		strings.HasPrefix(line, "r:")
}

// flushSignals는 보류 중인 시그널을 q: 라인의 slug와 매핑하여 result에 기록한다.
// 기록 후 pendingSignals를 nil로 초기화하여 반환한다.
func flushSignals(result map[string][]string, pending []string, qLine string) []string {
	if len(pending) == 0 {
		return nil
	}

	slugs := splitPipeValues(strings.TrimPrefix(qLine, "q:"))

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
