package prompt

import (
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Store struct {
	provider *messageprovider.Provider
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
