package questionhelp

import (
	_ "embed"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
)

//go:embed assets/catalog.json
var catalogJSON []byte

type Entry struct {
	Syntax      string `json:"syntax"`
	Description string `json:"description"`
}

type CatalogCard struct {
	ID      string  `json:"id"`
	Title   string  `json:"title"`
	Asset   string  `json:"asset"`
	SHA256  string  `json:"sha256"`
	Entries []Entry `json:"entries"`
}

type Catalog struct {
	SchemaVersion    int           `json:"schema_version"`
	Heading          string        `json:"heading"`
	TextCommandLabel string        `json:"text_command_label"`
	TextCommand      string        `json:"text_command"`
	Cards            []CatalogCard `json:"cards"`
	Notes            []string      `json:"notes"`
	Examples         []string      `json:"examples"`
}

var currentCatalog = mustLoadCatalog(catalogJSON)

func mustLoadCatalog(data []byte) Catalog {
	var decoded Catalog

	if err := jsonv2.Unmarshal(data, &decoded); err != nil {
		panic(fmt.Sprintf("parse question help catalog: %v", err))
	}

	if err := validateCatalog(decoded); err != nil {
		panic(err)
	}

	return decoded
}

func validateCatalog(catalog Catalog) error {
	if catalog.SchemaVersion != 1 {
		return fmt.Errorf("question help catalog schema_version = %d, want 1", catalog.SchemaVersion)
	}

	if strings.TrimSpace(catalog.Heading) == "" || strings.TrimSpace(catalog.TextCommandLabel) == "" || strings.TrimSpace(catalog.TextCommand) == "" {
		return errors.New("question help catalog text metadata must not be blank")
	}

	if len(catalog.Cards) == 0 {
		return errors.New("question help catalog must include cards")
	}

	if err := validateCatalogCards(catalog.Cards); err != nil {
		return fmt.Errorf("validate question help catalog cards: %w", err)
	}

	if err := validateCatalogStrings("note", catalog.Notes); err != nil {
		return fmt.Errorf("validate question help catalog notes: %w", err)
	}

	if err := validateCatalogStrings("example", catalog.Examples); err != nil {
		return fmt.Errorf("validate question help catalog examples: %w", err)
	}

	return nil
}

func validateCatalogCards(cards []CatalogCard) error {
	seenIDs := make(map[string]struct{}, len(cards))
	seenAssets := make(map[string]struct{}, len(cards))

	for i, card := range cards {
		if strings.TrimSpace(card.ID) == "" || strings.TrimSpace(card.Title) == "" || strings.TrimSpace(card.Asset) == "" || strings.TrimSpace(card.SHA256) == "" {
			return fmt.Errorf("question help catalog card %d metadata must not be blank", i)
		}

		if _, exists := seenIDs[card.ID]; exists {
			return fmt.Errorf("question help catalog card id %q is duplicated", card.ID)
		}

		if _, exists := seenAssets[card.Asset]; exists {
			return fmt.Errorf("question help catalog asset %q is duplicated", card.Asset)
		}

		seenIDs[card.ID] = struct{}{}
		seenAssets[card.Asset] = struct{}{}

		if len(card.Entries) == 0 {
			return fmt.Errorf("question help catalog card %q must include entries", card.ID)
		}

		for j, entry := range card.Entries {
			if strings.TrimSpace(entry.Syntax) == "" || strings.TrimSpace(entry.Description) == "" {
				return fmt.Errorf("question help catalog card %q entry %d must not be blank", card.ID, j)
			}
		}
	}

	return nil
}

func validateCatalogStrings(kind string, values []string) error {
	for i, value := range values {
		if strings.TrimSpace(value) == "" {
			return fmt.Errorf("question help catalog %s %d must not be blank", kind, i)
		}
	}

	return nil
}

func Plaintext() string {
	lines := []string{
		currentCatalog.Heading,
		"",
		currentCatalog.TextCommandLabel,
		currentCatalog.TextCommand,
	}

	for _, card := range currentCatalog.Cards {
		lines = append(lines, "", card.Title)

		for _, entry := range card.Entries {
			lines = append(lines, entry.Syntax, "  "+entry.Description)
		}
	}

	if len(currentCatalog.Notes) > 0 {
		lines = append(lines, "", "안내")

		for _, note := range currentCatalog.Notes {
			lines = append(lines, "- "+note)
		}
	}

	if len(currentCatalog.Examples) > 0 {
		lines = append(lines, "", "예시")

		for _, example := range currentCatalog.Examples {
			lines = append(lines, "- "+example)
		}
	}

	return strings.Join(lines, "\n")
}

func CurrentCatalog() Catalog {
	return currentCatalog
}
