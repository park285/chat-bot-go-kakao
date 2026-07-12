package generationprotect

import (
	"strings"
	"testing"

	outputguard "github.com/park285/shared-go/pkg/outputguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestNewGenerationProtectionExtractsOnlyCanonicalInstructionRoles(t *testing.T) {
	t.Parallel()

	protected := longProtectionTestText("canonical")
	userData := longProtectionTestText("runtime")
	protection, err := NewGenerationProtection([]cliproxy.Message{
		{Role: "system", Content: protected},
		{Role: "developer", Content: "developer constraints"},
		{Role: "user", Content: userData},
	})

	require.NoError(t, err)
	assert.Equal(t, 2, protection.ProtectedTextCount())
	require.ErrorIs(t, protection.Validate(protected), outputguard.ErrRestrictedGeneratedText)
	assert.NoError(t, protection.Validate(userData))
}

func TestNewGenerationProtectionRejectsEmptyAndOversizeSets(t *testing.T) {
	t.Parallel()

	_, err := NewGenerationProtection([]cliproxy.Message{{Role: "user", Content: "runtime data"}})
	require.ErrorIs(t, err, ErrGenerationProtectionUnavailable)

	protected := make([]string, 17)
	for i := range protected {
		protected[i] = "instruction " + string(rune('a'+i))
	}

	_, err = NewFromInstructionTexts(protected...)
	assert.ErrorIs(t, err, ErrGenerationProtectionUnavailable)
}

func TestZeroGenerationProtectionFailsClosed(t *testing.T) {
	t.Parallel()

	var protection GenerationProtection

	assert.ErrorIs(t, protection.Validate("ordinary"), ErrGenerationProtectionUnavailable)
}

func longProtectionTestText(prefix string) string {
	return strings.Repeat(prefix+" instruction token ", 12)
}
