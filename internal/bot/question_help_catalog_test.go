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
		{ID: "basic", Asset: "commands-basic.png", SHA256: "921d26c9a6180ca055eafdf6198c066266fb54be897b3a8fb281323ed0109988"},
		{ID: "session-user", Asset: "commands-session-user.png", SHA256: "3feda4cbb0d80a694454a0f5ee352e5c7dddf38ed3a8af9ac23bfeb0374e6412"},
		{ID: "image-tools", Asset: "commands-image-tools.png", SHA256: "b8c3108d445a40233fe2faa559482cc855365059098a02ada9fa02abc4ee02fe"},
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

	for _, want := range []string{"!질문 페르소나 <이름>", "대화 페르소나 조회 · 변경"} {
		if !strings.Contains(help, want) {
			t.Fatalf("plaintext help missing persona command text %q", want)
		}
	}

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

	// DEC-20260926-chatbotgo-law-sim-removal로 삭제한 명령은 도움말에 노출하지 않는다.
	for _, retired := range []string{"!법령", "!시뮬", "법령", "시뮬레이션"} {
		if strings.Contains(help, retired) {
			t.Fatalf("plaintext help exposes retired command text %q: %q", retired, help)
		}
	}
}
