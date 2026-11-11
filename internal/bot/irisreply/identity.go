package irisreply

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strconv"
	"strings"

	"github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ClientRequestID는 canonical message identity·phase·ordinal만으로 ID를 만든다.
// 정본 message ID가 없으면 빈 값을 반환하며 전송 경계가 이를 거절한다.
func ClientRequestID(meta *types.MessageContext, phase string, ordinal int) string {
	if meta == nil {
		return ""
	}

	messageID := strings.TrimSpace(meta.CanonicalMessageID)
	if messageID == "" {
		return ""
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

// DrawImageClientRequestID는 그림 생성 결과 reply ID다. 공백을 잘라낸 canonical message ID를 그대로 seed로 쓰며
// ImageClientRequestID와 hash·seed 형식이 달라 서로 바꿔 쓸 수 없다.
func DrawImageClientRequestID(meta *types.MessageContext, payload string) string {
	if meta == nil {
		return ""
	}

	seed := strings.TrimSpace(meta.CanonicalMessageID)
	if seed == "" {
		return ""
	}

	parts := []string{
		"chatbotgo",
		stringutil.TruncatedHash(seed),
		"image",
		stringutil.TruncatedHash(payload),
	}

	return strings.Join(parts, ":")
}

// ImageClientRequestID는 카드·주식·프로필처럼 내용으로 식별하는 이미지 reply ID이며 ContentReplyIdentity를 seed로 쓴다.
func ImageClientRequestID(meta *types.MessageContext, imageData []byte) string {
	if meta == nil {
		return ""
	}

	seed := ContentReplyIdentity(meta)
	if seed == "" {
		return ""
	}

	sum := sha256.Sum256(imageData)

	return strings.Join([]string{"chatbotgo", stringutil.TruncatedLogHash(seed), "image", stringutil.TruncatedLogHash(hex.EncodeToString(sum[:]))}, ":")
}

// ImageReplyCommand는 내용 기반 ImageClientRequestID와 meta의 발신 스레드로 이미지 reply 명령을 만든다.
// 이미지 바이트는 복사해 호출자 버퍼와 분리한다.
func ImageReplyCommand(meta *types.MessageContext, imageData []byte, mimeType string) types.ImageReplyCommand {
	if meta == nil {
		return types.ImageReplyCommand{ImageData: append([]byte(nil), imageData...), MIMEType: mimeType}
	}

	threadID, _ := meta.OutboundThread()

	return types.ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
		MIMEType:        mimeType,
		ClientRequestID: ImageClientRequestID(meta, imageData),
		ThreadID:        threadID,
	}
}

// BatchClientRequestID는 모든 command가 식별자를 가질 때만 batch 식별자를 만든다. 하나라도 비면 빈 값을
// 돌려 전송 경계에서 거절되게 하며, 식별자가 있는 일부만으로 batch ID를 만들지 않는다.
func BatchClientRequestID(commands []types.ImageReplyCommand) string {
	ids := make([]string, 0, len(commands))

	for _, command := range commands {
		id := strings.TrimSpace(command.ClientRequestID)
		if id == "" {
			return ""
		}

		ids = append(ids, id)
	}

	if len(ids) == 0 {
		return ""
	}

	sum := sha256.Sum256([]byte(strings.Join(ids, "\n")))

	return "batch-" + hex.EncodeToString(sum[:])
}

// ContentReplyIdentity는 이미지·파일 재전송 ID의 canonical seed다.
// 기존 ID와 호환되도록 "canonical" 접두사를 유지한다. 호출자는 nil이 아닌 metadata를 전달하고 결과를 hash한다.
// 정본 message ID가 없으면 빈 값을 반환한다.
func ContentReplyIdentity(meta *types.MessageContext) string {
	canonicalMessageID := strings.TrimSpace(meta.CanonicalMessageID)
	if canonicalMessageID == "" {
		return ""
	}

	return "canonical\x1f" + canonicalMessageID
}
