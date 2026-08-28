package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTruncatedCanonicalImageListRejectsPartialEntries(t *testing.T) {
	t.Parallel()

	const attachment = `{"src_type":"71","src_message":"일부 검색 결과","src_images":[{"url":"https://search1.kakaocdn.net/usable-thumbnail.jpg"}],"src_images_truncated":true}`

	got := parseReferencedReplyContext(&types.IncomingMessage{
		Type:       image.ReplyMessageType,
		Attachment: attachment,
	})

	if !got.Truncated || len(got.ImageURLs) != 0 {
		t.Fatalf("truncated reference context = %#v, want no partial canonical images", got)
	}
}
