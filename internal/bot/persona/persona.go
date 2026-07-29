package persona

import (
	"slices"
	"strings"
)

const (
	DefaultID          = ""
	defaultDisplayName = "카푸봇"
)

type Definition struct {
	ID          string
	DisplayName string
	Aliases     []string
}

var definitions = []Definition{
	{
		ID:          "sosuke",
		DisplayName: "Aizen Sousuke",
		Aliases:     []string{"소스케", "아이젠", "아이젠 소스케", "sosuke", "aizen"},
	},
	{
		ID:          "miku",
		DisplayName: "Hatsune Miku",
		Aliases:     []string{"미쿠", "하츠네 미쿠", "하츠네미쿠", "miku"},
	},
}

var defaultAliases = []string{"기본", defaultDisplayName, "default", "kapubot"}

var aliasIndex = buildAliasIndex()

func Definitions() []Definition {
	out := make([]Definition, 0, len(definitions))

	for _, def := range definitions {
		def.Aliases = slices.Clone(def.Aliases)
		out = append(out, def)
	}

	return out
}

func Resolve(name string) (string, bool) {
	id, ok := aliasIndex[normalizeName(name)]
	if !ok {
		return "", false
	}

	return id, true
}

func DisplayName(id string) string {
	for _, def := range definitions {
		if def.ID == id {
			return def.DisplayName
		}
	}

	return defaultDisplayName
}

func buildAliasIndex() map[string]string {
	index := make(map[string]string, len(defaultAliases)+len(definitions)*4)

	for _, alias := range defaultAliases {
		index[normalizeName(alias)] = DefaultID
	}

	for _, def := range definitions {
		index[normalizeName(def.DisplayName)] = def.ID

		for _, alias := range def.Aliases {
			index[normalizeName(alias)] = def.ID
		}
	}

	return index
}

func normalizeName(name string) string {
	return strings.ToLower(strings.TrimSpace(name))
}
