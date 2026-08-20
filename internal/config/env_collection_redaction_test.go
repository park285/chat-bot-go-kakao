package config

import (
	"maps"
	"strings"
	"testing"
)

func TestPositiveIntMap(t *testing.T) {
	tests := []struct {
		name    string
		values  map[string]string
		want    map[string]int
		wantErr []string
	}{
		{name: "nil input stays nil"},
		{name: "empty input stays nil", values: map[string]string{}},
		{name: "positive entries", values: map[string]string{"room/user": " 5 ", "other": "12"}, want: map[string]int{"room/user": 5, "other": 12}},
		{name: "non-integer rejected", values: map[string]string{"room/user": "not-int"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "zero rejected", values: map[string]string{"zero": "0"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "negative rejected", values: map[string]string{"neg": "-1"}, wantErr: []string{"entry #1 of 1: value is not a positive integer"}},
		{name: "position follows sorted keys", values: map[string]string{"a": "5", "b": "x", "c": "1"}, wantErr: []string{"entry #2 of 3: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			got, err := positiveIntMap(tc.values)

			if len(tc.wantErr) != 0 {
				assertErrorContainsAll(t, err, tc.wantErr...)

				return
			}

			if err != nil {
				t.Fatalf("positiveIntMap() error = %v", err)
			}

			if !maps.Equal(got, tc.want) {
				t.Fatalf("positiveIntMap() = %#v, want %#v", got, tc.want)
			}
		})
	}
}

func TestLoadSharedRoomDisplayEnvConfigRejectsInvalidNicknameHistoryDisplayLimits(t *testing.T) {
	tests := []struct {
		name  string
		value string
		wants []string
	}{
		{name: "non-integer", value: "room/user:5,ignored:not-int", wants: []string{"NICKNAME_HISTORY_DISPLAY_LIMITS", "entry #1 of 2: value is not a positive integer"}},
		{name: "zero", value: "room/user:5,zero:0", wants: []string{"NICKNAME_HISTORY_DISPLAY_LIMITS", "entry #2 of 2: value is not a positive integer"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv(envNicknameHistoryDisplayLimits, tc.value)

			_, err := loadSharedRoomDisplayEnvConfig()
			assertErrorContainsAll(t, err, tc.wants...)
		})
	}
}

func TestLoadSharedRoomDisplayEnvConfigUnsetNicknameHistoryDisplayLimitsStaysNil(t *testing.T) {
	t.Setenv(envNicknameHistoryDisplayLimits, "")

	acl, err := loadSharedRoomDisplayEnvConfig()
	if err != nil {
		t.Fatalf("loadSharedRoomDisplayEnvConfig() error = %v", err)
	}

	if acl.nicknameHistoryDisplayLimits != nil {
		t.Fatalf("nicknameHistoryDisplayLimits = %#v, want nil", acl.nicknameHistoryDisplayLimits)
	}
}

func TestMalformedMapEntryErrorsRedactEntryContent(t *testing.T) {
	const (
		roomID   = "18219201472247343"
		userID   = "5011091868391606111"
		nickname = "고슴도치"
		other    = "라쿤"
	)

	tests := []struct {
		name  string
		key   string
		value string
	}{
		{name: "designated missing separator", key: envDesignatedUserNames, value: roomID + "/" + userID + " " + nickname},
		{name: "designated empty value", key: envDesignatedUserNames, value: roomID + "/" + userID + "="},
		{name: "designated duplicate", key: envDesignatedUserNames, value: roomID + "/" + userID + "=" + nickname + "," + roomID + "/" + userID + "=" + other},
		{name: "roles missing separator", key: envAdminUserRoles, value: userID + " operator"},
		{name: "limits non-integer value", key: envNicknameHistoryDisplayLimits, value: roomID + "/" + userID + ":" + nickname},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv(tc.key, tc.value)

			err := applySharedAdminEnvConfig(&Config{})
			if err == nil {
				t.Fatalf("%s=%q loaded without error, want rejection", tc.key, tc.value)
			}

			for _, secret := range []string{roomID, userID, nickname, other} {
				if strings.Contains(err.Error(), secret) {
					t.Fatalf("%s error leaks entry content %q: %v", tc.key, secret, err)
				}
			}
		})
	}
}
