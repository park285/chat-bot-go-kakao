package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	drawImageTimeout           = 10 * time.Minute
	drawImageRefreshAfterEdits = 4
)

type drawGenerationRequest struct {
	prompt            string
	systemInstruction string
	edit              *DrawImageEditRequest
	previousState     *drawImageState
}

func (s *Service) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(parsed.Prompt, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !ok {
		return
	}

	if !s.enqueueDraw(ctx, meta, parsed.Prompt, release) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s *Service) handleDrawImageEditCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(parsed.Prompt, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	if err := s.pendingImages.StoreWithKind(ctx, parsed.Prompt, CommandDrawImageEdit, meta); err != nil {
		if s.logger != nil {
			s.logPendingImageCoordinationFailure("pending_image_store_failed", "pending_image_store_key_unavailable", meta, err)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send pending draw image edit store failure message failed",
		})

		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_waiting"), replyPolicy{
		failureLog: "send draw edit waiting message failed",
	})
}

func (s *Service) enqueueDraw(ctx context.Context, meta *messageContext, promptText string, release func()) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan struct{})

	if ok := s.drawPool.TrySubmit(func() {
		<-start
		s.runDrawJob(jobCtx, jobMeta, promptText, release)
	}); !ok {
		return false
	}

	s.metrics.ObserveBotAskAccepted()
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.accepted"), replyPolicy{
		failureLog: "send draw accepted message failed",
	})
	close(start)

	return true
}

func (s *Service) enqueueDrawEdit(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob, release func(), observeAccepted bool) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	jobBase := DrawImageBlob{
		Data:     append([]byte(nil), baseImage.Data...),
		MIMEType: baseImage.MIMEType,
	}
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan struct{})

	if ok := s.drawPool.TrySubmit(func() {
		<-start
		s.runDrawEditJob(jobCtx, jobMeta, promptText, jobBase, release)
	}); !ok {
		return false
	}

	if observeAccepted {
		s.metrics.ObserveBotAskAccepted()
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.edit_accepted"), replyPolicy{
		failureLog: "send draw edit accepted message failed",
	})
	close(start)

	return true
}

func (s *Service) runDrawJob(ctx context.Context, meta *messageContext, promptText string, release func()) {
	defer release()
	defer func() {
		if recovered := recover(); recovered != nil {
			if s.logger != nil {
				s.logger.Error("draw_job_panic", slog.Any("panic", recovered), slog.String("room", meta.roomID))
			}

			s.sendDrawFailureReply(ctx, meta)
		}
	}()

	s.handleDraw(ctx, meta, promptText)
}

func (s *Service) runDrawEditJob(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob, release func()) {
	defer release()
	defer func() {
		if recovered := recover(); recovered != nil {
			if s.logger != nil {
				s.logger.Error("draw_job_panic", slog.Any("panic", recovered), slog.String("room", meta.roomID))
			}

			s.sendDrawFailureReply(ctx, meta)
		}
	}()

	s.handleDrawEdit(ctx, meta, promptText, baseImage)
}

func cloneMessageContext(meta *messageContext) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	cloned := *meta

	return &cloned
}

func (s *Service) handleDrawImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.usage"), replyPolicy{
		failureLog: "send draw usage message failed",
	})
}

func (s *Service) handleDraw(ctx context.Context, meta *messageContext, promptText string) {
	systemInstruction := s.loadDrawSystemInstruction()
	request := s.buildDrawGenerationRequest(ctx, meta, promptText, systemInstruction)

	s.handleDrawRequest(ctx, meta, promptText, request)
}

func (s *Service) handleDrawEdit(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob) {
	systemInstruction := s.loadDrawSystemInstruction()
	request := s.buildUploadedDrawEditRequest(promptText, systemInstruction, baseImage)

	s.handleDrawRequest(ctx, meta, promptText, request)
}

func (s *Service) handleIncomingDrawImageEdit(ctx context.Context, meta *messageContext, imageURL, promptText string, observeAccepted bool) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	baseImage, ok := s.downloadDrawEditBaseImage(ctx, meta, imageURL)
	if !ok {
		return
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return
	}

	release, locked := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !locked {
		return
	}

	if !s.enqueueDrawEdit(ctx, meta, promptText, baseImage, release, observeAccepted) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s *Service) downloadDrawEditBaseImage(ctx context.Context, meta *messageContext, imageURL string) (DrawImageBlob, bool) {
	if s.logger != nil {
		s.logger.Info("image_download_attempt",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(meta.userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
			failureLog: "send draw edit image download failure message failed",
		})

		return DrawImageBlob{}, false
	}

	if s.logger != nil {
		s.logger.Info("image_download_success",
			slog.String("room", meta.roomID),
			slog.String("user_id", meta.userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	return DrawImageBlob{
		Data:     append([]byte(nil), result.Data...),
		MIMEType: result.MIMEType,
	}, true
}

func (s *Service) handleDrawRequest(ctx context.Context, meta *messageContext, promptText string, request drawGenerationRequest) {
	genCtx, cancel := s.newGenerationContext(ctx, drawImageTimeout)
	defer cancel()

	if s.quotaEnforcer == nil || s.isImageQuotaExemptRoom(meta) || s.isImageQuotaExemptUser(meta) {
		result, err := s.generateDrawImage(genCtx, request)
		if err != nil {
			s.handleDrawGenerationError(ctx, meta, err)

			return
		}

		if s.sendDrawResult(ctx, meta, result) {
			s.finalizeDraw(ctx, meta, promptText, result, request)
		}

		return
	}

	var qe *QuotaExceededError

	result, remaining, err := s.quotaEnforcer.Execute(genCtx, meta.userID, func() (*DrawImageResult, error) {
		return s.generateDrawImage(genCtx, request)
	})
	if err != nil {
		if errors.As(err, &qe) {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_exceeded",
				messageprovider.P("Used", qe.Used),
				messageprovider.P("Limit", qe.Limit),
			), replyPolicy{
				failureLog: "send draw quota exceeded message failed",
			})

			return
		}

		if errors.Is(err, ErrQuotaUnavailable) {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_unavailable"), replyPolicy{
				failureLog: "send draw quota unavailable message failed",
			})

			return
		}

		s.handleDrawGenerationError(ctx, meta, err)
		s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)

		return
	}

	if s.sendDrawResult(ctx, meta, result) {
		s.finalizeDraw(ctx, meta, promptText, result, request)
	}

	s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)
}

func (s *Service) buildDrawGenerationRequest(ctx context.Context, meta *messageContext, promptText, systemInstruction string) drawGenerationRequest {
	request := drawGenerationRequest{
		prompt:            promptText,
		systemInstruction: systemInstruction,
	}

	if s.drawStates == nil || !shouldUsePreviousDrawState(meta, promptText) {
		return request
	}

	stateCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	state, ok, err := s.drawStates.Get(stateCtx, meta)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_state_lookup_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		return request
	}

	if !ok || state == nil || len(state.Image.Data) == 0 {
		return request
	}

	editPrompt := promptText
	refresh := state.EditCount >= drawImageRefreshAfterEdits

	if refresh {
		editPrompt = s.buildDrawRefreshPrompt(state, promptText)
	}

	request.previousState = state
	request.edit = &DrawImageEditRequest{
		Prompt:            editPrompt,
		SystemInstruction: systemInstruction,
		BaseImage: DrawImageBlob{
			Data:     append([]byte(nil), state.Image.Data...),
			MIMEType: state.Image.MIMEType,
		},
		PreviousPrompt: state.Prompt,
		FallbackPrompt: s.buildDrawEditFallbackPrompt(&DrawImageEditRequest{
			Prompt:         editPrompt,
			PreviousPrompt: state.Prompt,
			Refresh:        refresh,
		}),
		EditCount: state.EditCount,
		Refresh:   refresh,
	}

	return request
}

func (s *Service) buildUploadedDrawEditRequest(promptText, systemInstruction string, baseImage DrawImageBlob) drawGenerationRequest {
	edit := &DrawImageEditRequest{
		Prompt:            promptText,
		SystemInstruction: systemInstruction,
		BaseImage: DrawImageBlob{
			Data:     append([]byte(nil), baseImage.Data...),
			MIMEType: baseImage.MIMEType,
		},
	}

	edit.FallbackPrompt = s.buildDrawEditFallbackPrompt(edit)

	return drawGenerationRequest{
		prompt:            promptText,
		systemInstruction: systemInstruction,
		edit:              edit,
	}
}

func (s *Service) generateDrawImage(ctx context.Context, request drawGenerationRequest) (*DrawImageResult, error) {
	if request.edit == nil {
		result, err := s.imageCreator.GenerateImage(ctx, request.prompt, request.systemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image: %w", err)
		}

		return result, nil
	}

	editor, ok := s.imageCreator.(imageEditor)
	if !ok {
		result, err := s.imageCreator.GenerateImage(ctx, drawEditFallbackPrompt(request.edit), request.systemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image edit fallback: %w", err)
		}

		return result, nil
	}

	result, err := editor.GenerateImageEdit(ctx, request.edit)
	if err != nil {
		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return result, nil
}

func (s *Service) finalizeDraw(ctx context.Context, meta *messageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	s.storeDrawState(ctx, meta, promptText, result, request)
	s.appendDrawSession(ctx, meta, promptText, result, request)
}

func (s *Service) storeDrawState(ctx context.Context, meta *messageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	if s.drawStates == nil || result == nil || len(result.ImageData) == 0 {
		return
	}

	state := &drawImageState{
		Prompt:    nextDrawStatePrompt(promptText, request),
		Image:     DrawImageBlob{Data: append([]byte(nil), result.ImageData...), MIMEType: result.MIMEType},
		EditCount: nextDrawEditCount(request),
	}

	storeCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	if err := s.drawStates.Store(storeCtx, state, meta); err != nil && s.logger != nil {
		s.logger.Warn("draw_state_store_failed", slog.Any("error", err), slog.String("room", meta.roomID))
	}
}

func (s *Service) appendDrawSession(ctx context.Context, meta *messageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	answer := drawSessionAnswerText(result, request)
	if strings.TrimSpace(answer) == "" {
		return
	}

	s.finalizeAnswer(ctx, meta, promptText, answer, answer, cliproxy.TokenUsage{}, "")
}

func (s *Service) loadDrawSystemInstruction() string {
	text, err := s.prompts.Static("image_generation.system")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_system_instruction_load_failed", slog.Any("error", err))
		}

		return ""
	}

	return text
}

func (s *Service) sendDrawResult(ctx context.Context, meta *messageContext, result *DrawImageResult) bool {
	if len(result.ImageData) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return false
	}

	return s.sendDrawImage(ctx, meta, result.ImageData)
}

func (s *Service) sendDrawImage(ctx context.Context, meta *messageContext, imageData []byte) bool {
	replyCtx := replyContext(ctx)

	if err := s.imageReplier.SendImageReply(replyCtx, imageReplyCommand(meta, imageData)); err != nil {
		if s.logger != nil {
			s.logger.Error("draw_image_send_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.image_send_failed"), replyPolicy{
			failureLog: "send draw image failure message failed",
		})

		return false
	}

	return true
}

func (s *Service) handleDrawGenerationError(ctx context.Context, meta *messageContext, err error) {
	s.logDrawGenerationError(meta, err)

	if errors.Is(err, gemini.ErrNoImagePart) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return
	}

	s.sendDrawFailureReply(ctx, meta)
}

func (s *Service) logDrawGenerationError(meta *messageContext, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		if errors.Is(err, gemini.ErrNoImagePart) {
			s.logger.Warn("draw_generation_no_image",
				slog.String("reason", "no_image_part"),
				slog.String("room", meta.roomID))

			return
		}

		s.logger.Error("draw_generation_failed", slog.Any("error", err), slog.String("room", meta.roomID))
	}
}

func (s *Service) sendDrawFailureReply(ctx context.Context, meta *messageContext) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.failed"), replyPolicy{
		failureLog: "send draw failure message failed",
	})
}

func (s *Service) sendDrawQuotaRemainingIfKnown(ctx context.Context, meta *messageContext, remaining int) {
	if remaining < 0 || s.quotaEnforcer == nil {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_remaining",
		messageprovider.P("Remaining", remaining),
		messageprovider.P("Limit", s.quotaEnforcer.Limit()),
	), replyPolicy{
		failureLog: "send draw quota remaining message failed",
	})
}

func isDrawEditPrompt(prompt string) bool {
	normalized := strings.ToLower(strings.TrimSpace(prompt))
	if normalized == "" {
		return false
	}

	editTokens := []string{
		"수정", "고쳐", "바꿔", "바꾸", "변경", "추가", "넣어", "넣고", "빼", "삭제", "제거", "지워",
		"edit", "modify", "change", "replace", "add ", "remove", "make it",
	}
	for _, token := range editTokens {
		if strings.Contains(normalized, token) {
			return true
		}
	}

	referenceTokens := []string{"방금", "이전", "아까", "그 이미지", "이 이미지", "이미지에서", "출력한"}
	for _, token := range referenceTokens {
		if strings.Contains(normalized, token) {
			return true
		}
	}

	return false
}

func shouldUsePreviousDrawState(meta *messageContext, prompt string) bool {
	if hasThreadDrawContext(meta) {
		return true
	}

	return isDrawEditPrompt(prompt)
}

func hasThreadDrawContext(meta *messageContext) bool {
	if meta == nil {
		return false
	}

	if strings.TrimSpace(meta.observedThreadID) != "" {
		return true
	}

	if meta.threadScope > 0 && strings.TrimSpace(meta.threadID) != "" {
		return true
	}

	if isOpenChat(meta) && strings.TrimSpace(meta.chatLogID) != "" {
		return true
	}

	return false
}

func buildDrawRefreshPrompt(state *drawImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	return strings.TrimSpace(fmt.Sprintf(`Create a fresh, clean image using the provided reference image only as visual guidance.
Avoid artifacts from repeated image edits: stippling, grain, noisy texture, blur, muddy detail, and accumulated distortion.
Preserve the stable subject identity, composition, pose, style, clothing, and important visible details unless the latest request changes them.

Previous consolidated prompt:
%s

Latest requested change:
%s`, previous, strings.TrimSpace(latestPrompt)))
}

func (s *Service) buildDrawRefreshPrompt(state *drawImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	rendered, err := s.prompts.Render("image_generation.edit_refresh_user", map[string]string{
		"previous": previous,
		"latest":   strings.TrimSpace(latestPrompt),
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_refresh_prompt_render_failed", slog.Any("error", err))
		}

		return buildDrawRefreshPrompt(state, latestPrompt)
	}

	return strings.TrimSpace(rendered)
}

func (s *Service) buildDrawEditFallbackPrompt(req *DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	rendered, err := s.prompts.Render("image_generation.edit_fallback_user", map[string]string{
		"previous": previous,
		"latest":   latest,
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_edit_fallback_prompt_render_failed", slog.Any("error", err))
		}

		return drawEditFallbackPrompt(req)
	}

	return strings.TrimSpace(rendered)
}

func drawEditFallbackPrompt(req *DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if rendered := strings.TrimSpace(req.FallbackPrompt); rendered != "" {
		return rendered
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	return strings.TrimSpace(fmt.Sprintf("Previous image prompt:\n%s\n\nApply this edit in the next image:\n%s", previous, latest))
}

func nextDrawStatePrompt(promptText string, request drawGenerationRequest) string {
	if request.edit == nil {
		return truncateDrawStatePrompt(promptText)
	}

	if request.edit.Refresh {
		return truncateDrawStatePrompt(request.edit.Prompt)
	}

	previous := strings.TrimSpace(request.edit.PreviousPrompt)
	if previous == "" {
		return truncateDrawStatePrompt(promptText)
	}

	return truncateDrawStatePrompt(previous + "\nEdit request: " + strings.TrimSpace(promptText))
}

func nextDrawEditCount(request drawGenerationRequest) int {
	if request.edit == nil || request.edit.Refresh || request.previousState == nil {
		return 0
	}

	return request.edit.EditCount + 1
}

func drawSessionAnswerText(result *DrawImageResult, request drawGenerationRequest) string {
	mode := "이미지 생성 완료"

	if request.edit != nil {
		mode = "이미지 수정 완료"

		if request.edit.Refresh {
			mode = "이미지 재생성 완료"
		}
	}

	text := strings.TrimSpace(result.Text)
	if text == "" {
		return mode
	}

	if utf8.RuneCountInString(text) > 1000 {
		runes := []rune(text)

		text = string(runes[:1000])
	}

	return mode + "\n" + text
}

// imageReplyCommand는 호출 이후 원본 슬라이스 변경이 전송 데이터에 영향을 주지 않도록 이미지를 복사한다.
func imageReplyCommand(meta *messageContext, imageData []byte) ImageReplyCommand {
	if meta == nil {
		return ImageReplyCommand{ImageData: append([]byte(nil), imageData...)}
	}

	return ImageReplyCommand{
		RoomID:      meta.roomID,
		ImageData:   append([]byte(nil), imageData...),
		ThreadID:    meta.threadID,
		ThreadScope: meta.threadScope,
	}
}
