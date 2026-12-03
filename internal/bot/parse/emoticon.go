package parse

import "strings"

const packPackcon = "packcon"

var emoticonCommands = []struct {
	trigger string
	pack    string
}{
	{trigger: "!팩콘", pack: packPackcon},
}

func parseEmoticonCommand(raw string) (ParsedCommand, bool) {
	for _, entry := range emoticonCommands {
		rest, ok := parseCommandRest(raw, entry.trigger)
		if !ok {
			continue
		}

		args := strings.Fields(rest)
		cmd := &EmoticonCommand{Pack: entry.pack}

		if len(args) > 0 {
			cmd.Query = args[0]
		}

		if len(args) > 1 {
			cmd.SubArg = strings.Join(args[1:], " ")
		}

		return ParsedCommand{
			Accepted: true,
			Kind:     CommandEmoticon,
			Emoticon: cmd,
		}, true
	}

	return ParsedCommand{}, false
}
