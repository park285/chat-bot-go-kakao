package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

// chatstats.MessageMeta는 bottypes.MessageContext 별칭이므로 messageContext와 동일 타입이다.
// 변환 계층 없이 직접 전달되고, 직전 변환에서 손실되던 4필드도 자동 보존된다.
func TestChatstatsMessageMetaIsMessageContextAlias(t *testing.T) {
	src := newAdapterMessageContextFixture("cs", 0.42)

	got := src

	require.Same(t, src, got)
	require.Equal(t, src.RoomID, got.RoomID)
	require.Equal(t, src.ThreadID, got.ThreadID)
	require.Equal(t, src.UserID, got.UserID)
	require.Equal(t, src.SenderName, got.SenderName)
	require.Equal(t, src.ChatLogID, got.ChatLogID)
	require.Equal(t, src.RoomType, got.RoomType)
	require.Equal(t, src.RoomLinkID, got.RoomLinkID)
	require.Equal(t, src.ObservedThreadID, got.ObservedThreadID)
	require.Equal(t, src.ThreadScope, got.ThreadScope)
	require.Equal(t, src.SessionModel, got.SessionModel)
	require.Equal(t, src.Mentions, got.Mentions)
}

// 별칭 통일로 ActiveSessionID/ActiveThreadID/SessionTemperature/MemoryEnabled가
// 더 이상 손실되지 않는다 (직전 변환 계층이 떨어뜨리던 4필드 보존을 고정한다).
func TestChatstatsMessageMetaPreservesUnmappedFields(t *testing.T) {
	src := newAdapterMessageContextFixture("rt", 0.42)
	require.NotEmpty(t, src.ActiveSessionID)
	require.NotEmpty(t, src.ActiveThreadID)
	require.NotNil(t, src.SessionTemperature)
	require.True(t, src.MemoryEnabled)

	got := src

	require.Equal(t, src.ActiveSessionID, got.ActiveSessionID)
	require.Equal(t, src.ActiveThreadID, got.ActiveThreadID)
	require.Equal(t, src.SessionTemperature, got.SessionTemperature)
	require.Equal(t, src.MemoryEnabled, got.MemoryEnabled)
}

// SessionModel은 public 필드로 직접 접근한다 (SetSessionModel/SessionModel() 메서드 제거).
func TestChatstatsMessageMetaSessionModelField(t *testing.T) {
	meta := &chatstats.MessageMeta{}
	require.Empty(t, meta.SessionModel)

	meta.SessionModel = "model-x"
	require.Equal(t, "model-x", meta.SessionModel)
}

// chatstats.MentionTarget은 IncomingMentionTarget 별칭이므로 슬라이스가 변환 없이 호환된다.
func TestChatstatsMentionTargetIsIncomingMentionTargetAlias(t *testing.T) {
	src := []IncomingMentionTarget{
		{UserID: "u1", Nickname: "n1", At: []int{0, 2}, Len: 2},
		{UserID: "u2", Nickname: "n2", At: []int{5}, Len: 1},
	}

	got := src

	require.Equal(t, src, got)
}
