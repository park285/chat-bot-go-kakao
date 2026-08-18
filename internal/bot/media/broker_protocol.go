package media

import (
	"bytes"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"
)

// MediaRef는 webhook에서 받은 인증 대상 identity 전체를 보존하는 media capability다.
type MediaRef struct {
	Version            int    `json:"version"`
	MessageID          string `json:"messageId"`
	SourceGenerationID int64  `json:"sourceGenerationId"`
	RawSourceLogID     int64  `json:"rawSourceLogId"`
	SourceLogID        int64  `json:"sourceLogId"`
	ChatID             string `json:"chatId"`
	ChatLogID          string `json:"chatLogId"`
	Type               string `json:"type"`
	MediaIndex         int    `json:"mediaIndex"`
	MediaCount         int    `json:"mediaCount"`
}

// UnmarshalJSON는 generation 0과 field 부재를 구분해 identity presence를 보장한다.
func (ref *MediaRef) UnmarshalJSON(data []byte) error {
	type wire struct {
		Version            *int    `json:"version"`
		MessageID          *string `json:"messageId"`
		SourceGenerationID *int64  `json:"sourceGenerationId"`
		RawSourceLogID     *int64  `json:"rawSourceLogId"`
		SourceLogID        *int64  `json:"sourceLogId"`
		ChatID             *string `json:"chatId"`
		ChatLogID          *string `json:"chatLogId"`
		Type               *string `json:"type"`
		MediaIndex         *int    `json:"mediaIndex"`
		MediaCount         *int    `json:"mediaCount"`
	}

	decoder := json.NewDecoder(bytes.NewReader(data))
	decoder.DisallowUnknownFields()

	var decoded wire

	if err := decoder.Decode(&decoded); err != nil {
		return fmt.Errorf("%w: ref JSON is invalid", ErrInvalidMediaRef)
	}

	var trailing any

	if err := decoder.Decode(&trailing); !errors.Is(err, io.EOF) {
		return fmt.Errorf("%w: ref JSON has trailing data", ErrInvalidMediaRef)
	}

	if decoded.Version == nil || decoded.MessageID == nil || decoded.SourceGenerationID == nil ||
		decoded.RawSourceLogID == nil || decoded.SourceLogID == nil || decoded.ChatID == nil ||
		decoded.ChatLogID == nil || decoded.Type == nil || decoded.MediaIndex == nil ||
		decoded.MediaCount == nil {
		return fmt.Errorf("%w: ref JSON is missing identity", ErrInvalidMediaRef)
	}

	candidate := MediaRef{
		Version:            *decoded.Version,
		MessageID:          *decoded.MessageID,
		SourceGenerationID: *decoded.SourceGenerationID,
		RawSourceLogID:     *decoded.RawSourceLogID,
		SourceLogID:        *decoded.SourceLogID,
		ChatID:             *decoded.ChatID,
		ChatLogID:          *decoded.ChatLogID,
		Type:               *decoded.Type,
		MediaIndex:         *decoded.MediaIndex,
		MediaCount:         *decoded.MediaCount,
	}
	if err := candidate.Validate(); err != nil {
		return fmt.Errorf("validate decoded media ref: %w", err)
	}

	*ref = candidate

	return nil
}

// Validate는 broker 요청에 필요한 identity와 media cardinality를 검증한다.
func (ref *MediaRef) Validate() error {
	if ref.Version != MediaRefVersion {
		return fmt.Errorf("%w: unsupported version", ErrInvalidMediaRef)
	}

	if strings.TrimSpace(ref.MessageID) == "" || ref.SourceGenerationID < 0 ||
		ref.RawSourceLogID <= 0 || ref.SourceLogID <= 0 ||
		!canonicalPositiveDecimalMediaIdentity(ref.ChatID) ||
		!canonicalPositiveDecimalMediaIdentity(ref.ChatLogID) {
		return fmt.Errorf("%w: source identity is incomplete", ErrInvalidMediaRef)
	}

	if ref.MediaCount < 1 || ref.MediaCount > MaxMediaCount ||
		ref.MediaIndex < 0 || ref.MediaIndex >= ref.MediaCount {
		return fmt.Errorf("%w: media index/count is invalid", ErrInvalidMediaRef)
	}

	switch ref.Type {
	case MessageTypeImage, MessageTypeFile:
		if ref.MediaIndex != 0 || ref.MediaCount != 1 {
			return fmt.Errorf("%w: single media type requires index 0 and count 1", ErrInvalidMediaRef)
		}
	case MessageTypeMultiImage:
	default:
		return fmt.Errorf("%w: unsupported message type", ErrInvalidMediaRef)
	}

	return nil
}

func (ref *MediaRef) chunkRequest(offset int64) iris.MediaChunkRequest {
	return iris.MediaChunkRequest{
		MessageID:          strings.TrimSpace(ref.MessageID),
		SourceGenerationID: ref.SourceGenerationID,
		RawSourceLogID:     ref.RawSourceLogID,
		SourceLogID:        ref.SourceLogID,
		ChatID:             ref.ChatID,
		ChatLogID:          ref.ChatLogID,
		Type:               ref.Type,
		MediaIndex:         ref.MediaIndex,
		Offset:             offset,
		Length:             MaxChunkBytes,
	}
}

// ChunkResponse는 Iris의 canonical media chunk JSON만 표현한다.
type ChunkResponse struct {
	ChunkBase64 string
	TotalLength int64
	MIMEType    string
	SHA256      string
	EOF         bool
	MediaCount  int
}

// MarshalJSON는 canonical media chunk 필드만 출력한다.
func (response ChunkResponse) MarshalJSON() ([]byte, error) {
	raw, err := json.Marshal(struct {
		ChunkBase64 string `json:"chunkBase64"`
		TotalLength int64  `json:"totalLength"`
		MIMEType    string `json:"mimeType"`
		SHA256      string `json:"sha256"`
		EOF         bool   `json:"eof"`
		MediaCount  int    `json:"mediaCount"`
	}{
		ChunkBase64: response.ChunkBase64,
		TotalLength: response.TotalLength,
		MIMEType:    response.MIMEType,
		SHA256:      response.SHA256,
		EOF:         response.EOF,
		MediaCount:  response.MediaCount,
	})
	if err != nil {
		return nil, fmt.Errorf("marshal canonical media chunk response: %w", err)
	}

	return raw, nil
}

// UnmarshalJSON는 별칭과 unknown field를 거부하고 여섯 필드의 존재를 모두 요구한다.
func (response *ChunkResponse) UnmarshalJSON(data []byte) error {
	type wire struct {
		ChunkBase64 *string `json:"chunkBase64"`
		TotalLength *int64  `json:"totalLength"`
		MIMEType    *string `json:"mimeType"`
		SHA256      *string `json:"sha256"`
		EOF         *bool   `json:"eof"`
		MediaCount  *int    `json:"mediaCount"`
	}

	decoder := json.NewDecoder(bytes.NewReader(data))
	decoder.DisallowUnknownFields()

	var decoded wire

	if err := decoder.Decode(&decoded); err != nil {
		return fmt.Errorf("%w: response JSON is invalid", ErrInvalidChunkResponse)
	}

	var trailing any

	if err := decoder.Decode(&trailing); !errors.Is(err, io.EOF) {
		return fmt.Errorf("%w: response JSON has trailing data", ErrInvalidChunkResponse)
	}

	if decoded.ChunkBase64 == nil || decoded.TotalLength == nil || decoded.MIMEType == nil ||
		decoded.SHA256 == nil || decoded.EOF == nil || decoded.MediaCount == nil {
		return fmt.Errorf("%w: response JSON is missing a canonical field", ErrInvalidChunkResponse)
	}

	*response = ChunkResponse{
		ChunkBase64: *decoded.ChunkBase64,
		TotalLength: *decoded.TotalLength,
		MIMEType:    *decoded.MIMEType,
		SHA256:      *decoded.SHA256,
		EOF:         *decoded.EOF,
		MediaCount:  *decoded.MediaCount,
	}

	return nil
}

// Media는 조립과 integrity 검사를 마친 media blob이다.
type Media struct {
	Data      []byte
	MIMEType  string
	SHA256Hex string
	Total     int64
}

// ValidateImage는 generic media 조립 결과를 vision 입력으로 승격할 때만 호출한다.
// Type=18 조립 자체는 파일 consumer가 사용할 수 있도록 MIME과 magic 검사를 포함하지 않는다.
func (blob Media) ValidateImage() error {
	mimeType, err := normalizeMIME(blob.MIMEType)
	if err != nil || !supportedImageMIME(mimeType) || !validImageMagic(mimeType, blob.Data) {
		return ErrMediaFormat
	}

	return nil
}
