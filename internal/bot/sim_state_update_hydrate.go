package bot

import (
	"maps"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func hydrateSimulationState(prev, next *simstate.SimState) simstate.SimState {
	now := time.Now().UTC()
	hydrated := *next

	if hydrated.Version <= 0 {
		hydrated.Version = simstate.SaveVersion
	}

	if hydrated.Session.Turn <= 0 {
		hydrated.Session.Turn = prev.Session.Turn + 1
	}

	if hydrated.Session.StartedAt.IsZero() {
		if prev.Session.StartedAt.IsZero() {
			hydrated.Session.StartedAt = now
		} else {
			hydrated.Session.StartedAt = prev.Session.StartedAt
		}
	}

	if hydrated.Session.UpdatedAt.IsZero() {
		hydrated.Session.UpdatedAt = now
	}

	if hydrated.Session.SaveHintAt <= 0 {
		if prev.Session.SaveHintAt > 0 {
			hydrated.Session.SaveHintAt = prev.Session.SaveHintAt
		} else {
			hydrated.Session.SaveHintAt = 20
		}
	}

	if hydrated.Narrative.Flags == nil {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	} else if len(hydrated.Narrative.Flags) == 0 && len(prev.Narrative.Flags) > 0 {
		hydrated.Narrative.Flags = copyStringMap(prev.Narrative.Flags)
	}

	hydrated.Protagonist = mergeProtagonistState(&prev.Protagonist, &hydrated.Protagonist)
	hydrated.World = mergeWorldState(&prev.World, &hydrated.World)
	hydrated.Narrative = mergeNarrativeState(&prev.Narrative, &hydrated.Narrative)

	return hydrated
}

func mergeProtagonistState(prev, next *simstate.ProtagonistState) simstate.ProtagonistState {
	out := *next

	if strings.TrimSpace(out.Name) == "" {
		out.Name = prev.Name
	}

	if strings.TrimSpace(out.Age) == "" {
		out.Age = prev.Age
	}

	if strings.TrimSpace(out.NativeLanguage) == "" {
		out.NativeLanguage = prev.NativeLanguage
	}

	if strings.TrimSpace(out.Class) == "" {
		out.Class = prev.Class
	}

	if strings.TrimSpace(out.Livelihood) == "" {
		out.Livelihood = prev.Livelihood
	}

	if strings.TrimSpace(out.Skills) == "" {
		out.Skills = prev.Skills
	}

	if strings.TrimSpace(out.Limits) == "" {
		out.Limits = prev.Limits
	}

	return out
}

func mergeNarrativeState(prev, next *simstate.NarrativeState) simstate.NarrativeState {
	out := *next

	if len(out.Summary) == 0 {
		out.Summary = append([]string(nil), prev.Summary...)
	}

	if len(out.Inventory) == 0 {
		out.Inventory = append([]string(nil), prev.Inventory...)
	}

	if len(out.OpenThreads) == 0 {
		out.OpenThreads = append([]string(nil), prev.OpenThreads...)
	}

	if strings.TrimSpace(out.Hope) == "" {
		out.Hope = prev.Hope
	}

	if strings.TrimSpace(out.CriticalState) == "" {
		out.CriticalState = prev.CriticalState
	}

	if strings.TrimSpace(out.LanguageMode) == "" {
		out.LanguageMode = prev.LanguageMode
	}

	if !out.AbsoluteLawShown {
		out.AbsoluteLawShown = prev.AbsoluteLawShown
	}

	return out
}

func mergeWorldState(prev, next *simstate.WorldState) simstate.WorldState {
	out := *next

	if strings.TrimSpace(out.LocationName) == "" {
		out.LocationName = prev.LocationName
	}

	if out.Latitude == 0 {
		out.Latitude = prev.Latitude
	}

	if out.Longitude == 0 {
		out.Longitude = prev.Longitude
	}

	if strings.TrimSpace(out.TimeText) == "" {
		out.TimeText = prev.TimeText
	}

	if strings.TrimSpace(out.Weather) == "" {
		out.Weather = prev.Weather
	}

	if strings.TrimSpace(out.MoonPhase) == "" {
		out.MoonPhase = prev.MoonPhase
	}

	if strings.TrimSpace(out.Temperature) == "" {
		out.Temperature = prev.Temperature
	}

	if strings.TrimSpace(out.EventName) == "" {
		out.EventName = prev.EventName
	}

	if strings.TrimSpace(out.Progress) == "" {
		out.Progress = prev.Progress
	}

	return out
}

func nextSimCheckpointTurn(turn int) int {
	if turn < simCheckpointInterval {
		return simCheckpointInterval
	}

	return ((turn / simCheckpointInterval) + 1) * simCheckpointInterval
}

func copyStringMap(in map[string]string) map[string]string {
	if len(in) == 0 {
		return map[string]string{}
	}

	out := make(map[string]string, len(in))
	maps.Copy(out, in)

	return out
}
