package media

import (
	"context"
	"crypto/sha256"
	"encoding/base64"
	"encoding/hex"
	"errors"
	"fmt"
	"io"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
)

func TestMediaValidateImageIsOptInForGenericFileAssembly(t *testing.T) {
	for _, test := range []struct {
		name     string
		mimeType string
		data     []byte
	}{
		{name: "jpeg", mimeType: "image/jpeg", data: []byte{0xff, 0xd8, 0xff, 0x00}},
		{name: "png", mimeType: mimeImagePNG, data: []byte{0x89, 'P', 'N', 'G', '\r', '\n', 0x1a, '\n'}},
		{name: "webp", mimeType: "image/webp", data: []byte("RIFFxxxxWEBP")},
		{name: "gif", mimeType: mimeImageGIF, data: []byte("GIF89a payload")},
	} {
		t.Run(test.name, func(t *testing.T) {
			if err := (Media{Data: test.data, MIMEType: test.mimeType, Total: int64(len(test.data))}).ValidateImage(); err != nil {
				t.Fatalf("ValidateImage(valid image) error = %v", err)
			}
		})
	}

	for _, test := range []struct {
		name     string
		mimeType string
		data     []byte
	}{
		{name: "non-image mime", mimeType: "application/pdf", data: []byte("GIF89a payload")},
		{name: "mime magic mismatch", mimeType: mimeImagePNG, data: []byte("GIF89a payload")},
		{name: "non-image bytes", mimeType: mimeImageGIF, data: []byte("not a gif")},
	} {
		t.Run(test.name, func(t *testing.T) {
			if err := (Media{Data: test.data, MIMEType: test.mimeType}).ValidateImage(); !errors.Is(err, ErrMediaFormat) {
				t.Fatalf("ValidateImage() error = %v, want ErrMediaFormat", err)
			}
		})
	}
}

type scriptedIrisClient struct {
	responses []*iris.MediaChunkResponse
	requests  []iris.MediaChunkRequest
}

var _ iris.MediaClient = (*scriptedIrisClient)(nil)

func (client *scriptedIrisClient) FetchMediaChunk(
	_ context.Context,
	request iris.MediaChunkRequest,
) (*iris.MediaChunkResponse, error) {
	client.requests = append(client.requests, request)
	if len(client.responses) == 0 {
		return nil, io.EOF
	}

	response := client.responses[0]

	client.responses = client.responses[1:]

	return response, nil
}

type scriptedFetcher struct {
	responses []ChunkResponse
	requests  []iris.MediaChunkRequest
}

func (fetcher *scriptedFetcher) FetchChunk(
	_ context.Context,
	request iris.MediaChunkRequest,
) (ChunkResponse, error) {
	fetcher.requests = append(fetcher.requests, request)
	if len(fetcher.responses) == 0 {
		return ChunkResponse{}, io.EOF
	}

	response := fetcher.responses[0]

	fetcher.responses = fetcher.responses[1:]

	return response, nil
}

type blockingFetcher struct{}

func (blockingFetcher) FetchChunk(ctx context.Context, _ iris.MediaChunkRequest) (ChunkResponse, error) {
	<-ctx.Done()

	return ChunkResponse{}, fmt.Errorf("wait for blocking fetch context: %w", ctx.Err())
}

func testMediaRef(messageType string, index, count int) MediaRef {
	return MediaRef{
		Version:            MediaRefVersion,
		MessageID:          "message-1",
		SourceGenerationID: 3,
		RawSourceLogID:     2,
		SourceLogID:        9,
		ChatID:             "11",
		ChatLogID:          "12",
		Type:               messageType,
		MediaIndex:         index,
		MediaCount:         count,
	}
}

func testGIFData(length int) []byte {
	if length < len("GIF89a") {
		panic("GIF data length is too short")
	}

	data := make([]byte, length)
	copy(data, "GIF89a")

	return data
}

func chunkResponses(data []byte, chunkSize int, mimeType string, mediaCount int) []*iris.MediaChunkResponse {
	if chunkSize <= 0 {
		panic("chunkSize must be positive")
	}

	digest := sha256Hex(data)
	responses := make([]*iris.MediaChunkResponse, 0, (len(data)+chunkSize-1)/chunkSize)

	for offset := 0; offset < len(data); offset += chunkSize {
		end := min(offset+chunkSize, len(data))

		responses = append(responses, &iris.MediaChunkResponse{
			ChunkBase64: base64.StdEncoding.EncodeToString(data[offset:end]),
			TotalLength: int64(len(data)),
			MIMEType:    mimeType,
			SHA256:      digest,
			EOF:         end == len(data),
			MediaCount:  mediaCount,
		})
	}

	return responses
}

func internalChunkResponses(data []byte, chunkSize int, mimeType string, mediaCount int) []ChunkResponse {
	typed := chunkResponses(data, chunkSize, mimeType, mediaCount)
	responses := make([]ChunkResponse, 0, len(typed))

	for _, response := range typed {
		responses = append(responses, ChunkResponse{
			ChunkBase64: response.ChunkBase64,
			TotalLength: response.TotalLength,
			MIMEType:    response.MIMEType,
			SHA256:      response.SHA256,
			EOF:         response.EOF,
			MediaCount:  response.MediaCount,
		})
	}

	return responses
}

func chunkResponse(
	data []byte,
	total int64,
	eof bool,
	mimeType string,
	mediaCount int,
	sha string,
) ChunkResponse {
	return ChunkResponse{
		ChunkBase64: base64.StdEncoding.EncodeToString(data),
		TotalLength: total,
		MIMEType:    mimeType,
		SHA256:      sha,
		EOF:         eof,
		MediaCount:  mediaCount,
	}
}

func sha256Hex(data []byte) string {
	digest := sha256.Sum256(data)
	return hex.EncodeToString(digest[:])
}
