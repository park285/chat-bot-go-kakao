package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestTruncatedCanonicalImageListKeepsUsableEntries(t *testing.T) {
	t.Parallel()

	const attachment = `{"src_type":"71","src_message":"일부 검색 결과","src_images":[{"url":"https://search1.kakaocdn.net/usable-thumbnail.jpg"}],"src_images_truncated":true}`

	got := parseReferencedReplyContext(&types.IncomingMessage{
		Type:       image.ReplyMessageType,
		Attachment: attachment,
	})

	if !got.Truncated || len(got.ImageURLs) != 1 || got.ImageURLs[0] != "https://search1.kakaocdn.net/usable-thumbnail.jpg" {
		t.Fatalf("truncated reference context = %#v, want one usable canonical image", got)
	}
}

func TestServiceGroundsUsableImageFromTruncatedCanonicalList(t *testing.T) {
	const attachment = `{"src_type":"71","src_message":"일부 검색 결과","src_images":[{"url":"https://search1.kakaocdn.net/usable-thumbnail.jpg"}],"src_images_truncated":true}`

	assertCanonicalReferenceGrounding(
		t,
		attachment,
		"source-search",
		"[답장한 원문]\n일부 검색 결과\n\n[답장 이미지: 1개]\n\n[현재 질문]\n동일조건으로 비교",
		[]string{"https://search1.kakaocdn.net/usable-thumbnail.jpg"},
		false,
	)
}
