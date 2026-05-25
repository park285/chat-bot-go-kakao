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
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type (
	drawImageState        = draw.ImageState
	drawStateRepository   = draw.StateRepository
	drawGenerationRequest = draw.GenerationRequest
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
)

var _ draw.ReplySender = (*irisReplySender)(nil)

func newInMemoryDrawStateStore() draw.StateRepository {
	return draw.NewInMemoryStateStore()
}

func drawMetaFromMessageContext(meta *messageContext) *draw.MessageMeta {
	if meta == nil {
		return &draw.MessageMeta{}
	}

	return &draw.MessageMeta{
		RoomID:             meta.RoomID,
		ThreadID:           meta.ThreadID,
		ActiveSessionID:    meta.ActiveSessionID,
		ActiveThreadID:     meta.ActiveThreadID,
		SessionModel:       meta.SessionModel,
		SessionTemperature: meta.SessionTemperature,
		ThreadScope:        meta.ThreadScope,
		ObservedThreadID:   meta.ObservedThreadID,
		ChatLogID:          meta.ChatLogID,
		RoomType:           meta.RoomType,
		RoomLinkID:         meta.RoomLinkID,
		UserID:             meta.UserID,
		SenderName:         meta.SenderName,
	}
}

func messageContextFromDrawMeta(meta *draw.MessageMeta) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	return &messageContext{
		RoomID:             meta.RoomID,
		ThreadID:           meta.ThreadID,
		ActiveSessionID:    meta.ActiveSessionID,
		ActiveThreadID:     meta.ActiveThreadID,
		SessionModel:       meta.SessionModel,
		SessionTemperature: meta.SessionTemperature,
		ThreadScope:        meta.ThreadScope,
		ObservedThreadID:   meta.ObservedThreadID,
		ChatLogID:          meta.ChatLogID,
		RoomType:           meta.RoomType,
		RoomLinkID:         meta.RoomLinkID,
		UserID:             meta.UserID,
		SenderName:         meta.SenderName,
	}
}

func syncDrawMeta(dst *draw.MessageMeta, src *messageContext) {
	if dst == nil || src == nil {
		return
	}

	*dst = *drawMetaFromMessageContext(src)
}

func cloneMessageContext(meta *messageContext) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	cloned := *meta

	return &cloned
}

func imageReplyCommand(meta *messageContext, imageData []byte) ImageReplyCommand {
	if meta == nil {
		return ImageReplyCommand{ImageData: append([]byte(nil), imageData...)}
	}

	return ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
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

		var qe *QuotaExceededError

		if errors.As(err, &qe) {
			return remaining, &draw.QuotaExceeded{Used: qe.Used, Limit: qe.Limit}, false, wrappedErr
		}

		return remaining, nil, errors.Is(err, ErrQuotaUnavailable), wrappedErr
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
			return s.acquireUserLock(ctx, messageContextFromDrawMeta(meta), userLockScope(scope), ttl)
		},
		AskLockTimeout:   s.askLockTimeout,
		ImageLockTimeout: s.imageLockTimeout,
		RejectIfBanned: func(meta *draw.MessageMeta) bool {
			return s.rejectIfBanned(messageContextFromDrawMeta(meta))
		},
		SkipThreadedImageIfGraftNotReady: func(meta *draw.MessageMeta) bool {
			return s.skipThreadedImageIfGraftNotReady(messageContextFromDrawMeta(meta))
		},
		ResolveActiveSessionUnderLock: func(ctx context.Context, meta *draw.MessageMeta) bool {
			botMeta := messageContextFromDrawMeta(meta)
			ok := s.resolveActiveSessionUnderLock(ctx, botMeta)
			syncDrawMeta(meta, botMeta)

			return ok
		},
		ObserveIgnoredCommand: s.observeIgnoredCommand,
		SendReplyWithPolicy: func(ctx context.Context, meta *draw.MessageMeta, message string, policy draw.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, messageContextFromDrawMeta(meta), message, replyPolicy{failureLog: policy.FailureLog})
		},
		SendResponseMention: func(ctx context.Context, meta *draw.MessageMeta, failureLog string) {
			s.sendResponseMention(ctx, messageContextFromDrawMeta(meta), failureLog)
		},
		HandleGuardFailure: func(ctx context.Context, meta *draw.MessageMeta, err error) {
			s.handleGuardFailure(ctx, messageContextFromDrawMeta(meta), err)
		},
		FinalizeAnswer: func(ctx context.Context, meta *draw.MessageMeta, promptText, answer, modelAnswer string, usage cliproxy.TokenUsage, model string) {
			(answerpkg.Controller{Deps: s.answerDepsVal()}).FinalizeAnswer(ctx, messageContextFromDrawMeta(meta), promptText, answer, modelAnswer, usage, model)
		},
		LogImageDownloadFailure: func(userID string, err error, imageURL string) {
			(imageController{s}).logImageDownloadFailure(userID, err, imageURL)
		},
		IsImageQuotaExemptRoom: func(meta *draw.MessageMeta) bool {
			return isImageQuotaExemptRoom(s.imageQuotaExemptRooms, messageContextFromDrawMeta(meta))
		},
		IsImageQuotaExemptUser: func(meta *draw.MessageMeta) bool {
			return isImageQuotaExemptUser(s.imageQuotaExemptUsers, messageContextFromDrawMeta(meta))
		},
	})
}

func (s drawController) controller() draw.Controller {
	return newDrawPackageController(s.Service)
}

func (s drawController) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleDrawImageCommand(ctx, drawMetaFromMessageContext(meta), parsed)
}

func (s drawController) handleDrawImageTipCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	s.controller().HandleDrawImageTipCommand(ctx, drawMetaFromMessageContext(meta), parsed)
}

func (s drawController) handleIncomingDrawImageEdit(ctx context.Context, meta *messageContext, imageURL, promptText string, observeAccepted bool) {
	s.controller().HandleIncomingDrawImageEdit(ctx, drawMetaFromMessageContext(meta), imageURL, promptText, observeAccepted)
}

func (s drawController) loadPreviousDrawState(ctx context.Context, meta *messageContext, promptText string) (*drawImageState, bool) {
	return s.controller().LoadPreviousDrawState(ctx, drawMetaFromMessageContext(meta), promptText)
}

func (s drawController) buildDrawGenerationRequest(ctx context.Context, meta *messageContext, promptText, systemInstruction string) drawGenerationRequest {
	return s.controller().BuildDrawGenerationRequest(ctx, drawMetaFromMessageContext(meta), promptText, systemInstruction)
}
