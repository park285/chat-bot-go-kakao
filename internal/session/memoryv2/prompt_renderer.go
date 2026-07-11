package memoryv2

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed prompts/session_memory_patch_*.txt
var embeddedPatchPrompts embed.FS

type EmbeddedPromptRenderer struct{}

func (EmbeddedPromptRenderer) Static(key string) (string, error) {
	var path string

	switch key {
	case "session.memory_v2.patch.system":
		path = "prompts/session_memory_patch_system.txt"
	case "session.memory_v2.patch.developer":
		path = "prompts/session_memory_patch_developer.txt"
	case "session.memory_v2.patch.user":
		path = "prompts/session_memory_patch_user.txt"
	default:
		return "", fmt.Errorf("unsupported embedded prompt key %q", key)
	}

	raw, err := embeddedPatchPrompts.ReadFile(path)
	if err != nil {
		return "", fmt.Errorf("read embedded prompt %q: %w", key, err)
	}

	return string(raw), nil
}

func (renderer EmbeddedPromptRenderer) Render(key string, data map[string]string) (string, error) {
	template, err := renderer.Static(key)
	if err != nil {
		return "", fmt.Errorf("load embedded prompt: %w", err)
	}

	rendered := template

	for field, value := range data {
		rendered = strings.ReplaceAll(rendered, "{"+field+"}", value)
	}

	return rendered, nil
}
