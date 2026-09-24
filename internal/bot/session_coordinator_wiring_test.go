package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func TestSessionCmdDepsWiresUsageRepositoryPublicationGuard(t *testing.T) {
	repository := usage.NewRepository(nil)
	service := &Service{
		serviceCoreDeps:    &serviceCoreDeps{},
		serviceSessionDeps: &serviceSessionDeps{},
		questionStatus:     question.State{Usage: repository},
	}

	coordinator := sessionCmdDeps(service).ReplyOutbox
	if coordinator != repository {
		t.Fatalf("session deletion coordinator = %T, want real usage repository", coordinator)
	}

	var _ sessioncmd.SessionReplyDeletionCoordinator = repository
}
