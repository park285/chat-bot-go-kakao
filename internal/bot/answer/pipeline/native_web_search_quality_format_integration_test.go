//go:build integration

package pipeline

import (
	jsonv2 "encoding/json/v2"
	"os"
	"path/filepath"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func newNativeQualityResponseFormat(t *testing.T) *cliproxy.ResponseFormat {
	t.Helper()

	raw, err := os.ReadFile(filepath.Join("..", "..", "..", "..", "configs", "schemas", "bot.json"))
	if err != nil {
		t.Fatalf("read production bot response schema: %v", err)
	}

	var schema map[string]any
	if err := jsonv2.Unmarshal(raw, &schema); err != nil {
		t.Fatalf("decode production bot response schema: %v", err)
	}

	return &cliproxy.ResponseFormat{Name: "bot_response", Strict: true, Schema: schema}
}
