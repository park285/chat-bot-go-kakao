package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
)

type drawGenerationRequest struct {
	prompt            string
	systemInstruction string
	edit              *DrawImageEditRequest
	previousState     *drawImageState
}

func (s drawController) handleDrawRequest(ctx context.Context, meta *messageContext, promptText string, request drawGenerationRequest, quotaRemaining int) {
	genCtx, cancel := s.newGenerationContext(ctx, drawImageTimeout)
	defer cancel()

	result, err := s.generateDrawImage(genCtx, request)
	if err != nil {
		s.handleDrawGenerationError(ctx, meta, err)
		s.sendDrawQuotaRemainingIfKnown(ctx, meta, quotaRemaining)

		return
	}

	if s.sendDrawResult(ctx, meta, result) {
		s.finalizeDraw(ctx, meta, promptText, result, request)
	}

	s.sendDrawQuotaRemainingIfKnown(ctx, meta, quotaRemaining)
}

func (s drawController) buildDrawGenerationRequest(ctx context.Context, meta *messageContext, promptText, systemInstruction string) drawGenerationRequest {
	request := drawGenerationRequest{
		prompt:            promptText,
		systemInstruction: systemInstruction,
	}

	state, ok := s.loadPreviousDrawState(ctx, meta, promptText)
	if !ok {
		return request
	}

	refresh := state.EditCount >= drawImageRefreshAfterEdits
	editPrompt := promptText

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

func (s drawController) loadPreviousDrawState(ctx context.Context, meta *messageContext, promptText string) (*drawImageState, bool) {
	if s.drawStates == nil || !shouldUsePreviousDrawState(meta, promptText) {
		return nil, false
	}

	stateCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	state, ok, err := s.drawStates.Get(stateCtx, meta)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_state_lookup_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		return nil, false
	}

	if !ok || state == nil || len(state.Image.Data) == 0 {
		return nil, false
	}

	return state, true
}

func (s drawController) buildUploadedDrawEditRequest(promptText, systemInstruction string, baseImage DrawImageBlob) drawGenerationRequest {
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

func (s drawController) loadDrawSystemInstruction() string {
	text, err := s.prompts.Static("image_generation.system")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_system_instruction_load_failed", slog.Any("error", err))
		}

		return ""
	}

	return text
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
Minimize artifacts from repeated image edits: stippling, grain, noisy texture, blur, muddy detail, and accumulated distortion.
Preserve the stable subject identity, composition, pose, style, clothing, and important visible details; apply the latest requested changes.

Previous consolidated prompt:
%s

Latest requested change:
%s`, previous, strings.TrimSpace(latestPrompt)))
}

func (s drawController) buildDrawRefreshPrompt(state *drawImageState, latestPrompt string) string {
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

func (s drawController) buildDrawEditFallbackPrompt(req *DrawImageEditRequest) string {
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
