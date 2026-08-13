package skill

import (
	"fmt"
	"strings"
	"testing"
)

func TestWorstCaseSkillSetFitsDeveloperPromptBudget(t *testing.T) {
	definitions := make([]Definition, 0, maxSkillCount)
	for index := range maxSkillCount {
		definitions = append(definitions, maxSizedDefinition(index))
	}

	registry, err := NewRegistry(definitions)
	if err != nil {
		t.Fatalf("NewRegistry() error = %v, want per-skill limits to imply the aggregate limit", err)
	}

	prompt := registry.DeveloperPrompt()
	if len(prompt) > maxDeveloperPromptBytes {
		t.Fatalf("DeveloperPrompt() = %d bytes, want <= %d", len(prompt), maxDeveloperPromptBytes)
	}
}

func TestValidateDefinitionRejectsOversizedFields(t *testing.T) {
	tests := []struct {
		name       string
		mutate     func(Definition) Definition
		wantErrSub string
	}{
		{
			name:       "description over byte budget",
			mutate:     func(d Definition) Definition { return withDescription(d, maxSkillDescriptionBytes+1) },
			wantErrSub: fmt.Sprintf("skill description exceeds %d bytes", maxSkillDescriptionBytes),
		},
		{
			name:       "instructions over byte budget",
			mutate:     func(d Definition) Definition { return withInstructions(d, maxSkillInstructionBytes+1) },
			wantErrSub: fmt.Sprintf("skill instructions exceed %d bytes", maxSkillInstructionBytes),
		},
		{
			name:       "name over byte budget",
			mutate:     func(d Definition) Definition { d.Name = strings.Repeat("a", maxSkillNameBytes+1); return d },
			wantErrSub: fmt.Sprintf("skill name exceeds %d bytes", maxSkillNameBytes),
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			_, err := validateDefinition(test.mutate(maxSizedDefinition(0)))
			if err == nil || !strings.Contains(err.Error(), test.wantErrSub) {
				t.Fatalf("validateDefinition() error = %v, want substring %q", err, test.wantErrSub)
			}
		})
	}
}

func maxSizedDefinition(index int) Definition {
	definition := Definition{Name: fmt.Sprintf("%s%03d", strings.Repeat("a", maxSkillNameBytes-3), index)}

	definition = withDescription(definition, maxSkillDescriptionBytes)

	return withInstructions(definition, maxSkillInstructionBytes)
}

func withDescription(definition Definition, size int) Definition {
	definition.Description = strings.Repeat("d", size)
	return definition
}

func withInstructions(definition Definition, size int) Definition {
	definition.Instructions = strings.Repeat("i", size)
	return definition
}
