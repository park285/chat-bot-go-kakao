package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

func TestEnqueueImageQuestionDownloadBudgetSurvivesExpiredInboundDeadline(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout:  45 * time.Second,
		ImageVisionTimeout: 90 * time.Second,
	})

	svc.inlineCommandJobs = false

	pool := workerpool.NewManaged(workerpool.ManagedConfig{Workers: 1, QueueSize: 1})

	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	svc.commandPool = pool

	type observed struct {
		err       error
		remaining time.Duration
		ok        bool
	}

	result := make(chan observed, 1)

	svc.downloadImageFn = func(ctx context.Context, _ string) (*image.ImageDownloadResult, error) {
		dl, has := ctx.Deadline()
		result <- observed{err: ctx.Err(), remaining: time.Until(dl), ok: has}

		return &image.ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: testMIMEImagePNG}, nil
	}

	expired, cancelExpired := context.WithDeadline(t.Context(), time.Now().Add(-time.Second))
	defer cancelExpired()

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if ok := newImagePackageController(svc).EnqueueImageQuestion(expired, meta, "https://example.test/image.png", "이 사진 뭐야?"); !ok {
		t.Fatal("EnqueueImageQuestion() = false, want true")
	}

	want := workerbudget.ReferencedImageDownloadBudget

	select {
	case got := <-result:
		if got.err != nil {
			t.Fatalf("image download ctx already expired at start (%v); inbound cancellation leaked into the job ceiling", got.err)
		}

		if !got.ok {
			t.Fatal("image download ctx has no Deadline; cumulative budget is not threaded through the async image path")
		}

		if got.remaining < want-time.Second || got.remaining > want+5*time.Second {
			t.Fatalf("image download budget remaining = %v, want ~%v measured from phase start", got.remaining, want)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("image command job did not run within 2s")
	}
}
