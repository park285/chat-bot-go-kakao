package designated

import (
	"slices"
	"strings"
)

type Index map[string]map[string][]string

type Stats struct {
	Rooms   int
	Entries int
	Dropped int
}

func Build(roomScoped map[string]map[string]string) (Index, Stats) {
	var stats Stats

	if len(roomScoped) == 0 {
		return nil, stats
	}

	index := make(Index, len(roomScoped))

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

			key := SearchKey(trimmedName)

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

func (idx Index) Lookup(roomID, query string) []string {
	target := SearchKey(query)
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
