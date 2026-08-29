package parse

const (
	CommandUnknown          CommandKind = ""
	CommandAskUsage         CommandKind = "ask_usage"
	CommandAskUsageText     CommandKind = "ask_usage_text"
	CommandAsk              CommandKind = "ask"
	CommandRoomID           CommandKind = "room_id"
	CommandUserID           CommandKind = "user_id"
	CommandThreadRepliesOn  CommandKind = "thread_replies_on"
	CommandThreadRepliesOff CommandKind = "thread_replies_off"
	CommandAskImage         CommandKind = "ask_image"
	CommandAskImageTip      CommandKind = "ask_image_tip"
	CommandDrawImage        CommandKind = "draw_image"
	CommandDrawImageEdit    CommandKind = "draw_image_edit"
	CommandDrawImageTip     CommandKind = "draw_image_tip"
	CommandProfile          CommandKind = "profile"
	CommandProfileTip       CommandKind = "profile_tip"
	CommandWho              CommandKind = "who"
	CommandWhoTip           CommandKind = "who_tip"
	CommandNickSearch       CommandKind = "nick_search"
	CommandNickSearchTip    CommandKind = "nick_search_tip"
	CommandDesignatedList   CommandKind = "designated_list"
	CommandDesignatedSearch CommandKind = "designated_search"
	CommandReset            CommandKind = "reset"
	CommandSim              CommandKind = "sim_help"
	CommandSimStart         CommandKind = "sim_start"
	CommandSimAction        CommandKind = "sim_action"
	CommandSimSave          CommandKind = "sim_save"
	CommandSimResume        CommandKind = "sim_resume"
	CommandSimReset         CommandKind = "sim_reset"
	CommandAdmin            CommandKind = "admin"
	CommandHangang          CommandKind = "hangang"
	CommandStock            CommandKind = "stock"
	CommandStockTip         CommandKind = "stock_tip"
	CommandChatSummary      CommandKind = "chat_summary"
	CommandChatVolume       CommandKind = "chat_volume"
	CommandChatStats        CommandKind = "chat_stats"
	CommandLaw              CommandKind = "law"
	CommandLawTip           CommandKind = "law_tip"
	CommandConvert          CommandKind = "convert"
	CommandConvertTip       CommandKind = "convert_tip"
	CommandSessionList      CommandKind = "session_list"
	CommandSessionLoad      CommandKind = "session_load"
	CommandSessionNew       CommandKind = "session_new"
	CommandSessionDelete    CommandKind = "session_delete"
	CommandSessionPin       CommandKind = "session_pin"
	CommandSessionUnpin     CommandKind = "session_unpin"
	CommandPersonaStatus    CommandKind = "persona_status"
	CommandPersonaSet       CommandKind = "persona_set"
)

type AdminAction string

type AdminCommand struct {
	Action      AdminAction
	Options     map[string]string
	Positionals []string
}

type CommandKind string

type ParsedCommand struct {
	Accepted bool
	Kind     CommandKind
	Prompt   string
	Admin    *AdminCommand
}

const (
	AdminActionUsage        AdminAction = "usage"
	AdminActionStatus       AdminAction = "status"
	AdminActionAudit        AdminAction = "audit"
	AdminActionSession      AdminAction = "session"
	AdminActionSessionReset AdminAction = "session_reset"
)

func (k CommandKind) IsQuestion() bool {
	return k == CommandAsk || k == CommandAskImage
}

func (k CommandKind) IsDrawImage() bool {
	return k == CommandDrawImage || k == CommandDrawImageEdit
}
