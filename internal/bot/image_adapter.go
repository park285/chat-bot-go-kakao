package bot

import (
	"context"
	"errors"
	"fmt"
	"slices"

	"github.com/park285/iris-client-go/v4/webhook"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func imageMetaFromMessageContext(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	imageMeta := *meta

	imageMeta.Mentions = slices.Clone(meta.Mentions)

	for i := range imageMeta.Mentions {
		imageMeta.Mentions[i].At = slices.Clone(meta.Mentions[i].At)
	}

	return &imageMeta
}

type imageDrawBridgeAdapter struct{ s *Service }

func (a *imageDrawBridgeAdapter) HandleIncomingDrawImageEdit(ctx context.Context, meta *types.MessageContext, imageURL, prompt string, observeAccepted bool) {
	a.s.controllers.draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, prompt, observeAccepted)
}

func (a *imageDrawBridgeAdapter) HandleIncomingDrawImageEditSource(ctx context.Context, meta *types.MessageContext, source media.ImageSource, prompt string, observeAccepted bool) {
	a.s.controllers.draw.HandleIncomingDrawImageEditBlob(ctx, meta, prompt, observeAccepted, func(loadCtx context.Context) (types.ImageDownloadResult, error) {
		return assembleDrawImageSource(loadCtx, a.s.mediaAssembler, source)
	})
}

func (a *imageDrawBridgeAdapter) HandleIncomingThreadReferencedDrawImage(ctx context.Context, meta *types.MessageContext, imageURL, prompt string) {
	draw.NewThreadReferenceHandler(a.s.controllers.draw).HandleIncomingDrawImage(ctx, meta, imageURL, prompt)
}

func (a *imageDrawBridgeAdapter) HandleIncomingThreadReferencedDrawImageSource(ctx context.Context, meta *types.MessageContext, source media.ImageSource, prompt string) {
	draw.NewThreadReferenceHandler(a.s.controllers.draw).HandleIncomingDrawImageBlob(ctx, meta, prompt, func(loadCtx context.Context) (types.ImageDownloadResult, error) {
		return assembleDrawImageSource(loadCtx, a.s.mediaAssembler, source)
	})
}

func (a *imageDrawBridgeAdapter) LoadPreviousDrawState(ctx context.Context, meta *types.MessageContext) bool {
	_, hasState := a.s.controllers.draw.LoadPreviousDrawState(ctx, meta)

	return hasState
}

func (a *imageDrawBridgeAdapter) HandleDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	a.s.controllers.draw.HandleDrawImageCommand(ctx, meta, parsed)
}

type imageAnswerBridgeAdapter struct{ s *Service }

func (a *imageAnswerBridgeAdapter) RunImageAnswerPipeline(ctx context.Context, meta *types.MessageContext, prompt string, prepare image.PrepareAnswerImages) {
	a.s.runImageAnswer(ctx, &imageAnswerRequest{prompt: prompt, meta: *meta}, prepare)
}

func (a *imageAnswerBridgeAdapter) SupportsVision() bool {
	return a.s != nil && a.s.generator != nil
}

type imageAnswerRequest struct {
	prompt string
	meta   types.MessageContext
}

func (r serviceRuntime) ResolveImageSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	if r.catalog == nil {
		return true
	}

	release, ok := r.acquireUserLock(ctx, meta, types.LockScopeSession, sessionResolveLockTimeout)
	if !ok {
		return false
	}

	defer release()

	return reportSessionResolution(ctx, r.Service, meta, r.controllers.session.ResolveQuestionSession(ctx, meta))
}

func (r serviceRuntime) EnqueueImageJob(ctx context.Context, meta *types.MessageContext, release func(), task func(jobCtx context.Context)) bool {
	return enqueueCommandJob(ctx, r.Service, "image", meta, release, func(jobCtx context.Context, _ *types.MessageContext) {
		task(jobCtx)
	})
}

func (r serviceRuntime) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	evaluation, err := r.guard.Check(req)
	if err != nil {
		return evaluation, fmt.Errorf("check image prompt guard: %w", err)
	}

	return evaluation, nil
}

func (r serviceRuntime) DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	result, err := r.downloadImageFn(ctx, imageURL)
	if err != nil {
		return nil, fmt.Errorf("download image: %w", err)
	}

	return result, nil
}

func imageDepsVal(s *Service) image.Deps {
	return image.Deps{
		Runtime: serviceRuntime{s},

		ObservedImages: s.observedImages,
		MediaAssembler: s.mediaAssembler,
		Metrics:        s.metrics,
		Messages:       s.messages,
		Logger:         s.logger,
		Draw:           &imageDrawBridgeAdapter{s},
		DrawState:      &imageDrawBridgeAdapter{s},
		Answer:         &imageAnswerBridgeAdapter{s},
	}
}

func assembleDrawImageSource(ctx context.Context, assembler *media.Assembler, source media.ImageSource) (types.ImageDownloadResult, error) {
	if err := media.ValidateImageSourceSet([]media.ImageSource{source}); err != nil {
		return types.ImageDownloadResult{}, fmt.Errorf("validate draw image source: %w", err)
	}

	if source.MediaRef == nil {
		return types.ImageDownloadResult{}, errors.New("draw image source has no capability")
	}

	if assembler == nil {
		return types.ImageDownloadResult{}, media.ErrMediaClientNil
	}

	ref := *source.MediaRef

	assembled, err := assembleDrawMediaRef(ctx, assembler, ref)
	if err != nil {
		return types.ImageDownloadResult{}, fmt.Errorf("assemble draw image source: %w", err)
	}

	return types.ImageDownloadResult{
		Data:     append([]byte(nil), assembled.Data...),
		MIMEType: assembled.MIMEType,
	}, nil
}

func assembleDrawMediaRef(ctx context.Context, assembler *media.Assembler, ref media.MediaRef) (media.Media, error) {
	if ref.Type == webhook.MessageTypeFile {
		assembled, err := assembler.AssembleWithByteLimit(ctx, ref, nil, media.MaxImageBytes)
		if err != nil {
			return media.Media{}, fmt.Errorf("assemble draw file source: %w", err)
		}

		if err := assembled.ValidateImage(); err != nil {
			return media.Media{}, fmt.Errorf("validate draw file image: %w", err)
		}

		return assembled, nil
	}

	var budget *media.BatchBudget

	if ref.Type == webhook.MessageTypeMultiPhoto {
		var err error

		budget, err = media.NewBatchBudget(ref)
		if err != nil {
			return media.Media{}, fmt.Errorf("create draw media batch budget: %w", err)
		}
	}

	assembled, err := assembler.Assemble(ctx, ref, budget)
	if err != nil {
		return media.Media{}, fmt.Errorf("assemble draw media source: %w", err)
	}

	return assembled, nil
}

var _ image.Runtime = serviceRuntime{}

func newImagePackageController(s *Service) image.Controller {
	return image.Controller{Deps: imageDepsVal(s)}
}

type serviceImageDeps struct {
	imageGen       ImageGenerator
	observedImages imageobserved.Repository
	mediaAssembler *media.Assembler
	drawStates     draw.StateRepository
	imageCreator   draw.ImageCreator
	imageReplier   types.ReplySender
	quotaEnforcer  *quota.Enforcer
}

func newServiceImageDeps(opts *Options) (serviceImageDeps, error) {
	var mediaAssembler *media.Assembler

	if opts.MediaClient != nil {
		var err error

		mediaAssembler, err = media.NewAssembler(opts.MediaClient)
		if err != nil {
			return serviceImageDeps{}, fmt.Errorf("create media assembler: %w", err)
		}
	}

	var creator draw.ImageCreator

	if opts.DrawEnabled {
		creator = opts.ImageCreator
	}

	return serviceImageDeps{
		imageGen:       opts.ImageGen,
		observedImages: opts.ObservedImageStore,
		mediaAssembler: mediaAssembler,
		drawStates:     opts.DrawStateStore,
		imageCreator:   creator,
		imageReplier:   opts.ImageReplier,
		quotaEnforcer:  opts.QuotaEnforcer,
	}, nil
}
