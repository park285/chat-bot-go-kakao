package bot

import (
	"bytes"
	"context"
	"strings"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func sendStagedArtifactConfirmed(
	ctx context.Context,
	s *Service,
	meta *types.MessageContext,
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

	companion := staged

	companion.Artifact = nil
	companion.ClientRequestID = irisreply.ClientRequestID(&types.MessageContext{
		CanonicalMessageID: staged.CanonicalMessageID,
	}, "artifact-summary", 0)

	hasCompanion := strings.TrimSpace(staged.ReplyText) != ""

	if hasCompanion && (companion.ClientRequestID == "" || reflectutil.IsNil(s.markdownReplier)) {
		s.metrics.ObserveBotReplyFailure()

		return contracts.DeliveryUnknown, false
	}

	command := types.FileReplyCommand{
		RoomID: staged.RoomID, FileName: staged.Artifact.FileName, ContentType: staged.Artifact.ContentType,
		ByteLength: int64(len(staged.Artifact.Content)), ReaderAt: bytes.NewReader(staged.Artifact.Content),
		ClientRequestID: staged.ClientRequestID, ThreadID: staged.ThreadID, ThreadScope: staged.ThreadScope,
	}
	outcome, err := sender.SendFileReplyConfirmed(ctx, command)
	confirmed := outcome == irisreply.DeliveryFresh || outcome == irisreply.DeliveryDuplicate

	if err != nil || !confirmed {
		s.metrics.ObserveBotReplyFailure()
		observeArtifactReply(s.metrics, staged.Artifact.Format, artifactDeliveryStatus(outcome, err))

		return mapDeliveryOutcome(outcome), false
	}

	observeArtifactReply(s.metrics, staged.Artifact.Format, artifactDeliveryStatus(outcome, err))

	if !hasCompanion {
		s.metrics.ObserveBotAnswerReply()

		return mapDeliveryOutcome(outcome), true
	}

	textOutcome, delivered := sendStagedAnswerConfirmed(ctx, s, meta, companion, false)
	if !delivered {
		return textOutcome, false
	}

	if outcome == irisreply.DeliveryFresh || textOutcome == contracts.DeliveryFresh {
		return contracts.DeliveryFresh, true
	}

	return contracts.DeliveryDuplicate, true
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
