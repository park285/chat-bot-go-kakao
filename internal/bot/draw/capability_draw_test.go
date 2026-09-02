package draw

import (
	"context"
	"errors"
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCapabilityDrawImageEditBlobPassesInMemoryImageToEditor(t *testing.T) {
	h := newDrawHandlerHarness(t)
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	imageData := []byte("capability-image")

	h.ctrl.HandleIncomingDrawImageEditBlob(t.Context(), meta, "capability edit", true, func(context.Context) (types.ImageDownloadResult, error) {
		return types.ImageDownloadResult{Data: imageData, MIMEType: "image/gif"}, nil
	})
	h.wait(t)

	require.Len(t, h.creator.editRequests, 1)

	if got := string(h.creator.editRequests[0].BaseImage.Data); got != string(imageData) {
		t.Fatalf("base image data = %q, want %q", got, imageData)
	}

	if got := h.creator.editRequests[0].BaseImage.MIMEType; got != "image/gif" {
		t.Fatalf("base image MIME type = %q, want image/gif", got)
	}
}

func TestCapabilityDrawImageEditBlobRejectsLoaderFailureBeforeEditor(t *testing.T) {
	h := newDrawHandlerHarness(t)
	wantErr := errors.New("capability rejected")

	h.ctrl.HandleIncomingDrawImageEditBlob(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testUserID}, "capability edit", true, func(context.Context) (types.ImageDownloadResult, error) {
		return types.ImageDownloadResult{}, wantErr
	})

	if h.creator.editCalls != 0 {
		t.Fatalf("editor calls = %d, want zero", h.creator.editCalls)
	}

	if got := h.replySnapshot(); len(got) != 1 || got[0] != "image_download_failed" {
		t.Fatalf("replies = %#v, want image_download_failed", got)
	}

	if got := h.downloadFailures; len(got) != 1 || got[0] != ":capability rejected" {
		t.Fatalf("download failures = %#v, want redacted capability failure", got)
	}
}

func TestCapabilityThreadReferencedDrawImageBlobUsesInMemoryImageWhenNoPreviousState(t *testing.T) {
	h := newDrawHandlerHarness(t)
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}

	NewThreadReferenceHandler(h.ctrl).HandleIncomingDrawImageBlob(t.Context(), meta, "thread capability", func(context.Context) (types.ImageDownloadResult, error) {
		return types.ImageDownloadResult{Data: []byte("thread-image"), MIMEType: "image/png"}, nil
	})
	h.wait(t)

	require.Len(t, h.creator.editRequests, 1)

	if got := string(h.creator.editRequests[0].BaseImage.Data); got != "thread-image" {
		t.Fatalf("thread base image data = %q, want thread-image", got)
	}
}
