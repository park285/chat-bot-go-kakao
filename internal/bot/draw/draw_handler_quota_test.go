//nolint:nilnil // quota test double은 production 계약(QuotaExceeded 상세와 error를 함께 반환)을 파일 전반에서 그대로 재현한다.
package draw

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var testQuotaUsedDate = time.Date(2026, time.July, 10, 0, 0, 0, 0, time.FixedZone("KST", 9*60*60))

const testQuotaRemainingTwo = "quota_remaining:2"

type panickingDrawImageCreator struct{}

func (panickingDrawImageCreator) GenerateImage(context.Context, string, string) (*DrawImageResult, error) {
	panic("generation panic")
}

func TestHandleDrawImage_QuotaExceeded(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}))

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls, "imageCreator must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleIncomingImageDrawEdit_QuotaExceededDoesNotSendAccepted(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("inline-upload"), withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}))

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2,
	}, "https://example.test/image.jpg", "더 선명하게")
	h.wait(t)

	assert.Equal(t, 0, h.creator.editCalls, "image editor must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_QuotaExemptRoom_BypassesQuota(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}), func(h *drawHandlerHarness) {
		h.quotaExemptRooms = map[string]bool{"room-exempt": true}
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: "room-exempt", UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls, "imageCreator must be called for exempt rooms")
	require.Len(t, h.replier.snapshot(), 1, "image must be sent")
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaExemptUser_BypassesQuota(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}), func(h *drawHandlerHarness) {
		h.quotaExemptUsers = map[string]bool{"243338321": true}
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: "243338321"})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls, "imageCreator must be called for exempt users")
	require.Len(t, h.replier.snapshot(), 1, "image must be sent")
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaSuccess_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls)
	require.Len(t, h.replier.snapshot(), 1, "image must be sent")
	assert.Equal(t, []string{testDrawAccepted, testQuotaRemainingTwo}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaGenerationFailed_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.creator.err = errors.New("gen failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawUnknown, operations.state)
	assert.Equal(t, 2, operations.operation.Remaining)
	assert.Len(t, h.replySnapshot(), 3, "admission, terminal notice and quota notice")
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 1, h.processingUnknown, "result-unknown draw must leave the inbox row for manual review")
}

func TestHandleDrawImage_FailOpenGenerationFailureDoesNotReleaseQuota(t *testing.T) {
	releaseCalls := 0
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, false, nil
	}), func(h *drawHandlerHarness) {
		h.releaseQuota = func(context.Context, string, QuotaReservation) bool {
			releaseCalls++

			return true
		}
	})

	h.creator.err = errors.New("gen failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, releaseCalls)
}

func TestHandleDrawImage_QuotaImageSendFailed_ShowsRemaining(t *testing.T) {
	releaseCalls := 0
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}), func(h *drawHandlerHarness) {
		h.releaseQuota = func(context.Context, string, QuotaReservation) bool {
			releaseCalls++

			return true
		}
	})
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.replier.err = errors.New("send failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawUnknown, operations.state)
	assert.Equal(t, 2, operations.operation.Remaining)
	assert.Len(t, h.replySnapshot(), 3, "admission, terminal notice and quota notice")
	assert.Equal(t, 0, releaseCalls)
}

func TestHandleDrawImage_QuotaNoImage_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.creator.result = &DrawImageResult{Text: "text only"}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawFailed, operations.state)
	assert.Equal(t, 2, operations.operation.Remaining)
	assert.Len(t, h.replySnapshot(), 3, "admission, terminal notice and quota notice")
	assert.Empty(t, h.replier.snapshot())
	assert.Zero(t, h.processingUnknown, "a known draw failure must not be sent to manual review")
}

func TestHandleDrawImage_QuotaNoImageConsumesReservation(t *testing.T) {
	var released []QuotaReservation

	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}), func(h *drawHandlerHarness) {
		h.releaseQuota = func(_ context.Context, _ string, reservation QuotaReservation) bool {
			released = append(released, reservation)

			return true
		}
	})
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.creator.result = &DrawImageResult{Text: "text only"}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Empty(t, released)
	assert.Equal(t, quota.DrawFailed, operations.state)
	assert.Equal(t, 2, operations.operation.Remaining)
	assert.Equal(t, 1, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_QuotaGenerationPanicConsumesReservation(t *testing.T) {
	var released []QuotaReservation

	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}), func(h *drawHandlerHarness) {
		h.imageCreator = panickingDrawImageCreator{}
		h.releaseQuota = func(_ context.Context, _ string, reservation QuotaReservation) bool {
			released = append(released, reservation)

			return true
		}
	})
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Empty(t, released)
	assert.Equal(t, quota.DrawUnknown, operations.state)
	assert.Equal(t, 2, operations.operation.Remaining)
	assert.Len(t, h.replySnapshot(), 3, "admission, terminal notice and quota notice")
}

func TestHandleDrawImage_QuotaNil_NoQuotaLogic(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_QuotaBackendUnavailable_StrictMode(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, true, errors.New("unavailable")
	}))

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, []string{"quota_unavailable"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func withQuota(reserve func(context.Context, string) (int, *QuotaExceeded, bool, error)) func(*drawHandlerHarness) {
	return func(h *drawHandlerHarness) {
		h.reserveQuota = func(ctx context.Context, userID string) (QuotaReservation, *QuotaExceeded, bool, error) {
			remaining, exceeded, unavailable, err := reserve(ctx, userID)
			if err != nil {
				err = fmt.Errorf("reserve test quota: %w", err)
			}

			return QuotaReservation{Remaining: remaining, UsedDate: testQuotaUsedDate}, exceeded, unavailable, err
		}
	}
}
