package bot

import (
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

type ValkeyUserLocker = userlock.ValkeyLocker

func NewValkeyUserLocker(client valkey.Client) *userlock.ValkeyLocker {
	return userlock.NewValkeyLocker(client)
}
