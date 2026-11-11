package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/stock"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func TestStockCommandSendsSingleSummaryImageToRoot(t *testing.T) {
	images := [][]byte{[]byte("summary")}
	cards := &stockCardGeneratorStub{images: images}
	imageReplies := &statusImageReplier{}
	textReplies := &stubReplier{}
	service := newStockTestService(t, textReplies, imageReplies, cards)

	service.HandleIncoming(t.Context(), stockTestMessage("!주식 삼성전자"))

	assert.Equal(t, []string{"삼성전자"}, cards.queries)
	assert.Equal(t, 1, imageReplies.batchCalls)
	require.Len(t, imageReplies.commands, 1)
	assert.Empty(t, textReplies.commands)

	command := imageReplies.commands[0]
	assert.True(t, bytes.Equal(images[0], command.ImageData))
	assert.Equal(t, "image/png", command.MIMEType)
	assert.Equal(t, captureTestRoomID, command.RoomID)
	assert.Empty(t, command.ThreadID)
	assert.NotEmpty(t, command.ClientRequestID)
}

func TestStockCommandRejectsUnexpectedImageCounts(t *testing.T) {
	for _, images := range [][][]byte{nil, {[]byte("summary"), []byte("price"), []byte("indicators")}} {
		cards := &stockCardGeneratorStub{images: images}
		imageReplies := &statusImageReplier{}
		textReplies := &stubReplier{}
		service := newStockTestService(t, textReplies, imageReplies, cards)

		service.HandleIncoming(t.Context(), stockTestMessage("!주식 삼성전자"))

		assert.Zero(t, imageReplies.batchCalls)
		assert.Empty(t, imageReplies.commands)
		require.Len(t, textReplies.commands, 1)
		assert.Contains(t, textReplies.commands[0].Message, "조회하지 못했습니다")
	}
}

func TestRunStockCommandReturnsDeliveryFailure(t *testing.T) {
	t.Parallel()

	cards := &stockCardGeneratorStub{images: [][]byte{[]byte("summary")}}
	imageReplies := &statusImageReplier{failAt: 1, err: errors.New("send failed")}
	service := newStockTestService(t, &stubReplier{}, imageReplies, cards)

	err := service.runStockCommand(t.Context(), &types.MessageContext{
		RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "stock-message-1",
	}, "삼성전자")
	require.ErrorContains(t, err, "send ordered stock cards")
	require.ErrorIs(t, err, errStockImageDeliveryUnknown)
}

func TestRunStockCommandReturnsFailureWhenErrorReplyCannotBeSent(t *testing.T) {
	t.Parallel()

	service := newStockTestService(t, &stubReplier{err: errors.New("send failed")}, &statusImageReplier{}, &stockCardGeneratorStub{
		err: stock.ErrStockNotFound,
	})

	err := service.runStockCommand(t.Context(), &types.MessageContext{RoomID: captureTestRoomID}, "없는종목")
	require.ErrorContains(t, err, "send stock generation failure reply")
}

func TestStockCommandBuildFailureSendsNoImages(t *testing.T) {
	cards := &stockCardGeneratorStub{err: stock.ErrStockNotFound}
	imageReplies := &statusImageReplier{}
	textReplies := &stubReplier{}
	service := newStockTestService(t, textReplies, imageReplies, cards)

	service.HandleIncoming(t.Context(), stockTestMessage("!주식 없는종목"))

	assert.Zero(t, imageReplies.batchCalls)
	assert.Empty(t, imageReplies.commands)
	require.Len(t, textReplies.commands, 1)
	assert.Equal(t, "일치하는 종목명이나 심볼을 찾지 못했습니다.", textReplies.commands[0].Message)
	assert.Empty(t, textReplies.commands[0].ThreadID)
}

func TestStockCommandDoesNotFallBackToSeparateImageSends(t *testing.T) {
	cards := &stockCardGeneratorStub{images: [][]byte{[]byte("summary")}}
	imageReplies := &singleStatusImageReplier{}
	textReplies := &stubReplier{}
	service := newStockTestService(t, textReplies, imageReplies, cards)

	service.HandleIncoming(t.Context(), stockTestMessage("!주식 IREN"))

	assert.Empty(t, imageReplies.commands)
	require.Len(t, textReplies.commands, 1)
	assert.Equal(t, "주식 정보를 조회하지 못했습니다. 잠시 후 다시 시도해주세요.", textReplies.commands[0].Message)
}

func TestStockCommandUsageAndDisabledMessages(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		input   string
		cards   StockCardGenerator
		message string
	}{
		{name: "usage", input: "!주식", cards: &stockCardGeneratorStub{}, message: "사용법: !주식"},
		{name: "invalid query", input: "!주식 " + strings.Repeat("A", 33), cards: &stockCardGeneratorStub{}, message: "너무 깁니다"},
		{name: "disabled", input: "!주식 삼성전자", message: "주식 조회 기능이 비활성화되어 있습니다."},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			textReplies := &stubReplier{}
			service := newStockTestService(t, textReplies, &statusImageReplier{}, test.cards)
			service.HandleIncoming(t.Context(), stockTestMessage(test.input))
			require.Len(t, textReplies.commands, 1)
			assert.Contains(t, textReplies.commands[0].Message, test.message)
			assert.Empty(t, textReplies.commands[0].ThreadID)
		})
	}
}

func TestStockCommandMapsBoundedDomainAndProviderErrors(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		err     error
		message string
	}{
		{
			name: "ambiguous",
			err: fmt.Errorf("resolve: %w", &stock.AmbiguousError{Candidates: []stock.Resolution{
				{Symbol: "AAA", Name: "후보 하나", Market: tossinvest.MarketNASDAQ},
				{Symbol: "BBB", Name: "후보 둘", Market: tossinvest.MarketNYSE},
			}}),
			message: "후보 하나 · AAA (NASDAQ)\n후보 둘 · BBB (NYSE)",
		},
		{name: "insufficient", err: fmt.Errorf("snapshot: %w", stock.ErrInsufficientData), message: "거래 이력이 부족"},
		{
			name:    "forbidden",
			err:     &stock.ProviderError{Category: stock.ErrProviderAccessBlocked, Class: "ip_forbidden", Err: &tossinvest.APIError{Kind: tossinvest.ErrorForbidden}},
			message: "등록된 서버 IP가 아니어서",
		},
		{
			name:    "rate limited",
			err:     &stock.ProviderError{Category: stock.ErrProviderRateLimited, Class: "rate_limited", Err: &tossinvest.APIError{Kind: tossinvest.ErrorRateLimited}},
			message: "호출 한도를 초과",
		},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			textReplies := &stubReplier{}
			service := newStockTestService(t, textReplies, &statusImageReplier{}, &stockCardGeneratorStub{err: test.err})
			service.HandleIncoming(t.Context(), stockTestMessage("!주식 삼성전자"))
			require.Len(t, textReplies.commands, 1)
			assert.Contains(t, textReplies.commands[0].Message, test.message)
		})
	}
}

func TestFormatStockCandidatesIsBounded(t *testing.T) {
	t.Parallel()

	candidates := make([]stock.Resolution, 7)
	for index := range candidates {
		candidates[index].Symbol = string(rune('A' + index))
	}

	formatted := formatStockCandidates(candidates)
	assert.Equal(t, 5, strings.Count(formatted, "("))
	assert.NotContains(t, formatted, "F")
}

type stockCardGeneratorStub struct {
	images  [][]byte
	err     error
	queries []string
}

func (s *stockCardGeneratorStub) Generate(_ context.Context, query string) ([][]byte, error) {
	s.queries = append(s.queries, query)
	if s.err != nil {
		return nil, s.err
	}

	return s.images, nil
}

func newStockTestService(
	t *testing.T,
	textReplies *stubReplier,
	imageReplies interface {
		SendImageReply(context.Context, types.ImageReplyCommand) error
	},
	cards StockCardGenerator,
) *Service {
	t.Helper()

	service := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, textReplies, allowGuard{}, nil, Options{
		ImageReplier: imageReplies,
		StockCards:   cards,
	})
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	require.NoError(t, err)

	service.messages = messages

	return service
}

func stockTestMessage(text string) *types.IncomingMessage {
	return &types.IncomingMessage{
		Text: text, RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2, ChatLogID: "stock-log-1", CanonicalMessageID: "stock-message-1",
	}
}

func TestStockCommandInboxOutcomeAfterImageSendStarts(t *testing.T) {
	for _, tt := range []struct {
		name       string
		replier    *statusImageReplier
		jobOutcome workerpool.JobOutcome
	}{
		// 이미지 전송 오류는 카드 도착 여부를 확정하지 못한다.
		{name: "delivery error", replier: &statusImageReplier{failAt: 1, err: errors.New("send failed")}, jobOutcome: workerpool.JobOutcomeSuccess},
		// 전송을 시작한 뒤 timeout되면 생성 실패 안내 없이 결과 불명으로 끝난다.
		{name: "timeout after send", replier: &statusImageReplier{}, jobOutcome: workerpool.JobOutcomeTimeout},
	} {
		t.Run(tt.name, func(t *testing.T) {
			textReplies := &stubReplier{}
			service := newStockTestService(t, textReplies, tt.replier, &stockCardGeneratorStub{images: [][]byte{[]byte("summary")}})
			t.Cleanup(func() {
				if err := service.Close(); err != nil {
					t.Errorf("close service: %v", err)
				}
			})

			queue := &timeoutContractQueue{jobs: make(chan workerpool.JobSpec, 1)}

			service.commandPool = queue

			item := webhookinbox.Item{
				ID: 1, MessageID: "message:stock-" + tt.name, Attempts: 1, CreatedAt: time.Now(),
				Message: webhook.Message{Msg: "!주식 삼성전자", Room: "1", JSON: &webhook.MessageJSON{UserID: "123"}},
			}
			store := newWebhookInboxStoreStub(item)
			runtime := newIrisIdentityTestRuntime(t, service, store)
			t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

			job := queue.nextJob(t)
			job.Run(context.WithoutCancel(job.Context))
			job.Finalize(t.Context(), tt.jobOutcome)

			require.Equal(t, "retry:"+string(webhookinbox.JobOutcomeUnknown), store.awaitOutcome(t))
			require.Equal(t, 1, tt.replier.batchCalls)
			require.Empty(t, textReplies.commands, "result-unknown stock delivery must not send a failure notice")
		})
	}
}
