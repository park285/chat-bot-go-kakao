package main

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestMinimalPromptStoreYAMLParses(t *testing.T) {
	t.Parallel()

	store, err := prompt.NewStoreFromYAML(minimalPromptStoreYAML)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	if _, err := store.Static("memory.extract.system"); err != nil {
		t.Fatalf("Static(memory.extract.system) error = %v", err)
	}

	if _, err := store.Static("memory.extract.user"); err != nil {
		t.Fatalf("Static(memory.extract.user) error = %v", err)
	}
}
