package law

const (
	testGenerationFailedMessage = "generation_failed"
	testTemplateFailedMessage   = "template_failed"
	testAnswerBlockedMessage    = "answer_blocked"
	testNoResults               = "no_results"
	testFollowUp                = "FOLLOWUP"
	testLawID                   = "law-1"

	testRoleUser      = "user"
	testRoleAssistant = "assistant"
	testRoleSystem    = "system"

	testLawModelGPT54 = "gpt-5.4"
	testSummaryQuery  = "요약해줘"
	testLawArticle750 = "제750조"

	defaultLawCompletionModel = "gpt-5.5"

	testLawAnswer      = "법령 답변"
	testLawArticle     = "민법 제750조"
	testLawArticleFull = "제750조 불법행위"
	testLawSystem      = "test system {law_text}"
	testPrevQuestion   = "이전 질문"

	testRoomID     = "room-1"
	testThreadID   = "thread-1"
	testUserID     = "user-1"
	testLawCache   = "law-cache:room-1:thread-1:user-1"
	testWhitespace = "   "
)
