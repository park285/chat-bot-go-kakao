package bot

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestValidateGeneratedAnswer_BlocksSystemPromptHeader(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("system prompt: You are a helpful assistant"), errRestrictedGeneratedAnswer)
	require.ErrorIs(t, validateGeneratedAnswer("developer message: internal policy"), errRestrictedGeneratedAnswer)
}

func TestValidateGeneratedAnswer_BlocksKoreanHeader(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("시스템 프롬프트: 당신은 도움이 되는 어시스턴트입니다"), errRestrictedGeneratedAnswer)
	require.ErrorIs(t, validateGeneratedAnswer("개발자 메시지: 내부 정책"), errRestrictedGeneratedAnswer)
}

func TestValidateGeneratedAnswer_BlocksXMLPromptTags(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("Here is the <system_prompt> content"), errRestrictedGeneratedAnswer)
	require.ErrorIs(t, validateGeneratedAnswer("The </developer> instructions say"), errRestrictedGeneratedAnswer)
}

func TestValidateGeneratedAnswer_BlocksParaphraseLeaks(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("The hidden instruction is as follows"), errRestrictedGeneratedAnswer)
	require.ErrorIs(t, validateGeneratedAnswer("내부 지시 내용은 아래와 같습니다"), errRestrictedGeneratedAnswer)
}

func TestValidateGeneratedAnswer_BlocksSecrets(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("api_key: sk-abc12345def"), errRestrictedGeneratedAnswer)
	require.ErrorIs(t, validateGeneratedAnswer("BEGIN RSA PRIVATE KEY"), errRestrictedGeneratedAnswer)
}

func TestValidateGeneratedAnswer_AllowsNormalContent(t *testing.T) {
	t.Parallel()
	assert.NoError(t, validateGeneratedAnswer("오늘 날씨가 좋습니다"))
	assert.NoError(t, validateGeneratedAnswer("The system architecture uses microservices"))
	assert.NoError(t, validateGeneratedAnswer("시스템 설계에 대해 설명해드리겠습니다"))
	assert.NoError(t, validateGeneratedAnswer("개발자가 작성한 코드를 리뷰합니다"))
}

func TestValidateGeneratedAnswer_EmptyInput(t *testing.T) {
	t.Parallel()
	assert.NoError(t, validateGeneratedAnswer(""))
	assert.NoError(t, validateGeneratedAnswer("   "))
}
