package memoryv2

import (
	_ "embed"
	"fmt"
	"strings"
)

//go:embed prompts/session_memory_patch_system.txt
var patchSystemPrompt string

//go:embed prompts/session_memory_patch_developer.txt
var patchDeveloperPrompt string

//go:embed prompts/session_memory_patch_user.txt
var patchUserPrompt string

type EmbeddedPromptRenderer struct{}

func (EmbeddedPromptRenderer) Static(key string) (string, error) {
	switch key {
	case "session.memory_v2.patch.system":
		return patchSystemPrompt, nil
	case "session.memory_v2.patch.developer":
		return patchDeveloperPrompt, nil
	case "session.memory_v2.patch.user":
		return patchUserPrompt, nil
	default:
		return "", fmt.Errorf("unsupported embedded prompt key %q", key)
	}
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
