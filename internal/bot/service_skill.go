package bot

import "strings"

func snapshotSkillDeveloperPrompt(catalog skillPromptCatalog) string {
	if catalog == nil {
		return ""
	}

	return strings.TrimSpace(catalog.DeveloperPrompt())
}
