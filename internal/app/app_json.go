package app

import (
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	runtimekit.WriteJSON(w, status, payload)
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	WriteJSON(w, status, payload)
}
