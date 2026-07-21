package draw

import (
	"fmt"
	"strings"
)

func shouldUsePreviousDrawState(meta *MessageMeta) bool {
	return hasThreadDrawContext(meta)
}

func hasThreadDrawContext(meta *MessageMeta) bool {
	if meta == nil {
		return false
	}

	if strings.TrimSpace(meta.ObservedThreadID) != "" {
		return true
	}

	if strings.TrimSpace(meta.ThreadID) != "" {
		return true
	}

	if isOpenChat(meta) && strings.TrimSpace(meta.ChatLogID) != "" {
		return true
	}

	return false
}

func buildDrawRefreshPrompt(state *ImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	return strings.TrimSpace(fmt.Sprintf(`Create a fresh, clean image using the provided reference image only as visual guidance.
Minimize artifacts from repeated image edits: stippling, grain, noisy texture, blur, muddy detail, and accumulated distortion.
Preserve the stable subject identity, composition, pose, style, clothing, and important visible details; apply the latest requested changes.

Previous consolidated prompt:
%s

Latest requested change:
%s`, previous, strings.TrimSpace(latestPrompt)))
}
