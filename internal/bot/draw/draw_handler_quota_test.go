//nolint:nilnil // quota test double은 production 계약(QuotaExceeded 상세와 error를 함께 반환)을 파일 전반에서 그대로 재현한다.
package draw

import (
	"context"
	"errors"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestHandleDrawImage_QuotaExceeded(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}))

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls, "imageCreator must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleIncomingImageDrawEdit_QuotaExceededDoesNotSendAccepted(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("inline-upload", "image/jpeg"), withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}))

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &MessageMeta{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2,
	}, "https://example.test/image.jpg", "더 선명하게", true)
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

	h.handleDraw(t, "cat", &MessageMeta{RoomID: "room-exempt", UserID: testUserID})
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

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: "243338321"})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls, "imageCreator must be called for exempt users")
	require.Len(t, h.replier.snapshot(), 1, "image must be sent")
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaSuccess_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls)
	require.Len(t, h.replier.snapshot(), 1, "image must be sent")
	assert.Equal(t, []string{testDrawAccepted, "quota_remaining"}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaGenerationFailed_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))

	h.creator.err = errors.New("gen failed")

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "draw_failed", "quota_remaining"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_QuotaImageSendFailed_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))

	h.replier.err = errors.New("send failed")

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "image_send_failed", "quota_remaining"}, h.replySnapshot())
}

func TestHandleDrawImage_QuotaNoImage_ShowsRemaining(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return 2, nil, false, nil
	}))

	h.creator.result = &DrawImageResult{Text: "text only"}

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "draw_no_image", "quota_remaining"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_QuotaNil_NoQuotaLogic(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_QuotaBackendUnavailable_StrictMode(t *testing.T) {
	h := newDrawHandlerHarness(t, withQuota(func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, true, errors.New("unavailable")
	}))

	h.handleDraw(t, "cat", &MessageMeta{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, []string{"quota_unavailable"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func withQuota(reserve func(context.Context, string) (int, *QuotaExceeded, bool, error)) func(*drawHandlerHarness) {
	return func(h *drawHandlerHarness) {
		h.reserveQuota = reserve
	}
}
