package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

type failingQuotaDrawCreator struct{}

func (failingQuotaDrawCreator) GenerateImage(context.Context, string, string) (*draw.DrawImageResult, error) {
	return nil, errors.New("generation failed")
}

type quotaDrawImageReplier struct{}

func (quotaDrawImageReplier) SendImageReply(context.Context, types.ImageReplyCommand) error {
	return nil
}

type quotaDrawQueue struct {
	wg sync.WaitGroup
}

type recordingQuotaDrawOperations struct {
	quota.DrawOperations

	reservations chan quota.DrawOperation
}

func (r recordingQuotaDrawOperations) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, lease time.Duration) (quota.DrawOperation, error) {
	reservation, err := r.DrawOperations.ReserveDraw(ctx, meta, exempt, lease)
	r.reservations <- reservation

	if err != nil {
		return reservation, fmt.Errorf("record draw reservation: %w", err)
	}

	return reservation, nil
}

func (q *quotaDrawQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.wg.Go(func() {
		task.Run(context.WithoutCancel(task.Context))

		if task.Finalize != nil {
			task.Finalize(context.Background(), workerpool.JobOutcomeSuccess)
		}
	})

	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: task.Finalize != nil}
}

func (q *quotaDrawQueue) StopAndWait() {
	q.wg.Wait()
}

func (q *quotaDrawQueue) StopAndWaitContext(context.Context) error {
	q.StopAndWait()

	return nil
}

func (q *quotaDrawQueue) CloseContext(ctx context.Context) error {
	if err := q.StopAndWaitContext(ctx); err != nil {
		return fmt.Errorf("stop quota draw queue: %w", err)
	}

	return nil
}

func TestDrawGenerationFailureConsumesReservedQuotaAfterProviderAttemptThroughProductionAdapter(t *testing.T) {
	dsn := dbtest.RequireDSN(t)
	db := dbtest.NewTempDB(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db, db.Config().ConnConfig.User); err != nil {
		t.Fatalf("apply db migrations: %v", err)
	}

	repo := quota.NewPostgresRepo(db)
	queue := &quotaDrawQueue{}
	svc := newPartialServiceForTest(partialServiceForTest{
		irisClient: &stubReplier{},
		messages:   testMessages(t),
		metrics:    newBotMetrics(nil),
		userLocker: userlock.NewInMemoryLocker(),
	})

	svc.guard = allowGuard{}
	svc.prompts = testPrompts(t)
	svc.logger = slog.New(slog.DiscardHandler)
	svc.drawPool = queue
	svc.imageCreator = failingQuotaDrawCreator{}
	svc.imageReplier = quotaDrawImageReplier{}
	svc.quotaEnforcer = quota.NewEnforcer(repo, repo, 5)

	userID := "quota-compensation-user"
	controller := newDrawPackageController(svc)
	reservationCh := make(chan quota.DrawOperation, 1)

	controller.Deps.Operations = recordingQuotaDrawOperations{
		DrawOperations: controller.Deps.Operations,
		reservations:   reservationCh,
	}
	controller.HandleDrawImageCommand(t.Context(), &types.MessageContext{
		RoomID:             "quota-compensation-room",
		UserID:             userID,
		CanonicalMessageID: "quota-compensation-message",
	}, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "cat"})
	queue.StopAndWait()

	var reservation quota.DrawOperation

	select {
	case reservation = <-reservationCh:
	case <-time.After(time.Second):
		t.Fatal("quota reservation was not captured")
	}

	usage, err := repo.GetUsage(t.Context(), userID, time.Now().In(time.FixedZone("KST", 9*60*60)))
	if err != nil {
		t.Fatalf("GetUsage() error = %v", err)
	}

	if reservation.Remaining != 4 {
		t.Fatalf("reservation = %+v", reservation)
	}

	if usage != 1 {
		t.Fatalf("usage after failed generation = %d, want 1", usage)
	}
}
