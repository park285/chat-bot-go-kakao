package draw

import (
	"context"
	"strings"

	promptguard "github.com/park285/shared-go/pkg/promptguard"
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

func (h ThreadReferenceHandler) HandleIncomingDrawImage(ctx context.Context, meta *MessageMeta, imageURL, promptText string) {
	s := h.controller

	if s.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	if s.Deps.Runtime.SkipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		s.Deps.Runtime.ObserveIgnoredCommand()

		return
	}

	if isNilDependency(s.Deps.ImageCreator) || isNilDependency(s.Deps.ImageReplier) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.unavailable"), ReplyPolicy{
			FailureLog: "send_draw_unavailable_message_failed",
		})

		return
	}

	if err := checkDrawGuard(s.Deps.Guard, promptText, promptguard.SourceImagePrompt, promptguard.EnforcementInteractive); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	if !s.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	snapshot, ok := h.buildSnapshot(ctx, meta, promptText)
	if !ok {
		return
	}

	var request drawGenerationRequest

	if snapshot.state != nil {
		var err error

		request, err = s.buildDrawGenerationRequestFromState(
			snapshot.systemInstruction,
			snapshot.prompt,
			snapshot.state,
		)
		if err != nil {
			s.handleDrawGenerationError(ctx, meta, err)

			return
		}
	} else {
		baseImage, downloaded := s.downloadDrawEditBaseImage(ctx, meta, imageURL)
		if !downloaded {
			return
		}

		request = s.buildUploadedDrawEditRequest(snapshot.prompt, snapshot.systemInstruction, baseImage)
	}

	release, locked := s.Deps.Runtime.AcquireUserLock(ctx, meta, LockScopeDraw, s.Deps.Runtime.DrawLockTimeout())
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, request, release, true) {
		s.Deps.Runtime.NotifyQueueFull(ctx, meta, "send_draw_queue_full_message_failed")
	}
}

func (h ThreadReferenceHandler) buildSnapshot(
	ctx context.Context,
	meta *MessageMeta,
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
		drawEditPromptSnapshot: drawEditPromptSnapshot{
			prompt:            s.buildDrawPromptWithSessionContext(ctx, meta, promptText),
			systemInstruction: s.loadDrawSystemInstruction(),
		},
		state: state,
	}, true
}
