package media

import (
	"bytes"
	"crypto/sha256"
	"encoding/base64"
	"fmt"
	"math"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/iris-client-go/v5/webhook"
)

const (
	mimeImageGIF = "image/gif"
	mimeImagePNG = "image/png"
)

type normalizedChunkResponse struct {
	TotalLength int64
	MIMEType    string
	SHA256      string
	EOF         bool
}

func validateChunkResponse(
	response ChunkResponse,
	ref MediaRef,
	request iris.MediaChunkRequest,
	maxTotal int64,
	image bool,
) ([]byte, normalizedChunkResponse, error) {
	metadata, err := normalizeChunkMetadata(response, ref, maxTotal, image)
	if err != nil {
		return nil, normalizedChunkResponse{}, fmt.Errorf("normalize media chunk metadata: %w", err)
	}

	decoded, err := decodeChunkPayload(response, request)
	if err != nil {
		return nil, normalizedChunkResponse{}, fmt.Errorf("decode media chunk payload: %w", err)
	}

	return decoded, metadata, nil
}

func normalizeChunkMetadata(
	response ChunkResponse,
	ref MediaRef,
	maxTotal int64,
	image bool,
) (normalizedChunkResponse, error) {
	if response.TotalLength <= 0 || response.TotalLength > maxTotal {
		return normalizedChunkResponse{}, ErrMediaTooLarge
	}

	if response.MediaCount < 1 || response.MediaCount != ref.MediaCount {
		return normalizedChunkResponse{}, ErrMediaMetadata
	}

	mimeType, err := normalizeMIME(response.MIMEType)
	if err != nil || image && !supportedImageMIME(mimeType) {
		return normalizedChunkResponse{}, ErrMediaFormat
	}

	sha, err := normalizeSHA256(response.SHA256)
	if err != nil {
		return normalizedChunkResponse{}, ErrMediaIntegrity
	}

	return normalizedChunkResponse{
		TotalLength: response.TotalLength,
		MIMEType:    mimeType,
		SHA256:      sha,
		EOF:         response.EOF,
	}, nil
}

func decodeChunkPayload(response ChunkResponse, request iris.MediaChunkRequest) ([]byte, error) {
	maxEncodedLength := (request.Length + 2) / 3 * 4
	if len(response.ChunkBase64) > maxEncodedLength {
		return nil, ErrInvalidChunkResponse
	}

	decoded, err := decodeBase64Strict(response.ChunkBase64)
	if err != nil {
		return nil, ErrInvalidChunkResponse
	}

	if len(decoded) == 0 || len(decoded) > request.Length {
		return nil, ErrMediaTooLarge
	}

	chunkLength := int64(len(decoded))
	if request.Offset < 0 || request.Offset > math.MaxInt64-chunkLength {
		return nil, ErrMediaIncomplete
	}

	end := request.Offset + chunkLength
	if end > response.TotalLength || response.EOF != (end == response.TotalLength) {
		return nil, ErrMediaIncomplete
	}

	if !response.EOF && len(decoded) != request.Length {
		return nil, ErrMediaIncomplete
	}

	return decoded, nil
}

func mediaLimits(messageType string) (int64, bool) {
	if messageType == webhook.MessageTypeFile {
		return MaxFileBytes, false
	}

	return MaxImageBytes, true
}

func normalizeMIME(value string) (string, error) {
	if value == "" || len(value) > 128 || !isASCII(value) {
		return "", ErrMediaFormat
	}

	parts := strings.Split(value, "/")
	if len(parts) != 2 || !isMediaMIMEToken(parts[0]) || !isMediaMIMEToken(parts[1]) {
		return "", ErrMediaFormat
	}

	return value, nil
}

func normalizeSHA256(value string) (string, error) {
	if !isLowerSHA256Hex(value) {
		return "", ErrMediaIntegrity
	}

	return value, nil
}

func decodeBase64Strict(value string) ([]byte, error) {
	if value == "" {
		return nil, ErrInvalidChunkResponse
	}

	decoded, err := base64.StdEncoding.Strict().DecodeString(value)
	if err != nil || base64.StdEncoding.EncodeToString(decoded) != value {
		return nil, ErrInvalidChunkResponse
	}

	return decoded, nil
}

func supportedImageMIME(value string) bool {
	switch strings.ToLower(value) {
	case "image/jpeg", mimeImagePNG, "image/webp", mimeImageGIF:
		return true
	default:
		return false
	}
}

func validImageMagic(mimeType string, data []byte) bool {
	switch strings.ToLower(mimeType) {
	case "image/jpeg":
		return len(data) >= 3 && data[0] == 0xff && data[1] == 0xd8 && data[2] == 0xff
	case mimeImagePNG:
		return len(data) >= 8 && bytes.Equal(data[:8], []byte{0x89, 'P', 'N', 'G', '\r', '\n', 0x1a, '\n'})
	case mimeImageGIF:
		return len(data) >= 6 && (bytes.Equal(data[:6], []byte("GIF87a")) || bytes.Equal(data[:6], []byte("GIF89a")))
	case "image/webp":
		return len(data) >= 12 && bytes.Equal(data[:4], []byte("RIFF")) && bytes.Equal(data[8:12], []byte("WEBP"))
	default:
		return false
	}
}

func canonicalPositiveDecimalMediaIdentity(value string) bool {
	if value == "" || value[0] == '0' {
		return false
	}

	for index := range len(value) {
		if value[index] < '0' || value[index] > '9' {
			return false
		}
	}

	parsed, err := strconv.ParseInt(value, 10, 64)

	return err == nil && parsed > 0
}

func isASCII(value string) bool {
	for index := range len(value) {
		if value[index] >= 0x80 {
			return false
		}
	}

	return true
}

func isMediaMIMEToken(value string) bool {
	if value == "" {
		return false
	}

	for index := range len(value) {
		character := value[index]
		if (character >= 'a' && character <= 'z') ||
			(character >= 'A' && character <= 'Z') ||
			(character >= '0' && character <= '9') {
			continue
		}

		switch character {
		case '!', '#', '$', '&', '^', '_', '.', '+', '-':
		default:
			return false
		}
	}

	return true
}

func isLowerSHA256Hex(value string) bool {
	if len(value) != sha256.Size*2 {
		return false
	}

	for index := range len(value) {
		character := value[index]
		if (character >= '0' && character <= '9') || (character >= 'a' && character <= 'f') {
			continue
		}

		return false
	}

	return true
}

func minInt64(left int64, right int) int {
	if left < int64(right) {
		return int(left)
	}

	return right
}
