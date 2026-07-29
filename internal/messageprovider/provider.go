package messageprovider

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
	"slices"
	"strings"

	"go.yaml.in/yaml/v3"
)

type Provider struct {
	root map[string]any
}

type Param struct {
	Key   string
	Value any
}

func P(key string, value any) Param {
	return Param{Key: key, Value: value}
}

func NewFromPath(path string) (*Provider, error) {
	path = filepath.Clean(strings.TrimSpace(path))
	if path == "" || path == "." {
		return nil, errors.New("message template path is required")
	}

	info, err := os.Stat(path)
	if err != nil {
		return nil, fmt.Errorf("stat message template file: %w", err)
	}

	if !info.Mode().IsRegular() {
		return nil, fmt.Errorf("message template path %q is not a regular file", path)
	}

	raw, err := os.ReadFile(path)
	if err != nil {
		return nil, fmt.Errorf("read message template file: %w", err)
	}

	provider, err := NewFromYAML(string(raw))
	if err != nil {
		return nil, fmt.Errorf("load message templates from path %q: %w", path, err)
	}

	return provider, nil
}

func NewFromYAML(yamlContent string) (*Provider, error) {
	var raw any

	if err := yaml.Unmarshal([]byte(yamlContent), &raw); err != nil {
		return nil, fmt.Errorf("unmarshal yaml failed: %w", err)
	}

	if raw == nil {
		return &Provider{root: map[string]any{}}, nil
	}

	root, ok := normalizeYAMLValue(raw).(map[string]any)
	if !ok {
		return nil, fmt.Errorf("unexpected yaml root type: %T", raw)
	}

	return &Provider{root: root}, nil
}

func (p *Provider) Get(key string, params ...Param) string {
	value, ok := p.LookupString(key)
	if !ok {
		return key
	}

	out := value

	for _, param := range params {
		out = strings.ReplaceAll(out, "{"+param.Key+"}", fmt.Sprint(param.Value))
	}

	return out
}

func (p *Provider) LookupString(key string) (string, bool) {
	if p == nil || strings.TrimSpace(key) == "" {
		return "", false
	}

	value, ok := resolveDottedKey(p.root, key)
	if !ok {
		return "", false
	}

	text, ok := value.(string)

	return text, ok
}

func (p *Provider) ChildKeys(key string) ([]string, bool) {
	if p == nil || strings.TrimSpace(key) == "" {
		return nil, false
	}

	value, ok := resolveDottedKey(p.root, key)
	if !ok {
		return nil, false
	}

	children, ok := value.(map[string]any)
	if !ok {
		return nil, false
	}

	keys := make([]string, 0, len(children))
	for child := range children {
		keys = append(keys, child)
	}

	slices.Sort(keys)

	return keys, true
}

func (p *Provider) Require(keys ...string) error {
	for _, key := range keys {
		if _, ok := p.LookupString(key); !ok {
			return fmt.Errorf("missing message template key %q", key)
		}
	}

	return nil
}

func resolveDottedKey(root map[string]any, key string) (any, bool) {
	parts := strings.Split(key, ".")

	var current any = root

	for _, part := range parts {
		nextMap, ok := current.(map[string]any)
		if !ok {
			return nil, false
		}

		next, ok := nextMap[part]
		if !ok {
			return nil, false
		}

		current = next
	}

	return current, true
}

func normalizeYAMLValue(v any) any {
	switch typed := v.(type) {
	case map[string]any:
		out := make(map[string]any, len(typed))
		for k, vv := range typed {
			out[k] = normalizeYAMLValue(vv)
		}

		return out
	case map[any]any:
		out := make(map[string]any, len(typed))
		for k, vv := range typed {
			out[fmt.Sprint(k)] = normalizeYAMLValue(vv)
		}

		return out
	case []any:
		out := make([]any, 0, len(typed))
		for _, vv := range typed {
			out = append(out, normalizeYAMLValue(vv))
		}

		return out
	default:
		return v
	}
}
