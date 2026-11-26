package bot

import (
	"bytes"
	"context"
	"path/filepath"
	"strings"

	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func sendStagedArtifactConfirmed(
	ctx context.Context,
	s *Service,
	meta *types.MessageContext,
	staged usage.StagedReply,
) (botanswer.DeliveryOutcome, bool) {
	companion := staged

	companion.Artifact = nil
	companion.ClientRequestID = irisreply.ClientRequestID(&types.MessageContext{
		CanonicalMessageID: staged.CanonicalMessageID,
	}, "artifact-summary", 0)

	hasCompanion := strings.TrimSpace(staged.ReplyText) != ""

	if hasCompanion && companion.ClientRequestID == "" {
		s.metrics.ObserveBotReplyFailure()

		return botanswer.DeliveryUnknown, false
	}

	fileName, contentType := kakaoDeliverableFile(staged.Artifact.FileName, staged.Artifact.ContentType)
	command := types.FileReplyCommand{
		RoomID: staged.RoomID, FileName: fileName, ContentType: contentType,
		ByteLength: int64(len(staged.Artifact.Content)), ReaderAt: bytes.NewReader(staged.Artifact.Content),
		ClientRequestID: staged.ClientRequestID, ThreadID: staged.ThreadID,
	}
	outcome, err := s.irisClient.SendFileReplyConfirmed(ctx, command)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate

	if err != nil || !confirmed {
		s.metrics.ObserveBotReplyFailure()
		s.metrics.ObserveBotArtifactReply(string(staged.Artifact.Format), artifactDeliveryStatus(outcome, err))

		if hasCompanion {
			sendStagedAnswerConfirmed(ctx, s, meta, companion, false)
		}

		return mapDeliveryOutcome(outcome), false
	}

	s.metrics.ObserveBotArtifactReply(string(staged.Artifact.Format), artifactDeliveryStatus(outcome, err))

	if !hasCompanion {
		s.metrics.ObserveBotAnswerReply()

		return mapDeliveryOutcome(outcome), true
	}

	textOutcome, delivered := sendStagedAnswerConfirmed(ctx, s, meta, companion, false)
	if !delivered {
		return textOutcome, false
	}

	if outcome == irisreply.DeliveryFresh || textOutcome == botanswer.DeliveryFresh {
		return botanswer.DeliveryFresh, true
	}

	return botanswer.DeliveryDuplicate, true
}

type artifactReplyMetrics interface {
	ObserveBotArtifactReply(format, status string)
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

const kakaoPlainTextContentType = "text/plain"

var kakaoRejectedFileExtensions = map[string]struct{}{".py": {}, ".sh": {}, ".js": {}}

func kakaoDeliverableFile(fileName, contentType string) (string, string) {
	if _, rejected := kakaoRejectedFileExtensions[strings.ToLower(filepath.Ext(fileName))]; rejected {
		return fileName + ".txt", kakaoPlainTextContentType
	}

	return fileName, contentType
}
