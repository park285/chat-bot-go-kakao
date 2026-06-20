package simstate

import "strings"

var simStateFreeTextSanitizer = strings.NewReplacer("\r", " ", "\n", " ", "|", " ", "\t", " ")

func normalizeState(state SimState) SimState {
	if state.Version <= 0 {
		state.Version = SaveVersion
	}

	if strings.TrimSpace(state.Protagonist.Name) == "" {
		state.Protagonist.Name = defaultProtagonistName
	}

	if state.Narrative.Flags == nil {
		state.Narrative.Flags = map[string]string{}
	}

	return sanitizeSimStateFreeText(state)
}

func sanitizeSimStateFreeText(state SimState) SimState {
	state.Protagonist.Name = sanitizeSimStateValue(state.Protagonist.Name)
	state.Protagonist.Class = sanitizeSimStateValue(state.Protagonist.Class)
	state.Protagonist.Livelihood = sanitizeSimStateValue(state.Protagonist.Livelihood)
	state.Protagonist.Skills = sanitizeSimStateValue(state.Protagonist.Skills)
	state.Protagonist.Limits = sanitizeSimStateValue(state.Protagonist.Limits)

	state.World.LocationName = sanitizeSimStateValue(state.World.LocationName)
	state.World.EventName = sanitizeSimStateValue(state.World.EventName)
	state.World.Progress = sanitizeSimStateValue(state.World.Progress)

	state.Narrative.Hope = sanitizeSimStateValue(state.Narrative.Hope)
	state.Narrative.CriticalState = sanitizeSimStateValue(state.Narrative.CriticalState)
	state.Narrative.Summary = sanitizeSimStateSlice(state.Narrative.Summary)
	state.Narrative.Inventory = sanitizeSimStateSlice(state.Narrative.Inventory)
	state.Narrative.OpenThreads = sanitizeSimStateSlice(state.Narrative.OpenThreads)

	if len(state.Narrative.Flags) > 0 {
		sanitizedFlags := make(map[string]string, len(state.Narrative.Flags))
		for key, value := range state.Narrative.Flags {
			sanitizedFlags[sanitizeSimStateValue(key)] = sanitizeSimStateValue(value)
		}

		state.Narrative.Flags = sanitizedFlags
	}

	return state
}

func sanitizeSimStateValue(value string) string {
	return strings.Join(strings.Fields(simStateFreeTextSanitizer.Replace(value)), " ")
}

func sanitizeSimStateSlice(values []string) []string {
	if len(values) == 0 {
		return values
	}

	out := make([]string, len(values))
	for i, value := range values {
		out[i] = sanitizeSimStateValue(value)
	}

	return out
}
