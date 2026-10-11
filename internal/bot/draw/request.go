package draw

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	drawSessionContextMaxMessages  = 8
	drawSessionContextMaxRunes     = 2000
	drawSessionContextLineMaxRunes = 500
)

type drawGenerationRequest struct {
	prompt            string
	systemInstruction string
	edit              *DrawImageEditRequest
	previousState     *ImageState
}

func newGenerationRequestForEdit(edit *DrawImageEditRequest) drawGenerationRequest {
	return drawGenerationRequest{edit: edit}
}

func (r drawGenerationRequest) Edit() *DrawImageEditRequest {
	return r.edit
}

func (r drawGenerationRequest) Prompt() string {
	return r.prompt
}

func (s Controller) handleDrawRequest(ctx context.Context, meta *types.MessageContext, promptText string, request drawGenerationRequest) quota.DrawState {
	result, err := s.generateDrawImage(ctx, request)
	if err != nil {
		if errors.Is(err, ErrImageGenerationRefused) || errors.Is(err, ErrImageEditUnsupported) || errors.Is(err, ErrNoImageGenerated) {
			s.handleDrawGenerationError(ctx, meta, err)

			return quota.DrawFailed
		}

		s.logDrawGenerationError(meta, err)

		return quota.DrawUnknown
	}

	if result == nil || len(result.ImageData) == 0 {
		s.sendDrawResult(ctx, meta, nil)

		return quota.DrawFailed
	}

	if err := validateGeneratedDrawImage(result, defaultDrawStateLimits()); err != nil {
		s.handleDrawGenerationError(ctx, meta, err)

		return quota.DrawFailed
	}

	if s.sendDrawResult(ctx, meta, result) {
		s.finalizeDraw(ctx, meta, promptText, result, request)

		return quota.DrawHandoffCompleted
	}

	return quota.DrawUnknown
}

func (s Controller) buildDrawGenerationRequest(ctx context.Context, meta *types.MessageContext, promptText, systemInstruction string) (drawGenerationRequest, error) {
	state, ok := s.loadPreviousDrawState(ctx, meta)
	latestPrompt := s.buildDrawPromptWithSessionContext(ctx, meta, promptText)

	if !ok {
		state = nil
	}

	request, err := s.buildDrawGenerationRequestFromState(systemInstruction, latestPrompt, state)
	if err != nil {
		return drawGenerationRequest{}, fmt.Errorf("build draw request from state: %w", err)
	}

	return request, nil
}

func (s Controller) buildDrawGenerationRequestFromState(
	systemInstruction string,
	latestPrompt string,
	state *ImageState,
) (drawGenerationRequest, error) {
	request := drawGenerationRequest{
		prompt:            latestPrompt,
		systemInstruction: systemInstruction,
	}

	if state == nil {
		return request, nil
	}

	refresh := state.EditCount >= drawImageRefreshAfterEdits
	editPrompt := latestPrompt

	if refresh {
		var err error

		editPrompt, err = buildDrawRefreshPrompt(s.Deps.Prompts, state, latestPrompt)
		if err != nil {
			return drawGenerationRequest{}, fmt.Errorf("build draw refresh request: %w", err)
		}
	}

	request.previousState = state
	request.edit = &DrawImageEditRequest{
		Prompt:            editPrompt,
		SystemInstruction: systemInstruction,
		BaseImage: types.ImageDownloadResult{
			Data:     append([]byte(nil), state.Image.Data...),
			MIMEType: state.Image.MIMEType,
		},
		PreviousPrompt: state.Prompt,
		EditCount:      state.EditCount,
		Refresh:        refresh,
	}

	return request, nil
}

func (s Controller) buildDrawGenerationRequestForTest(ctx context.Context, meta *types.MessageContext, promptText string) (drawGenerationRequest, error) {
	request, err := s.buildDrawGenerationRequest(ctx, meta, promptText, "system")
	if err != nil {
		return drawGenerationRequest{}, fmt.Errorf("build draw generation request: %w", err)
	}

	return request, nil
}

func (s Controller) buildUploadedDrawEditRequest(promptText, systemInstruction string, baseImage types.ImageDownloadResult) drawGenerationRequest {
	edit := &DrawImageEditRequest{
		Prompt:            promptText,
		SystemInstruction: systemInstruction,
		BaseImage: types.ImageDownloadResult{
			Data:     append([]byte(nil), baseImage.Data...),
			MIMEType: baseImage.MIMEType,
		},
	}

	return drawGenerationRequest{
		prompt:            promptText,
		systemInstruction: systemInstruction,
		edit:              edit,
	}
}

func cloneDrawGenerationRequest(request drawGenerationRequest) drawGenerationRequest {
	cloned := request

	if request.edit != nil {
		edit := *request.edit

		edit.BaseImage.Data = append([]byte(nil), request.edit.BaseImage.Data...)
		cloned.edit = &edit
	}

	if request.previousState != nil {
		state := *request.previousState

		state.Image.Data = append([]byte(nil), request.previousState.Image.Data...)
		cloned.previousState = &state
	}

	return cloned
}

func (s Controller) buildDrawPromptWithSessionContext(ctx context.Context, meta *types.MessageContext, promptText string) string {
	promptText = strings.TrimSpace(promptText)
	if promptText == "" || meta == nil || reflectutil.IsNil(s.Deps.Sessions) {
		return promptText
	}

	loadCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	keys := meta.SessionKeyArgs()

	sess, err := s.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("draw_session_context_load_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
		}

		return promptText
	}

	contextText := s.renderDrawSessionContext(sess)
	if contextText == "" {
		return promptText
	}

	return strings.TrimSpace(fmt.Sprintf("Conversation context for resolving references in the latest image request:\n%s\n\nLatest image request:\n%s", contextText, promptText))
}

func (s Controller) renderDrawSessionContext(sess session.Session) string {
	messages := session.ContextMessages(sess, "draw session memory")
	if len(messages) == 0 {
		return ""
	}

	if len(messages) > drawSessionContextMaxMessages {
		messages = messages[len(messages)-drawSessionContextMaxMessages:]
	}

	lines := make([]string, 0, len(messages))
	for _, message := range messages {
		role := strings.TrimSpace(message.Role)
		content := strings.TrimSpace(message.Content)

		if role == "" || content == "" {
			continue
		}

		if err := checkDrawGuard(s.Deps.Guard, content, promptguard.SourceSessionContext, promptguard.EnforcementPersistent); err != nil {
			if s.Deps.Logger != nil {
				s.Deps.Logger.Warn("draw_session_context_blocked", slog.String("role", role), slog.Any("error", err))
			}

			continue
		}

		lines = append(lines, "- "+role+": "+truncateDrawContextText(content, drawSessionContextLineMaxRunes))
	}

	return truncateDrawContextText(strings.Join(lines, "\n"), drawSessionContextMaxRunes)
}

func truncateDrawContextText(text string, maxRunes int) string {
	text = strings.TrimSpace(text)

	if maxRunes <= 0 {
		return ""
	}

	runes := []rune(text)
	if len(runes) <= maxRunes {
		return text
	}

	return strings.TrimSpace(string(runes[:maxRunes]))
}

func (s Controller) loadDrawSystemInstruction() string {
	text, err := s.Deps.Prompts.Static("image_generation.system")
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("draw_system_instruction_load_failed", slog.Any("error", err))
		}

		return ""
	}

	return text
}
