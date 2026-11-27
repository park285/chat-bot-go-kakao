package persona

import (
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	defaultAnchorConfigKey = "default"
	rolePrefix             = "역할:"
)

type Registry struct {
	structuredDeveloper map[string]DeveloperParts
}

type DeveloperParts struct {
	Identity string
	Shared   string
}

func NewRegistry(store *prompt.Store, sharedStructuredDeveloper string) (*Registry, error) {
	shared, err := ValidateSharedDeveloper(sharedStructuredDeveloper)
	if err != nil {
		return nil, fmt.Errorf("validate persona shared developer prompt: %w", err)
	}

	if keyErr := validatePersonaKeys(store); keyErr != nil {
		return nil, fmt.Errorf("validate persona keys: %w", keyErr)
	}

	registry := &Registry{
		structuredDeveloper: make(map[string]DeveloperParts, len(definitions)+1),
	}

	defaultAnchor, err := loadAnchor(store, anchorKey(defaultAnchorConfigKey))
	if err != nil {
		return nil, fmt.Errorf("load persona anchor %q: %w", anchorKey(defaultAnchorConfigKey), err)
	}

	registry.structuredDeveloper[DefaultID] = DeveloperParts{Identity: defaultAnchor, Shared: shared}

	for _, def := range definitions {
		key := anchorKey(def.ID)

		anchor, err := loadAnchor(store, key)
		if err != nil {
			return nil, fmt.Errorf("load persona anchor %q: %w", key, err)
		}

		registry.structuredDeveloper[def.ID] = DeveloperParts{Identity: anchor, Shared: shared}
	}

	return registry, nil
}

func validatePersonaKeys(store *prompt.Store) error {
	actualIDs, err := store.ChildKeys("persona")
	if err != nil {
		return fmt.Errorf("list persona ids: %w", err)
	}

	wantIDs := append(make([]string, 0, len(definitions)+1), defaultAnchorConfigKey)

	for _, def := range definitions {
		wantIDs = append(wantIDs, def.ID)
	}

	slices.Sort(wantIDs)

	if !slices.Equal(actualIDs, wantIDs) {
		return fmt.Errorf("persona keys = %v, want %v", actualIDs, wantIDs)
	}

	for _, id := range wantIDs {
		keys, err := store.ChildKeys("persona." + id)
		if err != nil {
			return fmt.Errorf("list persona %q fields: %w", id, err)
		}

		if !slices.Equal(keys, []string{"anchor"}) {
			return fmt.Errorf("persona %q keys = %v, want [anchor]", id, keys)
		}
	}

	return nil
}

func (r *Registry) StructuredDeveloper(id string) (DeveloperParts, bool) {
	if r == nil {
		return DeveloperParts{}, false
	}

	text, ok := r.structuredDeveloper[id]

	return text, ok
}

func anchorKey(id string) string {
	return "persona." + id + ".anchor"
}

func loadAnchor(store *prompt.Store, key string) (string, error) {
	raw, err := store.Static(key)
	if err != nil {
		return "", fmt.Errorf("read static prompt: %w", err)
	}

	anchor := strings.TrimSpace(raw)
	if anchor == "" {
		return "", errors.New("anchor is empty")
	}

	if err := prompt.ValidateSystemStatic(key, anchor); err != nil {
		return "", fmt.Errorf("validate anchor: %w", err)
	}

	return anchor, nil
}

func ValidateSharedDeveloper(developer string) (string, error) {
	shared := strings.TrimSpace(developer)
	if shared == "" {
		return "", errors.New("shared developer prompt is blank")
	}

	if strings.HasPrefix(shared, rolePrefix) {
		return "", fmt.Errorf("shared developer prompt must not embed a persona role prefix %q", rolePrefix)
	}

	if strings.Contains(shared, defaultDisplayName) {
		return "", fmt.Errorf("shared developer prompt must not embed persona identity %q", defaultDisplayName)
	}

	return shared, nil
}
