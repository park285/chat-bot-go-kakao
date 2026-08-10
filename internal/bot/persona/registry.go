package persona

import (
	"errors"
	"fmt"
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

const (
	rolePrefix              = "역할:"
	developerSharedBoundary = "[[developer_shared]]"
	developerPartsSeparator = "\n\n" + developerSharedBoundary + "\n\n"
)

type Registry struct {
	developer           map[string]DeveloperParts
	structuredDeveloper map[string]DeveloperParts
}

type DeveloperParts struct {
	Identity string
	Shared   string
}

func NewRegistry(store *prompt.Store, defaultDeveloper, defaultStructuredDeveloper string) (*Registry, error) {
	developerParts, err := ParseDeveloperParts(defaultDeveloper)
	if err != nil {
		return nil, fmt.Errorf("parse persona developer prompt: %w", err)
	}

	structuredParts, err := ParseDeveloperParts(defaultStructuredDeveloper)
	if err != nil {
		return nil, fmt.Errorf("parse persona structured developer prompt: %w", err)
	}

	if err := validatePersonaKeys(store); err != nil {
		return nil, fmt.Errorf("validate persona keys: %w", err)
	}

	registry := &Registry{
		developer:           make(map[string]DeveloperParts, len(definitions)),
		structuredDeveloper: make(map[string]DeveloperParts, len(definitions)),
	}

	for _, def := range definitions {
		key := anchorKey(def.ID)

		anchor, err := loadAnchor(store, key)
		if err != nil {
			return nil, fmt.Errorf("load persona anchor %q: %w", key, err)
		}

		registry.developer[def.ID] = DeveloperParts{Identity: anchor, Shared: developerParts.Shared}
		registry.structuredDeveloper[def.ID] = DeveloperParts{Identity: anchor, Shared: structuredParts.Shared}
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

func (r *Registry) Developer(id string) (DeveloperParts, bool) {
	if r == nil || id == DefaultID {
		return DeveloperParts{}, false
	}

	text, ok := r.developer[id]

	return text, ok
}

func (r *Registry) StructuredDeveloper(id string) (DeveloperParts, bool) {
	if r == nil || id == DefaultID {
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

func ParseDeveloperParts(developer string) (DeveloperParts, error) {
	if !strings.HasPrefix(developer, rolePrefix) {
		return DeveloperParts{}, fmt.Errorf("developer prompt must start with %q", rolePrefix)
	}

	switch strings.Count(developer, developerSharedBoundary) {
	case 0:
		return DeveloperParts{}, fmt.Errorf("developer prompt must contain the %q boundary", developerSharedBoundary)
	case 1:
	default:
		return DeveloperParts{}, fmt.Errorf("developer prompt must contain exactly one %q boundary", developerSharedBoundary)
	}

	identity, shared, found := strings.Cut(developer, developerPartsSeparator)
	if !found {
		return DeveloperParts{}, fmt.Errorf("developer prompt boundary %q must be surrounded by blank lines", developerSharedBoundary)
	}

	if strings.TrimSpace(identity) == "" {
		return DeveloperParts{}, errors.New("developer prompt has no identity before the boundary")
	}

	if strings.TrimSpace(shared) == "" {
		return DeveloperParts{}, errors.New("developer prompt has no shared content after the boundary")
	}

	if strings.Contains(shared, defaultDisplayName) {
		return DeveloperParts{}, fmt.Errorf("developer prompt keeps the default identity %q after the boundary", defaultDisplayName)
	}

	return DeveloperParts{Identity: identity, Shared: shared}, nil
}
