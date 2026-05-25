package runtimekit

import (
	"log/slog"
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/httpjson"
)

func WriteJSON(w http.ResponseWriter, status int, payload any) {
	httpjson.WriteResponse(w, status, payload, func(err error) {
		slog.Error("encode app json response", "error", err)
	})
}
