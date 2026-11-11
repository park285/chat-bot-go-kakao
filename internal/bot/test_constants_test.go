package bot

const (
	captureTestRoomID   = "room-1"
	captureTestUserID   = "user-1"
	captureTestThreadID = "thread-1"

	testDefaultChatLogID = "3796822474849890001"

	testGenerationFailedMessage  = "generation_failed"
	testMentionMessage           = "@홍길동 "
	testCanonicalMentionNickname = "CanonNick"
	testMentionNickname          = "홍길동"
	testMentionUserID            = "123456789"
	testMentionUserIDInt         = int64(123456789)

	testActionAnswer            = "answer"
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
	testViewerID  = "viewer-1"

	testTitleHeading  = "**【제목】**"
	testAnswerBody    = "answer body"
	testWhitespace    = "   "
	testPrevAssistant = "previous assistant"

	testRoomTypeDirectChat  = "DirectChat"
	testMessageTypeText     = "text"
	testReplyTypeImage      = "image"
	testPrimaryRoute        = "chatbotgo"
	testObserverRoute       = "chatbotgo-observer"
	testGeneratorMustNotRun = "must not run"

	testPersonaMikuID       = "miku"
	testPersonaSosukeID     = "sosuke"
	testPersonaMikuName     = "Hatsune Miku"
	testPersonaSosukeName   = "Aizen Sousuke"
	testPersonaDefaultName  = "카푸봇"
	testBaseDeveloperPrompt = "structured developer"
)
