package bot

import (
	"testing"

	"github.com/stretchr/testify/require"
)

func TestServiceStructuredOutputDepsPreserveOptions(t *testing.T) {
	botSchema := map[string]any{"bot": true}
	lawSchema := map[string]any{"law": true}
	simSchema := map[string]any{"sim": true}

	opts := &Options{StructuredOutputOptions: StructuredOutputOptions{
		StructuredOutputsEnabled:  true,
		StructuredOutputSchema:    botSchema,
		StructuredOutputLawSchema: lawSchema,
		StructuredOutputSimSchema: simSchema,
	}}

	got := newServiceFeatureDeps(opts)

	require.True(t, got.structuredOutput.enabled)
	require.Equal(t, botSchema, got.structuredOutput.schema)
	require.Equal(t, lawSchema, got.structuredOutput.lawSchema)
	require.Equal(t, simSchema, got.structuredOutput.simSchema)
}
