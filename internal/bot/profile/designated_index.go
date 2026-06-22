package profile

import (
	"slices"
	"strings"
)

type DesignatedNameIndex map[string]map[string][]string

type DesignatedNameIndexStats struct {
	Rooms   int
	Entries int
	Dropped int
}

func BuildDesignatedNameIndex(roomScoped map[string]map[string]string) (DesignatedNameIndex, DesignatedNameIndexStats) {
	var stats DesignatedNameIndexStats

	if len(roomScoped) == 0 {
		return nil, stats
	}

	index := make(DesignatedNameIndex, len(roomScoped))

	for roomID, userNames := range roomScoped {
		room := strings.TrimSpace(roomID)
		if room == "" {
			stats.Dropped += len(userNames)

			continue
		}

		for userID, name := range userNames {
			user := strings.TrimSpace(userID)
			trimmedName := strings.TrimSpace(name)

			if user == "" || trimmedName == "" {
				stats.Dropped++

				continue
			}

			byName := index[room]
			if byName == nil {
				byName = make(map[string][]string)
				index[room] = byName
			}

			key := designatedSearchKey(trimmedName)

			byName[key] = append(byName[key], user)
			stats.Entries++
		}
	}

	for _, byName := range index {
		for name := range byName {
			slices.Sort(byName[name])
		}
	}

	stats.Rooms = len(index)

	if len(index) == 0 {
		return nil, stats
	}

	return index, stats
}

func (idx DesignatedNameIndex) lookup(roomID, query string) []string {
	target := designatedSearchKey(query)
	if target == "" || len(idx) == 0 {
		return nil
	}

	byName := idx[strings.TrimSpace(roomID)]
	if len(byName) == 0 {
		return nil
	}

	userIDs := byName[target]
	if len(userIDs) == 0 {
		return nil
	}

	return append([]string(nil), userIDs...)
}
