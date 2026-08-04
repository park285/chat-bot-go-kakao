package bot

import (
	"maps"
	"slices"
)

func cloneServiceOptions(opts *Options) *Options {
	if opts == nil {
		return &Options{}
	}

	clone := *opts

	clone.BannedUserIDs = slices.Clone(opts.BannedUserIDs)
	clone.BannedRoomIDs = slices.Clone(opts.BannedRoomIDs)
	clone.DesignatedUserNames = maps.Clone(opts.DesignatedUserNames)
	clone.NicknameHistoryDisplayLimits = maps.Clone(opts.NicknameHistoryDisplayLimits)
	clone.ImageQuotaExemptRoomIDs = slices.Clone(opts.ImageQuotaExemptRoomIDs)
	clone.ImageQuotaExemptUserIDs = slices.Clone(opts.ImageQuotaExemptUserIDs)
	clone.MentionInboxDisabledRoomIDs = slices.Clone(opts.MentionInboxDisabledRoomIDs)
	clone.MentionInboxDisabledUserIDs = slices.Clone(opts.MentionInboxDisabledUserIDs)
	clone.StructuredOutputSchema = cloneStructuredSchema(opts.StructuredOutputSchema)
	clone.StructuredOutputLawSchema = cloneStructuredSchema(opts.StructuredOutputLawSchema)
	clone.StructuredOutputSimSchema = cloneStructuredSchema(opts.StructuredOutputSimSchema)

	if opts.Admin != nil {
		admin := *opts.Admin

		admin.RoomIDs = slices.Clone(opts.Admin.RoomIDs)
		clone.Admin = &admin
	}

	return &clone
}

func cloneStructuredSchema(schema map[string]any) map[string]any {
	if schema == nil {
		return nil
	}

	clone := make(map[string]any, len(schema))
	for key, value := range schema {
		clone[key] = cloneStructuredValue(value)
	}

	return clone
}

func cloneStructuredValue(value any) any {
	switch typed := value.(type) {
	case map[string]any:
		return cloneStructuredSchema(typed)
	case []any:
		clone := make([]any, len(typed))
		for index, item := range typed {
			clone[index] = cloneStructuredValue(item)
		}

		return clone
	case []map[string]any:
		clone := make([]map[string]any, len(typed))
		for index, item := range typed {
			clone[index] = cloneStructuredSchema(item)
		}

		return clone
	case []string:
		return slices.Clone(typed)
	case []byte:
		return slices.Clone(typed)
	case map[string]string:
		return maps.Clone(typed)
	default:
		return value
	}
}
