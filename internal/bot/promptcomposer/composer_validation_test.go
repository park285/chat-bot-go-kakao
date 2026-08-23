package promptcomposer

import (
	"errors"
	"fmt"
	"strings"
	"testing"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testGuardResultUnsafe = "unsafe"
	testGuardResultSafe   = "safe"
)

type allowTestGuard struct{}

func (allowTestGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type keywordTestGuard struct {
	keyword  string
	err      error
	decision promptguard.Decision
	requests *[]promptguard.CheckRequest
}

func (g keywordTestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if g.requests != nil {
		*g.requests = append(*g.requests, req)
	}

	if strings.Contains(req.Text, g.keyword) {
		decision := g.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		evaluation := promptguard.Evaluation{Decision: decision}

		if g.err != nil {
			return evaluation, g.err
		}

		return evaluation, &promptguard.BlockedError{Decision: decision}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func TestValidationErrorWrapsCause(t *testing.T) {
	t.Parallel()

	cause := errors.New("guard blocked input")
	err := &ValidationError{cause: cause}

	require.ErrorIs(t, err, cause)
	assert.Equal(t, cause, err.Unwrap())
	assert.Contains(t, err.Error(), cause.Error())
}

func TestValidationCauseExtractsValidationErrorCause(t *testing.T) {
	t.Parallel()

	composer := &Composer{}
	cause := errors.New("bundle blocked")
	err := fmt.Errorf("outer: %w", &ValidationError{cause: cause})

	assert.Equal(t, cause, composer.ValidationCause(err))
	assert.NoError(t, composer.ValidationCause(errors.New("plain error")))
	assert.NoError(t, composer.ValidationCause(nil))
}

func TestComposeFiltersPersistentSessionFieldsBeforePromptAssembly(t *testing.T) {
	t.Parallel()

	const rejected = "review-me session injection"

	requests := make([]promptguard.CheckRequest, 0)
	composer := NewComposer(newPromptComposerTestPrompts(t), nil, keywordTestGuard{
		keyword: rejected, decision: promptguard.DecisionReview, requests: &requests,
	}, nil)

	messages, err := composer.Compose(session.Session{
		Summary: rejected,
		Turns: []session.Turn{
			{Role: messageRoleUser, Content: "safe prior question"},
			{Role: messageRoleAssistant, Content: rejected},
		},
	}, "current question")
	require.NoError(t, err)

	for _, message := range messages {
		assert.NotContains(t, message.Content, rejected)
	}

	persistent := make([]promptguard.CheckRequest, 0, 3)

	for _, request := range requests {
		if request.Source == promptguard.SourceSessionContext {
			persistent = append(persistent, request)
		}
	}

	require.Len(t, persistent, 3)

	for _, request := range persistent {
		assert.Equal(t, promptguard.EnforcementPersistent, request.Enforcement)
	}
}

func TestComposeWrapsGuardFailureInValidationError(t *testing.T) {
	t.Parallel()

	guardErr := errors.New("unsafe prompt")
	composer := NewComposer(newPromptComposerTestPrompts(t), nil, keywordTestGuard{
		keyword: testGuardResultUnsafe,
		err:     guardErr,
	}, nil)

	_, err := composer.Compose(session.Session{}, "please include unsafe content")

	require.Error(t, err)

	var validationErr *ValidationError

	require.ErrorAs(t, err, &validationErr)
	require.ErrorIs(t, err, guardErr)

	if validationErr == nil {
		t.Fatal("Compose() error is not a ValidationError")
	}

	assert.Contains(t, err.Error(), "validate prompt bundle")
	assert.Equal(t, validationErr.Unwrap(), composer.ValidationCause(err))
}

func TestStructuredComposerIncludesFinalOutputRules(t *testing.T) {
	t.Parallel()

	composer := NewStructuredComposer(newPromptComposerTestPrompts(t), nil, allowTestGuard{}, nil)
	messages, err := composer.Compose(session.Session{}, "hello")

	require.NoError(t, err)
	require.Len(t, messages, 6)
	assert.Equal(t, messageRoleSystem, messages[0].Role)
	assert.Equal(t, "system\nstructured system", messages[0].Content)
	assert.Equal(t, messageRoleDeveloper, messages[1].Role)
	assert.Equal(t, "structured developer shared", messages[1].Content)
	assert.Equal(t, messageRoleDeveloper, messages[2].Role)
	assert.Equal(t, "final output rules", messages[2].Content)
	assert.Equal(t, messageRoleDeveloper, messages[3].Role)
	assert.Equal(t, "역할: structured developer identity", messages[3].Content)
}

func TestComposerEmitsAnswerGuidanceAsDeveloperInstructions(t *testing.T) {
	t.Parallel()

	composer := NewComposer(newPromptComposerTestPrompts(t), &prompt.UserTemplateStore{}, allowTestGuard{}, nil)
	messages, err := composer.Compose(session.Session{}, "hello")

	require.NoError(t, err)
	require.Len(t, messages, 7)
	assert.Equal(t, messageRoleSystem, messages[0].Role)
	assert.Equal(t, messageRoleDeveloper, messages[1].Role)
	assert.Equal(t, messageRoleDeveloper, messages[2].Role)
	assert.Equal(t, messageRoleDeveloper, messages[3].Role)
	assert.Contains(t, messages[3].Content, "Answering guidance:")
	assert.Equal(t, messageRoleDeveloper, messages[4].Role)
	assert.Equal(t, "역할: developer identity", messages[4].Content)
	assert.Equal(t, messageRoleUser, messages[5].Role)
	assert.Equal(t, messageRoleUser, messages[6].Role)
}

func TestValidatePromptBundleRejectsNonCanonicalInstructionOrder(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		messages []cliproxy.Message
		want     string
	}{
		{
			name: "developer before invariant",
			messages: []cliproxy.Message{
				{Role: messageRoleDeveloper, Content: "developer"},
				{Role: messageRoleUser, Content: "user"},
			},
			want: "before invariant",
		},
		{
			name: "invariant after developer",
			messages: []cliproxy.Message{
				{Role: messageRoleSystem, Content: "invariant"},
				{Role: messageRoleDeveloper, Content: "developer"},
				{Role: messageRoleSystem, Content: "late invariant"},
			},
			want: "after developer or data",
		},
		{
			name: "developer after user",
			messages: []cliproxy.Message{
				{Role: messageRoleSystem, Content: "invariant"},
				{Role: messageRoleDeveloper, Content: "developer"},
				{Role: messageRoleUser, Content: "user"},
				{Role: messageRoleDeveloper, Content: "late developer"},
			},
			want: "after data",
		},
		{
			name: "missing developer",
			messages: []cliproxy.Message{
				{Role: messageRoleSystem, Content: "invariant"},
				{Role: messageRoleUser, Content: "user"},
			},
			want: "before developer",
		},
	}

	composer := &Composer{guard: allowTestGuard{}}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			err := composer.validatePromptBundle(tt.messages)
			require.Error(t, err)
			assert.Contains(t, err.Error(), tt.want)
		})
	}
}

func TestValidatePromptBundleAcceptsEmptyBundle(t *testing.T) {
	t.Parallel()

	composer := &Composer{}

	assert.NoError(t, composer.validatePromptBundle([]cliproxy.Message{}))
}

func newPromptComposerTestPrompts(t *testing.T) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(`
bot:
  system: "system"
  developer: "역할: developer identity\n\n[[developer_shared]]\n\ndeveloper shared"
  developer_guidance:
    context: "developer context"
    constraints: "developer constraints"
    desired_output: "developer desired output"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  structured:
    system: "structured system"
    developer: "역할: structured developer identity\n\n[[developer_shared]]\n\nstructured developer shared"
    time_context: "structured time context {currentTime}"
    developer_guidance:
      context: "structured developer context"
      constraints: "structured developer constraints"
      desired_output: "structured developer desired output"
  memory:
    header: "memory header"
    item: "- [{id}] score={score} importance={importance} date={createdAt} | {title} | {summary} [{tags}]"
    item_with_body: "- [{id}] score={score} importance={importance} date={createdAt} | {title} | {summary} | {body} [{tags}]"
`)
	require.NoError(t, err)

	return store
}
