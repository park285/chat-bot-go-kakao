package persona

import (
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	rolePrefix         = "역할:"
	paragraphSeparator = "\n\n"
)

type Registry struct {
	developer           map[string]string
	structuredDeveloper map[string]string
}

func NewRegistry(store *prompt.Store, defaultDeveloper, defaultStructuredDeveloper string) (*Registry, error) {
	developerTail, err := identityTail(defaultDeveloper)
	if err != nil {
		return nil, fmt.Errorf("derive persona developer tail: %w", err)
	}

	structuredTail, err := identityTail(defaultStructuredDeveloper)
	if err != nil {
		return nil, fmt.Errorf("derive persona structured developer tail: %w", err)
	}

	if err := validatePersonaKeys(store); err != nil {
		return nil, fmt.Errorf("validate persona keys: %w", err)
	}

	registry := &Registry{
		developer:           make(map[string]string, len(definitions)),
		structuredDeveloper: make(map[string]string, len(definitions)),
	}

	for _, def := range definitions {
		key := anchorKey(def.ID)

		anchor, err := loadAnchor(store, key)
		if err != nil {
			return nil, fmt.Errorf("load persona anchor %q: %w", key, err)
		}

		registry.developer[def.ID] = anchor + paragraphSeparator + developerTail
		registry.structuredDeveloper[def.ID] = anchor + paragraphSeparator + structuredTail
	}

	return registry, nil
}

func validatePersonaKeys(store *prompt.Store) error {
	actualIDs, err := store.ChildKeys("persona")
	if err != nil {
		return fmt.Errorf("list persona ids: %w", err)
	}

	wantIDs := make([]string, 0, len(definitions))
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

func (r *Registry) Developer(id string) (string, bool) {
	if r == nil || id == DefaultID {
		return "", false
	}

	text, ok := r.developer[id]

	return text, ok
}

func (r *Registry) StructuredDeveloper(id string) (string, bool) {
	if r == nil || id == DefaultID {
		return "", false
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

func identityTail(developer string) (string, error) {
	if !strings.HasPrefix(developer, rolePrefix) {
		return "", fmt.Errorf("developer prompt must start with %q", rolePrefix)
	}

	_, tail, found := strings.Cut(developer, paragraphSeparator)
	if !found {
		return "", errors.New("developer prompt must separate the identity paragraph with a blank line")
	}

	if strings.TrimSpace(tail) == "" {
		return "", errors.New("developer prompt has no content after the identity paragraph")
	}

	if strings.Contains(tail, defaultDisplayName) {
		return "", fmt.Errorf("developer prompt keeps the default identity %q outside the identity paragraph", defaultDisplayName)
	}

	return tail, nil
}
