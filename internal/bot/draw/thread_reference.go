package draw

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type threadReferencedDrawSnapshot struct {
	drawEditPromptSnapshot

	state *ImageState
}

func (s Controller) HandleIncomingThreadReferencedDrawImage(ctx context.Context, meta *types.MessageContext, imageURL, promptText string) {
	s.handleThreadReferencedDraw(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return s.downloadDrawEditBaseImage(loadCtx, meta, imageURL)
	})
}

func (s Controller) HandleIncomingThreadReferencedDrawImageBlob(ctx context.Context, meta *types.MessageContext, promptText string, loader DrawImageLoader) {
	s.handleThreadReferencedDraw(ctx, meta, promptText, func(loadCtx context.Context) (types.ImageDownloadResult, bool) {
		return s.loadDrawEditBaseImage(loadCtx, meta, loader, "", false)
	})
}

func (s Controller) handleThreadReferencedDraw(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	loadImage func(context.Context) (types.ImageDownloadResult, bool),
) {
	if s.rejectMissingDrawUser(meta) {
		return
	}

	s.admitDraw(ctx, meta, promptText, func(ctx context.Context) (drawGenerationRequest, bool) {
		return s.requestForThreadReference(ctx, meta, promptText, loadImage)
	})
}

func (s Controller) requestForThreadReference(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	loadImage func(context.Context) (types.ImageDownloadResult, bool),
) (drawGenerationRequest, bool) {
	snapshot, ok := s.buildThreadReferenceSnapshot(ctx, meta, promptText)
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

func (s Controller) buildThreadReferenceSnapshot(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
) (threadReferencedDrawSnapshot, bool) {
	release, ok := s.acquireDrawSnapshotLock(ctx, meta)

	if !ok {
		return threadReferencedDrawSnapshot{}, false
	}

	defer release()

	state, _, err := s.LoadPreviousDrawState(ctx, meta)
	if err != nil {
		s.handleDrawGenerationError(ctx, meta, err)

		return threadReferencedDrawSnapshot{}, false
	}

	return threadReferencedDrawSnapshot{
		prompt:            s.buildDrawPromptWithSessionContext(ctx, meta, promptText),
		systemInstruction: s.loadDrawSystemInstruction(),
		state:             state,
	}, true
}
