package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestPromptCacheKey_TemperaturesShareSameKey(t *testing.T) {
	t1 := 0.701
	t2 := 0.704

	meta1 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t1}
	meta2 := &messageContext{activeSessionID: "SID-CK", sessionTemperature: &t2}

	key1 := promptCacheKey(meta1)
	key2 := promptCacheKey(meta2)

	if key1 != key2 {
		t.Fatalf("temperature should not affect cache keys: %q vs %q", key1, key2)
	}
}

// --- P6-6: metadata → messageContext → CompletionRequest 통합 경로 검증 ---

func TestLoadSessionThreadFromMetadata_IgnoresStoredModelAndTemperature(t *testing.T) {
	temp := 1.2
	repo := &stubMetadataRepoForModelTemp{
		stubMetadataRepoForResolve: stubMetadataRepoForResolve{
			metas: []session.SessionMetadata{{
				SessionID:   "SID-INT",
				ThreadID:    "origin-thread",
				Model:       "claude-opus-4.6",
				Temperature: &temp,
			}},
		},
	}

	svc := newPartialServiceForTest(partialServiceForTest{metadataRepo: repo})
	meta := &messageContext{threadID: "webhook-thread"}

	(sessionController{svc}).loadSessionThreadFromMetadata(t.Context(), meta, "SID-INT")

	if meta.activeThreadID != "origin-thread" {
		t.Fatalf("activeThreadID = %q, want %q", meta.activeThreadID, "origin-thread")
	}

	if meta.sessionModel != "" {
		t.Fatalf("sessionModel = %q, want empty", meta.sessionModel)
	}

	if meta.sessionTemperature != nil {
		t.Fatalf("sessionTemperature = %v, want nil", meta.sessionTemperature)
	}

	// promptCacheKey는 별도 user chat settings가 없으면 session_id만 반영한다.
	meta.activeSessionID = "SID-INT"

	key := promptCacheKey(meta)
	want := "kakao:" + truncatedHash("SID-INT")

	if key != want {
		t.Fatalf("promptCacheKey() = %q, want %q", key, want)
	}
}

// --- collectingReplier (테스트용) ---
