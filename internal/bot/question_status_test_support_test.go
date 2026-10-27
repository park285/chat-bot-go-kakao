package bot

import (
	"context"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/userprefs"
)

// Preferences는 운영 저장소처럼 한 번의 조회로 두 설정을 함께 돌려준다. 어느 쪽 오류든 조회 전체 실패다.
func (s *stubUserPreferences) Preferences(ctx context.Context, _ string) (userprefs.Preferences, error) {
	s.preferenceReads++

	if s.threadReadStart != nil {
		select {
		case s.threadReadStart <- struct{}{}:
		default:
		}
	}

	if s.threadReadBlock != nil {
		select {
		case <-s.threadReadBlock:
		case <-ctx.Done():
			return userprefs.Preferences{ThreadRepliesEnabled: true}, fmt.Errorf("wait for preference release: %w", ctx.Err())
		}
	}

	if err := errors.Join(s.threadRepliesErr, s.personaErr); err != nil {
		return userprefs.Preferences{ThreadRepliesEnabled: true}, err
	}

	prefs := userprefs.Preferences{ThreadRepliesEnabled: true, PersonaID: s.personaID}
	if s.threadRepliesSet {
		prefs.ThreadRepliesEnabled = s.threadReplies
	}

	return prefs, nil
}

func (s *stubUserPreferences) SetThreadRepliesEnabled(_ context.Context, _ string, enabled bool) error {
	s.setThreadCalls++

	s.setThreadReplies = enabled

	return s.setThreadErr
}

func (s *stubUserPreferences) SetPersonaID(_ context.Context, _, personaID string) error {
	s.setPersonaCalls++

	s.setPersonaArgs = append(s.setPersonaArgs, personaID)

	if s.setPersonaErr != nil {
		return s.setPersonaErr
	}

	s.personaID = personaID

	return nil
}
