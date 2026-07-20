package sessioncmd

import (
	"testing"

	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestPromptCacheKeyTemperaturesShareSameKey(t *testing.T) {
	t.Parallel()

	t1 := 0.701
	t2 := 0.704
	meta1 := &messageContext{ActiveSessionID: "SID-CK", SessionModel: fixedChatModel, SessionTemperature: &t1}
	meta2 := &messageContext{ActiveSessionID: "SID-CK", SessionModel: fixedChatModel, SessionTemperature: &t2}

	if key1, key2 := promptCacheKey(meta1), promptCacheKey(meta2); key1 != key2 {
		t.Fatalf("temperature should not affect cache keys: %q vs %q", key1, key2)
	}
}

func TestLoadSessionThreadFromMetadataIgnoresStoredModelAndTemperature(t *testing.T) {
	t.Parallel()

	temperature := 1.2
	repo := &stubMetadataRepoForModelTemp{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			metas: []session.SessionMetadata{{
				SessionID: "SID-INT", ThreadID: testOriginThread,
				Model: "grok-4.5", Temperature: &temperature,
			}},
		},
	}
	svc := newPartialServiceForTest(partialServiceForTest{metadataRepo: repo})
	meta := &messageContext{ThreadID: testWebhookThread}

	(Controller{Deps: svc.Deps()}).loadSessionThreadFromMetadata(t.Context(), meta, "SID-INT")

	if meta.ActiveThreadID != testOriginThread {
		t.Fatalf("activeThreadID = %q, want %q", meta.ActiveThreadID, testOriginThread)
	}

	if meta.SessionModel != "" || meta.SessionTemperature != nil {
		t.Fatalf("stored overrides leaked: model=%q temperature=%v", meta.SessionModel, meta.SessionTemperature)
	}

	meta.ActiveSessionID = "SID-INT"
	if got, want := promptCacheKey(meta), "kakao:"+stringutil.TruncatedLogHash("SID-INT"); got != want {
		t.Fatalf("promptCacheKey() = %q, want %q", got, want)
	}
}
