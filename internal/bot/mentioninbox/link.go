package mentioninbox

import (
	"errors"
	"fmt"
)

const mentionLinkBaseURL = "https://short.holoshi.com/k"

func BuildMessageLink(roomID, messageID string) (string, error) {
	roomID, roomOK := CanonicalPositiveID(roomID)
	messageID, messageOK := CanonicalPositiveID(messageID)

	if !roomOK || !messageOK {
		return "", errors.New("mention message link requires positive numeric room and message identifiers")
	}

	return mentionLinkBaseURL + "/m/" + roomID + "/" + messageID, nil
}

func BuildThreadLink(roomID, threadID, messageID string) (string, error) {
	roomID, roomOK := CanonicalPositiveID(roomID)
	threadID, threadOK := CanonicalPositiveID(threadID)
	messageID, messageOK := CanonicalPositiveID(messageID)

	if !roomOK || !threadOK || !messageOK {
		return "", errors.New("mention thread link requires positive numeric room, thread, and message identifiers")
	}

	link := mentionLinkBaseURL + "/t/" + roomID + "/" + threadID
	if messageID == threadID {
		return link, nil
	}

	return link + "/" + messageID, nil
}

func BuildSourceLink(roomID, messageID, threadID string, threadScope int) (string, string, bool, error) {
	switch {
	case threadScope == 0:
		if threadID != "" {
			return "", "", false, errors.New("unknown mention source context cannot carry a thread identifier")
		}

		return "", "위치 확인 불가", false, nil
	case threadScope == 1:
		if threadID != "" {
			return "", "", false, errors.New("ordinary mention source context cannot carry a thread identifier")
		}

		link, err := BuildMessageLink(roomID, messageID)
		if err != nil {
			return "", "", false, fmt.Errorf("build ordinary mention source link: %w", err)
		}

		return link, "메시지로 이동", true, nil
	case threadScope >= 2:
		link, err := BuildThreadLink(roomID, threadID, messageID)
		if err != nil {
			return "", "", false, fmt.Errorf("build thread mention source link: %w", err)
		}

		return link, "쓰레드로 이동", true, nil
	default:
		return "", "", false, fmt.Errorf("mention source thread scope %d is invalid", threadScope)
	}
}
