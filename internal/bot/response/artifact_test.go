package response

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestParseArtifactResponse(t *testing.T) {
	t.Parallel()

	parsed, _, err := Parse(`{"response_mode":"artifact","answer_body":"요청하신 파일입니다.","artifact":{"format":"code","file_name":"hello.go","language":"go","content":"package main\n"},"search_status":"not_applicable","related_concepts":[],"sources":[]}`)
	require.NoError(t, err)
	require.NotNil(t, parsed.Artifact)
	assert.Equal(t, ModeArtifact, parsed.ResponseMode)
	assert.Equal(t, "hello.go", parsed.Artifact.FileName)
	assert.Equal(t, "go", parsed.Artifact.Language)
}

func TestArtifactResponseContractRejectsInconsistentModes(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		payload string
		wantErr string
	}{
		{
			name:    "artifact mode without artifact",
			payload: `{"response_mode":"artifact","answer_body":"파일","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			wantErr: "artifact is required",
		},
		{
			name:    "answer mode with artifact",
			payload: `{"response_mode":"answer","answer_body":"본문","artifact":{"format":"txt","file_name":"x.txt","language":"","content":"x"},"search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			wantErr: "artifact must be absent",
		},
		{
			name:    "artifact missing content",
			payload: `{"response_mode":"artifact","answer_body":"파일","artifact":{"format":"txt","file_name":"x.txt","language":"","content":""},"search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			wantErr: "artifact.content",
		},
	}

	for _, testCase := range tests {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			_, _, err := Parse(testCase.payload)
			require.ErrorContains(t, err, testCase.wantErr)
		})
	}
}
