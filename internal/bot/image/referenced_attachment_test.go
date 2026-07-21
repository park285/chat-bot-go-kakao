package image

import "testing"

func TestResolveReferencedImage(t *testing.T) {
	t.Parallel()

	for _, tt := range referencedImageResolutionCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := ResolveReferencedImage(tt.msgType, tt.attachment, tt.threadID, tt.threadScope)
			if got.Status != tt.wantStatus {
				t.Errorf("ResolveReferencedImage() status = %d, want %d", got.Status, tt.wantStatus)
			}

			if got.URL != tt.wantURL {
				t.Error("ResolveReferencedImage() URL did not match the redacted fixture")
			}
		})
	}
}

func referencedImageResolutionCases() []struct {
	name        string
	msgType     string
	attachment  string
	threadID    string
	threadScope int
	wantStatus  ReferencedImageStatus
	wantURL     string
} {
	return []struct {
		name        string
		msgType     string
		attachment  string
		threadID    string
		threadScope int
		wantStatus  ReferencedImageStatus
		wantURL     string
	}{
		{
			name:       "direct image message is not applicable",
			msgType:    ImageMessageType,
			attachment: `{"url":"https://dn-m.talk.kakao.com/image.jpg"}`,
			wantStatus: ReferencedImageNotApplicable,
		},
		{
			name:       "explicit reply source attachment string is resolved",
			msgType:    ReplyMessageType,
			attachment: `{"src_type":2,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			wantStatus: ReferencedImageExplicitReplyResolved,
			wantURL:    "https://dn-m.talk.kakao.com/source.jpg",
		},
		{
			name:       "explicit reply nested source attachment is resolved",
			msgType:    ReplyMessageType,
			attachment: `{"source":{"type":"photo","attachment":{"url":"https://talk.kakaocdn.net/source.png"}}}`,
			wantStatus: ReferencedImageExplicitReplyResolved,
			wantURL:    "https://talk.kakaocdn.net/source.png",
		},
		{
			name:        "thread source attachment is distinguished from explicit reply",
			msgType:     "1",
			threadID:    "source-chat-log-1",
			threadScope: 3,
			attachment:  `{"src_type":"2","src_logId":"source-chat-log-1","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			wantStatus:  ReferencedImageThreadResolved,
			wantURL:     "https://dn-m.talk.kakao.com/source.jpg",
		},
		{
			name:        "thread source attachment without thread scope is not applicable",
			msgType:     "1",
			threadID:    "source-chat-log-1",
			threadScope: 1,
			attachment:  `{"src_type":"2","src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			wantStatus:  ReferencedImageNotApplicable,
		},
		{
			name:       "explicit reply plain url without image marker is unavailable",
			msgType:    ReplyMessageType,
			attachment: `{"url":"https://dn-m.talk.kakao.com/not-marked.jpg"}`,
			wantStatus: ReferencedImageExplicitReplyUnavailable,
		},
		{
			name:       "explicit reply source non-image type is unavailable",
			msgType:    ReplyMessageType,
			attachment: `{"src_type":1,"src_attachment":"{\"url\":\"https://dn-m.talk.kakao.com/source.jpg\"}"}`,
			wantStatus: ReferencedImageExplicitReplyUnavailable,
		},
		{
			name:       "explicit reply invalid json is unavailable",
			msgType:    ReplyMessageType,
			attachment: "not-json",
			wantStatus: ReferencedImageExplicitReplyUnavailable,
		},
		{
			name:       "explicit reply empty attachment is unavailable",
			msgType:    ReplyMessageType,
			wantStatus: ReferencedImageExplicitReplyUnavailable,
		},
		{
			name:        "ordinary thread without source is not applicable",
			msgType:     "1",
			threadID:    "source-chat-log-1",
			threadScope: 3,
			wantStatus:  ReferencedImageNotApplicable,
		},
	}
}
