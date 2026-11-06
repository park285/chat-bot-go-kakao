package media

import (
	"bytes"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"strconv"
	"strings"

	"github.com/park285/iris-client-go/v5/webhook"
)

var ErrInvalidMediaMarker = errors.New("invalid media marker")

// decodeUniqueObject는 허용 key set을 조회만 하므로 호출마다 만들지 않고 공유한다.
var (
	mediaMarkerFields     = map[string]struct{}{"version": {}, "type": {}, "count": {}, "items": {}}
	mediaMarkerItemFields = map[string]struct{}{"index": {}}
)

type CapabilityIdentity struct {
	MessageID          string
	SourceGenerationID *int64
	RawSourceLogID     *int64
	SourceLogID        *int64
	ChatID             string
	ChatLogID          string
}

type parsedMarker struct {
	Version int
	Type    string
	Count   int
	Indices []int
}

// ParseDirectSources는 canonical media marker를 outer webhook identity에 결합한다.
func ParseDirectSources(messageType, attachment string, identity CapabilityIdentity) ([]ImageSource, bool, error) {
	fields, err := decodeOuterAttachment(attachment)
	if err != nil {
		return nil, declaresTopLevelKey(attachment, "media"), fmt.Errorf("decode direct media attachment: %w", err)
	}

	raw, declared := fields["media"]
	if !declared {
		return nil, false, nil
	}

	if _, hasReferenced := fields["src_media"]; hasReferenced {
		return nil, true, ErrInvalidMediaMarker
	}

	if _, hasSelector := fields["srcLogId"]; hasSelector {
		return nil, true, ErrInvalidMediaMarker
	}

	marker, err := parseMarker(raw)
	if err != nil || marker.Type != strings.TrimSpace(messageType) {
		return nil, true, ErrInvalidMediaMarker
	}

	sources, err := bindMarker(marker, identity)
	if err != nil {
		return nil, true, fmt.Errorf("bind direct media marker: %w", err)
	}

	return sources, true, nil
}

// ParseReferencedSources는 canonical src_media marker를 outer webhook identity에 결합한다.
func ParseReferencedSources(attachment string, identity CapabilityIdentity) ([]ImageSource, bool, error) {
	fields, err := decodeOuterAttachment(attachment)
	if err != nil {
		return nil, declaresTopLevelKey(attachment, "src_media"), fmt.Errorf("decode referenced media attachment: %w", err)
	}

	raw, declared := fields["src_media"]
	if !declared {
		return nil, false, nil
	}

	if _, hasDirect := fields["media"]; hasDirect {
		return nil, true, ErrInvalidMediaMarker
	}

	selector, ok := decodeRequiredString(fields["srcLogId"])
	if !ok || !positiveDecimalIdentity(selector) {
		return nil, true, ErrInvalidMediaMarker
	}

	marker, err := parseMarker(raw)
	if err != nil {
		return nil, true, fmt.Errorf("parse referenced media marker: %w", err)
	}

	sourceType, ok := decodeCanonicalMessageType(fields["src_type"])
	if !ok || sourceType != marker.Type {
		return nil, true, ErrInvalidMediaMarker
	}

	sources, err := bindMarker(marker, identity)
	if err != nil {
		return nil, true, fmt.Errorf("bind referenced media marker: %w", err)
	}

	return sources, true, nil
}

func bindMarker(marker parsedMarker, identity CapabilityIdentity) ([]ImageSource, error) {
	if err := identity.validate(); err != nil {
		return nil, fmt.Errorf("validate media capability identity: %w", err)
	}

	sources := make([]ImageSource, 0, marker.Count)
	for _, index := range marker.Indices {
		ref := MediaRef{
			Version:            marker.Version,
			MessageID:          strings.TrimSpace(identity.MessageID),
			SourceGenerationID: *identity.SourceGenerationID,
			RawSourceLogID:     *identity.RawSourceLogID,
			SourceLogID:        *identity.SourceLogID,
			ChatID:             identity.ChatID,
			ChatLogID:          identity.ChatLogID,
			Type:               marker.Type,
			MediaIndex:         index,
			MediaCount:         marker.Count,
		}

		source, err := NewCapabilitySource(ref)
		if err != nil {
			return nil, ErrInvalidMediaMarker
		}

		sources = append(sources, source)
	}

	return sources, nil
}

func (identity CapabilityIdentity) validate() error {
	if strings.TrimSpace(identity.MessageID) == "" || identity.SourceGenerationID == nil ||
		identity.RawSourceLogID == nil || identity.SourceLogID == nil ||
		*identity.SourceGenerationID < 0 || *identity.RawSourceLogID <= 0 || *identity.SourceLogID <= 0 ||
		!canonicalPositiveDecimalMediaIdentity(identity.ChatID) ||
		!canonicalPositiveDecimalMediaIdentity(identity.ChatLogID) {
		return ErrInvalidMediaMarker
	}

	return nil
}

func decodeOuterAttachment(raw string) (map[string]jsontext.Value, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return map[string]jsontext.Value{}, nil
	}

	fields, err := decodeUniqueObject([]byte(trimmed), nil)
	if err != nil {
		return nil, ErrInvalidMediaMarker
	}

	return fields, nil
}

func declaresTopLevelKey(raw, target string) bool {
	decoder := jsontext.NewDecoder(strings.NewReader(strings.TrimSpace(raw)))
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

		if key == target {
			return true
		}

		if err := decoder.SkipValue(); err != nil {
			return false
		}
	}

	return false
}

func parseMarker(raw jsontext.Value) (parsedMarker, error) {
	fields, err := decodeUniqueObject(raw, mediaMarkerFields)

	if err != nil || len(fields) != len(mediaMarkerFields) {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	version, ok := decodeRequiredInt(fields["version"])
	if !ok || version != MediaRefVersion {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	messageType, ok := decodeRequiredString(fields["type"])
	if !ok || messageType != strings.TrimSpace(messageType) {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	count, ok := decodeRequiredInt(fields["count"])
	if !ok || count < 1 || count > MaxMediaCount {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	if (messageType == webhook.MessageTypePhoto || messageType == webhook.MessageTypeFile) && count != 1 {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	if messageType != webhook.MessageTypePhoto && messageType != webhook.MessageTypeMultiPhoto && messageType != webhook.MessageTypeFile {
		return parsedMarker{}, ErrInvalidMediaMarker
	}

	indices, err := parseMarkerItems(fields["items"], count)
	if err != nil {
		return parsedMarker{}, fmt.Errorf("parse media marker items: %w", err)
	}

	return parsedMarker{Version: version, Type: messageType, Count: count, Indices: indices}, nil
}

func parseMarkerItems(raw jsontext.Value, count int) ([]int, error) {
	decoder := jsontext.NewDecoder(bytes.NewReader(raw))
	token, err := decoder.ReadToken()

	if err != nil || token.Kind() != jsontext.KindBeginArray {
		return nil, ErrInvalidMediaMarker
	}

	indices := make([]int, 0, count)
	seen := make(map[int]struct{}, count)

	for decoder.PeekKind() != jsontext.KindEndArray {
		item, err := decoder.ReadValue()
		if err != nil {
			return nil, ErrInvalidMediaMarker
		}

		fields, err := decodeUniqueObject(item, mediaMarkerItemFields)
		if err != nil || len(fields) != 1 {
			return nil, ErrInvalidMediaMarker
		}

		index, ok := decodeRequiredInt(fields["index"])
		if !ok || index < 0 || index >= count {
			return nil, ErrInvalidMediaMarker
		}

		if _, duplicate := seen[index]; duplicate {
			return nil, ErrInvalidMediaMarker
		}

		seen[index] = struct{}{}
		indices = append(indices, index)
	}

	if _, err := decoder.ReadToken(); err != nil || len(indices) != count {
		return nil, ErrInvalidMediaMarker
	}

	if _, err := decoder.ReadValue(); !errors.Is(err, io.EOF) {
		return nil, ErrInvalidMediaMarker
	}

	for expected, actual := range indices {
		if expected != actual {
			return nil, ErrInvalidMediaMarker
		}
	}

	return indices, nil
}

func decodeUniqueObject(raw []byte, allowed map[string]struct{}) (map[string]jsontext.Value, error) {
	decoder := jsontext.NewDecoder(bytes.NewReader(raw))
	token, err := decoder.ReadToken()

	if err != nil || token.Kind() != jsontext.KindBeginObject {
		return nil, ErrInvalidMediaMarker
	}

	fields := make(map[string]jsontext.Value)

	for decoder.PeekKind() != jsontext.KindEndObject {
		keyToken, err := decoder.ReadToken()
		if err != nil {
			return nil, ErrInvalidMediaMarker
		}

		if keyToken.Kind() != jsontext.KindString {
			return nil, ErrInvalidMediaMarker
		}

		key := keyToken.String()

		if _, duplicate := fields[key]; duplicate {
			return nil, ErrInvalidMediaMarker
		}

		if allowed != nil {
			if _, ok := allowed[key]; !ok {
				return nil, ErrInvalidMediaMarker
			}
		}

		value, err := decoder.ReadValue()
		if err != nil {
			return nil, ErrInvalidMediaMarker
		}

		fields[key] = value.Clone()
	}

	if _, err := decoder.ReadToken(); err != nil {
		return nil, ErrInvalidMediaMarker
	}

	if _, err := decoder.ReadValue(); !errors.Is(err, io.EOF) {
		return nil, ErrInvalidMediaMarker
	}

	return fields, nil
}

func decodeRequiredInt(raw jsontext.Value) (int, bool) {
	if len(raw) == 0 {
		return 0, false
	}

	decoder := jsontext.NewDecoder(bytes.NewReader(raw))
	token, err := decoder.ReadToken()

	if err != nil || token.Kind() != jsontext.KindNumber {
		return 0, false
	}

	parsed, err := token.Int()
	if err != nil || int64(int(parsed)) != parsed {
		return 0, false
	}

	return int(parsed), true
}

func decodeRequiredString(raw jsontext.Value) (string, bool) {
	if len(raw) == 0 {
		return "", false
	}

	var value string

	if err := jsonv2.Unmarshal(raw, &value); err != nil {
		return "", false
	}

	return value, true
}

func decodeCanonicalMessageType(raw jsontext.Value) (string, bool) {
	value, ok := decodeRequiredString(raw)
	if !ok || value != strings.TrimSpace(value) {
		return "", false
	}

	return value, value == webhook.MessageTypePhoto || value == webhook.MessageTypeMultiPhoto || value == webhook.MessageTypeFile
}

func positiveDecimalIdentity(value string) bool {
	if value == "" || value != strings.TrimSpace(value) || value[0] == '0' {
		return false
	}

	parsed, err := strconv.ParseUint(value, 10, 64)

	return err == nil && parsed > 0
}
