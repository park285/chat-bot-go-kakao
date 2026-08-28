package mentioninbox

import "testing"

func TestBuildMessageLinkUsesOwnedFixedHTTPSRoute(t *testing.T) {
	got, err := BuildMessageLink("18398338829933617", "3885416235981082626")
	if err != nil {
		t.Fatalf("BuildMessageLink() error = %v", err)
	}

	want := "https://short.holoshi.com/k/m/18398338829933617/3885416235981082626"
	if got != want {
		t.Fatalf("BuildMessageLink() = %q, want %q", got, want)
	}
}

func TestBuildThreadLinkDistinguishesRootAndChild(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		threadID  string
		messageID string
		want      string
	}{
		{
			name:      "thread root",
			threadID:  "3885416235981082626",
			messageID: "3885416235981082626",
			want:      "https://short.holoshi.com/k/t/18398338829933617/3885416235981082626",
		},
		{
			name:      "thread child",
			threadID:  "3885416235981082626",
			messageID: "3885416235981082999",
			want:      "https://short.holoshi.com/k/t/18398338829933617/3885416235981082626/3885416235981082999",
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			got, err := BuildThreadLink("18398338829933617", test.threadID, test.messageID)
			if err != nil {
				t.Fatalf("BuildThreadLink() error = %v", err)
			}

			if got != test.want {
				t.Fatalf("BuildThreadLink() = %q, want %q", got, test.want)
			}
		})
	}
}

func TestBuildSourceLinkLeavesUnknownContextUnlinked(t *testing.T) {
	link, label, linked, err := BuildSourceLink("1", "2", "", 0)
	if err != nil {
		t.Fatalf("BuildSourceLink() error = %v", err)
	}

	if link != "" || label != "위치 확인 불가" || linked {
		t.Fatalf("BuildSourceLink() = (%q, %q, %v), want unlinked unknown marker", link, label, linked)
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

func TestBuildSourceLinkRejectsContradictoryStoredContext(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name        string
		threadID    string
		threadScope int
	}{
		{name: "unknown with thread", threadID: "3", threadScope: 0},
		{name: "ordinary with thread", threadID: "3", threadScope: 1},
		{name: "thread without id", threadScope: 2},
		{name: "negative scope", threadScope: -1},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			if _, _, _, err := BuildSourceLink("1", "2", test.threadID, test.threadScope); err == nil {
				t.Fatal("BuildSourceLink() error = nil, want validation failure")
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
