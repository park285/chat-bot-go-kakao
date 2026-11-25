package irisreply

import (
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"strconv"
	"strings"

	"github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/shared-go/core/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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

func AnswerClientRequestID(meta *types.MessageContext) string {
	return ClientRequestID(meta, "answer", 0)
}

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

func ContentReplyIdentity(meta *types.MessageContext) string {
	canonicalMessageID := strings.TrimSpace(meta.CanonicalMessageID)
	if canonicalMessageID == "" {
		return ""
	}

	return "canonical\x1f" + canonicalMessageID
}
