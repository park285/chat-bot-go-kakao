package session

import (
	"crypto/rand"
	"fmt"
	"time"

	"github.com/oklog/ulid/v2"
)

// NewSessionID는 시간 정렬 가능한 ULID 세션 식별자를 생성한다.
// crypto/rand 엔트로피를 사용하므로 collision 확률이 실질적으로 0이다.
func NewSessionID() (string, error) {
	id, err := ulid.New(ulid.Timestamp(time.Now().UTC()), rand.Reader)
	if err != nil {
		return "", fmt.Errorf("generate session ULID: %w", err)
	}

	return id.String(), nil
}

// ValidateSessionID는 주어진 문자열이 유효한 ULID 형식인지 검사한다.
func ValidateSessionID(id string) bool {
	_, err := ulid.ParseStrict(id)
	return err == nil
}

// SessionRef는 세션 인덱스 엔트리의 경량 참조 정보를 담는다.
type SessionRef struct {
	SessionID    string    // ULID 세션 식별자
	LastActivity time.Time // 마지막 활동 시각 (ZSET score 기반)
}
