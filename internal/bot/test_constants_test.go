package bot

const (
	captureTestRoomID   = "room-1"
	captureTestUserID   = "user-1"
	captureTestThreadID = "thread-1"

	testGenerationFailedMessage  = "generation_failed"
	testMentionMessage           = "@홍길동 "
	testCanonicalMentionNickname = "CanonNick"
	testMentionNickname          = "홍길동"
	testMentionUserID            = "123456789"
	testMentionUserIDInt         = int64(123456789)

	testActionAnswer            = answerReplyKind
	testActionAlreadyProcessing = "already_processing"

	testMIMEImagePNG   = "image/png"
	testMIMEImageJPEG  = "image/jpeg"
	testAskBare        = "!질문"
	testAskCommand     = "!질문 hello"
	testAskTestCommand = "!질문 테스트"
	testAskHello       = "!질문 안녕"

	testRoleUser      = "user"
	testRoleAssistant = "assistant"
	testRoleSystem    = "system"

	testAdminRoom  = "admin-room"
	testOperatorID = "operator-1"
	testBannedUser = "banned-user"
	testHello      = "hello"
	testRoomID     = "room"
	testRoomA      = "room-a"

	testBetaModel = "beta"
	testNoResults = "no_results"
	testLawID     = "law-1"
	testViewerID  = "viewer-1"

	testTitleHeading   = "**【제목】**"
	testLawAnswer      = "법령 답변"
	testLawArticle     = "민법 제750조"
	testLawArticleFull = "제750조 불법행위"
	testAnswerBody     = "answer body"
	testWhitespace     = "   "
	testPrevAssistant  = "previous assistant"

	testRoomTypeDirectChat  = "DirectChat"
	testMessageTypeText     = "text"
	testReplyTypeImage      = "image"
	testPrimaryRoute        = "chatbotgo"
	testObserverRoute       = "chatbotgo-observer"
	testGeneratorMustNotRun = "must not run"

	testLawSystemPrompt = "test law system instruction\n{law_text}"

	testPersonaMikuID       = "miku"
	testPersonaSosukeID     = "sosuke"
	testPersonaMikuName     = "Hatsune Miku"
	testPersonaSosukeName   = "Aizen Sousuke"
	testPersonaDefaultName  = "카푸봇"
	testBaseDeveloperPrompt = "developer"
)
