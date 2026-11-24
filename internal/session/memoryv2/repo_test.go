package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
)

const (
	testSID          = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"
	appendTestRoomID = "room-1"
	appendTestUserID = "user-1"
)

func newTestRepository(t *testing.T) *Repository {
	t.Helper()

	pool := migrateddb.New(t)
	if _, err := pool.Exec(t.Context(), "INSERT INTO session_metadata(session_id,room_id,user_id,seq) VALUES($1,$2,$3,1)", testSID, appendTestRoomID, appendTestUserID); err != nil {
		t.Fatal(err)
	}

	return NewRepository(pool, RoughEstimator{}, DefaultRecentEmergencyCeiling)
}

func execTestSQL(t *testing.T, r *Repository, sql string, args ...any) {
	t.Helper()

	if _, err := r.pool.Exec(t.Context(), sql, args...); err != nil {
		t.Fatal(err)
	}
}

func mustMarshalTurn(t *testing.T, turn any) string {
	t.Helper()

	raw, err := jsonv2.Marshal(turn)
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	return string(raw)
}
