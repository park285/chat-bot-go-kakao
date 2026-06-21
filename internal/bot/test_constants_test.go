package bot

const (
	captureTestRoomID   = "room-1"
	captureTestUserID   = "user-1"
	captureTestThreadID = "thread-1"

	testGenerationFailedMessage = "generation_failed"
	testMentionMessage          = "@홍길동 "
	testMentionNickname         = "홍길동"
	testMentionUserID           = "123456789"
	testMentionUserIDInt        = int64(123456789)

	testActionAnswer            = "answer"
	testActionDrawAccepted      = "draw_accepted"
	testActionAlreadyProcessing = "already_processing"

	testMIMEImagePNG   = "image/png"
	testDrawCommand    = "!그림 cat"
	testAskCommand     = "!질문 hello"
	testAskTestCommand = "!질문 테스트"
	testAskHello       = "!질문 안녕"

	testRoleUser      = "user"
	testRoleAssistant = "assistant"
	testRoleSystem    = "system"

	testOpenChatID     = "open-chat-1"
	testImageChatLogID = "image-chat-log-1"
	testAdminRoom      = "admin-room"
	testOperatorID     = "operator-1"
	testBannedUser     = "banned-user"
	testAnchorID       = "anchor-1"
	testHello          = "hello"
	testReqText        = "req-text"
	testUserLockUser1  = "user 1"

	testBetaModel = "beta"
	testSafe      = "safe"
	testUnsafe    = "unsafe"
	testNoResults = "no_results"
	testFollowUp  = "FOLLOWUP"
	testLawID     = "law-1"
	testViewerID  = "viewer-1"

	testTitleHeading     = "**【제목】**"
	testLawAnswer        = "법령 답변"
	testLawArticle       = "민법 제750조"
	testLawArticleFull   = "제750조 불법행위"
	testSystemPromptText = "시스템 프롬프트"
	testPrevQuestion     = "이전 질문"
	testAnswerBody       = "answer body"
	testWhitespace       = "   "
	testPrevAssistant    = "previous assistant"

	testRoomTypeDirectChat = "DirectChat"
	testMessageTypeText    = "text"
	testReplyTypeImage     = "image"

	testLawSystemPrompt = "system\n{law_text}"
	testManualSave      = "manual_save"
	testSimNarrative    = "서사 본문"
	testSimGoNorth      = "!시뮬 북쪽으로 간다"
	testSimAction       = "!시뮬 행동"
	testSimResume       = "!시뮬 재개"
)
