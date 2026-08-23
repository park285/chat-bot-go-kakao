package config

import (
	"errors"
	"fmt"
	"strings"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

// envutil.List/Map은 내부 StringOrFile이 *_FILE 읽기 실패를 warn 후 기본값으로 삼킨다.
// ACL 키에서 그 기본값은 "빈 목록"이라 차단 대상이 전원 통과하는 fail-open이 된다.
// 파싱 의미론은 envutil 본문 그대로 두고 읽기 경로만 hardening된 StringOrSecretFile로
// 바꿔, 읽기 실패가 기동 실패로 올라오게 한다.
func listOrSecretFile(key, fallback string) ([]string, error) {
	raw, err := envutil.StringOrSecretFile(key, fallback)
	if err != nil {
		return nil, fmt.Errorf("resolve %s_FILE: %w", key, err)
	}

	return parseEnvList(raw), nil
}

type envMapEntry struct {
	key   string
	value string
}

func mapOrSecretFile(key string) ([]envMapEntry, error) {
	raw, err := envutil.StringOrSecretFile(key, "")
	if err != nil {
		return nil, fmt.Errorf("resolve %s_FILE: %w", key, err)
	}

	entries, err := parseEnvMapEntries(raw)
	if err != nil {
		return nil, fmt.Errorf("parse %s: %w", key, err)
	}

	return entries, nil
}

func envMapFromEntries(entries []envMapEntry) map[string]string {
	if len(entries) == 0 {
		return nil
	}

	out := make(map[string]string, len(entries))
	for _, entry := range entries {
		out[entry.key] = entry.value
	}

	return out
}

func parseEnvList(raw string) []string {
	if raw == "" {
		return nil
	}

	parts := strings.FieldsFunc(raw, func(r rune) bool {
		return r == ',' || r == '\n' || r == '\r' || r == '\t' || r == ' '
	})
	out := make([]string, 0, len(parts))

	seen := make(map[string]struct{}, len(parts))

	for _, part := range parts {
		part = strings.TrimSpace(part)
		if part == "" {
			continue
		}

		if _, ok := seen[part]; ok {
			continue
		}

		seen[part] = struct{}{}
		out = append(out, part)
	}

	return out
}

func parseEnvMapEntries(raw string) ([]envMapEntry, error) {
	parts := strings.FieldsFunc(raw, func(r rune) bool {
		return r == ',' || r == '\n' || r == '\r' || r == '\t'
	})

	var entries []envMapEntry

	positions := make(map[string]int, len(parts))

	for _, part := range parts {
		part = strings.TrimSpace(part)
		if part == "" {
			continue
		}

		position := len(entries) + 1

		entryKey, value, err := splitEnvMapEntry(part)
		if err != nil {
			return nil, fmt.Errorf("entry #%d: %w", position, err)
		}

		if first, dup := positions[entryKey]; dup {
			return nil, fmt.Errorf("entry #%d: duplicate key of entry #%d", position, first)
		}

		positions[entryKey] = position
		entries = append(entries, envMapEntry{key: entryKey, value: value})
	}

	return entries, nil
}

var (
	errEnvMapEntryMissingSeparator = errors.New("missing ':' or '=' separator")
	errEnvMapEntryEmptyKey         = errors.New("empty key")
	errEnvMapEntryEmptyValue       = errors.New("empty value")
)

func splitEnvMapEntry(part string) (string, string, error) {
	idx := strings.IndexAny(part, ":=")
	if idx < 0 {
		return "", "", errEnvMapEntryMissingSeparator
	}

	entryKey := strings.TrimSpace(part[:idx])
	if entryKey == "" {
		return "", "", errEnvMapEntryEmptyKey
	}

	value := strings.TrimSpace(part[idx+1:])
	if value == "" {
		return "", "", errEnvMapEntryEmptyValue
	}

	return entryKey, value, nil
}
