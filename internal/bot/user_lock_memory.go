package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"

func newInMemoryUserLocker() *userlock.InMemoryLocker {
	return userlock.NewInMemoryLocker()
}
