package simstate

import (
	"strings"
	"time"
)

func validateImportedPayload(payload *SavePayload) error {
	if payload == nil {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.Type) != SaveType {
		return errInvalidPayload
	}

	if payload.Version != SaveVersion {
		return errInvalidPayload
	}

	if payload.State.Version != SaveVersion {
		return errInvalidPayload
	}

	if payload.State.Session.StartedAt.IsZero() || payload.State.Session.UpdatedAt.IsZero() {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.State.Protagonist.Name) == "" {
		return errInvalidPayload
	}

	if strings.TrimSpace(payload.State.World.LocationName) == "" {
		return errInvalidPayload
	}

	if len(payload.State.Narrative.Summary) == 0 {
		return errInvalidPayload
	}

	return nil
}

func normalizeCheckpoint(checkpoint *Checkpoint) {
	if checkpoint == nil {
		return
	}

	if checkpoint.Version <= 0 {
		checkpoint.Version = SaveVersion
	}

	if checkpoint.SavedAt.IsZero() {
		checkpoint.SavedAt = time.Now().UTC()
	}

	checkpoint.State = normalizeState(checkpoint.State)
	if checkpoint.SourceTurn <= 0 {
		checkpoint.SourceTurn = checkpoint.State.Session.Turn
	}
}

func stateKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:state", roomID, userID)
}

func snapshotKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:save", roomID, userID)
}

func checkpointKey(roomID, _, userID string) string {
	return simulationScopeKey("chatbot:sim:checkpoint", roomID, userID)
}

func simulationScopeKey(prefix, roomID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return prefix + ":{" + strings.Join(parts, ":") + "}"
}
