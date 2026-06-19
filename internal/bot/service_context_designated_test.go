package bot

import (
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func TestNormalizeRoomScopedUserNames(t *testing.T) {
	t.Parallel()

	flat := map[string]string{
		"room1/userA": "철수",
		"room1/userB": " 영희 ",
		"room2/userA": "카푸치노",
		"globalUser":  "전역무시",
		"room4/":      "유저없음무시",
		"/userD":      "방없음무시",
	}

	flat[" room3 / userC "] = "공백정리"

	out := normalizeRoomScopedUserNames(flat)

	if got := out["room1"]["userA"]; got != "철수" {
		t.Fatalf("room1/userA = %q, want 철수", got)
	}

	if got := out["room1"]["userB"]; got != "영희" {
		t.Fatalf("room1/userB = %q, want 영희 (trimmed)", got)
	}

	// 같은 userA라도 방마다 다른 고정닉
	if got := out["room2"]["userA"]; got != "카푸치노" {
		t.Fatalf("room2/userA = %q, want 카푸치노", got)
	}

	// roomID/userID 키도 트림된다.
	if got := out["room3"]["userC"]; got != "공백정리" {
		t.Fatalf("room3/userC = %q, want 공백정리 (trimmed key)", got)
	}

	// roomID 구분자가 없는 전역 항목은 격리 정책상 버려진다.
	if _, ok := out["globalUser"]; ok {
		t.Fatal("slash-less entry must be dropped (room isolation)")
	}

	if _, ok := out["room4"]; ok {
		t.Fatal("entry with empty userID must be dropped")
	}

	if got := len(out); got != 3 {
		t.Fatalf("room count = %d, want 3 (room1, room2, room3)", got)
	}
}

func TestNormalizeRoomScopedUserNamesEmpty(t *testing.T) {
	t.Parallel()

	if out := normalizeRoomScopedUserNames(nil); out != nil {
		t.Fatalf("nil input = %#v, want nil", out)
	}

	if out := normalizeRoomScopedUserNames(map[string]string{"globalOnly": "이름"}); out != nil {
		t.Fatalf("slash-less-only input = %#v, want nil", out)
	}
}

func TestLogDesignatedNameIndexBuiltRedactsValues(t *testing.T) {
	t.Parallel()

	scoped := map[string]map[string]string{
		"rawRoom111": {"rawUser222": "비밀고정닉", "rawUser333": "또다른고정닉"},
	}
	index, _ := profile.BuildDesignatedNameIndex(scoped)

	var buf strings.Builder

	logger := slog.New(slog.NewTextHandler(&buf, &slog.HandlerOptions{Level: slog.LevelInfo}))

	logDesignatedNameIndexBuilt(logger, scoped, index)

	out := buf.String()

	if !strings.Contains(out, "designated_name_index_built") {
		t.Fatalf("missing index-built log: %q", out)
	}

	if !strings.Contains(out, "rooms=1") || !strings.Contains(out, "entries=2") || !strings.Contains(out, "distinct_names=2") {
		t.Fatalf("log missing redacted counts: %q", out)
	}

	for _, rawValue := range []string{"rawRoom111", "rawUser222", "rawUser333", "비밀고정닉", "또다른고정닉"} {
		if strings.Contains(out, rawValue) {
			t.Fatalf("log leaked raw value %q: %s", rawValue, out)
		}
	}
}

func TestLogDesignatedNameIndexBuiltNilIndexSilent(t *testing.T) {
	t.Parallel()

	var buf strings.Builder

	logger := slog.New(slog.NewTextHandler(&buf, &slog.HandlerOptions{Level: slog.LevelInfo}))

	logDesignatedNameIndexBuilt(logger, nil, nil)

	if buf.Len() != 0 {
		t.Fatalf("unexpected output for nil index: %q", buf.String())
	}
}

func TestWarnIfDesignatedNamesDropped(t *testing.T) {
	t.Parallel()

	var buf strings.Builder

	logger := slog.New(slog.NewTextHandler(&buf, &slog.HandlerOptions{Level: slog.LevelWarn}))

	warnIfDesignatedNamesDropped(logger, map[string]string{"r/u": "n"}, map[string]map[string]string{"r": {"u": "n"}})

	if strings.Contains(buf.String(), "designated_user_names_entries_dropped") {
		t.Fatalf("unexpected warn when nothing dropped: %q", buf.String())
	}

	buf.Reset()

	warnIfDesignatedNamesDropped(logger, map[string]string{"legacyUser": "이름"}, nil)

	if !strings.Contains(buf.String(), "designated_user_names_entries_dropped") {
		t.Fatalf("expected drop warn, got %q", buf.String())
	}

	if !strings.Contains(buf.String(), "input_entries=1") || !strings.Contains(buf.String(), "loaded_entries=0") {
		t.Fatalf("warn missing counts: %q", buf.String())
	}

	buf.Reset()

	warnIfDesignatedNamesDropped(logger, nil, nil)

	if buf.Len() != 0 {
		t.Fatalf("unexpected output for empty input: %q", buf.String())
	}
}
