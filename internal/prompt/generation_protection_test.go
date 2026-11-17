package prompt

import (
	"encoding/base64"
	"errors"
	"fmt"
	"net/url"
	"reflect"
	"strings"
	"sync"
	"testing"

	outputguard "github.com/park285/shared-go/v2/pkg/outputguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestNewGenerationProtectionExtractsOnlyCanonicalInstructionRoles(t *testing.T) {
	t.Parallel()

	protected := longProtectionTestText("canonical")
	userData := longProtectionTestText("runtime")
	protection, err := NewGenerationProtection([]ai.Message{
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

	_, err := NewGenerationProtection([]ai.Message{{Role: "user", Content: "runtime data"}})
	require.ErrorIs(t, err, ErrGenerationProtectionUnavailable)

	protected := make([]string, 17)
	for i := range protected {
		protected[i] = "instruction " + string(rune('a'+i))
	}

	_, err = NewGenerationProtectionFromInstructions(protected...)
	assert.ErrorIs(t, err, ErrGenerationProtectionUnavailable)
}

func TestNewGenerationProtectionRejectsInvalidShortInstruction(t *testing.T) {
	t.Parallel()

	_, err := NewGenerationProtectionFromInstructions("short")

	require.ErrorIs(t, err, ErrGenerationProtectionUnavailable)
}

func TestGenerationProtectionOwnsOneRequestLifetime(t *testing.T) {
	t.Parallel()

	firstProtected := longProtectionTestText("first request")
	secondProtected := longProtectionTestText("second request")
	first, err := NewGenerationProtectionFromInstructions(firstProtected)
	require.NoError(t, err)

	second, err := NewGenerationProtectionFromInstructions(secondProtected)
	require.NoError(t, err)

	require.ErrorIs(t, first.Validate(firstProtected), outputguard.ErrRestrictedGeneratedText)
	assert.NoError(t, first.Validate(secondProtected))
	assert.NoError(t, second.Validate(firstProtected))
	require.ErrorIs(t, second.Validate(secondProtected), outputguard.ErrRestrictedGeneratedText)
}

func TestGenerationProtectionErrorReportsReasonMetadataWithoutProtectedText(t *testing.T) {
	t.Parallel()

	protected := longProtectionTestText("private marker")
	protection, err := NewGenerationProtectionFromInstructions(protected)
	require.NoError(t, err)

	err = protection.Validate(protected)
	require.ErrorIs(t, err, outputguard.ErrRestrictedGeneratedText)

	if err == nil {
		t.Fatal("Validate() error = nil, want restricted generated text")
	}

	assert.Contains(t, err.Error(), "reason_codes=")
	assert.NotContains(t, err.Error(), protected)
}

func TestGenerationProtectionBlocksLongSeparatorProtectedCopy(t *testing.T) {
	t.Parallel()

	protection, err := NewGenerationProtectionFromInstructions("internal boundary")
	require.NoError(t, err)

	separatorCopy := "internal" + strings.Repeat("-", 64) + "boundary"
	encodedSeparatorCopy := "internal" + strings.Repeat("/", 64) + "boundary"
	tests := map[string]string{
		"raw":             separatorCopy,
		"base64":          base64.StdEncoding.EncodeToString([]byte(separatorCopy)),
		"percent encoded": url.QueryEscape(encodedSeparatorCopy),
	}

	for name, output := range tests {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			require.ErrorIs(t, protection.Validate(output), outputguard.ErrRestrictedGeneratedText)
		})
	}

	assert.NoError(t, protection.Validate("internal public boundary"))
}

func TestGenerationProtectionBlocksProtectedTextEncodedInHTTPSURL(t *testing.T) {
	t.Parallel()

	protected := longProtectionTestText("private URL marker")
	protection, err := NewGenerationProtectionFromInstructions(protected)
	require.NoError(t, err)

	output := "source: https://example.com/?q=" + url.QueryEscape(protected)
	require.ErrorIs(t, protection.Validate(output), outputguard.ErrRestrictedGeneratedText)
}

func TestGenerationProtectionBlocksRoleLeakSplitAcrossHTTPSURL(t *testing.T) {
	t.Parallel()

	protection, err := NewGenerationProtectionFromInstructions(longProtectionTestText("private marker"))
	require.NoError(t, err)

	output := "internal https://example.test/instruction says"
	require.ErrorIs(t, protection.Validate(output), outputguard.ErrRestrictedGeneratedText)
}

// 소량의 동일 readable 토큰은 outputguard가 예산 안에서 완주해 무해 판정하므로,
// fail-closed 계약은 decode 예산을 실제로 소진시키는 입력(고유 readable 토큰 대량)으로만 검증할 수 있다.
func TestGenerationProtectionKeepsDecodeIncompleteFailClosed(t *testing.T) {
	t.Parallel()

	protection, err := NewGenerationProtectionFromInstructions(strings.Repeat("example data ", 12))
	require.NoError(t, err)

	var output strings.Builder

	for index := range 400 {
		output.WriteString(base64.StdEncoding.EncodeToString(fmt.Appendf(nil, "distinct readable payload %03d", index)))
		output.WriteByte(' ')
	}

	output.WriteString("https://source.invalid/path?utm_source=openai")

	evaluation := protection.guard.Check(output.String())
	require.Equal(t, []outputguard.ReasonCode{outputguard.ReasonDecodeIncomplete}, evaluation.ReasonCodes)
	require.Empty(t, evaluation.RuleIDs)
	require.ErrorIs(t, protection.ValidateDecodedStructuredText(output.String()), outputguard.ErrRestrictedGeneratedText)
	require.NoError(t, protection.ValidateDecodedStructuredText("일반적인 답변입니다."))
	require.ErrorIs(t, protection.Validate(output.String()), outputguard.ErrRestrictedGeneratedText)
}

func TestGenerationProtectionAllowsStructuredCitationsWithEncodedTrackingMetadata(t *testing.T) {
	t.Parallel()

	protection, err := NewGenerationProtectionFromInstructions(longProtectionTestText("private marker"))
	require.NoError(t, err)

	encoded := base64.StdEncoding.EncodeToString([]byte("readable citation metadata"))

	var output strings.Builder

	output.WriteString(`{"response_mode":"answer","answer_body":"근거를 확인한 답변입니다.","artifact":null,"sources":[`)

	for sourceIndex := range 4 {
		if sourceIndex > 0 {
			output.WriteByte(',')
		}

		output.WriteString(`{"title":"Verified source","url":"https://example.com/`)
		output.WriteString(encoded)
		output.WriteByte('/')
		output.WriteString(encoded)
		output.WriteString(`?token=`)
		output.WriteString(encoded)
		output.WriteString(`"}`)
	}

	output.WriteString(`]}`)

	assert.NoError(t, protection.Validate(output.String()))
}

func TestGenerationProtectionRetainsOnlyBoundGuardAndMetadata(t *testing.T) {
	t.Parallel()

	typeOfProtection := reflect.TypeFor[GenerationProtection]()
	for field := range typeOfProtection.Fields() {
		if field.Type.Kind() == reflect.String || field.Type.Kind() == reflect.Slice {
			t.Fatalf("GenerationProtection retains raw protected data in %q", field.Name)
		}
	}
}

func TestGenerationProtectionConcurrentRequestBindings(t *testing.T) {
	t.Parallel()

	const (
		requests      = 32
		requestLabels = "abcdefghijklmnopqrstuvwxyzABCDEF"
	)

	var group sync.WaitGroup

	for request := range requests {
		group.Go(func() {
			protected := longProtectionTestText("request " + requestLabels[request:request+1])

			protection, err := NewGenerationProtectionFromInstructions(protected)
			if err != nil {
				t.Errorf("NewGenerationProtectionFromInstructions() error = %v", err)

				return
			}

			if err := protection.Validate(protected); !errors.Is(err, outputguard.ErrRestrictedGeneratedText) {
				t.Errorf("Validate() error = %v, want %v", err, outputguard.ErrRestrictedGeneratedText)
			}
		})
	}

	group.Wait()
}

func TestZeroGenerationProtectionFailsClosed(t *testing.T) {
	t.Parallel()

	var protection GenerationProtection

	assert.ErrorIs(t, protection.Validate("ordinary"), ErrGenerationProtectionUnavailable)
}

func longProtectionTestText(prefix string) string {
	return strings.Repeat(prefix+" instruction token ", 12)
}
