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

func HololiveMajorEventToUpsertInput(event HololiveMajorEvent, scopeKey string, embeddingModel, indexModel string, embedding []float32) memory.UpsertInput {
	scopeKey = strings.TrimSpace(scopeKey)
	if scopeKey == "" {
		scopeKey = DefaultHololiveScope
	}

	title := strings.TrimSpace(event.Title)
	eventType := normalizedTagValue(event.Type, "event")
	summaryParts := []string{
		"hololive",
		eventType,
	}
	if dateText := hololiveDateText(event); dateText != "" {
		summaryParts = append(summaryParts, dateText)
	}
	if status := strings.TrimSpace(event.Status); status != "" {
		summaryParts = append(summaryParts, status)
	}

	bodyParts := make([]string, 0, 6)
	if description := strings.TrimSpace(event.Description); description != "" {
		bodyParts = append(bodyParts, description)
	}
	if members := strings.TrimSpace(event.MembersText); members != "" {
		bodyParts = append(bodyParts, "members: "+members)
	}
	if link := strings.TrimSpace(event.Link); link != "" {
		bodyParts = append(bodyParts, "source: "+link)
	}
	if externalID := strings.TrimSpace(event.ExternalID); externalID != "" {
		bodyParts = append(bodyParts, "external_id: "+externalID)
	}
	if linkStatus := strings.TrimSpace(event.LinkStatus); linkStatus != "" {
		bodyParts = append(bodyParts, "link_status: "+linkStatus)
	}
	if dateText := hololiveDateText(event); dateText != "" {
		bodyParts = append(bodyParts, "dates: "+dateText)
	}

	return memory.UpsertInput{
		ScopeKey:   scopeKey,
		Title:      title,
		Summary:    strings.Join(summaryParts, " | "),
		Body:       strings.Join(bodyParts, "\n"),
		Tags:       hololiveTags(eventType),
		Importance: hololiveImportance(eventType, event),
		SourceKind: HololiveMajorEventSourceKind,
		EmbedModel: strings.TrimSpace(embeddingModel),
		IndexModel: strings.TrimSpace(indexModel),
		Embedding:  embedding,
		CreatedAt:  hololiveCreatedAt(event),
	}
}

func hololiveCreatedAt(event HololiveMajorEvent) time.Time {
	for _, candidate := range []time.Time{event.PubDate, event.EventStartDate, event.UpdatedAt} {
		if !candidate.IsZero() {
			return candidate.UTC()
		}
	}
	return time.Time{}
}

func hololiveDateText(event HololiveMajorEvent) string {
	switch {
	case !event.EventStartDate.IsZero() && !event.EventEndDate.IsZero():
		return event.EventStartDate.UTC().Format("2006-01-02") + " ~ " + event.EventEndDate.UTC().Format("2006-01-02")
	case !event.EventStartDate.IsZero():
		return event.EventStartDate.UTC().Format("2006-01-02")
	case !event.PubDate.IsZero():
		return event.PubDate.UTC().Format("2006-01-02")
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

func hololiveImportance(eventType string, event HololiveMajorEvent) float64 {
	switch eventType {
	case "news":
		return 0.72
	case "event":
		if !event.EventStartDate.IsZero() {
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
