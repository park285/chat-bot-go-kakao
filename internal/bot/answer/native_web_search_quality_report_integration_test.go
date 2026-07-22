//go:build integration

package answer

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestNativeQualityFailuresSeparatesContractAndSemanticVerdicts(t *testing.T) {
	t.Parallel()

	for _, testCase := range []struct {
		name            string
		report          nativeQualityReport
		contractFailure bool
		qualityFailure  bool
	}{
		{name: "pass", report: nativeQualityReport{ContractPassed: true, QualityVerdict: "PASS"}},
		{name: "semantic fail", report: nativeQualityReport{ContractPassed: true, QualityVerdict: "FAIL"}, qualityFailure: true},
		{name: "contract fail", report: nativeQualityReport{QualityVerdict: "NOT_EVALUATED"}, contractFailure: true},
		{name: "contract fail with stale semantic fail", report: nativeQualityReport{QualityVerdict: "FAIL"}, contractFailure: true},
	} {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			contractFailure, qualityFailure := nativeQualityFailures(testCase.report)
			if contractFailure != testCase.contractFailure || qualityFailure != testCase.qualityFailure {
				t.Fatalf(
					"nativeQualityFailures() = (%t, %t), want (%t, %t)",
					contractFailure,
					qualityFailure,
					testCase.contractFailure,
					testCase.qualityFailure,
				)
			}
		})
	}
}

func TestRecordNativeQualityAnswerRejectsFailedCompletionText(t *testing.T) {
	t.Parallel()

	report := nativeQualityReport{}
	completionErr := errors.New("generation guard rejected completion")
	err := recordNativeQualityAnswer(
		&report,
		cliproxy.CompletionResult{Text: "protected prompt material"},
		completionErr,
	)
	if !errors.Is(err, completionErr) {
		t.Fatalf("recordNativeQualityAnswer() error = %v, want %v", err, completionErr)
	}
	if report.Answer != "" || report.AnswerBytes != 0 {
		t.Fatalf("failed completion text was recorded: answer=%q bytes=%d", report.Answer, report.AnswerBytes)
	}
}

func TestRecordNativeQualityAnswerStoresSuccessfulCompletionText(t *testing.T) {
	t.Parallel()

	report := nativeQualityReport{}
	if err := recordNativeQualityAnswer(
		&report,
		cliproxy.CompletionResult{Text: "safe answer"},
		nil,
	); err != nil {
		t.Fatalf("recordNativeQualityAnswer() error = %v", err)
	}
	if report.Answer != "safe answer" || report.AnswerBytes != len("safe answer") {
		t.Fatalf("successful completion text = (%q, %d)", report.Answer, report.AnswerBytes)
	}
}

func TestRecordNativeQualityAnswerExtractsStructuredBodyAndCitationCount(t *testing.T) {
	t.Parallel()

	report := nativeQualityReport{}
	result := cliproxy.CompletionResult{
		Text:      `{"response_mode":"answer","answer_body":"검증된 본문","artifact":null,"search_status":"not_applicable","related_concepts":[],"sources":[{"title":"Candidate","url":"https://example.com/candidate"}]}`,
		Citations: cliproxy.CitationMetadata{{Title: "Official", URL: "https://example.com/source"}},
	}

	if err := recordNativeQualityAnswer(&report, result, nil); err != nil {
		t.Fatalf("recordNativeQualityAnswer() error = %v", err)
	}
	if report.Answer != "검증된 본문" || report.AnswerCitationCount != 1 || report.AnswerSourceCandidateCount != 1 {
		t.Fatalf("structured answer report = %#v", report)
	}
}
