package bot

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestGeneratedArtifactClientRequestIDIsDeterministicAndPayloadBound(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{CanonicalMessageID: "message:artifact-id", RoomID: captureTestRoomID, UserID: captureTestUserID}
	first := &artifact.Prepared{
		Format: artifact.FormatTXT, FileName: "answer.txt", ContentType: "text/plain", Content: []byte("first"),
	}

	firstID := irisreply.ArtifactClientRequestID(meta, first)
	require.NotEmpty(t, firstID)
	assert.Equal(t, firstID, irisreply.ArtifactClientRequestID(meta, first.Clone()))

	changed := first.Clone()
	if changed == nil {
		t.Fatal("Clone() = nil")
	}

	changed.Content = []byte("second")
	assert.NotEqual(t, firstID, irisreply.ArtifactClientRequestID(meta, changed))
	assert.LessOrEqual(t, len(firstID), 160)
}
