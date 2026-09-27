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

// referencedReplyWire는 Iris webhook 참조 context의 canonical 이름(webhook/payload/attachment/referenced.rs)만 읽는다.
type referencedReplyWire struct {
	SourceType       jsontext.Value `json:"src_type"`
	SourceLogID      jsontext.Value `json:"srcLogId"`
	SourceMessage    string         `json:"src_message"`
	SourceAttachment string         `json:"src_attachment"`
	SourceImages     []struct {
		URL string `json:"url"`
	} `json:"src_images"`
	SourceImagesTruncated bool `json:"src_images_truncated"`

	// 퇴역한 대체 이름(srcType·src_logId·srcMessage)은 키가 있으면(null 포함) 조용히 버리지 않고 wire 전체를
	// 디코드 거절한다. Iris 생산자는 canonical 이름만 내보낸다.
	//   - 도입 리비전: 대체 이름 선택 로직 삭제와 거절은 stack-audit T11(cbgk-referenced-reply-wire-alias-fields).
	//   - 제거 조건: DEC-20260926-stack-referenced-reply-legacy-attachment-retirement 작업(T19)이 참조 wire를
	//     canonical 키 외 전부 거절하는 strict decode로 바꾸면 이 개별 거절을 함께 지운다.
	//   - 재검토: 2026-12-31.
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
	context.SourceType = referencedSourceType(wire.SourceType)

	if mediaDeclared {
		return applyReferencedCapabilityContext(context, wire, capabilitySources, mediaErr)
	}

	return applyLegacyReferencedContext(context, wire)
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

// applyLegacyReferencedContext는 src_media marker가 없는 참조 context를 해석한다. 원본 종류(src_type)가 없으면
// 참조 원본이 없는 것으로 본다. 이미지 원본은 type 27·71이면 src_images를, type 2이면 Iris가 canonical
// srcLogId 없는 원본에만 보내는 src_attachment 문자열({"url":...}) 하나만 읽는다. 두 구형 필드의 소비는
// DEC-20260926-stack-referenced-reply-legacy-attachment-retirement가 Iris 방출과 함께 T19에서 삭제한다.
func applyLegacyReferencedContext(context referencedReplyContext, wire referencedReplyWire) referencedReplyContext {
	if context.SourceType == "" {
		return context
	}

	context.SourceText = strings.TrimSpace(wire.SourceMessage)

	context.VisualDeclared = context.SourceType == "2" || context.SourceType == "27" || context.SourceType == "71"
	context.Truncated = wire.SourceImagesTruncated

	if context.SourceType == "27" || context.SourceType == "71" {
		context.ImageURLs, context.Truncated = boundedReferencedImageURLs(
			wire.SourceImages,
			context.Truncated,
		)
		if context.Truncated {
			context.ImageURLs = nil
		}

		return context
	}

	if context.SourceType == "2" {
		if url := referencedLegacyAttachmentURL(wire.SourceAttachment); url != "" {
			context.ImageURLs = []string{url}
		}
	}

	return context
}

func referencedLegacyAttachmentURL(raw string) string {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return ""
	}

	var attachment struct {
		URL string `json:"url"`
	}

	if err := jsonv2.Unmarshal([]byte(raw), &attachment, jsonv2.RejectUnknownMembers(true)); err != nil {
		return ""
	}

	return strings.TrimSpace(attachment.URL)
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
