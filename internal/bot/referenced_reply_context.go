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
	MatchesThread   bool
	SourceType      string
	SourceLogID     string
	SourceText      string
	ImageURLs       []string
	ImageSources    []media.ImageSource
	MediaDeclared   bool
	VisualDeclared  bool
	Truncated       bool
}

// referencedReplyWire는 Iris webhook 참조 context의 canonical 이름(webhook/payload/attachment/referenced.rs)만 읽는다.
type referencedReplyWire struct {
	SourceType    jsontext.Value `json:"src_type"`
	SourceLogID   jsontext.Value `json:"srcLogId"`
	SourceMessage string         `json:"src_message"`
	SourceImages  []struct {
		URL string `json:"url"`
	} `json:"src_images"`
	SourceImagesTruncated bool `json:"src_images_truncated"`

	// 퇴역한 대체 이름(srcType·src_logId·srcMessage)은 키가 있으면(null 포함) 조용히 버리지 않고 wire 전체를
	// 디코드 거절한다. Iris 생산자는 canonical 이름만 내보낸다.
	RetiredSourceType    jsontext.Value `json:"srcType"`
	RetiredSourceLogID   jsontext.Value `json:"src_logId"`
	RetiredSourceMessage jsontext.Value `json:"srcMessage"`
}

func (w referencedReplyWire) declaresRetiredAlias() bool {
	return len(w.RetiredSourceType) > 0 || len(w.RetiredSourceLogID) > 0 || len(w.RetiredSourceMessage) > 0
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

	context.SourceLogID = referencedSourceLogIDValue(wire.SourceLogID)
	context.MatchesThread = context.ThreadReference && context.SourceLogID != "" &&
		context.SourceLogID == strings.TrimSpace(msg.ThreadID)
	context.SourceType = referencedSourceType(wire.SourceType)

	if mediaDeclared {
		return applyReferencedCapabilityContext(context, wire, capabilitySources, mediaErr)
	}

	return applyReferencedImageContext(context, wire)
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

	if wire.declaresRetiredAlias() {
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
	context.SourceText = strings.TrimSpace(wire.SourceMessage)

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

// applyReferencedImageContext는 marker가 없는 type 27·71의 src_images를 읽는다.
// Type 2는 src_media가 없으면 원본 이미지가 사용 불가능하므로 텍스트만 보존한다.
func applyReferencedImageContext(context referencedReplyContext, wire referencedReplyWire) referencedReplyContext {
	if context.SourceType == "" {
		return context
	}

	context.SourceText = strings.TrimSpace(wire.SourceMessage)

	context.VisualDeclared = context.SourceType == "2" || context.SourceType == "27" || context.SourceType == "71"
	context.Truncated = wire.SourceImagesTruncated

	if context.SourceType == "2" {
		context.Truncated = true

		return context
	}

	if context.SourceType == "27" || context.SourceType == "71" {
		context.ImageURLs, context.Truncated = boundedReferencedImageURLs(
			wire.SourceImages,
			context.Truncated,
		)
		if context.Truncated {
			context.ImageURLs = nil
		}
	}

	return context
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

func referencedSourceType(value jsontext.Value) string {
	raw := bytes.TrimSpace(value)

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
