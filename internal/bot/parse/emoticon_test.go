package parse

import "testing"

func TestParseEmoticonCommand(t *testing.T) {
	tests := []struct {
		name      string
		raw       string
		wantOK    bool
		wantPack  string
		wantQuery string
		wantSub   string
	}{
		{
			name:     "bare packcon",
			raw:      "!팩콘",
			wantOK:   true,
			wantPack: packPackcon,
		},
		{
			name:      "packcon list",
			raw:       "!팩콘 목록",
			wantOK:    true,
			wantPack:  "packcon",
			wantQuery: "목록",
		},
		{
			name:      "packcon key",
			raw:       "!팩콘 썰스",
			wantOK:    true,
			wantPack:  "packcon",
			wantQuery: "썰스",
		},
		{
			name:      "packcon category list",
			raw:       "!팩콘 욕설 목록",
			wantOK:    true,
			wantPack:  "packcon",
			wantQuery: "욕설",
			wantSub:   "목록",
		},
		{
			name:      "packcon multi word key",
			raw:       "!팩콘 두 단어 키",
			wantOK:    true,
			wantPack:  "packcon",
			wantQuery: "두",
			wantSub:   "단어 키",
		},
		{
			name:   "no space separator rejected",
			raw:    "!팩콘목록",
			wantOK: false,
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			got := ParseCommand(tc.raw)
			if got.Accepted != tc.wantOK {
				t.Fatalf("ParseCommand(%q).Accepted = %v, want %v", tc.raw, got.Accepted, tc.wantOK)
			}

			if !tc.wantOK {
				return
			}

			if got.Kind != CommandEmoticon {
				t.Fatalf("Kind = %q, want %q", got.Kind, CommandEmoticon)
			}

			if got.Emoticon == nil {
				t.Fatal("Emoticon payload is nil")
			}

			if got.Emoticon.Pack != tc.wantPack || got.Emoticon.Query != tc.wantQuery || got.Emoticon.SubArg != tc.wantSub {
				t.Fatalf("Emoticon = %+v, want pack=%q query=%q sub=%q", *got.Emoticon, tc.wantPack, tc.wantQuery, tc.wantSub)
			}
		})
	}
}
