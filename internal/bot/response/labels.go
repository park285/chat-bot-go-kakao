package response

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
	"strings"

	"go.yaml.in/yaml/v3"
)

type Labels struct {
	SourcesTitle     string            `yaml:"sources_title"`
	InputVideosTitle string            `yaml:"input_videos_title"`
	SearchStatus     map[string]string `yaml:"search_status"`
}

type LabelCatalog struct {
	locales map[string]Labels
}

func LoadLabelCatalogFromPath(path string) (*LabelCatalog, error) {
	cleanedPath := filepath.Clean(strings.TrimSpace(path))
	if cleanedPath == "" || cleanedPath == "." {
		return nil, errors.New("load label catalog: path is required")
	}

	raw, err := os.ReadFile(cleanedPath)
	if err != nil {
		return nil, fmt.Errorf("read label catalog: %w", err)
	}

	var locales map[string]Labels

	if err := yaml.Unmarshal(raw, &locales); err != nil {
		return nil, fmt.Errorf("unmarshal label catalog: %w", err)
	}

	if len(locales) == 0 {
		return nil, errors.New("label catalog must not be empty")
	}

	return &LabelCatalog{locales: locales}, nil
}

// has는 Resolve와 같은 정규화 규칙으로 locale 라벨이 있는지 확인한다. 호출자는 nil catalog를 먼저 거절한다.
func (c *LabelCatalog) has(locale string) bool {
	_, ok := c.locales[normalizeLocale(locale)]

	return ok
}

func (c *LabelCatalog) Resolve(locale, fallback string) (Labels, error) {
	if c == nil || len(c.locales) == 0 {
		return Labels{}, errors.New("label catalog is empty")
	}

	for _, candidate := range localeCandidates(locale, fallback) {
		if labels, ok := c.locales[candidate]; ok {
			return labels, nil
		}
	}

	return Labels{}, fmt.Errorf("labels for locale %q not found", locale)
}
