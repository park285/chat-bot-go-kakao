package bot

import (
	"bytes"
	"context"
	"crypto/sha256"
	"encoding/hex"
	"strconv"
	"strings"

	"github.com/park285/shared-go/v2/pkg/reflectutil"
	stringutil "github.com/park285/shared-go/v2/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func sendStagedArtifactConfirmed(
	ctx context.Context,
	s *Service,
	staged contracts.StagedReply,
) (contracts.DeliveryOutcome, bool) {
	sender, ok := s.irisClient.(interface {
		SendFileReplyConfirmed(context.Context, types.FileReplyCommand) (irisreply.DeliveryOutcome, error)
	})
	if !ok || reflectutil.IsNil(sender) {
		s.metrics.ObserveBotReplyFailure()
		observeArtifactReply(s.metrics, staged.Artifact.Format, "unavailable")

		return contracts.DeliveryUnknown, false
	}

	command := types.FileReplyCommand{
		RoomID: staged.RoomID, FileName: staged.Artifact.FileName, ContentType: staged.Artifact.ContentType,
		ByteLength: int64(len(staged.Artifact.Content)), ReaderAt: bytes.NewReader(staged.Artifact.Content),
		ClientRequestID: staged.ClientRequestID, ThreadID: staged.ThreadID, ThreadScope: staged.ThreadScope,
	}
	outcome, err := sender.SendFileReplyConfirmed(replyContext(ctx), command)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate

	if err == nil && confirmed {
		s.metrics.ObserveBotAnswerReply()
	} else {
		s.metrics.ObserveBotReplyFailure()
	}

	observeArtifactReply(s.metrics, staged.Artifact.Format, artifactDeliveryStatus(outcome, err))

	return mapDeliveryOutcome(outcome), err == nil
}

type artifactReplyMetrics interface {
	ObserveBotArtifactReply(format, status string)
}

func observeArtifactReply(metrics botMetrics, format artifact.Format, status string) {
	if observer, ok := metrics.(artifactReplyMetrics); ok {
		observer.ObserveBotArtifactReply(string(format), status)
	}
}

func artifactDeliveryStatus(outcome irisreply.DeliveryOutcome, err error) string {
	if err != nil {
		return "error"
	}

	switch outcome {
	case irisreply.DeliveryFresh:
		return "fresh"
	case irisreply.DeliveryDuplicate:
		return "duplicate"
	case irisreply.DeliveryConflict:
		return "conflict"
	case irisreply.DeliveryUnknown:
		return "unknown"
	}

	return "unknown"
}

func generatedArtifactClientRequestID(meta *types.MessageContext, prepared *artifact.Prepared) string {
	if meta == nil || prepared == nil {
		return ""
	}

	seed := replyDedupSeed(meta)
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

// 이미지/파일의 기존 content-bound identity와 저장된 재전송 계약을 보존한다.
func replyDedupSeed(meta *types.MessageContext) string {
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
