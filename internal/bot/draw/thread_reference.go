package draw

import (
	"context"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type ThreadReferenceHandler struct {
	controller Controller
}

type threadReferencedDrawSnapshot struct {
	drawEditPromptSnapshot

	state *ImageState
}

func NewThreadReferenceHandler(controller Controller) ThreadReferenceHandler {
	return ThreadReferenceHandler{controller: controller}
}

func (h ThreadReferenceHandler) HandleIncomingDrawImage(ctx context.Context, meta *types.MessageContext, imageURL, promptText string) {
	h.handleIncomingDraw(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return h.controller.downloadDrawEditBaseImage(loadCtx, meta, imageURL)
	})
}

func (h ThreadReferenceHandler) HandleIncomingDrawImageBlob(ctx context.Context, meta *types.MessageContext, promptText string, loader DrawImageLoader) {
	h.handleIncomingDraw(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return h.controller.loadDrawEditBaseImage(loadCtx, meta, loader, "", false)
	})
}

func (h ThreadReferenceHandler) handleIncomingDraw(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	loadImage func(context.Context) (types.ImageDownloadResult, bool),
) {
	s := h.controller

	if !h.acceptIncomingDraw(ctx, meta, promptText) {
		return
	}

	request, ok := h.requestForThreadReference(ctx, meta, promptText, loadImage)
	if !ok {
		return
	}

	release, locked := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeDraw, s.Deps.Runtime.DrawLockTimeout())
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, true) {
		s.Deps.Runtime.NotifyDrawQueueFull(ctx, meta, "send_draw_queue_full_message_failed")
	}
}

func (h ThreadReferenceHandler) acceptIncomingDraw(ctx context.Context, meta *types.MessageContext, promptText string) bool {
	s := h.controller

	if s.Deps.Runtime.RejectIfBanned(meta) {
		return false
	}

	if s.Deps.Runtime.SkipThreadedImageIfGraftNotReady(meta) {
		return false
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		s.Deps.Runtime.ObserveIgnoredCommand()

		return false
	}

	if reflectutil.IsNil(s.Deps.ImageCreator) || reflectutil.IsNil(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), types.ReplyPolicy{
			FailureLog: "send_draw_unavailable_message_failed",
		})

		return false
	}

	if err := checkDrawGuard(s.Deps.Guard, promptText, promptguard.SourceImagePrompt, promptguard.EnforcementInteractive); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return false
	}

	return s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta)
}

func (h ThreadReferenceHandler) requestForThreadReference(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	loadImage func(context.Context) (types.ImageDownloadResult, bool),
) (drawGenerationRequest, bool) {
	s := h.controller

	snapshot, ok := h.buildSnapshot(ctx, meta, promptText)
	if !ok {
		return drawGenerationRequest{}, false
	}

	if snapshot.state != nil {
		request, err := s.buildDrawGenerationRequestFromState(
			snapshot.systemInstruction,
			snapshot.prompt,
			snapshot.state,
		)
		if err != nil {
			s.handleDrawGenerationError(ctx, meta, err)

			return drawGenerationRequest{}, false
		}

		return request, true
	}

	baseImage, downloaded := loadImage(ctx)
	if !downloaded {
		return drawGenerationRequest{}, false
	}

	return s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage), true
}

func (h ThreadReferenceHandler) buildSnapshot(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
) (threadReferencedDrawSnapshot, bool) {
	s := h.controller
	release, ok := s.acquireDrawSnapshotLock(ctx, meta)

	if !ok {
		return threadReferencedDrawSnapshot{}, false
	}

	defer release()

	state, hasState := s.loadPreviousDrawState(ctx, meta)
	if !hasState {
		state = nil
	}

	return threadReferencedDrawSnapshot{
		prompt:            s.buildDrawPromptWithSessionContext(ctx, meta, promptText),
		systemInstruction: s.loadDrawSystemInstruction(),
		state:             state,
	}, true
}
