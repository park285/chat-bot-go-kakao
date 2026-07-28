package profile

import (
	"reflect"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const profileTestRoomID = "room-1"

func TestSendProfileImageUsesProviderURLOnly(t *testing.T) {
	t.Parallel()

	thumbnailURL := "https://chat.kakaocdn.net/profile_resource/hash/f.jpg?type=thumb&opt=C110x110"
	rt := &stubReplyRuntime{
		downloadDataByURL: map[string][]byte{
			thumbnailURL: []byte("thumbnail-profile-image"),
		},
	}
	ctrl := Controller{Deps: Deps{Runtime: rt}}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &types.MessageContext{RoomID: profileTestRoomID}, "target-1", thumbnailURL, 1, 1)
	if !ok {
		t.Fatal("sendProfileImage() = false, want true")
	}

	if !reflect.DeepEqual(rt.downloadedURLs, []string{thumbnailURL}) {
		t.Fatalf("downloadedURLs = %#v, want provider URL only (no de-thumbnailed original)", rt.downloadedURLs)
	}

	if got := string(rt.sentImages[0]); got != "thumbnail-profile-image" {
		t.Fatalf("sent image data = %q, want thumbnail-profile-image", got)
	}
}

func TestCB99ProfileImageDoesNotLeakCDNOriginal_fea6685b(t *testing.T) {
	t.Parallel()

	thumbnailURL := "https://open.kakaocdn.net/dn/profile/btsX/example.gif?type=thumb&opt=C200x200"

	candidates := profileImageDownloadCandidates(thumbnailURL)

	if !reflect.DeepEqual(candidates, []string{thumbnailURL}) {
		t.Fatalf("candidates = %#v, want provider-supplied thumbnail URL only", candidates)
	}

	for _, candidate := range candidates {
		if !strings.Contains(candidate, "type=thumb") {
			t.Fatalf("candidate %q dropped CDN query; de-thumbnailed original leaks full-resolution profile media", candidate)
		}
	}
}

func TestSendProfileImagePreservesThreadReplyContext(t *testing.T) {
	t.Parallel()

	rt := &stubReplyRuntime{}
	ctrl := Controller{Deps: Deps{Runtime: rt}}
	meta := &types.MessageContext{RoomID: profileTestRoomID, ThreadID: "thread-1", ThreadScope: 2}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), meta, "target-1", "https://example.com/profile.jpg", 1, 1)
	if !ok {
		t.Fatal("sendProfileImage() = false, want true")
	}

	if len(rt.sentImageCommands) != 1 {
		t.Fatalf("sentImageCommands = %d, want 1", len(rt.sentImageCommands))
	}

	cmd := rt.sentImageCommands[0]
	if cmd.RoomID != profileTestRoomID || cmd.ThreadID != "thread-1" || cmd.ThreadScope != 2 {
		t.Fatalf("sent image reply context = (%q, %q, %d), want room/thread/scope", cmd.RoomID, cmd.ThreadID, cmd.ThreadScope)
	}
}

func TestSendProfileImagePreservesDownloadedMIMEType(t *testing.T) {
	t.Parallel()

	profileURL := "https://p.kakaocdn.net/profile.mp4"
	rt := &stubReplyRuntime{
		downloadDataByURL: map[string][]byte{
			profileURL: []byte("mp4-profile-media"),
		},
		downloadMIMEByURL: map[string]string{
			profileURL: contentTypeVideoMP4,
		},
	}
	ctrl := Controller{Deps: Deps{Runtime: rt}}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &types.MessageContext{RoomID: profileTestRoomID}, "target-1", profileURL, 1, 1)
	if !ok {
		t.Fatal("sendProfileImage() = false, want true")
	}

	if len(rt.sentImageCommands) != 1 {
		t.Fatalf("sentImageCommands = %d, want 1", len(rt.sentImageCommands))
	}

	if got := rt.sentImageCommands[0].MIMEType; got != contentTypeVideoMP4 {
		t.Fatalf("sent image MIMEType = %q, want video/mp4", got)
	}
}

func TestSendProfileImageRejectsNilDownloadResult(t *testing.T) {
	t.Parallel()

	profileURL := "https://example.com/profile.jpg"
	rt := &stubReplyRuntime{downloadNilByURL: map[string]bool{profileURL: true}}
	ctrl := Controller{Deps: Deps{Runtime: rt}}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &types.MessageContext{RoomID: profileTestRoomID}, "target-1", profileURL, 1, 1)
	if ok {
		t.Fatal("sendProfileImage() = true, want false for nil download result")
	}

	if len(rt.sentImageCommands) != 0 {
		t.Fatalf("sentImageCommands = %d, want 0", len(rt.sentImageCommands))
	}
}
