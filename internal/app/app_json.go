package app

import (
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func writeJSON(w http.ResponseWriter, status int, payload any) {
	runtimekit.WriteJSON(w, status, payload)
}
