package media

import (
	"bytes"
	"context"
	"encoding/base64"
	"errors"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/iris-client-go/v6/webhook"
)

func TestAssemblerUsesTypedIrisClientAndLosslessIdentityOnEveryChunk(t *testing.T) {
	data := testGIFData(2*MaxChunkBytes + 6)
	ref := testMediaRef(webhook.MessageTypePhoto, 1)

	ref.ChatID = "9223372036854775806"
	ref.ChatLogID = "9223372036854775805"

	client := &scriptedIrisClient{responses: chunkResponses(data, MaxChunkBytes, mimeImageGIF, 1)}

	assembler, err := NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	got, err := assembler.Assemble(t.Context(), ref, nil)
	if err != nil {
		t.Fatalf("Assemble() error = %v", err)
	}

	if !bytes.Equal(got.Data, data) {
		t.Fatalf("Data = %q, want %q", got.Data, data)
	}

	if len(client.requests) != 3 {
		t.Fatalf("request count = %d, want 3", len(client.requests))
	}

	assertMediaChunkRequests(t, client.requests, ref)

	if client.requests[0].Offset != 0 || client.requests[1].Offset != MaxChunkBytes || client.requests[2].Offset != 2*MaxChunkBytes {
		t.Fatalf("offsets = %d,%d,%d, want 0,%d,%d", client.requests[0].Offset, client.requests[1].Offset, client.requests[2].Offset, MaxChunkBytes, 2*MaxChunkBytes)
	}
}

func assertMediaChunkRequests(t *testing.T, requests []iris.MediaChunkRequest, ref MediaRef) {
	t.Helper()

	for index, request := range requests {
		if request.MessageID != ref.MessageID || request.SourceGenerationID != ref.SourceGenerationID ||
			request.RawSourceLogID != ref.RawSourceLogID || request.SourceLogID != ref.SourceLogID ||
			request.ChatID != ref.ChatID || request.ChatLogID != ref.ChatLogID ||
			request.Type != ref.Type || request.MediaIndex != ref.MediaIndex {
			t.Fatalf("request[%d] identity = %+v, want ref %+v", index, request, ref)
		}

		if request.Length != MaxChunkBytes {
			t.Fatalf("request[%d].Length = %d, want max-length %d", index, request.Length, MaxChunkBytes)
		}
	}
}

func TestMultiImageRequiresAndEnforcesSharedAggregateBudget(t *testing.T) {
	first := testMediaRef(webhook.MessageTypeMultiPhoto, 2)
	second := first

	second.MediaIndex = 1

	assembler := &Assembler{fetcher: &scriptedFetcher{}}
	if _, err := assembler.Assemble(t.Context(), first, nil); !errors.Is(err, ErrMediaBudgetNil) {
		t.Fatalf("Assemble(nil budget) error = %v, want ErrMediaBudgetNil", err)
	}

	budget, err := NewBatchBudget(first)
	if err != nil {
		t.Fatalf("NewBatchBudget() error = %v", err)
	}

	finish, err := budget.reserve(first, 11*1024*1024)
	if err != nil {
		t.Fatalf("reserve(first) error = %v", err)
	}

	finish(true)

	if _, err := budget.reserve(second, 10*1024*1024); !errors.Is(err, ErrMediaTooLarge) {
		t.Fatalf("reserve(second) error = %v, want ErrMediaTooLarge", err)
	}

	foreign := second

	foreign.MessageID = "another-message"

	if _, err := budget.reserve(foreign, 1); !errors.Is(err, ErrMediaBudgetMismatch) {
		t.Fatalf("reserve(foreign) error = %v, want ErrMediaBudgetMismatch", err)
	}
}

func TestAssemblerRequiresStableMatchingMediaCount(t *testing.T) {
	data := []byte("GIF89a payload")
	ref := testMediaRef(webhook.MessageTypeMultiPhoto, 2)

	tests := []struct {
		name      string
		responses []ChunkResponse
	}{
		{"missing", internalChunkResponses(data, len(data), mimeImageGIF, 0)},
		{"mismatch", internalChunkResponses(data, len(data), mimeImageGIF, 1)},
		{"changes", func() []ChunkResponse {
			responses := internalChunkResponses(testGIFData(MaxChunkBytes+6), MaxChunkBytes, mimeImageGIF, 2)

			responses[1].MediaCount = 3

			return responses
		}()},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			localBudget, budgetErr := NewBatchBudget(ref)
			if budgetErr != nil {
				t.Fatalf("NewBatchBudget() error = %v", budgetErr)
			}

			assembler := &Assembler{fetcher: &scriptedFetcher{responses: test.responses}}
			if _, err := assembler.Assemble(t.Context(), ref, localBudget); !errors.Is(err, ErrMediaMetadata) {
				t.Fatalf("Assemble() error = %v, want ErrMediaMetadata", err)
			}
		})
	}
}

func TestAssemblerDoesNotReplayStaleChunk(t *testing.T) {
	data := []byte("GIF89a payload")
	first := chunkResponse(data[:6], int64(len(data)), false, mimeImageGIF, 1, sha256Hex(data))
	fetcher := &scriptedFetcher{responses: []ChunkResponse{first, first, first}}
	assembler := &Assembler{fetcher: fetcher}

	_, err := assembler.Assemble(t.Context(), testMediaRef(webhook.MessageTypePhoto, 1), nil)
	if !errors.Is(err, ErrMediaIncomplete) {
		t.Fatalf("Assemble() error = %v, want ErrMediaIncomplete", err)
	}

	if len(fetcher.requests) != 1 || fetcher.requests[0].Offset != 0 {
		t.Fatalf("request offsets = %+v, want one rejected request at offset 0", fetcher.requests)
	}
}

func TestAssemblerAcceptsShortFinalChunkForMaxLengthRequest(t *testing.T) {
	data := []byte("GIF89a")
	client := &scriptedIrisClient{responses: chunkResponses(data, len(data), mimeImageGIF, 1)}

	assembler, err := NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	if _, err := assembler.Assemble(t.Context(), testMediaRef(webhook.MessageTypePhoto, 1), nil); err != nil {
		t.Fatalf("Assemble() error = %v", err)
	}

	if got := client.requests[0].Length; got != MaxChunkBytes {
		t.Fatalf("request Length = %d, want %d", got, MaxChunkBytes)
	}
}

func TestAssemblerRejectsCustomMediaClientContractViolations(t *testing.T) {
	data := []byte("GIF89a")
	validResponse := func() *iris.MediaChunkResponse {
		return &iris.MediaChunkResponse{
			ChunkBase64: base64.StdEncoding.EncodeToString(data),
			TotalLength: int64(len(data)),
			MIMEType:    mimeImageGIF,
			SHA256:      sha256Hex(data),
			EOF:         true,
			MediaCount:  1,
		}
	}
	tests := []struct {
		name   string
		mutate func(*iris.MediaChunkResponse)
		want   error
	}{
		{name: "uppercase SHA", mutate: func(response *iris.MediaChunkResponse) {
			response.SHA256 = strings.Repeat("A", 64)
		}, want: ErrMediaIntegrity},
		{name: "trimmed SHA", mutate: func(response *iris.MediaChunkResponse) {
			response.SHA256 = " " + response.SHA256
		}, want: ErrMediaIntegrity},
		{name: "MIME parameter", mutate: func(response *iris.MediaChunkResponse) {
			response.MIMEType = "image/gif; charset=utf-8"
		}, want: ErrMediaFormat},
		{name: "MIME non ASCII", mutate: func(response *iris.MediaChunkResponse) {
			response.MIMEType = "image/😀"
		}, want: ErrMediaFormat},
		{name: "MIME token punctuation", mutate: func(response *iris.MediaChunkResponse) {
			response.MIMEType = "image/gif;private"
		}, want: ErrMediaFormat},
		{name: "MIME too long", mutate: func(response *iris.MediaChunkResponse) {
			response.MIMEType = strings.Repeat("a", 127) + "/b"
		}, want: ErrMediaFormat},
		{name: "unpadded base64", mutate: func(response *iris.MediaChunkResponse) {
			response.ChunkBase64 = "AAE"
		}, want: ErrInvalidChunkResponse},
		{name: "noncanonical base64 padding bits", mutate: func(response *iris.MediaChunkResponse) {
			response.ChunkBase64 = "AAF="
		}, want: ErrInvalidChunkResponse},
		{name: "short non-final chunk", mutate: func(response *iris.MediaChunkResponse) {
			response.TotalLength = MaxChunkBytes + 1
			response.EOF = false
		}, want: ErrMediaIncomplete},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			response := validResponse()
			test.mutate(response)

			assembler, err := NewAssembler(&scriptedIrisClient{responses: []*iris.MediaChunkResponse{response}})
			if err != nil {
				t.Fatalf("NewAssembler() error = %v", err)
			}

			_, err = assembler.Assemble(t.Context(), testMediaRef(webhook.MessageTypePhoto, 1), nil)
			if !errors.Is(err, test.want) {
				t.Fatalf("Assemble() error = %v, want %v", err, test.want)
			}
		})
	}
}

func TestAssemblerRejectsUnstableMetadataIntegrityAndMagic(t *testing.T) {
	data := testGIFData(MaxChunkBytes + 6)
	tests := []struct {
		name      string
		responses []ChunkResponse
		want      error
	}{
		{"total", func() []ChunkResponse {
			responses := internalChunkResponses(data, MaxChunkBytes, mimeImageGIF, 1)
			responses[0].TotalLength++

			return responses
		}(), ErrMediaMetadata},
		{"mime", func() []ChunkResponse {
			responses := internalChunkResponses(data, MaxChunkBytes, mimeImageGIF, 1)

			responses[1].MIMEType = mimeImagePNG

			return responses
		}(), ErrMediaMetadata},
		{"sha", func() []ChunkResponse {
			responses := internalChunkResponses([]byte("GIF89a payload"), len("GIF89a payload"), mimeImageGIF, 1)

			responses[0].SHA256 = strings.Repeat("0", 64)

			return responses
		}(), ErrMediaIntegrity},
		{"magic", internalChunkResponses([]byte("not-a-gif"), 32, mimeImageGIF, 1), ErrMediaFormat},
		{"premature eof", func() []ChunkResponse {
			response := chunkResponse(data[:6], int64(len(data)), true, mimeImageGIF, 1, sha256Hex(data))
			return []ChunkResponse{response}
		}(), ErrMediaIncomplete},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			assembler := &Assembler{fetcher: &scriptedFetcher{responses: test.responses}}
			_, err := assembler.Assemble(t.Context(), testMediaRef(webhook.MessageTypePhoto, 1), nil)

			if !errors.Is(err, test.want) {
				t.Fatalf("Assemble() error = %v, want %v", err, test.want)
			}
		})
	}
}

func TestAssemblerFileLimitAndContext(t *testing.T) {
	data := []byte("file bytes")
	assembler := &Assembler{fetcher: &scriptedFetcher{responses: internalChunkResponses(data, len(data), "application/octet-stream", 1)}}

	got, err := assembler.Assemble(t.Context(), testMediaRef(webhook.MessageTypeFile, 1), nil)
	if err != nil {
		t.Fatalf("Assemble(file) error = %v", err)
	}

	if got.MIMEType != "application/octet-stream" {
		t.Fatalf("MIMEType = %q", got.MIMEType)
	}

	blocking := &Assembler{fetcher: blockingFetcher{}}
	ctx, cancel := context.WithTimeout(t.Context(), time.Millisecond)

	defer cancel()

	if _, err := blocking.Assemble(ctx, testMediaRef(webhook.MessageTypePhoto, 1), nil); !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("Assemble(timeout) error = %v, want context.DeadlineExceeded", err)
	}
}

func TestAssemblerWithByteLimitRejectsOversizedFileFromFirstChunk(t *testing.T) {
	data := []byte("file bytes")
	fetcher := &scriptedFetcher{responses: []ChunkResponse{
		chunkResponse(data, MaxImageBytes+1, false, "application/octet-stream", 1, sha256Hex(data)),
	}}
	assembler := &Assembler{fetcher: fetcher}

	_, err := assembler.AssembleWithByteLimit(t.Context(), testMediaRef(webhook.MessageTypeFile, 1), nil, MaxImageBytes)
	if !errors.Is(err, ErrMediaTooLarge) {
		t.Fatalf("AssembleWithByteLimit() error = %v, want ErrMediaTooLarge", err)
	}

	if len(fetcher.requests) != 1 {
		t.Fatalf("fetch count = %d, want exactly one", len(fetcher.requests))
	}
}
