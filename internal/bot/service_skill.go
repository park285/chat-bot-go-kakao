package bot

import "strings"

func skillDeveloperPrompt(service *Service) string {
	if service == nil || service.serviceFeatureDeps == nil || service.skillPrompts == nil {
		return ""
	}

	return strings.TrimSpace(service.skillPrompts.DeveloperPrompt())
}
