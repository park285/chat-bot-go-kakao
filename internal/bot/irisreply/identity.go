package irisreply

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strconv"
	"strings"

	"github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ClientRequestID는 message identity·phase·ordinal만으로 ID를 만든다. 본문·시각·시도 횟수는 넣지 않으며 identity가 없으면 빈 값이다.
func ClientRequestID(meta *types.MessageContext, phase string, ordinal int) string {
	if meta == nil {
		return ""
	}

	messageID := strings.TrimSpace(meta.CanonicalMessageID)
	if messageID == "" {
		roomID, chatLogID := strings.TrimSpace(meta.RoomID), strings.TrimSpace(meta.ChatLogID)
		if roomID == "" || chatLogID == "" {
			return ""
		}

		messageID = fmt.Sprintf("%x", sha256.Sum256([]byte(roomID+"\x1f"+chatLogID)))
	}

	candidate := strings.Join([]string{"chatbotgo", "v1", messageID, phase, strconv.Itoa(ordinal)}, ":")
	if iris.ValidateClientRequestID(candidate) != nil {
		return fmt.Sprintf("%x", sha256.Sum256([]byte(candidate)))
	}

	return candidate
}

// AnswerClientRequestID는 생성 답변의 고정 phase와 ordinal을 사용한다.
func AnswerClientRequestID(meta *types.MessageContext) string {
	return ClientRequestID(meta, "answer", 0)
}

// ArtifactClientRequestID는 기존 파일 전송 계약의 format·이름·내용 hash를 보존한다. 입력이 nil이면 빈 값이다.
func ArtifactClientRequestID(meta *types.MessageContext, prepared *artifact.Prepared) string {
	if meta == nil || prepared == nil {
		return ""
	}

	seed := ContentReplyIdentity(meta)
	if seed == "" {
		return ""
	}

	digest := sha256.New()

	_, _ = digest.Write([]byte(prepared.Format))
	_, _ = digest.Write([]byte{0})
	_, _ = digest.Write([]byte(prepared.FileName))
	_, _ = digest.Write([]byte{0})
	_, _ = digest.Write(prepared.Content)

	sum := digest.Sum(nil)

	return strings.Join([]string{
		"chatbotgo",
		stringutil.TruncatedLogHash(seed),
		"artifact",
		hex.EncodeToString(sum[:8]),
	}, ":")
}

// ContentReplyIdentity는 이미지·파일의 저장된 재전송 ID에 사용한 seed를 보존한다. 호출자는 nil이 아닌 metadata를 전달하고 결과를 hash한 뒤 사용한다.
func ContentReplyIdentity(meta *types.MessageContext) string {
	if canonicalMessageID := strings.TrimSpace(meta.CanonicalMessageID); canonicalMessageID != "" {
		return "canonical\x1f" + canonicalMessageID
	}

	roomID := strings.TrimSpace(meta.RoomID)
	if roomID == "" {
		return ""
	}

	if chatLogID := strings.TrimSpace(meta.ChatLogID); chatLogID != "" {
		return strings.Join([]string{"chatlog", roomID, chatLogID}, "\x1f")
	}

	return strings.Join([]string{
		"fb",
		roomID,
		strings.TrimSpace(meta.UserID),
		strings.TrimSpace(meta.ThreadID),
		strconv.Itoa(meta.ThreadScope),
	}, "\x1f")
}
