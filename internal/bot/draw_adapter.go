package bot

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"time"

	answerpkg "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
)

type drawStateRepository = draw.StateRepository

func newInMemoryDrawStateStore() draw.StateRepository {
	return draw.NewInMemoryStateStore()
}

func cloneMessageContext(meta *messageContext) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	cloned := *meta

	return &cloned
}

func imageReplyCommandWithMIME(meta *messageContext, imageData []byte, mimeType string) ImageReplyCommand {
	if meta == nil {
		return ImageReplyCommand{ImageData: append([]byte(nil), imageData...), MIMEType: mimeType}
	}

	return ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
		MIMEType:        mimeType,
		ClientRequestID: imageReplyClientRequestID(meta, imageData),
		ThreadID:        meta.ThreadID,
		ThreadScope:     meta.ThreadScope,
	}
}

func imageReplyClientRequestID(meta *messageContext, imageData []byte) string {
	sum := sha256.Sum256(imageData)
	return replyClientRequestID(meta, "image", hex.EncodeToString(sum[:]))
}

func drawDownloadImageAdapter(s *Service) func(context.Context, string) (*draw.ImageDownloadResult, error) {
	return func(ctx context.Context, imageURL string) (*draw.ImageDownloadResult, error) {
		result, err := s.downloadImageFn(ctx, imageURL)
		if err != nil {
			return nil, fmt.Errorf("download draw image: %w", err)
		}

		if result == nil {
			return nil, nil
		}

		return &draw.ImageDownloadResult{Data: result.Data, MIMEType: result.MIMEType}, nil
	}
}

func drawReserveQuotaAdapter(s *Service) func(context.Context, string) (int, *draw.QuotaExceeded, bool, error) {
	return func(ctx context.Context, userID string) (int, *draw.QuotaExceeded, bool, error) {
		if s.quotaEnforcer == nil {
			return -1, nil, false, nil
		}

		remaining, err := s.quotaEnforcer.Reserve(ctx, userID)
		if err == nil {
			return remaining, nil, false, nil
		}

		wrappedErr := fmt.Errorf("reserve draw quota: %w", err)

		var qe *quota.ExceededError

		if errors.As(err, &qe) {
			return remaining, &draw.QuotaExceeded{Used: qe.Used, Limit: qe.Limit}, false, wrappedErr
		}

		return remaining, nil, errors.Is(err, quota.ErrUnavailable), wrappedErr
	}
}

func newDrawPackageController(s *Service) draw.Controller {
	s = ensureServiceNilGuards(s)

	return draw.NewController(draw.Dependencies{
		Sessions:      s.sessions,
		ImageCreator:  s.imageCreator,
		ImageReplier:  s.imageReplier,
		Guard:         s.guard,
		Messages:      s.messages,
		Prompts:       s.prompts,
		Metrics:       s.metrics,
		Logger:        s.logger,
		DrawPool:      s.drawPool,
		DrawStates:    s.drawStates,
		DownloadImage: drawDownloadImageAdapter(s),
		ReserveQuota:  drawReserveQuotaAdapter(s),
		QuotaLimit: func() int {
			if s.quotaEnforcer == nil {
				return 0
			}

			return s.quotaEnforcer.Limit()
		},
		NewGenerationContext: s.newGenerationContext,
		NewDependencyContext: s.newDependencyContext,
		AcquireUserLock: func(ctx context.Context, meta *draw.MessageMeta, scope draw.LockScope, ttl time.Duration) (func(), bool) {
			return s.acquireUserLock(ctx, meta, userLockScope(scope), ttl)
		},
		AskLockTimeout:   s.askLockTimeout,
		ImageLockTimeout: s.imageLockTimeout,
		RejectIfBanned: func(meta *draw.MessageMeta) bool {
			return s.rejectIfBanned(meta)
		},
		SkipThreadedImageIfGraftNotReady: func(meta *draw.MessageMeta) bool {
			return s.skipThreadedImageIfGraftNotReady(meta)
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *draw.MessageMeta) bool {
			return s.resolveActiveSessionUnderLock(ctx, meta)
		},
		ObserveIgnoredCommand: s.observeIgnoredCommand,
		SendReplyWithPolicy: func(ctx context.Context, meta *draw.MessageMeta, message string, policy draw.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
		},
		SendResponseMention: func(ctx context.Context, meta *draw.MessageMeta, failureLog string) {
			s.sendResponseMention(ctx, meta, failureLog)
		},
		HandleGuardFailure: func(ctx context.Context, meta *draw.MessageMeta, err error) {
			s.handleGuardFailure(ctx, meta, err)
		},
		FinalizeAnswer: func(ctx context.Context, meta *draw.MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
			(answerpkg.Controller{Deps: answerDepsVal(s)}).FinalizeAnswer(ctx, meta, promptText, answer, modelAnswer, usage, model)
		},
		LogImageDownloadFailure: func(userID string, err error, imageURL string) {
			newImagePackageController(s).LogImageDownloadFailure(userID, err, imageURL)
		},
		IsImageQuotaExemptRoom: func(meta *draw.MessageMeta) bool {
			return isImageQuotaExemptRoom(s.imageQuotaExemptRooms, meta)
		},
		IsImageQuotaExemptUser: func(meta *draw.MessageMeta) bool {
			return isImageQuotaExemptUser(s.imageQuotaExemptUsers, meta)
		},
	})
}
