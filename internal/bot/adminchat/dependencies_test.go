package adminchat

import (
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
)

func testAuthorizer(userIDs []string, roleOverrides map[string]string) *admin.Authorizer {
	return admin.NewAuthorizer("test-token", userIDs, roleOverrides, nil)
}

// --- NewChat ---

func TestNewChat_NilOptions(t *testing.T) {
	t.Parallel()
	assert.Nil(t, NewChat(nil))
}

func TestNewChat_EmptyRooms(t *testing.T) {
	t.Parallel()

	chat := NewChat(&Options{})
	require.NotNil(t, chat)
	assert.Empty(t, chat.rooms)
}

func TestNewChat_WhitespaceRoomsSkipped(t *testing.T) {
	t.Parallel()

	chat := NewChat(&Options{RoomIDs: []string{"  ", "", testRoomID, " room-2 "}})
	require.NotNil(t, chat)
	assert.Len(t, chat.rooms, 2)
	assert.Contains(t, chat.rooms, testRoomID)
	assert.Contains(t, chat.rooms, "room-2")
}

// --- Chat.Enabled ---

func TestChat_Enabled(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		chat *Chat
		want bool
	}{
		{name: "nil chat", chat: nil, want: false},
		{name: "no rooms", chat: NewChat(&Options{Authorizer: testAuthorizer(nil, nil)}), want: false},
		{name: "no authorizer", chat: NewChat(&Options{RoomIDs: []string{"r1"}}), want: false},
		{name: "rooms and authorizer", chat: NewChat(&Options{RoomIDs: []string{"r1"}, Authorizer: testAuthorizer(nil, nil)}), want: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, tt.chat.Enabled())
		})
	}
}

// --- Chat.RoomAllowed ---

func TestChat_RoomAllowed(t *testing.T) {
	t.Parallel()

	chat := NewChat(&Options{
		RoomIDs:    []string{"room-A", "room-B"},
		Authorizer: testAuthorizer(nil, nil),
	})

	tests := []struct {
		name   string
		roomID string
		want   bool
	}{
		{name: "exact match", roomID: "room-A", want: true},
		{name: "trimmed match", roomID: "  room-B  ", want: true},
		{name: "not found", roomID: "room-C", want: false},
		{name: "empty", roomID: "", want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, chat.RoomAllowed(tt.roomID))
		})
	}
}

func TestChat_RoomAllowed_Disabled(t *testing.T) {
	t.Parallel()

	// nil authorizer이면 Enabled()가 false → RoomAllowed는 항상 false
	chat := NewChat(&Options{RoomIDs: []string{"room-A"}})
	assert.False(t, chat.RoomAllowed("room-A"))
}

// --- Chat.AuthorizeUser ---

func TestChat_AuthorizeUser(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		chat     *Chat
		userID   string
		minimum  admin.Role
		wantOK   bool
		wantRole admin.Role
	}{
		{
			name: "nil chat",
			chat: nil, userID: "u1", minimum: admin.RoleViewer,
			wantOK: false,
		},
		{
			name:   "nil authorizer",
			chat:   NewChat(&Options{RoomIDs: []string{"r1"}}),
			userID: "u1", minimum: admin.RoleViewer,
			wantOK: false,
		},
		{
			name: "authorized admin",
			chat: NewChat(&Options{
				RoomIDs:    []string{"r1"},
				Authorizer: testAuthorizer([]string{"u1"}, nil),
			}),
			userID: "u1", minimum: admin.RoleViewer,
			wantOK: true, wantRole: admin.RoleAdmin,
		},
		{
			name: "viewer denied operator",
			chat: NewChat(&Options{
				RoomIDs:    []string{"r1"},
				Authorizer: testAuthorizer([]string{"v1"}, map[string]string{"v1": testRoleViewer}),
			}),
			userID: "v1", minimum: admin.RoleOperator,
			wantOK: false, wantRole: admin.RoleViewer,
		},
		{
			name: "trimmed userID",
			chat: NewChat(&Options{
				RoomIDs:    []string{"r1"},
				Authorizer: testAuthorizer([]string{"u1"}, nil),
			}),
			userID: "  u1  ", minimum: admin.RoleViewer,
			wantOK: true, wantRole: admin.RoleAdmin,
		},
		{
			name: "unknown user",
			chat: NewChat(&Options{
				RoomIDs:    []string{"r1"},
				Authorizer: testAuthorizer([]string{"u1"}, nil),
			}),
			userID: "unknown", minimum: admin.RoleViewer,
			wantOK: false,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			principal, _, ok := tt.chat.AuthorizeUser(tt.userID, tt.minimum)
			assert.Equal(t, tt.wantOK, ok)

			if tt.wantOK {
				assert.Equal(t, tt.wantRole, principal.Role)
			}
		})
	}
}

// --- parsePositiveInt ---

func TestParsePositiveInt(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		options map[string]string
		key     string
		def     int
		maxVal  int
		want    int
		wantErr bool
	}{
		{name: "nil options", options: nil, key: "n", def: 5, want: 5},
		{name: "missing key", options: map[string]string{}, key: "n", def: 5, want: 5},
		{name: "empty value", options: map[string]string{"n": ""}, key: "n", def: 5, want: 5},
		{name: "whitespace value", options: map[string]string{"n": "  "}, key: "n", def: 5, want: 5},
		{name: "valid", options: map[string]string{"n": "3"}, key: "n", def: 5, maxVal: 10, want: 3},
		{name: "clamped to max", options: map[string]string{"n": "100"}, key: "n", def: 5, maxVal: 50, want: 50},
		{name: "no max", options: map[string]string{"n": "999"}, key: "n", def: 5, maxVal: 0, want: 999},
		{name: "zero rejected", options: map[string]string{"n": "0"}, key: "n", def: 5, wantErr: true},
		{name: "negative rejected", options: map[string]string{"n": "-1"}, key: "n", def: 5, wantErr: true},
		{name: "non-numeric", options: map[string]string{"n": testValueABC}, key: "n", def: 5, wantErr: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, err := parsePositiveInt(tt.options, tt.key, tt.def, tt.maxVal)
			if tt.wantErr {
				require.Error(t, err)
				assert.Contains(t, err.Error(), tt.key)
			} else {
				require.NoError(t, err)
				assert.Equal(t, tt.want, got)
			}
		})
	}
}

// --- parseNonNegativeInt ---

func TestParseNonNegativeInt(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		options map[string]string
		key     string
		def     int
		want    int
		wantErr bool
	}{
		{name: "nil options", options: nil, key: "k", def: 7, want: 7},
		{name: "missing key", options: map[string]string{}, key: "k", def: 7, want: 7},
		{name: "empty", options: map[string]string{"k": ""}, key: "k", def: 7, want: 7},
		{name: "zero allowed", options: map[string]string{"k": "0"}, key: "k", def: 7, want: 0},
		{name: "positive", options: map[string]string{"k": "42"}, key: "k", def: 7, want: 42},
		{name: "negative rejected", options: map[string]string{"k": "-1"}, key: "k", def: 7, wantErr: true},
		{name: "non-numeric", options: map[string]string{"k": testValueABC}, key: "k", def: 7, wantErr: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, err := parseNonNegativeInt(tt.options, tt.key, tt.def)
			if tt.wantErr {
				require.Error(t, err)
				assert.Contains(t, err.Error(), tt.key)
			} else {
				require.NoError(t, err)
				assert.Equal(t, tt.want, got)
			}
		})
	}
}

// --- parseRFC3339Option ---

func TestParseRFC3339Option(t *testing.T) {
	t.Parallel()

	validTS := "2025-06-15T12:00:00Z"
	parsed, _ := time.Parse(time.RFC3339, validTS)

	tests := []struct {
		name    string
		options map[string]string
		key     string
		want    time.Time
		wantErr bool
	}{
		{name: "nil options", options: nil, key: optionKeySince, want: time.Time{}},
		{name: "empty", options: map[string]string{optionKeySince: ""}, key: optionKeySince, want: time.Time{}},
		{name: "valid UTC", options: map[string]string{optionKeySince: validTS}, key: optionKeySince, want: parsed.UTC()},
		{name: "valid with offset", options: map[string]string{optionKeySince: "2025-06-15T21:00:00+09:00"}, key: optionKeySince, want: time.Date(2025, time.June, 15, 12, 0, 0, 0, time.UTC)},
		{name: "invalid format", options: map[string]string{optionKeySince: "2025-06-15"}, key: optionKeySince, wantErr: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got, err := parseRFC3339Option(tt.options, tt.key)
			if tt.wantErr {
				require.Error(t, err)
				assert.Contains(t, err.Error(), "RFC3339")
			} else {
				require.NoError(t, err)
				assert.True(t, tt.want.Equal(got), "want %v, got %v", tt.want, got)
			}
		})
	}
}

// --- lookupOption ---

func TestLookupOption(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		options     map[string]string
		positionals []string
		key         string
		index       int
		want        string
	}{
		{name: "option map hit", options: map[string]string{"id": testValueABC}, positionals: []string{testValueXYZ}, key: "id", index: 0, want: testValueABC},
		{name: "positional fallback", options: map[string]string{}, positionals: []string{testValueXYZ}, key: "id", index: 0, want: testValueXYZ},
		{name: "nil options fallback", options: nil, positionals: []string{testValueXYZ}, key: "id", index: 0, want: testValueXYZ},
		{name: "empty option falls to positional", options: map[string]string{"id": ""}, positionals: []string{testValueXYZ}, key: "id", index: 0, want: testValueXYZ},
		{name: "whitespace option falls to positional", options: map[string]string{"id": "  "}, positionals: []string{testValueXYZ}, key: "id", index: 0, want: testValueXYZ},
		{name: "positional index out of bounds", options: nil, positionals: []string{}, key: "id", index: 0, want: ""},
		{name: "negative index", options: nil, positionals: []string{"a"}, key: "id", index: -1, want: ""},
		{name: "positional trimmed", options: nil, positionals: []string{"  abc  "}, key: "id", index: 0, want: testValueABC},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()
			assert.Equal(t, tt.want, lookupOption(tt.options, tt.positionals, tt.key, tt.index))
		})
	}
}

// --- NewController ---

func TestNewController_FieldMapping(t *testing.T) {
	t.Parallel()

	chat := NewChat(&Options{RoomIDs: []string{"r1"}, Authorizer: testAuthorizer([]string{"u1"}, nil)})

	ctrl := NewController(Dependencies{
		Chat: chat,
	})

	assert.Equal(t, chat, ctrl.chat)
}
