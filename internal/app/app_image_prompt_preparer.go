package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type imagePromptPreparingCreator struct {
	inner        imageCreatorIface
	promptClient *cliproxy.Client
	prompts      *prompt.Store
	logger       *slog.Logger
}

type imagePromptPreparationResult struct {
	ShouldGround     bool
	GroundingApplied bool
	RewriteApplied   bool
	Reason           string
}

func (a *imagePromptPreparingCreator) GenerateImage(ctx context.Context, userPrompt, systemInstruction string) (*bot.DrawImageResult, error) {
	if a == nil || a.inner == nil {
		return nil, errors.New("image creator is nil")
	}

	finalPrompt, prepResult := a.resolvePreparedImagePrompt(ctx, userPrompt)
	a.logImagePromptPreparationResult(prepResult)

	imageResult, err := a.inner.GenerateImage(ctx, finalPrompt, systemInstruction)
	if err != nil {
		return nil, fmt.Errorf("generate image with prepared prompt: %w", err)
	}

	return imageResult, nil
}

func (a *imagePromptPreparingCreator) GenerateImageEdit(ctx context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	if a == nil || a.inner == nil {
		return nil, errors.New("image creator is nil")
	}

	if req == nil {
		return nil, errors.New("image edit request is nil")
	}

	finalPrompt, prepResult := a.resolvePreparedImagePrompt(ctx, req.Prompt)
	a.logImagePromptPreparationResult(prepResult)

	editReq := *req

	editReq.Prompt = finalPrompt
	editReq.FallbackPrompt = a.preparedDrawEditFallbackPrompt(&editReq)

	editor, ok := a.inner.(interface {
		GenerateImageEdit(context.Context, *bot.DrawImageEditRequest) (*bot.DrawImageResult, error)
	})
	if !ok {
		result, err := a.inner.GenerateImage(ctx, botDrawEditFallbackPrompt(&editReq), editReq.SystemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image edit fallback with prepared prompt: %w", err)
		}

		return result, nil
	}

	imageResult, err := editor.GenerateImageEdit(ctx, &editReq)
	if err != nil {
		return nil, fmt.Errorf("generate image edit with prepared prompt: %w", err)
	}

	return imageResult, nil
}

func (a *imagePromptPreparingCreator) preparedDrawEditFallbackPrompt(req *bot.DrawImageEditRequest) string {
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

	if a != nil && a.prompts != nil {
		rendered, err := a.prompts.Render("image_generation.edit_fallback_user", map[string]string{
			"previous": previous,
			"latest":   latest,
		})
		if err == nil {
			return strings.TrimSpace(rendered)
		}

		if a.logger != nil {
			a.logger.Warn("image_edit_fallback_prompt_render_failed", slog.Any("error", err))
		}
	}

	return strings.TrimSpace("Previous image prompt:\n" + previous + "\n\nApply this edit in the next image:\n" + latest)
}

func (a *imagePromptPreparingCreator) resolvePreparedImagePrompt(ctx context.Context, userPrompt string) (string, imagePromptPreparationResult) {
	trimmedPrompt := strings.TrimSpace(userPrompt)
	if trimmedPrompt == "" {
		return "", imagePromptPreparationResult{Reason: "empty_prompt"}
	}

	shouldGround, reason := a.shouldGroundImagePrompt(ctx, trimmedPrompt)
	if shouldGround {
		groundedPrompt, err := a.generateGroundedImagePrompt(ctx, trimmedPrompt)
		if err == nil {
			return groundedPrompt, imagePromptPreparationResult{
				ShouldGround:     true,
				GroundingApplied: true,
				Reason:           "grounded_prompt_generated",
			}
		}

		a.logImagePromptPreparationFailure("grounding_generation_failed", err)

		rewrittenPrompt, rewriteErr := a.rewriteImagePrompt(ctx, trimmedPrompt)
		if rewriteErr == nil {
			return rewrittenPrompt, imagePromptPreparationResult{
				ShouldGround:   true,
				RewriteApplied: true,
				Reason:         "grounding_failed_rewritten_prompt_generated",
			}
		}

		a.logImagePromptPreparationFailure("rewrite_generation_failed", rewriteErr)

		return trimmedPrompt, imagePromptPreparationResult{
			ShouldGround: true,
			Reason:       "grounding_failed_rewrite_failed",
		}
	}

	rewrittenPrompt, err := a.rewriteImagePrompt(ctx, trimmedPrompt)
	if err != nil {
		a.logImagePromptPreparationFailure("rewrite_generation_failed", err)

		return trimmedPrompt, imagePromptPreparationResult{
			ShouldGround: false,
			Reason:       reason,
		}
	}

	return rewrittenPrompt, imagePromptPreparationResult{
		ShouldGround:   false,
		RewriteApplied: true,
		Reason:         "rewritten_prompt_generated",
	}
}

func (a *imagePromptPreparingCreator) generateGroundedImagePrompt(ctx context.Context, userPrompt string) (string, error) {
	systemPrompt, err := a.loadImageGroundingSystemPrompt()
	if err != nil {
		return "", fmt.Errorf("load image grounding prompt: %w", err)
	}

	grounded, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		AllowWebSearch:  true,
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
	})
	if err != nil {
		return "", fmt.Errorf("generate grounded image prompt: %w", err)
	}

	if normalized := normalizePreparedImagePrompt(grounded.Text); normalized != "" {
		return normalized, nil
	}

	return "", errors.New("grounded prompt is empty")
}

func (a *imagePromptPreparingCreator) rewriteImagePrompt(ctx context.Context, userPrompt string) (string, error) {
	systemPrompt, err := a.loadImageRewriteSystemPrompt()
	if err != nil {
		return "", fmt.Errorf("load image rewrite prompt: %w", err)
	}

	rewritten, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
	})
	if err != nil {
		return "", fmt.Errorf("rewrite image prompt: %w", err)
	}

	if normalized := normalizePreparedImagePrompt(rewritten.Text); normalized != "" {
		return normalized, nil
	}

	return "", errors.New("rewritten prompt is empty")
}

//nolint:gocritic // bool + reason을 같이 반환하면 호출부 의도가 가장 직접적으로 드러난다.
func (a *imagePromptPreparingCreator) shouldGroundImagePrompt(ctx context.Context, userPrompt string) (bool, string) {
	if strings.TrimSpace(userPrompt) == "" {
		return false, "empty_prompt"
	}

	systemPrompt, err := a.loadImageGroundingClassifierSystemPrompt()
	if err != nil {
		a.logImagePromptPreparationFailure("classifier_prompt_load_failed", err)

		return false, "classifier_prompt_load_failed"
	}

	out, err := a.promptClient.Complete(ctx, &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: "system", Content: systemPrompt},
			{Role: "user", Content: userPrompt},
		},
		Model:           "gpt-5.4-mini",
		ReasoningEffort: "low",
		ResponseFormat: &cliproxy.ResponseFormat{
			Name:   "image_grounding_decision",
			Strict: true,
			Schema: imageGroundingDecisionSchema(),
		},
	})
	if err != nil {
		a.logImagePromptPreparationFailure("classifier_generation_failed", err)

		return false, "classifier_generation_failed"
	}

	var decision struct {
		ShouldGround bool `json:"should_ground"`
	}

	if err := jsonx.Unmarshal([]byte(out.Text), &decision); err != nil {
		a.logImagePromptPreparationFailure("classifier_parse_failed", err)

		return false, "classifier_parse_failed"
	}

	if decision.ShouldGround {
		return true, "classifier_positive"
	}

	return false, "classifier_negative"
}

func (a *imagePromptPreparingCreator) loadImageRewriteSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.rewrite_system")
	if err != nil {
		return "", fmt.Errorf("load image rewrite system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) loadImageGroundingClassifierSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.grounding_classifier_system")
	if err != nil {
		return "", fmt.Errorf("load image grounding classifier system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) loadImageGroundingSystemPrompt() (string, error) {
	if a.prompts == nil {
		return "", errors.New("prompt store is nil")
	}

	text, err := a.prompts.Static("image_generation.grounding_system")
	if err != nil {
		return "", fmt.Errorf("load image grounding system prompt: %w", err)
	}

	return strings.TrimSpace(text), nil
}

func (a *imagePromptPreparingCreator) logImagePromptPreparationFailure(reason string, err error) {
	if a == nil || a.logger == nil {
		return
	}

	attrs := []any{slog.String("reason", reason)}

	if err != nil {
		attrs = append(attrs, slog.Any("error", err))
	}

	a.logger.Warn("draw_image_prompt_preparation_skipped", attrs...)
}

func (a *imagePromptPreparingCreator) logImagePromptPreparationResult(result imagePromptPreparationResult) {
	if a == nil || a.logger == nil {
		return
	}

	a.logger.Info("draw_image_prompt_preparation_result",
		slog.Bool("should_ground", result.ShouldGround),
		slog.Bool("grounding_applied", result.GroundingApplied),
		slog.Bool("rewrite_applied", result.RewriteApplied),
		slog.String("reason", result.Reason),
	)
}

func normalizePreparedImagePrompt(text string) string {
	normalized := strings.TrimSpace(text)

	normalized = strings.Trim(normalized, "`")
	normalized = strings.TrimSpace(normalized)
	normalized = strings.Trim(normalized, "\"")
	normalized = strings.TrimSpace(normalized)

	return normalized
}

func botDrawEditFallbackPrompt(req *bot.DrawImageEditRequest) string {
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

	return strings.TrimSpace("Previous image prompt:\n" + previous + "\n\nApply this edit in the next image:\n" + latest)
}

func imageGroundingDecisionSchema() map[string]any {
	return map[string]any{
		"type": "object",
		"properties": map[string]any{
			"should_ground": map[string]any{
				"type": "boolean",
			},
		},
		"required":             []string{"should_ground"},
		"additionalProperties": false,
	}
}
