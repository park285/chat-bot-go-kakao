package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	testSID          = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"
	appendTestRoomID = "room-1"
	appendTestUserID = "user-1"
)

func newTestRepository(t *testing.T) *Repository {
	t.Helper()

	db := statedbtest.Open(t)
	statedbtest.Exec(t, db, "INSERT INTO session_metadata(session_id,room_id,user_id,seq,created_at,updated_at) VALUES(?1,?2,?3,1,0,0)", testSID, appendTestRoomID, appendTestUserID)

	return NewRepository(db, RoughEstimator{}, DefaultRecentEmergencyCeiling)
}

func execTestSQL(t *testing.T, r *Repository, sql string, args ...any) {
	t.Helper()

	statedbtest.Exec(t, r.db, sql, args...)
}

func msFromNow(offset time.Duration) int64 {
	return time.Now().Add(offset).UnixMilli()
}

func mustMarshalTurn(t *testing.T, turn any) string {
	t.Helper()

	raw, err := jsonv2.Marshal(turn)
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	return string(raw)
}
