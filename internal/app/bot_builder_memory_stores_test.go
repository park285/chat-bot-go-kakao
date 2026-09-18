package app

import (
	"reflect"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestAppOwnsIndependentMemoryBackends(t *testing.T) {
	t.Parallel()

	input := &botBuildInput{Cfg: &config.Config{}}

	first, err := buildImageRuntime(t.Context(), input, nil)
	if err != nil {
		t.Fatal(err)
	}

	second, err := buildImageRuntime(t.Context(), input, nil)
	if err != nil {
		t.Fatal(err)
	}

	for _, pair := range []struct {
		name          string
		first, second any
	}{
		{"observed images", first.ObservedStore, second.ObservedStore},
		{"draw state", first.DrawStateStore, second.DrawStateStore},
		{"user locker", first.UserLocker, second.UserLocker},
		{"summary cursor", resolveChatSummaryCursorStore(t.Context(), input), resolveChatSummaryCursorStore(t.Context(), input)},
	} {
		a, b := reflect.ValueOf(pair.first), reflect.ValueOf(pair.second)
		if a.Kind() != reflect.Pointer || b.Kind() != reflect.Pointer || a.IsNil() || b.IsNil() || a.Pointer() == b.Pointer() {
			t.Fatalf("%s must be nonnil and instance-owned", pair.name)
		}
	}
}
