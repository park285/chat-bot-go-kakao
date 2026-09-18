package bot

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/persona"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func loadPersonaPreference(ctx context.Context, s *Service, meta *types.MessageContext) {
	if meta == nil {
		return
	}

	if s == nil || s.userPreferences == nil {
		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)
	defer cancel()

	personaID, err := s.userPreferences.PersonaID(lookupCtx, meta.UserID)
	if err != nil {
		logPersonaPreferenceLookupFailure(s, meta, err)

		return
	}

	meta.PersonaID = personaID
	meta.PersonaKnown = true
}

func logPersonaPreferenceLookupFailure(s *Service, meta *types.MessageContext, err error) {
	if s == nil || s.logger == nil || err == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	s.logger.Warn("persona_preference_lookup_failed", slog.String("room", roomID), slog.Any("error", err))
}

func handlePersonaStatus(ctx context.Context, s *Service, meta *types.MessageContext) {
	if s == nil {
		return
	}

	if s.userPreferences == nil || meta == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.change_failed"), types.ReplyPolicy{FailureLog: "send_persona_status_failure_message_failed"})

		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)
	personaID, err := s.userPreferences.PersonaID(lookupCtx, meta.UserID)

	cancel()

	if err != nil {
		logPersonaPreferenceLookupFailure(s, meta, err)

		personaID = persona.DefaultID
	} else {
		meta.PersonaID = personaID
		meta.PersonaKnown = true
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.status",
		messageprovider.P("Current", persona.DisplayName(personaID)),
		messageprovider.P("Choices", personaChoiceList()),
	), types.ReplyPolicy{FailureLog: "send_persona_status_failed"})
}

func handlePersonaSet(ctx context.Context, s *Service, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s == nil {
		return
	}

	if s.userPreferences == nil || meta == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.change_failed"), types.ReplyPolicy{FailureLog: "send_persona_change_failure_message_failed"})

		return
	}

	personaID, ok := persona.Resolve(parsed.Prompt)
	if !ok {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.unknown",
			messageprovider.P("Choices", personaChoiceList()),
		), types.ReplyPolicy{FailureLog: "send_persona_unknown_message_failed"})

		return
	}

	lookupCtx, cancel := withChildTimeout(ctx, s.questionStatus.LookupTimeout)
	err := s.userPreferences.SetPersonaID(lookupCtx, meta.UserID, personaID)

	cancel()

	if err != nil {
		logPersonaPreferenceWriteFailure(s, meta, err)
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.change_failed"), types.ReplyPolicy{FailureLog: "send_persona_change_failure_message_failed"})

		return
	}

	meta.PersonaID = personaID
	meta.PersonaKnown = true

	if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.persona.changed",
		messageprovider.P("Current", persona.DisplayName(personaID)),
	), types.ReplyPolicy{FailureLog: "send_persona_change_confirmation_failed"}) {
		reportQuestionProcessingFailure(ctx, s)
	}
}

func logPersonaPreferenceWriteFailure(s *Service, meta *types.MessageContext, err error) {
	if s == nil || s.logger == nil || err == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	s.logger.Warn("persona_preference_write_failed", slog.String("room", roomID), slog.Any("error", err))
}

func personaChoiceList() string {
	definitions := persona.Definitions()

	names := make([]string, 0, len(definitions)+1)

	names = append(names, persona.DisplayName(persona.DefaultID))

	for _, def := range definitions {
		names = append(names, def.DisplayName)
	}

	return strings.Join(names, " / ")
}

func personaDeveloperParts(s *Service, meta *types.MessageContext, structured bool) persona.DeveloperParts {
	if s == nil || meta == nil || meta.PersonaID == "" {
		return persona.DeveloperParts{}
	}

	if s.personaPrompts == nil {
		return persona.DeveloperParts{}
	}

	lookup := s.personaPrompts.Developer

	if structured {
		lookup = s.personaPrompts.StructuredDeveloper
	}

	parts, ok := lookup(meta.PersonaID)
	if !ok {
		logPersonaPromptMissing(s, meta)
	}

	return parts
}

func logPersonaPromptMissing(s *Service, meta *types.MessageContext) {
	if s == nil || s.logger == nil || meta == nil {
		return
	}

	s.logger.Warn("persona_prompt_missing", slog.String("room", meta.RoomID), slog.String("persona", meta.PersonaID))
}
