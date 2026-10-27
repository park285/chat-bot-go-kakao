package image

import (
	"context"
	"crypto/sha256"
	"encoding/base64"
	"encoding/hex"
	"errors"
	"testing"

	iris "github.com/park285/iris-client-go/v4/iris"
	"github.com/park285/iris-client-go/v4/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCapabilitySourcesUseAuthenticatedAssemblerOnImageQuestionPath(t *testing.T) {
	client := &mediaSourceIrisClient{items: map[int][]byte{
		0: append([]byte("GIF89a"), []byte("first")...),
		1: append([]byte("GIF89a"), []byte("second")...),
	}}

	assembler, err := media.NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	h := newImageControllerHarness(t)
	controller := h.controller()

	controller.Deps.MediaAssembler = assembler

	sources := testCapabilitySources(t, 2)

	handled := controller.HandleIncomingReferencedSourcesCommand(t.Context(), testImageMeta(), sources, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptWhatImage,
	}, false)
	if !handled {
		t.Fatal("HandleIncomingReferencedSourcesCommand() = false, want true")
	}

	calls := h.answer.snapshotCalls()
	if len(calls) != 1 || len(calls[0].images) != 2 {
		t.Fatalf("answer calls = %#v, want two assembled images", calls)
	}

	if len(client.requests) != 2 || len(h.downloadURLs) != 0 {
		t.Fatalf("broker requests = %d, URL downloads = %#v, want two and zero", len(client.requests), h.downloadURLs)
	}
}

type capabilityDrawPathCase struct {
	name       string
	kind       parse.CommandKind
	threadRef  bool
	observed   bool
	callSource func(*imageControllerHarness, *types.MessageContext, []media.ImageSource, parse.ParsedCommand, bool) bool
}

func capabilityDrawPathCases(t *testing.T) []capabilityDrawPathCase {
	t.Helper()

	return []capabilityDrawPathCase{
		{
			name: "direct edit",
			kind: parse.CommandDrawImageEdit,
			callSource: func(h *imageControllerHarness, meta *types.MessageContext, sources []media.ImageSource, parsed parse.ParsedCommand, _ bool) bool {
				return h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, sources, parsed)
			},
		},
		{
			name: "referenced edit",
			kind: parse.CommandDrawImageEdit,
			callSource: func(h *imageControllerHarness, meta *types.MessageContext, sources []media.ImageSource, parsed parse.ParsedCommand, threadRef bool) bool {
				return h.controller().HandleIncomingReferencedSourcesCommand(t.Context(), meta, sources, parsed, threadRef)
			},
		},
		{
			name:      "thread referenced draw",
			kind:      parse.CommandDrawImage,
			threadRef: true,
			callSource: func(h *imageControllerHarness, meta *types.MessageContext, sources []media.ImageSource, parsed parse.ParsedCommand, threadRef bool) bool {
				return h.controller().HandleIncomingReferencedSourcesCommand(t.Context(), meta, sources, parsed, threadRef)
			},
		},
		{
			name:     "observed edit",
			kind:     parse.CommandDrawImageEdit,
			observed: true,
			callSource: func(h *imageControllerHarness, meta *types.MessageContext, _ []media.ImageSource, parsed parse.ParsedCommand, _ bool) bool {
				return h.controller().HandleIncomingObservedImageCommand(t.Context(), meta, parsed)
			},
		},
	}
}

func TestCapabilityDrawPathsUseSourceBridgeWithoutURL(t *testing.T) {
	for _, test := range capabilityDrawPathCases(t) {
		t.Run(test.name, func(t *testing.T) {
			h := newImageControllerHarness(t)
			meta := testImageMeta()

			source, err := media.NewCapabilitySource(testCapabilityRef(webhook.MessageTypePhoto, 0, 1))
			if err != nil {
				t.Fatalf("NewCapabilitySource() error = %v", err)
			}

			sources := []media.ImageSource{source}

			if test.observed {
				rootMeta := *meta

				rootMeta.ChatLogID = "capability-observed-anchor"

				if err := h.controller().RememberObservedSources(t.Context(), &rootMeta, sources); err != nil {
					t.Fatalf("RememberObservedSources() error = %v", err)
				}

				meta = &types.MessageContext{
					RoomID:           meta.RoomID,
					UserID:           meta.UserID,
					ObservedThreadID: rootMeta.ChatLogID,
				}
			}

			handled := test.callSource(h, meta, sources, parse.ParsedCommand{
				Accepted: true,
				Kind:     test.kind,
				Prompt:   "capability draw",
			}, test.threadRef)
			if !handled {
				t.Fatal("capability draw path was not handled")
			}

			if len(h.draw.editCalls)+len(h.draw.threadReferenceCalls) != 1 {
				t.Fatalf("draw calls = %#v / %#v, want one source call", h.draw.editCalls, h.draw.threadReferenceCalls)
			}

			if len(h.downloadURLs) != 0 {
				t.Fatalf("URL downloads = %#v, want none for capability", h.downloadURLs)
			}

			if len(h.draw.editCalls) == 1 {
				if !h.draw.editCalls[0].hasSource || h.draw.editCalls[0].source.MediaRef == nil {
					t.Fatalf("edit call = %#v, want capability source", h.draw.editCalls[0])
				}
			} else if !h.draw.threadReferenceCalls[0].hasSource || h.draw.threadReferenceCalls[0].source.MediaRef == nil {
				t.Fatalf("thread call = %#v, want capability source", h.draw.threadReferenceCalls[0])
			}
		})
	}
}

func TestType27CapabilitySourcesShareAggregateBatchBudget(t *testing.T) {
	first := makeGIF(11 << 20)
	second := makeGIF(10 << 20)
	client := &mediaSourceIrisClient{items: map[int][]byte{0: first, 1: second}}

	assembler, err := media.NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	h := newImageControllerHarness(t)
	controller := h.controller()

	controller.Deps.MediaAssembler = assembler

	controller.ProcessImageSources(t.Context(), testImageMeta(), testCapabilitySources(t, 2), testPromptWhatImage)

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer pipeline ran above shared type-27 limit: %#v", calls)
	}

	assertSingleImageReply(t, h.replies, "image_download_failed")

	if got := client.requestCountForIndex(1); got != 1 {
		t.Fatalf("second media chunk requests = %d, want one metadata chunk before shared-budget rejection", got)
	}
}

func TestType18CapabilityFailsClosedBeforeVision(t *testing.T) {
	h := newImageControllerHarness(t)
	ref := testCapabilityRef(webhook.MessageTypeFile, 0, 1)

	source, err := media.NewCapabilitySource(ref)
	if err != nil {
		t.Fatalf("NewCapabilitySource() error = %v", err)
	}

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), []media.ImageSource{source}, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptWhatImage,
	})
	if !handled {
		t.Fatal("type-18 capability was not consumed")
	}

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("type-18 capability reached vision: %#v", calls)
	}

	assertSingleImageReply(t, h.replies, "file_analysis_unsupported")
}

func TestType18CapabilityImageIsAcceptedByDirectAndReferencedPaths(t *testing.T) {
	for _, test := range []struct {
		name       string
		referenced bool
	}{
		{name: "direct"},
		{name: "referenced", referenced: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			client := &mediaSourceIrisClient{items: map[int][]byte{0: append([]byte("GIF89a"), []byte("image")...)}}

			assembler, err := media.NewAssembler(client)
			if err != nil {
				t.Fatalf("NewAssembler() error = %v", err)
			}

			h := newImageControllerHarness(t)
			controller := h.controller()

			controller.Deps.MediaAssembler = assembler

			source, err := media.NewCapabilitySource(testCapabilityRef(webhook.MessageTypeFile, 0, 1))
			if err != nil {
				t.Fatalf("NewCapabilitySource() error = %v", err)
			}

			parsed := parse.ParsedCommand{Accepted: true, Kind: parse.CommandAsk, Prompt: testPromptWhatImage}

			var handled bool

			if test.referenced {
				handled = controller.HandleIncomingReferencedSourcesCommand(
					t.Context(), testImageMeta(), []media.ImageSource{source}, parsed, false,
				)
			} else {
				handled = controller.HandleIncomingImageSourcesCommand(
					t.Context(), testImageMeta(), []media.ImageSource{source}, parsed,
				)
			}

			if !handled {
				t.Fatal("type-18 capability was not handled")
			}

			calls := h.answer.snapshotCalls()
			if len(calls) != 1 || len(calls[0].images) != 1 || string(calls[0].images[0].Data) != "GIF89aimage" || calls[0].images[0].MIMEType != "image/gif" {
				t.Fatalf("answer calls = %#v, want one validated image", calls)
			}

			if len(h.replies) != 0 {
				t.Fatalf("replies = %#v, want none", h.replies)
			}
		})
	}
}

func TestType18CapabilityRejectsNonImageOrMismatchedImageWithoutVision(t *testing.T) {
	for _, test := range []struct {
		name     string
		mimeType string
		data     []byte
	}{
		{name: "non-image MIME", mimeType: "application/pdf", data: []byte("%PDF-1.7")},
		{name: "MIME and magic mismatch", mimeType: testMIMEImagePNG, data: []byte("GIF89a image")},
		{name: "image MIME and non-image bytes", mimeType: "image/gif", data: []byte("not an image")},
	} {
		t.Run(test.name, func(t *testing.T) {
			client := &mediaSourceIrisClient{
				items:    map[int][]byte{0: test.data},
				mimeType: test.mimeType,
			}

			assembler, err := media.NewAssembler(client)
			if err != nil {
				t.Fatalf("NewAssembler() error = %v", err)
			}

			h := newImageControllerHarness(t)
			controller := h.controller()

			controller.Deps.MediaAssembler = assembler

			source, err := media.NewCapabilitySource(testCapabilityRef(webhook.MessageTypeFile, 0, 1))
			if err != nil {
				t.Fatalf("NewCapabilitySource() error = %v", err)
			}

			handled := controller.HandleIncomingReferencedSourcesCommand(t.Context(), testImageMeta(), []media.ImageSource{source}, parse.ParsedCommand{
				Accepted: true,
				Kind:     parse.CommandAsk,
				Prompt:   testPromptWhatImage,
			}, false)
			if !handled {
				t.Fatal("type-18 capability was not handled")
			}

			if calls := h.answer.snapshotCalls(); len(calls) != 0 {
				t.Fatalf("unsupported type-18 capability reached vision: %#v", calls)
			}

			assertSingleImageReply(t, h.replies, "file_analysis_unsupported")
		})
	}
}

type mediaSourceIrisClient struct {
	items    map[int][]byte
	mimeType string
	requests []iris.MediaChunkRequest
}

var _ iris.MediaClient = (*mediaSourceIrisClient)(nil)

func (client *mediaSourceIrisClient) FetchMediaChunk(_ context.Context, request iris.MediaChunkRequest) (*iris.MediaChunkResponse, error) {
	client.requests = append(client.requests, request)

	data, ok := client.items[request.MediaIndex]

	if !ok || request.Offset < 0 || request.Offset >= int64(len(data)) {
		return nil, errors.New("unexpected media request")
	}

	end := min(int64(len(data)), request.Offset+int64(request.Length))
	chunk := data[request.Offset:end]
	digest := sha256.Sum256(data)
	mimeType := client.mimeType

	if mimeType == "" {
		mimeType = "image/gif"
	}

	return &iris.MediaChunkResponse{
		ChunkBase64: base64.StdEncoding.EncodeToString(chunk),
		TotalLength: int64(len(data)),
		MIMEType:    mimeType,
		SHA256:      hex.EncodeToString(digest[:]),
		EOF:         end == int64(len(data)),
		MediaCount:  len(client.items),
	}, nil
}

func (client *mediaSourceIrisClient) requestCountForIndex(index int) int {
	count := 0

	for _, request := range client.requests {
		if request.MediaIndex == index {
			count++
		}
	}

	return count
}

func testCapabilitySources(t *testing.T, count int) []media.ImageSource {
	t.Helper()

	sources := make([]media.ImageSource, 0, count)
	for index := range count {
		source, err := media.NewCapabilitySource(testCapabilityRef(webhook.MessageTypeMultiPhoto, index, count))
		if err != nil {
			t.Fatalf("NewCapabilitySource(%d) error = %v", index, err)
		}

		sources = append(sources, source)
	}

	return sources
}

func testCapabilityRef(messageType string, index, count int) media.MediaRef {
	return media.MediaRef{
		Version:            media.MediaRefVersion,
		MessageID:          "outer-message",
		SourceGenerationID: 0,
		RawSourceLogID:     11,
		SourceLogID:        12,
		ChatID:             "13",
		ChatLogID:          "14",
		Type:               messageType,
		MediaIndex:         index,
		MediaCount:         count,
	}
}

func makeGIF(size int) []byte {
	data := make([]byte, size)
	copy(data, "GIF89a")

	return data
}
