package mentioninbox

import "testing"

func TestBuildMessageLinkEncodesFixedKakaoDeepLink(t *testing.T) {
	got, err := BuildMessageLink("18398338829933617", "3885416235981082626")
	if err != nil {
		t.Fatalf("BuildMessageLink() error = %v", err)
	}

	want := "https://redirect.zugu.io?url=kakaotalk%3A%2F%2Fchats%3Fchat_id%3D18398338829933617%26message_id%3D3885416235981082626"
	if got != want {
		t.Fatalf("BuildMessageLink() = %q, want %q", got, want)
	}
}

func TestBuildMessageLinkRejectsNonNumericOrNonPositiveIdentifiers(t *testing.T) {
	for _, test := range []struct {
		name      string
		roomID    string
		messageID string
	}{
		{name: "scheme injection", roomID: "1&url=https://example.com", messageID: "2"},
		{name: "zero room", roomID: "0", messageID: "2"},
		{name: "negative message", roomID: "1", messageID: "-2"},
		{name: "overflow", roomID: "9223372036854775808", messageID: "2"},
	} {
		t.Run(test.name, func(t *testing.T) {
			if _, err := BuildMessageLink(test.roomID, test.messageID); err == nil {
				t.Fatal("BuildMessageLink() error = nil, want validation failure")
			}
		})
	}
}

func TestCanonicalPositiveIDNormalizesDecimalText(t *testing.T) {
	got, ok := CanonicalPositiveID(" 00042 ")
	if !ok || got != "42" {
		t.Fatalf("CanonicalPositiveID() = %q, %v, want 42, true", got, ok)
	}
}
