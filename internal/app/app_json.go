package app

import (
	"log/slog"
	"net/http"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	jsonx.WriteResponse(w, status, payload, func(err error) {
		slog.Error("encode app json response", "error", err)
	})
}

func writeJSON(w http.ResponseWriter, status int, payload any) {
	WriteJSON(w, status, payload)
}
