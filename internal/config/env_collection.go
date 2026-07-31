package config

import (
	"fmt"
	"strings"

	"github.com/park285/shared-go/pkg/envutil"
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

func mapOrSecretFile(key string) (map[string]string, error) {
	raw, err := envutil.StringOrSecretFile(key, "")
	if err != nil {
		return nil, fmt.Errorf("resolve %s_FILE: %w", key, err)
	}

	return parseEnvMap(raw), nil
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

func parseEnvMap(raw string) map[string]string {
	if raw == "" {
		return nil
	}

	parts := strings.FieldsFunc(raw, func(r rune) bool {
		return r == ',' || r == '\n' || r == '\r' || r == '\t'
	})

	out := make(map[string]string, len(parts))

	for _, part := range parts {
		entryKey, value, ok := splitEnvMapEntry(part)
		if !ok {
			continue
		}

		out[entryKey] = value
	}

	if len(out) == 0 {
		return nil
	}

	return out
}

func splitEnvMapEntry(part string) (string, string, bool) {
	part = strings.TrimSpace(part)
	if part == "" {
		return "", "", false
	}

	idx := strings.IndexAny(part, ":=")
	if idx <= 0 || idx >= len(part)-1 {
		return "", "", false
	}

	entryKey := strings.TrimSpace(part[:idx])

	value := strings.TrimSpace(part[idx+1:])
	if entryKey == "" || value == "" {
		return "", "", false
	}

	return entryKey, value, true
}
