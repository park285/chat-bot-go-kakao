package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func TestSendStagedArtifactRenamesExtensionsKakaoTalkRejects(t *testing.T) {
	for _, test := range []struct {
		fileName, contentType string
		wantName, wantType    string
	}{
		{"main.py", "text/x-python", "main.py.txt", kakaoPlainTextContentType},
		{"deploy.sh", "text/x-shellscript", "deploy.sh.txt", kakaoPlainTextContentType},
		{"app.JS", "text/javascript", "app.JS.txt", kakaoPlainTextContentType},
		{"main.go", "text/x-go", "main.go", "text/x-go"},
		{"query.sql", "application/sql", "query.sql", "application/sql"},
	} {
		fileReply := &confirmedFileReplyStub{outcome: irisreply.DeliveryFresh}
		svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, fileReply, allowGuard{}, nil, Options{})
		staged := usage.StagedReply{
			RoomID: captureTestRoomID, ClientRequestID: "artifact-request-" + test.fileName,
			Artifact: &artifact.Prepared{Format: artifact.FormatCode, FileName: test.fileName, ContentType: test.contentType, Content: []byte("print(1)")},
		}

		if _, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false); !sent {
			t.Fatalf("%s: artifact not sent", test.fileName)
		}

		if fileReply.command.FileName != test.wantName || fileReply.command.ContentType != test.wantType {
			t.Fatalf("%s: file command = %q %q, want %q %q", test.fileName, fileReply.command.FileName, fileReply.command.ContentType, test.wantName, test.wantType)
		}

		if fileReply.command.ClientRequestID != staged.ClientRequestID {
			t.Fatalf("%s: client request id changed to %q", test.fileName, fileReply.command.ClientRequestID)
		}
	}
}
