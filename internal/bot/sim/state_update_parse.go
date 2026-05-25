package sim

import (
	"fmt"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
	"github.com/park285/shared-go/pkg/jsonutil"

	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func parseNarrativeFlagEntry(raw any) narrativeFlagEntry {
	switch value := raw.(type) {
	case string:
		return splitNarrativeFlagString(value)
	default:
		text := strings.TrimSpace(fmt.Sprint(value))
		if text == "" {
			return narrativeFlagEntry{}
		}

		return narrativeFlagEntry{key: text, value: narrativeFlagEnabledValue, ok: true}
	}
}

type narrativeFlagEntry struct {
	key   string
	value string
	ok    bool
}

func splitNarrativeFlagString(raw string) narrativeFlagEntry {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return narrativeFlagEntry{}
	}

	for _, sep := range []string{"=", ":", "："} {
		key, value, ok := strings.Cut(trimmed, sep)
		if !ok {
			continue
		}

		key = strings.TrimSpace(key)
		value = strings.TrimSpace(value)

		if key == "" {
			continue
		}

		if value == "" {
			value = narrativeFlagEnabledValue
		}

		return narrativeFlagEntry{key: key, value: value, ok: true}
	}

	return narrativeFlagEntry{key: trimmed, value: narrativeFlagEnabledValue, ok: true}
}

func stringifyNarrativeFlagValue(raw any) string {
	switch value := raw.(type) {
	case string:
		if trimmed := strings.TrimSpace(value); trimmed != "" {
			return trimmed
		}

		return narrativeFlagEnabledValue
	default:
		text := strings.TrimSpace(fmt.Sprint(value))
		if text == "" {
			return narrativeFlagEnabledValue
		}

		return text
	}
}

type simStateUpdateNormalization struct {
	data    []byte
	changed bool
}

func normalizeSimulationStateUpdateJSON(output string) (simStateUpdateNormalization, error) {
	var root map[string]any

	if err := json.Unmarshal([]byte(output), &root); err != nil {
		return simStateUpdateNormalization{}, fmt.Errorf("unmarshal simulation state update fallback json: %w", err)
	}

	narrativeRaw, ok := root["narrative"]
	if !ok {
		return simStateUpdateNormalization{}, nil
	}

	narrative, ok := narrativeRaw.(map[string]any)
	if !ok {
		return simStateUpdateNormalization{}, nil
	}

	changed := false

	if flags, ok := narrative["flags"]; ok {
		normalizedFlags, flagsChanged := normalizeNarrativeFlags(flags)
		if flagsChanged {
			narrative["flags"] = normalizedFlags
			changed = true
		}
	}

	for _, key := range []string{"summary", "inventory", "openThreads"} {
		raw, ok := narrative[key]
		if !ok {
			continue
		}

		normalizedItems, itemsChanged := normalizeNarrativeStringSlice(raw)
		if !itemsChanged {
			continue
		}

		narrative[key] = normalizedItems
		changed = true
	}

	if !changed {
		return simStateUpdateNormalization{}, nil
	}

	normalized, err := json.Marshal(root)
	if err != nil {
		return simStateUpdateNormalization{}, fmt.Errorf("marshal normalized simulation state update json: %w", err)
	}

	return simStateUpdateNormalization{data: normalized, changed: true}, nil
}

func parseSimulationStateUpdate(output string) (simstate.SimState, error) {
	var next simstate.SimState

	if err := json.Unmarshal([]byte(output), &next); err == nil {
		return next, nil
	}

	extractedBytes, extractErr := jsonutil.Extract(output)
	if extractErr == nil {
		extracted := string(extractedBytes)

		parsed, parsedOK, err := parseExtractedSimulationStateUpdate(extracted)
		if err != nil {
			return simstate.SimState{}, fmt.Errorf("parse extracted simulation state update: %w", err)
		}

		if parsedOK {
			return parsed, nil
		}
	}

	normalization, normalizeErr := normalizeSimulationStateUpdateJSON(output)
	if normalizeErr != nil {
		return simstate.SimState{}, fmt.Errorf("normalize simulation state update: %w", normalizeErr)
	}

	if !normalization.changed {
		return simstate.SimState{}, fmt.Errorf("parse simulation state update: %w", json.Unmarshal([]byte(output), &next))
	}

	if retryErr := json.Unmarshal(normalization.data, &next); retryErr != nil {
		return simstate.SimState{}, fmt.Errorf("parse normalized simulation state update: %w", retryErr)
	}

	return next, nil
}

func normalizeNarrativeFlags(raw any) (map[string]string, bool) {
	switch flags := raw.(type) {
	case []any:
		out := make(map[string]string, len(flags))
		for _, item := range flags {
			entry := parseNarrativeFlagEntry(item)
			if !entry.ok {
				continue
			}

			out[entry.key] = entry.value
		}

		return out, true
	case map[string]any:
		out := make(map[string]string, len(flags))
		for key, value := range flags {
			trimmedKey := strings.TrimSpace(key)
			if trimmedKey == "" {
				continue
			}

			out[trimmedKey] = stringifyNarrativeFlagValue(value)
		}

		return out, true
	default:
		return nil, false
	}
}

func normalizeNarrativeStringSlice(raw any) ([]string, bool) {
	switch value := raw.(type) {
	case string:
		trimmed := strings.TrimSpace(value)
		if trimmed == "" {
			return []string{}, true
		}

		return []string{trimmed}, true
	case []any:
		out := make([]string, 0, len(value))
		for _, item := range value {
			text := strings.TrimSpace(fmt.Sprint(item))
			if text == "" {
				continue
			}

			out = append(out, text)
		}

		return out, true
	default:
		return nil, false
	}
}

func parseExtractedSimulationStateUpdate(extracted string) (simstate.SimState, bool, error) {
	var next simstate.SimState

	if err := json.Unmarshal([]byte(extracted), &next); err == nil {
		return next, true, nil
	}

	normalization, normalizeErr := normalizeSimulationStateUpdateJSON(extracted)
	if normalizeErr != nil {
		return simstate.SimState{}, false, fmt.Errorf("normalize extracted simulation state update: %w", normalizeErr)
	}

	if !normalization.changed {
		return simstate.SimState{}, false, nil
	}

	if retryErr := json.Unmarshal(normalization.data, &next); retryErr != nil {
		return simstate.SimState{}, false, fmt.Errorf("parse normalized extracted simulation state update: %w", retryErr)
	}

	return next, true, nil
}
