package corpus

import (
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/memory"
)

const (
	DefaultHololiveScope         = "corpus::hololive"
	HololiveMajorEventSourceKind = "hololive_major_event"
)

type HololiveMajorEvent struct {
	ExternalID     string
	Type           string
	Title          string
	Link           string
	Description    string
	MembersText    string
	Status         string
	LinkStatus     string
	PubDate        time.Time
	EventStartDate time.Time
	EventEndDate   time.Time
	UpdatedAt      time.Time
}

func HololiveMajorEventToUpsertInput(event any, scopeKey, embeddingModel, indexModel string, embedding []float32) memory.UpsertInput {
	normalizedEvent := hololiveMajorEventValue(event)

	scopeKey = strings.TrimSpace(scopeKey)
	if scopeKey == "" {
		scopeKey = DefaultHololiveScope
	}

	title := strings.TrimSpace(normalizedEvent.Title)
	eventType := normalizedTagValue(normalizedEvent.Type, "event")
	summary := strings.Join(hololiveSummaryParts(normalizedEvent, eventType), " | ")
	body := strings.Join(hololiveBodyParts(normalizedEvent), "\n")

	return memory.UpsertInput{
		ScopeKey:   scopeKey,
		Title:      title,
		Summary:    summary,
		Body:       body,
		Tags:       hololiveTags(eventType),
		Importance: hololiveImportance(eventType, normalizedEvent),
		SourceKind: HololiveMajorEventSourceKind,
		EmbedModel: strings.TrimSpace(embeddingModel),
		IndexModel: strings.TrimSpace(indexModel),
		Embedding:  embedding,
		CreatedAt:  hololiveCreatedAt(normalizedEvent),
	}
}

func hololiveSummaryParts(event any, eventType string) []string {
	normalizedEvent := hololiveMajorEventValue(event)
	parts := []string{"hololive", eventType}

	if dateText := hololiveDateText(normalizedEvent); dateText != "" {
		parts = append(parts, dateText)
	}

	if status := strings.TrimSpace(normalizedEvent.Status); status != "" {
		parts = append(parts, status)
	}

	return parts
}

func hololiveBodyParts(event any) []string {
	normalizedEvent := hololiveMajorEventValue(event)
	parts := make([]string, 0, 6)

	if description := strings.TrimSpace(normalizedEvent.Description); description != "" {
		parts = append(parts, description)
	}

	if members := strings.TrimSpace(normalizedEvent.MembersText); members != "" {
		parts = append(parts, "members: "+members)
	}

	if link := strings.TrimSpace(normalizedEvent.Link); link != "" {
		parts = append(parts, "source: "+link)
	}

	if externalID := strings.TrimSpace(normalizedEvent.ExternalID); externalID != "" {
		parts = append(parts, "external_id: "+externalID)
	}

	if linkStatus := strings.TrimSpace(normalizedEvent.LinkStatus); linkStatus != "" {
		parts = append(parts, "link_status: "+linkStatus)
	}

	if dateText := hololiveDateText(normalizedEvent); dateText != "" {
		parts = append(parts, "dates: "+dateText)
	}

	return parts
}

func hololiveMajorEventValue(event any) HololiveMajorEvent {
	switch value := event.(type) {
	case HololiveMajorEvent:
		return value
	case *HololiveMajorEvent:
		if value == nil {
			return HololiveMajorEvent{}
		}

		return *value
	default:
		return HololiveMajorEvent{}
	}
}

func hololiveCreatedAt(event any) time.Time {
	normalizedEvent := hololiveMajorEventValue(event)

	for _, candidate := range []time.Time{normalizedEvent.PubDate, normalizedEvent.EventStartDate, normalizedEvent.UpdatedAt} {
		if !candidate.IsZero() {
			return candidate.UTC()
		}
	}

	return time.Time{}
}

func hololiveDateText(event any) string {
	normalizedEvent := hololiveMajorEventValue(event)

	switch {
	case !normalizedEvent.EventStartDate.IsZero() && !normalizedEvent.EventEndDate.IsZero():
		return normalizedEvent.EventStartDate.UTC().Format(time.DateOnly) + " ~ " + normalizedEvent.EventEndDate.UTC().Format(time.DateOnly)
	case !normalizedEvent.EventStartDate.IsZero():
		return normalizedEvent.EventStartDate.UTC().Format(time.DateOnly)
	case !normalizedEvent.PubDate.IsZero():
		return normalizedEvent.PubDate.UTC().Format(time.DateOnly)
	default:
		return ""
	}
}

func hololiveTags(eventType string) []string {
	base := []string{"hololive", "hololive_corpus", eventType}
	out := make([]string, 0, len(base))

	seen := make(map[string]struct{}, len(base))
	for _, tag := range base {
		tag = normalizedTagValue(tag, "")
		if tag == "" {
			continue
		}

		if _, ok := seen[tag]; ok {
			continue
		}

		seen[tag] = struct{}{}
		out = append(out, tag)
	}

	return out
}

func hololiveImportance(eventType string, event any) float64 {
	normalizedEvent := hololiveMajorEventValue(event)

	switch eventType {
	case "news":
		return 0.72
	case "event":
		if !normalizedEvent.EventStartDate.IsZero() {
			return 0.85
		}

		return 0.78
	default:
		return 0.7
	}
}

func normalizedTagValue(value, fallback string) string {
	value = strings.ToLower(strings.TrimSpace(value))
	if value == "" {
		return strings.TrimSpace(fallback)
	}

	return value
}
