package memoryv2

import (
	"bytes"
	"errors"
	"log/slog"
	"regexp"
	"strings"
	"testing"
)

const (
	privacyCanaryRoomID   = "18446744073709551615"
	privacyCanaryThreadID = "4611686018427387904"
	privacyCanaryUserID   = "8691114094424718810"
)

var sessionIDRefPattern = regexp.MustCompile(`"session_id_ref":"[0-9a-f]{16}"`)

func TestAppendCatalogRefreshFailureLogOmitsScopeSessionID(t *testing.T) {
	t.Parallel()

	buf := &bytes.Buffer{}
	repo := &ValkeyRepository{logger: slog.New(slog.NewJSONHandler(buf, nil))}

	scopeSID := strings.Join([]string{privacyCanaryRoomID, privacyCanaryThreadID, privacyCanaryUserID}, ":")

	repo.logAppendCatalogRefreshError(AppendParams{
		SID:    scopeSID,
		RoomID: privacyCanaryRoomID,
		UserID: privacyCanaryUserID,
	}, errors.New("catalog refresh rejected"))

	logs := buf.String()

	if !strings.Contains(logs, `"msg":"session_append_catalog_refresh_failed"`) {
		t.Fatalf("session_append_catalog_refresh_failed missing; assertion would be vacuous. logs=%s", logs)
	}

	if strings.Contains(logs, scopeSID) {
		t.Fatalf("unmanaged scope session id %q leaked into logs: %s", scopeSID, logs)
	}

	if !sessionIDRefPattern.MatchString(logs) {
		t.Fatalf("session_id_ref correlation attr missing or malformed. logs=%s", logs)
	}
}
