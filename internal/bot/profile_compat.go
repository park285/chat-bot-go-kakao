package bot

import "github.com/kapu/chat-bot-go-kakao/internal/bot/profile"

type profileLookupClient = profile.LookupClient

type NicknameHistoryStore = profile.NicknameHistoryStore

type nicknameUpdateStore = profile.NicknameUpdateStore

type NicknameUpdateRecord = profile.NicknameUpdateRecord

type NicknameHistoryEntry = profile.NicknameHistoryEntry

type nicknameMember = profile.NicknameMember

type nicknameLookupResult = profile.NicknameLookupResult

type PostgresNicknameHistoryStore = profile.PostgresNicknameHistoryStore

var (
	NewPostgresNicknameHistoryStore = profile.NewPostgresNicknameHistoryStore
	MigrateNicknameHistorySchema    = profile.MigrateNicknameHistorySchema
	NewIrisProfileLookup            = profile.NewIrisProfileLookup
)

var (
	errProfileLookupUnavailable = profile.ErrProfileLookupUnavailable
	errProfileImageNotFound     = profile.ErrProfileImageNotFound
)
