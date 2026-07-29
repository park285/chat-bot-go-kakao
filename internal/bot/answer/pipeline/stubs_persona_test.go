package pipeline

import "github.com/kapu/chat-bot-go-kakao/internal/bot/types"

func (s *stubRuntime) recordComposerMeta(meta *types.MessageContext) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.composerMetas = append(s.composerMetas, meta)
}

func (s *stubRuntime) composerPersonaIDs() []string {
	s.mu.Lock()
	defer s.mu.Unlock()

	ids := make([]string, 0, len(s.composerMetas))

	for _, meta := range s.composerMetas {
		if meta == nil {
			ids = append(ids, "")

			continue
		}

		ids = append(ids, meta.PersonaID)
	}

	return ids
}
