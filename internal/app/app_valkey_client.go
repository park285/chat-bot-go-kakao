package app

import (
	"fmt"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func newValkeyClient(cfg config.ValkeyConfig) (valkey.Client, error) {
	vc, err := runtimekit.NewValkeyClient(cfg)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return vc, nil
}
