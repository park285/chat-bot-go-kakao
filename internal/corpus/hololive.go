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

func HololiveMajorEventToUpsertInput(event *HololiveMajorEvent, scopeKey, embeddingModel, indexModel string, embedding []float32) memory.UpsertInput {
	resolvedEvent := HololiveMajorEvent{}

	if event != nil {
		resolvedEvent = *event
	}

	scopeKey = strings.TrimSpace(scopeKey)
	if scopeKey == "" {
		scopeKey = DefaultHololiveScope
	}

	title := strings.TrimSpace(resolvedEvent.Title)
	eventType := normalizedTagValue(resolvedEvent.Type, "event")
	summary := strings.Join(hololiveSummaryParts(&resolvedEvent, eventType), " | ")
	body := strings.Join(hololiveBodyParts(&resolvedEvent), "\n")

	return memory.UpsertInput{
		ScopeKey:   scopeKey,
		Title:      title,
		Summary:    summary,
		Body:       body,
		Tags:       hololiveTags(eventType),
		Importance: hololiveImportance(eventType, &resolvedEvent),
		SourceKind: HololiveMajorEventSourceKind,
		EmbedModel: strings.TrimSpace(embeddingModel),
		IndexModel: strings.TrimSpace(indexModel),
		Embedding:  embedding,
		CreatedAt:  hololiveCreatedAt(&resolvedEvent),
	}
}

func hololiveSummaryParts(event *HololiveMajorEvent, eventType string) []string {
	if event == nil {
		return []string{"hololive", eventType}
	}

	parts := []string{"hololive", eventType}

	if dateText := hololiveDateText(event); dateText != "" {
		parts = append(parts, dateText)
	}

	if status := strings.TrimSpace(event.Status); status != "" {
		parts = append(parts, status)
	}

	return parts
}

func hololiveBodyParts(event *HololiveMajorEvent) []string {
	if event == nil {
		return nil
	}

	parts := make([]string, 0, 6)

	if description := strings.TrimSpace(event.Description); description != "" {
		parts = append(parts, description)
	}

	if members := strings.TrimSpace(event.MembersText); members != "" {
		parts = append(parts, "members: "+members)
	}

	if link := strings.TrimSpace(event.Link); link != "" {
		parts = append(parts, "source: "+link)
	}

	if externalID := strings.TrimSpace(event.ExternalID); externalID != "" {
		parts = append(parts, "external_id: "+externalID)
	}

	if linkStatus := strings.TrimSpace(event.LinkStatus); linkStatus != "" {
		parts = append(parts, "link_status: "+linkStatus)
	}

	if dateText := hololiveDateText(event); dateText != "" {
		parts = append(parts, "dates: "+dateText)
	}

	return parts
}

func hololiveCreatedAt(event *HololiveMajorEvent) time.Time {
	if event == nil {
		return time.Time{}
	}

	for _, candidate := range []time.Time{event.PubDate, event.EventStartDate, event.UpdatedAt} {
		if !candidate.IsZero() {
			return candidate.UTC()
		}
	}

	return time.Time{}
}

func hololiveDateText(event *HololiveMajorEvent) string {
	if event == nil {
		return ""
	}

	switch {
	case !event.EventStartDate.IsZero() && !event.EventEndDate.IsZero():
		return event.EventStartDate.UTC().Format(time.DateOnly) + " ~ " + event.EventEndDate.UTC().Format(time.DateOnly)
	case !event.EventStartDate.IsZero():
		return event.EventStartDate.UTC().Format(time.DateOnly)
	case !event.PubDate.IsZero():
		return event.PubDate.UTC().Format(time.DateOnly)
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

func hololiveImportance(eventType string, event *HololiveMajorEvent) float64 {
	switch eventType {
	case "news":
		return 0.72
	case "event":
		if event != nil && !event.EventStartDate.IsZero() {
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
