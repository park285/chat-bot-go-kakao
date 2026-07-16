package mentioninbox

import (
	"errors"
	"net/url"
)

const redirectBaseURL = "https://redirect.zugu.io"

func BuildMessageLink(roomID, messageID string) (string, error) {
	roomID, roomOK := CanonicalPositiveID(roomID)
	messageID, messageOK := CanonicalPositiveID(messageID)

	if !roomOK || !messageOK {
		return "", errors.New("mention message link requires positive numeric room and message identifiers")
	}

	deepLink := "kakaotalk://chats?chat_id=" + roomID + "&message_id=" + messageID
	query := url.Values{}
	query.Set("url", deepLink)

	return redirectBaseURL + "?" + query.Encode(), nil
}
