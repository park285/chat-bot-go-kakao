package bot

import (
	"bytes"
	"context"
	"fmt"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type recordingFileReplier struct {
	fileCommands     []types.FileReplyCommand
	filePathCommands []types.FilePathReplyCommand
	fileErr          error
	filePathErr      error
}

func (r *recordingFileReplier) SendFileReply(_ context.Context, command types.FileReplyCommand) error {
	r.fileCommands = append(r.fileCommands, command)
	return r.fileErr
}

func (r *recordingFileReplier) SendFilePathReply(_ context.Context, command types.FilePathReplyCommand) error {
	r.filePathCommands = append(r.filePathCommands, command)
	return r.filePathErr
}

func TestSendFileReplyRejectsMissingCapability(t *testing.T) {
	t.Parallel()

	service := &Service{serviceCoreDeps: &serviceCoreDeps{irisClient: &replyOnlyStub{}}}
	err := SendFileReply(t.Context(), service, types.FileReplyCommand{})

	require.ErrorIs(t, err, ErrFileReplyUnavailable)
}

func TestSendFileReplyForwardsToOptionalCapability(t *testing.T) {
	t.Parallel()

	replier := &recordingFileReplier{}
	service := &Service{serviceCoreDeps: &serviceCoreDeps{irisClient: replier}}
	payload := []byte("payload")
	command := types.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "report.pdf",
		ContentType:     "application/pdf",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:service-1",
		ThreadID:        "42",
		ThreadScope:     2,
	}

	require.NoError(t, SendFileReply(t.Context(), service, command))
	require.Len(t, replier.fileCommands, 1)
	assert.Equal(t, command, replier.fileCommands[0])
}

func TestSendFilePathReplyForwardsAndWrapsErrors(t *testing.T) {
	t.Parallel()

	replier := &recordingFileReplier{filePathErr: assert.AnError}
	service := &Service{serviceCoreDeps: &serviceCoreDeps{irisClient: replier}}
	command := types.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            "/tmp/report.pdf",
		ContentType:     "application/pdf",
		ClientRequestID: "chatbotgo:file:path-service-1",
	}

	err := SendFilePathReply(t.Context(), service, command)

	require.ErrorIs(t, err, assert.AnError)
	require.Len(t, replier.filePathCommands, 1)
	assert.Equal(t, command, replier.filePathCommands[0])
}

func TestSendFileReplyRejectsNilService(t *testing.T) {
	t.Parallel()

	var service *Service

	err := SendFileReply(t.Context(), service, types.FileReplyCommand{})

	require.ErrorIs(t, err, ErrFileReplyUnavailable)
}

type replyOnlyStub struct{}

func (*replyOnlyStub) SendReply(context.Context, types.ReplyCommand) error {
	return nil
}

func (*recordingFileReplier) SendReply(context.Context, types.ReplyCommand) error {
	return nil
}

var (
	_ replier     = (*replyOnlyStub)(nil)
	_ replier     = (*recordingFileReplier)(nil)
	_ fileReplier = (*recordingFileReplier)(nil)
)

func (s *replyOnlyStub) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := s.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}

func (r *recordingFileReplier) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := r.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
