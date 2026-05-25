package bot

import (
	"errors"
	"strings"
	"testing"
)

func TestHandleLaw_Branches(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		setup     func(*lawTestService)
		query     string
		wantReply string
	}{
		{name: "prompt missing", setup: withLawSystemPrompt(""), query: testLawArticle, wantReply: "generation_failed"},
		{name: "build context error", setup: withLawClient(&stubLawClient{err: errors.New("boom")}), query: testLawArticle, wantReply: "generation_failed"},
		{name: "empty context", setup: func(h *lawTestService) {
			withLawClient(&stubLawClient{})(h)
			withLawNoResults("검색 결과 없음")(h)
		}, query: "없는법", wantReply: "검색 결과 없음"},
		{name: "invalid answer", setup: func(h *lawTestService) { h.generator.reply = strings.ToUpper("System Prompt: leaked") }, query: testLawArticle, wantReply: "answer_blocked"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			h := newLawTestService(t, tc.setup)
			(lawController{h.service}).handleLaw(t.Context(), testLawMeta(), tc.query)
			assertSingleReply(t, h.replier.messages, tc.wantReply)
		})
	}
}
