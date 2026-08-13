package bot

import (
	"bytes"
	stdjson "encoding/json"
	"strings"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	maxReferencedImages        = image.MaxReferencedImageCount
	maxReferencedImageURLBytes = 2_048
)

type referencedReplyContext struct {
	Applicable      bool
	ExplicitReply   bool
	ThreadReference bool
	SourceType      string
	SourceLogID     string
	SourceText      string
	ImageURLs       []string
	ImageSources    []media.ImageSource
	MediaDeclared   bool
	VisualDeclared  bool
	Truncated       bool
}

type referencedReplyWire struct {
	SourceType       json.RawMessage `json:"src_type"`
	SourceTypeAlt    json.RawMessage `json:"srcType"`
	SourceLogID      json.RawMessage `json:"srcLogId"`
	SourceLogIDAlt   json.RawMessage `json:"src_logId"`
	SourceMessage    string          `json:"src_message"`
	SourceMessageAlt string          `json:"srcMessage"`
	SourceImages     []struct {
		URL string `json:"url"`
	} `json:"src_images"`
	SourceImagesTruncated bool `json:"src_images_truncated"`
}

func parseReferencedReplyContext(msg *types.IncomingMessage) referencedReplyContext {
	if msg == nil {
		return referencedReplyContext{}
	}

	explicit := strings.TrimSpace(msg.Type) == image.ReplyMessageType
	thread := msg.ThreadScope > 1 && strings.TrimSpace(msg.ThreadID) != ""

	if !explicit && !thread {
		return referencedReplyContext{}
	}

	context := referencedReplyContext{
		Applicable:      true,
		ExplicitReply:   explicit,
		ThreadReference: !explicit && thread,
	}

	capabilitySources, mediaDeclared, mediaErr := media.ParseReferencedSources(msg.Attachment, mediaCapabilityIdentity(msg))
	if !mediaDeclared {
		mediaDeclared = referencedMediaKeyDeclared(msg.Attachment)
	}

	context.MediaDeclared = mediaDeclared
	if mediaDeclared {
		context.VisualDeclared = true
	}

	var wire referencedReplyWire

	if err := json.Unmarshal([]byte(strings.TrimSpace(msg.Attachment)), &wire); err != nil {
		return context
	}

	context.SourceLogID = referencedSourceLogID(wire.SourceLogID, wire.SourceLogIDAlt)
	context.SourceType = referencedSourceType(wire.SourceType, wire.SourceTypeAlt)

	if mediaDeclared {
		context.SourceText = strings.TrimSpace(wire.SourceMessage)
		if context.SourceText == "" {
			context.SourceText = strings.TrimSpace(wire.SourceMessageAlt)
		}

		if mediaErr != nil || !imageCapabilitySourcesUsable(capabilitySources) {
			return context
		}

		markerType := capabilitySources[0].MediaRef.Type
		if context.SourceType != "" && context.SourceType != markerType {
			return context
		}

		context.SourceType = markerType
		context.ImageSources = capabilitySources

		return context
	}

	if context.SourceType == "" {
		resolution := image.ResolveReferencedImage(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
		if resolution.URL != "" {
			context.SourceType = "2"
			context.VisualDeclared = true
			context.ImageURLs = []string{resolution.URL}
		}

		return context
	}

	context.SourceText = strings.TrimSpace(wire.SourceMessage)
	if context.SourceText == "" {
		context.SourceText = strings.TrimSpace(wire.SourceMessageAlt)
	}

	context.VisualDeclared = context.SourceType == "2" || context.SourceType == "27" || context.SourceType == "71"
	context.Truncated = wire.SourceImagesTruncated

	if context.SourceType == "27" || context.SourceType == "71" {
		// 상위 truncation 표시는 canonical 목록이 일부라는 뜻이며, 남은 유효 항목은 계속 근거로 사용한다.
		context.ImageURLs, context.Truncated = boundedReferencedImageURLs(
			wire.SourceImages,
			context.Truncated,
		)

		return context
	}

	if context.SourceType == "2" {
		resolution := image.ResolveReferencedImage(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
		if resolution.URL != "" {
			context.ImageURLs = []string{resolution.URL}
		}
	}

	return context
}

func referencedMediaKeyDeclared(attachment string) bool {
	decoder := stdjson.NewDecoder(strings.NewReader(strings.TrimSpace(attachment)))
	token, err := decoder.Token()

	if err != nil || token != stdjson.Delim('{') {
		return false
	}

	for decoder.More() {
		keyToken, err := decoder.Token()
		if err != nil {
			return false
		}

		key, ok := keyToken.(string)
		if !ok {
			return false
		}

		if key == "src_media" {
			return true
		}

		var ignored stdjson.RawMessage

		if err := decoder.Decode(&ignored); err != nil {
			return false
		}
	}

	return false
}

func referencedSourceLogID(primary, alternate json.RawMessage) string {
	primaryID := referencedSourceLogIDValue(primary)
	alternateID := referencedSourceLogIDValue(alternate)

	if primaryID != "" && alternateID != "" && primaryID != alternateID {
		return ""
	}

	if primaryID != "" {
		return primaryID
	}

	return alternateID
}

func referencedSourceLogIDValue(raw json.RawMessage) string {
	if len(bytes.TrimSpace(raw)) == 0 {
		return ""
	}

	var value string

	if err := json.Unmarshal(raw, &value); err != nil {
		return ""
	}

	return strings.TrimSpace(value)
}

func referencedSourceType(primary, alternate json.RawMessage) string {
	raw := bytes.TrimSpace(primary)
	if len(raw) == 0 {
		raw = bytes.TrimSpace(alternate)
	}

	for _, sourceType := range []string{"1", "2", "18", "27", "71"} {
		if bytes.Equal(raw, []byte(sourceType)) || bytes.Equal(raw, []byte(`"`+sourceType+`"`)) {
			return sourceType
		}
	}

	return ""
}

func boundedReferencedImageURLs(
	images []struct {
		URL string `json:"url"`
	},
	truncated bool,
) ([]string, bool) {
	urls := make([]string, 0, min(len(images), maxReferencedImages))
	seen := make(map[string]struct{}, min(len(images), maxReferencedImages))

	for _, candidate := range images {
		url := strings.TrimSpace(candidate.URL)
		if url == "" || len(url) > maxReferencedImageURLBytes || len(urls) >= maxReferencedImages {
			truncated = true
			continue
		}

		if _, exists := seen[url]; exists {
			truncated = true
			continue
		}

		seen[url] = struct{}{}
		urls = append(urls, url)
	}

	return urls, truncated
}
