package admin

import (
	"errors"
	"fmt"
	"net/http"
	"net/url"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

func parseAnalyticsWindow(request *http.Request) (string, error) {
	values, err := url.ParseQuery(request.URL.RawQuery)
	if err != nil || len(values) != 1 || len(values["window"]) != 1 {
		return "", errors.New("one analytics window is required")
	}

	window := values.Get("window")
	if _, _, err := analytics.Window(window, time.Now()); err != nil {
		return "", fmt.Errorf("parse analytics window: %w", err)
	}

	return window, nil
}
