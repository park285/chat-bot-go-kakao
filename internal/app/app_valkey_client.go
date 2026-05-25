package app

import (
	"fmt"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func newValkeyClient(rawURL string, disableCache bool) (valkey.Client, error) {
	vc, err := runtimekit.NewValkeyClient(rawURL, disableCache)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return vc, nil
}

func NewValkeyClientForReuse(rawURL string, disableCache bool) (valkey.Client, error) {
	vc, err := runtimekit.NewValkeyClient(rawURL, disableCache)
	if err != nil {
		return nil, fmt.Errorf("create reusable valkey client: %w", err)
	}

	return vc, nil
}
