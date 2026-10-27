package bot

import (
	"bytes"
	"errors"
	"testing"

	"github.com/park285/iris-client-go/v4/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
)

func TestCapabilityDrawImageSourceReturnsBlobWithoutURL(t *testing.T) {
	client := &type18ServiceMediaClient{data: []byte("GIF89a draw-image"), mimeType: "image/gif"}

	assembler, err := media.NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	source, err := media.NewCapabilitySource(media.MediaRef{
		Version:            media.MediaRefVersion,
		MessageID:          "message",
		SourceGenerationID: 0,
		RawSourceLogID:     11,
		SourceLogID:        12,
		ChatID:             "13",
		ChatLogID:          "14",
		Type:               webhook.MessageTypeFile,
		MediaIndex:         0,
		MediaCount:         1,
	})
	if err != nil {
		t.Fatalf("NewCapabilitySource() error = %v", err)
	}

	blob, err := assembleDrawImageSource(t.Context(), assembler, source)
	if err != nil {
		t.Fatalf("assembleDrawImageSource() error = %v", err)
	}

	if !bytes.Equal(blob.Data, client.data) || blob.MIMEType != client.mimeType {
		t.Fatalf("blob = %#v, want in-memory image", blob)
	}

	if client.calls != 1 {
		t.Fatalf("media broker calls = %d, want 1", client.calls)
	}
}

func TestCapabilityDrawImageSourceRejectsNonImageBeforeDraw(t *testing.T) {
	client := &type18ServiceMediaClient{data: []byte("%PDF-1.7"), mimeType: "application/pdf"}

	assembler, err := media.NewAssembler(client)
	if err != nil {
		t.Fatalf("NewAssembler() error = %v", err)
	}

	source, err := media.NewCapabilitySource(media.MediaRef{
		Version:            media.MediaRefVersion,
		MessageID:          "message",
		SourceGenerationID: 0,
		RawSourceLogID:     11,
		SourceLogID:        12,
		ChatID:             "13",
		ChatLogID:          "14",
		Type:               webhook.MessageTypeFile,
		MediaIndex:         0,
		MediaCount:         1,
	})
	if err != nil {
		t.Fatalf("NewCapabilitySource() error = %v", err)
	}

	_, err = assembleDrawImageSource(t.Context(), assembler, source)
	if !errors.Is(err, media.ErrMediaFormat) {
		t.Fatalf("assembleDrawImageSource() error = %v, want ErrMediaFormat", err)
	}
}
