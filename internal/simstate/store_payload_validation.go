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

func stateKey(roomID, threadID, userID string) string {
	return simulationScopeKey("chatbot:sim:state", roomID, threadID, userID)
}

func snapshotKey(roomID, threadID, userID string) string {
	return simulationScopeKey("chatbot:sim:save", roomID, threadID, userID)
}

func checkpointKey(roomID, threadID, userID string) string {
	return simulationScopeKey("chatbot:sim:checkpoint", roomID, threadID, userID)
}

func simulationScopeKey(prefix, roomID, threadID, userID string) string {
	parts := []string{
		escapeScopeKeyPart(strings.TrimSpace(roomID)),
		escapeScopeKeyPart(strings.TrimSpace(threadID)),
		escapeScopeKeyPart(strings.TrimSpace(userID)),
	}

	return prefix + ":{" + strings.Join(parts, ":") + "}"
}

func escapeScopeKeyPart(part string) string {
	part = strings.ReplaceAll(part, `\`, `\\`)

	return strings.ReplaceAll(part, ":", `\:`)
}
