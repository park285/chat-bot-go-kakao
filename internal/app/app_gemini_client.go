package app

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func buildGeminiClient(ctx context.Context, cfg *config.Config, promptStore *prompt.Store, logger *slog.Logger) (*gemini.Client, error) {
	var opts []gemini.ClientOption

	if cfg.GCPImageLocation != "" && cfg.GCPImageLocation != cfg.GCPLocation {
		imageAPI, err := gemini.NewImageModelAPI(ctx, cfg.GCPProject, cfg.GCPImageLocation, cfg.GeminiTimeout, logger)
		if err != nil {
			logger.Warn("gemini_image_model_api_init_failed", slog.Any("error", err))
		} else {
			opts = append(opts, gemini.WithImageModels(imageAPI))
		}
	}

	client, err := gemini.NewClient(
		ctx, cfg.GCPProject, cfg.GCPLocation,
		cfg.GeminiIndexModel, cfg.GeminiEmbeddingModel, cfg.GeminiEmbeddingDim,
		cfg.GeminiVisionModel, cfg.GeminiImageGenModel,
		cfg.GeminiTimeout, promptStore, logger,
		opts...,
	)
	if err != nil {
		return nil, fmt.Errorf("create gemini client: %w", err)
	}

	return client, nil
}
