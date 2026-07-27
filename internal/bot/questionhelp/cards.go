package questionhelp

import (
	"crypto/sha256"
	_ "embed"
	"encoding/hex"
	"fmt"
)

//go:embed assets/commands-basic.png
var basicPNG []byte

//go:embed assets/commands-session-user.png
var sessionUserPNG []byte

//go:embed assets/commands-image-tools.png
var imageToolsPNG []byte

type Card struct {
	ID     string
	Asset  string
	SHA256 string
	Data   []byte
}

var assetData = map[string][]byte{
	"commands-basic.png":        basicPNG,
	"commands-session-user.png": sessionUserPNG,
	"commands-image-tools.png":  imageToolsPNG,
}

var approvedCards = mustBuildCards(currentCatalog.Cards, assetData)

func mustBuildCards(catalogCards []CatalogCard, assets map[string][]byte) []Card {
	result := make([]Card, 0, len(catalogCards))

	for _, source := range catalogCards {
		data, ok := assets[source.Asset]
		if !ok {
			panic(fmt.Sprintf("question help card %q references unknown asset %q", source.ID, source.Asset))
		}

		sum := sha256.Sum256(data)
		actualSHA256 := hex.EncodeToString(sum[:])

		if actualSHA256 != source.SHA256 {
			panic(fmt.Sprintf("question help card %q SHA-256 = %q, want approved %q", source.ID, actualSHA256, source.SHA256))
		}

		result = append(result, Card{
			ID:     source.ID,
			Asset:  source.Asset,
			SHA256: source.SHA256,
			Data:   data,
		})
	}

	if len(result) != len(assets) {
		panic(fmt.Sprintf("question help catalog cards = %d, embedded assets = %d", len(result), len(assets)))
	}

	return result
}

func Cards() []Card {
	result := make([]Card, len(approvedCards))
	for i, card := range approvedCards {
		result[i] = card
		result[i].Data = append([]byte(nil), card.Data...)
	}

	return result
}
