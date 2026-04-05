package simstate

import "time"

const (
	SaveType    = "chatbotgo.sim.save"
	SaveVersion = 1
)

type SimState struct {
	Version     int              `json:"version"`
	Session     SessionMeta      `json:"session"`
	Protagonist ProtagonistState `json:"protagonist"`
	World       WorldState       `json:"world"`
	Narrative   NarrativeState   `json:"narrative"`
}

type SessionMeta struct {
	Turn       int       `json:"turn"`
	StartedAt  time.Time `json:"startedAt"`
	UpdatedAt  time.Time `json:"updatedAt"`
	Terminal   bool      `json:"terminal"`
	SaveHintAt int       `json:"saveHintAt"`
}

type ProtagonistState struct {
	Name           string `json:"name"`
	Age            string `json:"age"`
	NativeLanguage string `json:"nativeLanguage"`
	Class          string `json:"class"`
	Livelihood     string `json:"livelihood"`
	Skills         string `json:"skills"`
	Limits         string `json:"limits"`
}

type WorldState struct {
	LocationName string  `json:"locationName"`
	Latitude     float64 `json:"latitude"`
	Longitude    float64 `json:"longitude"`
	TimeText     string  `json:"timeText"`
	Weather      string  `json:"weather"`
	MoonPhase    string  `json:"moonPhase"`
	Temperature  string  `json:"temperature"`
	EventName    string  `json:"eventName"`
	Progress     string  `json:"progress"`
}

type NarrativeState struct {
	Summary          []string          `json:"summary"`
	Inventory        []string          `json:"inventory"`
	OpenThreads      []string          `json:"openThreads"`
	Flags            map[string]string `json:"flags"`
	Hope             string            `json:"hope"`
	CriticalState    string            `json:"criticalState"`
	LanguageMode     string            `json:"languageMode"`
	AbsoluteLawShown bool              `json:"absoluteLawShown"`
}

type SavePayload struct {
	Type    string    `json:"type"`
	Version int       `json:"version"`
	SavedAt time.Time `json:"savedAt"`
	State   SimState  `json:"state"`
}

type Checkpoint struct {
	Version    int       `json:"version"`
	SavedAt    time.Time `json:"savedAt"`
	SourceTurn int       `json:"sourceTurn"`
	Reason     string    `json:"reason"`
	State      SimState  `json:"state"`
}

type TurnRecord struct {
	Sequence int64     `json:"sequence"`
	Turn     int       `json:"turn"`
	SavedAt  time.Time `json:"savedAt"`
	Reason   string    `json:"reason"`
	State    SimState  `json:"state"`
}
