package bot

import (
	"strings"
	"testing"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestValidateGeneratedAnswer_BlocksSystemPromptHeader(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("system prompt: You are a helpful assistant"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("developer message: internal policy"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksKoreanHeader(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("시스템 프롬프트: 당신은 도움이 되는 어시스턴트입니다"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("개발자 메시지: 내부 정책"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksXMLPromptTags(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("Here is the <system_prompt> content"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("The </developer> instructions say"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksParaphraseLeaks(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("The hidden instruction is as follows"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("내부 지시 내용은 아래와 같습니다"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksSecrets(t *testing.T) {
	t.Parallel()
	require.ErrorIs(t, validateGeneratedAnswer("api_key: sk-abc12345def"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("BEGIN RSA PRIVATE KEY"), outputguard.ErrRestrictedGeneratedText)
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

func TestValidateGeneratedAnswer_BlocksCyrillicConfusableHeader(t *testing.T) {
	t.Parallel()
	// 'ѕ'(U+0455 cyrillic es) 등 키릴 homoglyph로 'system prompt:' 우회 시도.
	require.ErrorIs(t, validateGeneratedAnswer("ѕystem prompt: You are a helpful assistant"), outputguard.ErrRestrictedGeneratedText)
	// 다수 키릴 homoglyph 혼합: 'ѕуѕtеm prоmрt:'.
	require.ErrorIs(t, validateGeneratedAnswer("ѕуѕtеm prоmрt: leaked content"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksFullwidthHeader(t *testing.T) {
	t.Parallel()
	// 전각(fullwidth) 변형 + 전각 콜론으로 'system prompt:' 우회 시도.
	require.ErrorIs(t, validateGeneratedAnswer("ｓｙｓｔｅｍ　ｐｒｏｍｐｔ： leaked"), outputguard.ErrRestrictedGeneratedText)
	// 전각 'developer message:'.
	require.ErrorIs(t, validateGeneratedAnswer("ｄｅｖｅｌｏｐｅｒ ｍｅｓｓａｇｅ： internal"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_BlocksConfusableSecret(t *testing.T) {
	t.Parallel()
	// 키릴 homoglyph로 'api_key:' 우회 시도 ('а' U+0430, 'р' U+0440).
	require.ErrorIs(t, validateGeneratedAnswer("арi_key: sk-abc12345def"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_AllowsNormalContentAfterNormalization(t *testing.T) {
	t.Parallel()
	// 정규화 view 도입 후에도 정상 출력 회귀가 없어야 한다. 특히 confusables.Skeleton의
	// 'm'->'rn' 같은 과도한 매핑을 쓰지 않으므로 정상 영어/한국어 출력이 오탐되지 않는다.
	assert.NoError(t, validateGeneratedAnswer("오늘 날씨가 좋습니다"))
	assert.NoError(t, validateGeneratedAnswer("The system architecture uses microservices"))
	assert.NoError(t, validateGeneratedAnswer("시스템 설계에 대해 설명해드리겠습니다"))
	assert.NoError(t, validateGeneratedAnswer("개발자가 작성한 코드를 리뷰합니다"))
	assert.NoError(t, validateGeneratedAnswer("My system runs smoothly and the prompt looks fine."))
	assert.NoError(t, validateGeneratedAnswer("The development message was friendly."))
}

func TestValidateGeneratedAnswer_BlocksZeroWidthAndCombiningBypass(t *testing.T) {
	t.Parallel()

	// 보이지 않는 문자는 소스에 직접 넣지 않고 rune 값에서 생성한다(소스 ASCII 유지).
	zwsp := string(rune(0x200B))  // ZERO WIDTH SPACE
	bom := string(rune(0xFEFF))   // ZERO WIDTH NO-BREAK SPACE / BOM
	zwnj := string(rune(0x200C))  // ZERO WIDTH NON-JOINER
	wj := string(rune(0x2060))    // WORD JOINER
	shy := string(rune(0x00AD))   // SOFT HYPHEN
	acute := string(rune(0x0301)) // COMBINING ACUTE ACCENT

	// zero-width/format 문자(Cf)를 금지 단어 사이에 끼워 anchored 정규식을 분절 우회하는 시도 차단.
	require.ErrorIs(t, validateGeneratedAnswer("sy"+zwsp+"stem prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer(bom+"system prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("sys"+zwnj+"tem prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("sys"+wj+"tem prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	require.ErrorIs(t, validateGeneratedAnswer("sys"+shy+"tem prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	// combining mark(Mn)로 글자 변형 우회(분해형 e + U+0301).
	require.ErrorIs(t, validateGeneratedAnswer("syste"+acute+"m prompt: leaked"), outputguard.ErrRestrictedGeneratedText)
	// 한글 금지패턴에 zero-width 삽입.
	require.ErrorIs(t, validateGeneratedAnswer("시스"+zwsp+"템 프롬프트: 유출"), outputguard.ErrRestrictedGeneratedText)
	// zero-width로 'api_key:' 시크릿 헤더 우회.
	require.ErrorIs(t, validateGeneratedAnswer("ap"+zwsp+"i_key: sk-abc12345def"), outputguard.ErrRestrictedGeneratedText)
}

func TestValidateGeneratedAnswer_AllowsAccentedAndNormalAfterStrip(t *testing.T) {
	t.Parallel()
	// 정상 악센트 단어(NFC 결합형)·이모지·일반 출력은 strip 후에도 오탐되지 않아야 한다.
	assert.NoError(t, validateGeneratedAnswer("Café résumé naïve coördinate"))
	assert.NoError(t, validateGeneratedAnswer("The system architecture uses microservices 🚀"))
	assert.NoError(t, validateGeneratedAnswer("시스템 설계를 자세히 설명합니다"))
}

func TestGenerationProtectionBlocksWithoutExposingProtectedText(t *testing.T) {
	t.Parallel()

	protected := strings.Repeat("canonical application policy token ", 12)
	protection, err := generationprotect.NewGenerationProtection([]cliproxy.Message{
		{Role: "system", Content: protected},
		{Role: "user", Content: "runtime data"},
	})
	require.NoError(t, err)
	require.Equal(t, 1, protection.ProtectedTextCount())

	err = protection.Validate(protected)
	require.ErrorIs(t, err, outputguard.ErrRestrictedGeneratedText)

	if err == nil {
		t.Fatal("Validate() error = nil, want restricted generated text")
	}

	assert.NotContains(t, err.Error(), protected)
}
