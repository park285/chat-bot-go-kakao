package config

import (
	"errors"
	"fmt"
	"strings"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func listOrSecretFile(key, fallback string) ([]string, error) {
	values, err := envutil.List(key)
	if err != nil {
		return nil, fmt.Errorf("load %s list: %w", key, err)
	}

	if values == nil && fallback != "" {
		return []string{fallback}, nil
	}

	return values, nil
}

type envMapEntry struct {
	key   string
	value string
}

func orderedMapEntriesOrSecretFile(key string) ([]envMapEntry, error) {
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
