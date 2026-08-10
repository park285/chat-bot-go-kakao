package bot

import "strings"

func skillDeveloperPrompt(service *Service) string {
	if service == nil || service.serviceFeatureDeps == nil {
		return ""
	}

	return service.skillDeveloper
}

func snapshotSkillDeveloperPrompt(catalog skillPromptCatalog) string {
	if catalog == nil {
		return ""
	}

	return strings.TrimSpace(catalog.DeveloperPrompt())
}
