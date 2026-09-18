package bot

import (
	"context"
	"crypto/sha256"
	"encoding/base64"
	"encoding/hex"
	"errors"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestServiceRoutesType18ImageCapabilityThroughDirectAndReferencedPaths(t *testing.T) {
	for _, test := range []struct {
		name       string
		referenced bool
	}{
		{name: "direct"},
		{name: "referenced", referenced: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			client := &type18ServiceMediaClient{
				data:     []byte("GIF89a service-image"),
				mimeType: "image/gif",
			}
			generator := &stubGenerator{reply: testActionAnswer}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{
				MediaClient: client,
			})
			testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

			message := type18ServiceMessage(test.referenced)
			svc.HandleIncoming(withInlineCommandJobs(t.Context()), message)

			if generator.calls != 1 || len(generator.input.InputImages) != 1 {
				t.Fatalf("generator calls/images = %d/%d, want 1/1", generator.calls, len(generator.input.InputImages))
			}

			if got := string(generator.input.InputImages[0].Data); got != string(client.data) {
				t.Fatalf("vision data = %q, want broker bytes", got)
			}

			if got := generator.input.InputImages[0].MIMEType; got != client.mimeType {
				t.Fatalf("vision MIME = %q, want %q", got, client.mimeType)
			}

			if client.calls != 1 {
				t.Fatalf("media broker calls = %d, want 1", client.calls)
			}
		})
	}
}

func TestServiceRejectsType18NonImageWithoutLLMForDirectAndReferencedPaths(t *testing.T) {
	for _, test := range []struct {
		name       string
		referenced bool
	}{
		{name: "direct", referenced: false},
		{name: "referenced", referenced: true},
	} {
		t.Run(test.name, func(t *testing.T) {
			client := &type18ServiceMediaClient{
				data:     []byte("%PDF-1.7 file"),
				mimeType: "application/pdf",
			}
			generator := &stubGenerator{reply: testActionAnswer}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{
				MediaClient: client,
			})

			outbox := &imageNoticeOutbox{}

			svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}
			testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

			message := type18ServiceMessage(test.referenced)

			message.CanonicalMessageID = "message:type18-notice:" + test.name
			svc.HandleIncoming(withInlineCommandJobs(t.Context()), message)

			if generator.calls != 0 {
				t.Fatalf("generator calls = %d, want 0", generator.calls)
			}

			assertSingleReply(t, replier.messages, "file_analysis_unsupported")

			if outbox.staged.Kind != usage.StagedReplyNotice {
				t.Fatalf("staged reply kind = %v, want notice", outbox.staged.Kind)
			}

			if client.calls != 1 {
				t.Fatalf("media broker calls = %d, want 1", client.calls)
			}
		})
	}
}

func TestServiceDoesNotPersistPlainType18AsObservedImage(t *testing.T) {
	observedImages := imageobserved.NewInMemoryStore()
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		ObservedImageStore: observedImages,
	})
	testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

	message := type18ServiceMessage(false)

	message.Text = "첨부 파일"

	meta := messageContextFromIncoming(message)
	observation := observeIncomingAttachedImage(t.Context(), svc, message, meta)

	if len(observation.ImageSources) != 1 || observation.ImageSources[0].MediaRef == nil ||
		observation.ImageSources[0].MediaRef.Type != media.MessageTypeFile {
		t.Fatalf("type18 observation = %#v, want one file capability", observation)
	}

	if observation.StoreErr != nil {
		t.Fatalf("type18 observation StoreErr = %v, want nil", observation.StoreErr)
	}

	if _, found, err := observedImages.GetSources(t.Context(), meta); err != nil || found {
		t.Fatalf("type18 observed lookup = (found:%t, err:%v), want (false,nil)", found, err)
	}
}

func type18ServiceMessage(referenced bool) *types.IncomingMessage {
	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)
	dataMarker := `{"version":1,"type":"18","count":1,"items":[{"index":0}]}`
	attachment := `{"media":` + dataMarker + `}`
	messageType := media.MessageTypeFile

	if referenced {
		messageType = image.ReplyMessageType
		attachment = `{"src_type":"18","srcLogId":"303","src_media":` + dataMarker + `}`
	}

	return &types.IncomingMessage{
		Text:               "!질문 이 파일을 분석해줘",
		RoomID:             "505",
		UserID:             captureTestUserID,
		ChatLogID:          "404",
		MessageID:          "outer-type18-message",
		SourceGenerationID: &generation,
		RawSourceLogID:     &rawSourceLogID,
		SourceLogID:        &sourceLogID,
		Type:               messageType,
		Attachment:         attachment,
	}
}

type type18ServiceMediaClient struct {
	data     []byte
	mimeType string
	calls    int
}

var _ iris.MediaClient = (*type18ServiceMediaClient)(nil)

func (client *type18ServiceMediaClient) FetchMediaChunk(_ context.Context, request iris.MediaChunkRequest) (*iris.MediaChunkResponse, error) {
	client.calls++
	if request.Offset != 0 || len(client.data) == 0 {
		return nil, errors.New("unexpected media chunk request")
	}

	digest := sha256.Sum256(client.data)

	return &iris.MediaChunkResponse{
		ChunkBase64: base64.StdEncoding.EncodeToString(client.data),
		TotalLength: int64(len(client.data)),
		MIMEType:    client.mimeType,
		SHA256:      hex.EncodeToString(digest[:]),
		EOF:         true,
		MediaCount:  1,
	}, nil
}
