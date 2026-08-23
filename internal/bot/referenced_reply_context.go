package bot

import (
	"bytes"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"strings"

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
	SourceType       jsontext.Value `json:"src_type"`
	SourceTypeAlt    jsontext.Value `json:"srcType"`
	SourceLogID      jsontext.Value `json:"srcLogId"`
	SourceLogIDAlt   jsontext.Value `json:"src_logId"`
	SourceMessage    string         `json:"src_message"`
	SourceMessageAlt string         `json:"srcMessage"`
	SourceImages     []struct {
		URL string `json:"url"`
	} `json:"src_images"`
	SourceImagesTruncated bool `json:"src_images_truncated"`
}

func parseReferencedReplyContext(msg *types.IncomingMessage) referencedReplyContext {
	context, ok := newReferencedReplyContext(msg)
	if !ok {
		return referencedReplyContext{}
	}

	capabilitySources, mediaDeclared, mediaErr := media.ParseReferencedSources(msg.Attachment, mediaCapabilityIdentity(msg))
	if !mediaDeclared {
		mediaDeclared = referencedMediaKeyDeclared(msg.Attachment)
	}

	context.MediaDeclared = mediaDeclared
	if mediaDeclared {
		context.VisualDeclared = true
	}

	wire, ok := decodeReferencedReplyWire(msg.Attachment)
	if !ok {
		return context
	}

	context.SourceLogID = referencedSourceLogID(wire.SourceLogID, wire.SourceLogIDAlt)
	context.SourceType = referencedSourceType(wire.SourceType, wire.SourceTypeAlt)

	if mediaDeclared {
		return applyReferencedCapabilityContext(context, wire, capabilitySources, mediaErr)
	}

	return applyLegacyReferencedContext(context, msg, wire)
}

func newReferencedReplyContext(msg *types.IncomingMessage) (referencedReplyContext, bool) {
	if msg == nil {
		return referencedReplyContext{}, false
	}

	explicit := strings.TrimSpace(msg.Type) == image.ReplyMessageType
	thread := msg.ThreadScope > 1 && strings.TrimSpace(msg.ThreadID) != ""

	if !explicit && !thread {
		return referencedReplyContext{}, false
	}

	return referencedReplyContext{
		Applicable:      true,
		ExplicitReply:   explicit,
		ThreadReference: !explicit && thread,
	}, true
}

func decodeReferencedReplyWire(attachment string) (referencedReplyWire, bool) {
	var wire referencedReplyWire

	if err := jsonv2.Unmarshal([]byte(strings.TrimSpace(attachment)), &wire); err != nil {
		return referencedReplyWire{}, false
	}

	return wire, true
}

func applyReferencedCapabilityContext(
	context referencedReplyContext,
	wire referencedReplyWire,
	capabilitySources []media.ImageSource,
	mediaErr error,
) referencedReplyContext {
	context.SourceText = referencedSourceText(wire)

	if mediaErr != nil || len(capabilitySources) == 0 || !imageCapabilitySourcesUsable(capabilitySources) {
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

func applyLegacyReferencedContext(
	context referencedReplyContext,
	msg *types.IncomingMessage,
	wire referencedReplyWire,
) referencedReplyContext {
	if context.SourceType == "" {
		resolution := image.ResolveReferencedImage(msg.Type, msg.Attachment, msg.ThreadID, msg.ThreadScope)
		if resolution.URL != "" {
			context.SourceType = "2"
			context.VisualDeclared = true
			context.ImageURLs = []string{resolution.URL}
		}

		return context
	}

	context.SourceText = referencedSourceText(wire)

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

func referencedSourceText(wire referencedReplyWire) string {
	if sourceText := strings.TrimSpace(wire.SourceMessage); sourceText != "" {
		return sourceText
	}

	return strings.TrimSpace(wire.SourceMessageAlt)
}

func referencedMediaKeyDeclared(attachment string) bool {
	decoder := jsontext.NewDecoder(strings.NewReader(strings.TrimSpace(attachment)))
	token, err := decoder.ReadToken()

	if err != nil || token.Kind() != jsontext.KindBeginObject {
		return false
	}

	for decoder.PeekKind() != jsontext.KindEndObject {
		keyToken, err := decoder.ReadToken()
		if err != nil {
			return false
		}

		if keyToken.Kind() != jsontext.KindString {
			return false
		}

		key := keyToken.String()

		if key == "src_media" {
			return true
		}

		if err := decoder.SkipValue(); err != nil {
			return false
		}
	}

	return false
}

func referencedSourceLogID(primary, alternate jsontext.Value) string {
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

func referencedSourceLogIDValue(raw jsontext.Value) string {
	if len(bytes.TrimSpace(raw)) == 0 {
		return ""
	}

	var value string

	if err := jsonv2.Unmarshal(raw, &value); err != nil {
		return ""
	}

	return strings.TrimSpace(value)
}

func referencedSourceType(primary, alternate jsontext.Value) string {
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
