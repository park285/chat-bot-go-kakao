package bot

import (
	"bytes"
	"crypto/sha256"
	"encoding/hex"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
)

func TestQuestionHelpCardsMatchApprovedStaticAssetContract(t *testing.T) {
	expected := []struct {
		ID     string
		Asset  string
		SHA256 string
	}{
		{ID: "basic", Asset: "commands-basic.png", SHA256: "931911f00dc79b0134d5c1586dccd76a6a4734209b640b2f2b853a25c295df17"},
		{ID: "session-user", Asset: "commands-session-user.png", SHA256: "97060d10081526e44625f45f056f4f42c72399784a572a959c0de11c96ae0ae9"},
		{ID: "image-tools", Asset: "commands-image-tools.png", SHA256: "dd15d866eb3f05ead9ce76f17b0a3c0ee6de38a75d033e117cfac23804e95ea9"},
	}
	if len(questionhelp.Cards()) != len(expected) {
		t.Fatalf("help card count = %d, want %d", len(questionhelp.Cards()), len(expected))
	}

	pngSignature := []byte("\x89PNG\r\n\x1a\n")

	for i, want := range expected {
		card := questionhelp.Cards()[i]
		if card.ID != want.ID {
			t.Fatalf("help card %d ID = %q, want %q", i, card.ID, want.ID)
		}

		if card.Asset != want.Asset || card.SHA256 != want.SHA256 {
			t.Fatalf("help card %q metadata = (%q,%q), want (%q,%q)", card.ID, card.Asset, card.SHA256, want.Asset, want.SHA256)
		}

		if !bytes.HasPrefix(card.Data, pngSignature) {
			t.Fatalf("help card %q does not have a PNG signature", card.ID)
		}

		sum := sha256.Sum256(card.Data)
		if got := hex.EncodeToString(sum[:]); got != want.SHA256 {
			t.Fatalf("help card %q SHA-256 = %q, want approved %q", card.ID, got, want.SHA256)
		}
	}
}

func TestQuestionHelpCatalogOwnsCompletePlaintextSemantics(t *testing.T) {
	help := questionhelp.Plaintext()

	if !strings.Contains(help, questionhelp.CurrentCatalog().TextCommand) {
		t.Fatalf("plaintext help = %q, want accessible command %q", help, questionhelp.CurrentCatalog().TextCommand)
	}

	for _, card := range questionhelp.CurrentCatalog().Cards {
		if !strings.Contains(help, card.Title) {
			t.Fatalf("plaintext help missing card title %q", card.Title)
		}

		for _, entry := range card.Entries {
			if !strings.Contains(help, entry.Syntax) || !strings.Contains(help, entry.Description) {
				t.Fatalf("plaintext help missing catalog entry %#v", entry)
			}
		}
	}

	for _, note := range questionhelp.CurrentCatalog().Notes {
		if !strings.Contains(help, note) {
			t.Fatalf("plaintext help missing catalog note %q", note)
		}
	}

	for _, example := range questionhelp.CurrentCatalog().Examples {
		if !strings.Contains(help, example) {
			t.Fatalf("plaintext help missing catalog example %q", example)
		}
	}

	if strings.Contains(help, "!이미지") {
		t.Fatalf("plaintext help exposes legacy image alias: %q", help)
	}
}
