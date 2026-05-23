package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"

type inMemoryUserLocker = userlock.InMemoryLocker

func newInMemoryUserLocker() *userlock.InMemoryLocker {
	return userlock.NewInMemoryLocker()
}
