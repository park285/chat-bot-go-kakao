package draw

import "testing"

func TestDrawImageReplyUsesOutboundThreadPolicy(t *testing.T) {
	meta := &MessageMeta{ThreadID: testThreadID, ThreadScope: 2, ThreadRepliesKnown: true, ThreadRepliesEnabled: false}
	command := imageReplyCommand(meta, []byte("image"))

	if command.ThreadID != "" || command.ThreadScope != 0 {
		t.Fatalf("image reply route = (%q,%d), want root", command.ThreadID, command.ThreadScope)
	}

	if meta.ThreadID != testThreadID {
		t.Fatalf("inbound ThreadID = %q, want preserved", meta.ThreadID)
	}
}
