package profile

import (
	"errors"
	"reflect"
	"testing"
)

const profileTestRoomID = "room-1"

func TestSendProfileImagePrefersOriginalKakaoProfileResource(t *testing.T) {
	t.Parallel()

	thumbnailURL := "https://chat.kakaocdn.net/profile_resource/hash/f.jpg?type=thumb&opt=C110x110"
	originalURL := "https://chat.kakaocdn.net/profile_resource/hash/f.jpg"
	rt := &stubReplyRuntime{
		downloadDataByURL: map[string][]byte{
			originalURL: []byte("original-profile-image"),
		},
	}
	ctrl := Controller{Deps: Deps{Runtime: rt}}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &messageContext{RoomID: profileTestRoomID}, "target-1", thumbnailURL, 1, 1)
	if !ok {
		t.Fatal("sendProfileImage() = false, want true")
	}

	if !reflect.DeepEqual(rt.downloadedURLs, []string{originalURL}) {
		t.Fatalf("downloadedURLs = %#v, want original URL first only", rt.downloadedURLs)
	}

	if got := string(rt.sentImages[0]); got != "original-profile-image" {
		t.Fatalf("sent image data = %q, want original-profile-image", got)
	}
}

func TestSendProfileImageFallsBackToThumbnailWhenOriginalDownloadFails(t *testing.T) {
	t.Parallel()

	thumbnailURL := "https://chat.kakaocdn.net/profile_resource/hash/f.jpg?type=thumb&opt=C110x110"
	originalURL := "https://chat.kakaocdn.net/profile_resource/hash/f.jpg"
	rt := &stubReplyRuntime{
		downloadErrs: map[string]error{
			originalURL: errors.New("original unavailable"),
		},
		downloadDataByURL: map[string][]byte{
			thumbnailURL: []byte("thumbnail-profile-image"),
		},
	}
	ctrl := Controller{Deps: Deps{Runtime: rt}}

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &messageContext{RoomID: profileTestRoomID}, "target-1", thumbnailURL, 1, 1)
	if !ok {
		t.Fatal("sendProfileImage() = false, want true")
	}

	if !reflect.DeepEqual(rt.downloadedURLs, []string{originalURL, thumbnailURL}) {
		t.Fatalf("downloadedURLs = %#v, want original then thumbnail fallback", rt.downloadedURLs)
	}

	if got := string(rt.sentImages[0]); got != "thumbnail-profile-image" {
		t.Fatalf("sent image data = %q, want thumbnail-profile-image", got)
	}
}

func TestProfileImageDownloadCandidatesPreferOriginalForRealNameOpenChatKakaoCDN(t *testing.T) {
	t.Parallel()

	thumbnailURL := "https://open.kakaocdn.net/dn/profile/btsX/example.gif?type=thumb&opt=C200x200"
	originalURL := "https://open.kakaocdn.net/dn/profile/btsX/example.gif"

	candidates := profileImageDownloadCandidates(thumbnailURL)

	if !reflect.DeepEqual(candidates, []string{originalURL, thumbnailURL}) {
		t.Fatalf("candidates = %#v, want original then thumbnail", candidates)
	}
}

func TestSendProfileImagePreservesThreadReplyContext(t *testing.T) {
	t.Parallel()

	rt := &stubReplyRuntime{}
	ctrl := Controller{Deps: Deps{Runtime: rt}}
	meta := &messageContext{RoomID: profileTestRoomID, ThreadID: "thread-1", ThreadScope: 2}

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

	ok := ctrl.sendProfileImage(t.Context(), t.Context(), &messageContext{RoomID: profileTestRoomID}, "target-1", profileURL, 1, 1)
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
