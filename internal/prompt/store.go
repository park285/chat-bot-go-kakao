package prompt

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
	"slices"
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Store struct {
	provider *messageprovider.Provider
}

type SchemaStore struct {
	dir string
}

type UserTemplateStore struct {
	dir string
}

func NewStoreFromPath(path string) (*Store, error) {
	provider, err := messageprovider.NewFromPath(path)
	if err != nil {
		return nil, fmt.Errorf("load prompt store from path: %w", err)
	}

	return &Store{provider: provider}, nil
}

func NewStoreFromYAML(yamlContent string) (*Store, error) {
	provider, err := messageprovider.NewFromYAML(yamlContent)
	if err != nil {
		return nil, fmt.Errorf("load prompt store from yaml: %w", err)
	}

	return &Store{provider: provider}, nil
}

func NewSchemaStoreFromDir(dir string) (*SchemaStore, error) {
	cleanedDir, err := requireDir(dir, "schema store dir")
	if err != nil {
		return nil, fmt.Errorf("load schema store from dir: %w", err)
	}

	return &SchemaStore{dir: cleanedDir}, nil
}

func NewUserTemplateStore(dir string) (*UserTemplateStore, error) {
	cleanedDir, err := requireDir(dir, "user template store dir")
	if err != nil {
		return nil, fmt.Errorf("load user template store from dir: %w", err)
	}

	return &UserTemplateStore{dir: cleanedDir}, nil
}

func (s *Store) Static(key string) (string, error) {
	if s == nil || s.provider == nil {
		return "", errors.New("prompt store is nil")
	}

	value, ok := s.provider.LookupString(key)
	if !ok {
		return "", fmt.Errorf("missing prompt template key %q", key)
	}

	return value, nil
}

func (s *Store) ChildKeys(key string) ([]string, error) {
	if s == nil || s.provider == nil {
		return nil, errors.New("prompt store is nil")
	}

	keys, ok := s.provider.ChildKeys(key)
	if !ok {
		return nil, fmt.Errorf("missing prompt map key %q", key)
	}

	return keys, nil
}

func (s *Store) Render(key string, values map[string]string) (string, error) {
	value, err := s.Static(key)
	if err != nil {
		return "", fmt.Errorf("load prompt template %q: %w", key, err)
	}

	rendered, err := FormatTemplate(value, values)
	if err != nil {
		return "", fmt.Errorf("render prompt template %q: %w", key, err)
	}

	return rendered, nil
}

func (s *Store) RequireStatic(keys ...string) error {
	for _, key := range keys {
		value, err := s.Static(key)
		if err != nil {
			return fmt.Errorf("require static prompt %q: %w", key, err)
		}

		if err := ValidateSystemStatic(key, value); err != nil {
			return fmt.Errorf("validate static prompt %q: %w", key, err)
		}
	}

	return nil
}

func (s *Store) Require(keys ...string) error {
	for _, key := range keys {
		if _, err := s.Static(key); err != nil {
			return fmt.Errorf("require prompt %q: %w", key, err)
		}
	}

	return nil
}

func (s *Store) RequireVariables(key string, requiredKeys ...string) error {
	template, err := s.Static(key)
	if err != nil {
		return fmt.Errorf("load prompt template %q: %w", key, err)
	}

	if err := requireTemplateVariables("prompt template", key, template, requiredKeys); err != nil {
		return fmt.Errorf("require prompt variables: %w", err)
	}

	return nil
}

func (s *SchemaStore) Load(name string) (map[string]any, error) {
	if s == nil {
		return nil, errors.New("schema store is nil")
	}

	path, err := assetPath(s.dir, name, ".json", "schema")
	if err != nil {
		return nil, fmt.Errorf("resolve schema %q path: %w", name, err)
	}

	//nolint:gosec // path는 검증된 store dir와 asset name만 조합해 생성한다.
	raw, err := os.ReadFile(path)
	if err != nil {
		return nil, fmt.Errorf("read schema %q: %w", name, err)
	}

	var schema map[string]any

	if err := json.Unmarshal(raw, &schema); err != nil {
		return nil, fmt.Errorf("unmarshal schema %q: %w", name, err)
	}

	if len(schema) == 0 {
		return nil, fmt.Errorf("schema %q is empty", name)
	}

	return schema, nil
}

func (s *UserTemplateStore) Load(name string) (string, error) {
	if s == nil {
		return "", errors.New("user template store is nil")
	}

	path, err := assetPath(s.dir, name, ".tmpl", "user template")
	if err != nil {
		return "", fmt.Errorf("resolve user template %q path: %w", name, err)
	}

	//nolint:gosec // path는 검증된 store dir와 asset name만 조합해 생성한다.
	raw, err := os.ReadFile(path)
	if err != nil {
		return "", fmt.Errorf("read user template %q: %w", name, err)
	}

	return string(raw), nil
}

func (s *UserTemplateStore) Render(name string, values map[string]string) (string, error) {
	template, err := s.Load(name)
	if err != nil {
		return "", fmt.Errorf("load user template %q: %w", name, err)
	}

	rendered, err := FormatTemplate(template, values)
	if err != nil {
		return "", fmt.Errorf("render user template %q: %w", name, err)
	}

	return rendered, nil
}

func (s *UserTemplateStore) RequireVariables(name string, requiredKeys ...string) error {
	template, err := s.Load(name)
	if err != nil {
		return fmt.Errorf("load user template %q: %w", name, err)
	}

	if err := requireTemplateVariables("user template", name, template, requiredKeys); err != nil {
		return fmt.Errorf("require user template variables: %w", err)
	}

	return nil
}

func requireTemplateVariables(label, name, template string, requiredKeys []string) error {
	keys, err := TemplateVariables(template)
	if err != nil {
		return fmt.Errorf("inspect %s %q: %w", label, name, err)
	}

	want := append([]string(nil), requiredKeys...)
	slices.Sort(want)

	if !slices.Equal(keys, want) {
		return fmt.Errorf("%s %q variables = %v, want %v", label, name, keys, want)
	}

	return nil
}

func requireDir(dir, label string) (string, error) {
	cleanedDir := filepath.Clean(strings.TrimSpace(dir))
	if cleanedDir == "" || cleanedDir == "." {
		return "", fmt.Errorf("%s is required", label)
	}

	info, err := os.Stat(cleanedDir)
	if err != nil {
		return "", fmt.Errorf("stat %s: %w", label, err)
	}

	if !info.IsDir() {
		return "", fmt.Errorf("%s %q is not a directory", label, cleanedDir)
	}

	return cleanedDir, nil
}

func assetPath(dir, name, ext, label string) (string, error) {
	trimmedName := strings.TrimSpace(name)
	if trimmedName == "" {
		return "", fmt.Errorf("%s name is required", label)
	}

	if trimmedName == "." || trimmedName == ".." || strings.Contains(trimmedName, "/") || strings.Contains(trimmedName, `\`) {
		return "", fmt.Errorf("%s name %q must not contain path separators", label, trimmedName)
	}

	return filepath.Join(dir, trimmedName+ext), nil
}
