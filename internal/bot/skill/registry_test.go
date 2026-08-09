package skill

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestLoadDirBuildsDeterministicDeveloperPrompt(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	writeTestSkill(t, dir, "zeta-skill", "Zeta domain queries", "Follow the zeta workflow.")
	writeTestSkill(t, dir, "alpha-skill", "Alpha domain queries", "Follow the alpha workflow.")

	registry, err := LoadDir(dir)
	if err != nil {
		t.Fatalf("LoadDir() error = %v", err)
	}

	definitions := registry.Definitions()
	if len(definitions) != 2 {
		t.Fatalf("Definitions() length = %d, want 2", len(definitions))
	}

	if definitions[0].Name != "alpha-skill" || definitions[1].Name != "zeta-skill" {
		t.Fatalf("Definitions() names = [%q %q], want sorted", definitions[0].Name, definitions[1].Name)
	}

	prompt := registry.DeveloperPrompt()

	for _, want := range []string{
		"Apply a skill only when the latest user request clearly matches its description.",
		"## Skill: alpha-skill",
		"Description: Alpha domain queries",
		"Follow the alpha workflow.",
		"## Skill: zeta-skill",
		"Follow the zeta workflow.",
	} {
		if !strings.Contains(prompt, want) {
			t.Fatalf("DeveloperPrompt() missing %q: %q", want, prompt)
		}
	}

	if strings.Index(prompt, "## Skill: alpha-skill") > strings.Index(prompt, "## Skill: zeta-skill") {
		t.Fatalf("DeveloperPrompt() order is not deterministic: %q", prompt)
	}

	definitions[0].Instructions = "mutated"

	freshDefinitions := registry.Definitions()

	if len(freshDefinitions) != 2 {
		t.Fatalf("fresh Definitions() length = %d, want 2", len(freshDefinitions))
	}

	if freshDefinitions[0].Instructions == "mutated" {
		t.Fatal("Definitions() exposed mutable registry state")
	}
}

func TestLoadDirAcceptsEmptyDirectory(t *testing.T) {
	t.Parallel()

	registry, err := LoadDir(t.TempDir())
	if err != nil {
		t.Fatalf("LoadDir() error = %v", err)
	}

	if len(registry.Definitions()) != 0 {
		t.Fatalf("Definitions() = %#v, want empty", registry.Definitions())
	}

	if registry.DeveloperPrompt() != "" {
		t.Fatalf("DeveloperPrompt() = %q, want empty", registry.DeveloperPrompt())
	}
}

func TestLoadDirRejectsInvalidSkillAssets(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		dirName string
		body    string
		wantErr string
	}{
		{
			name:    "missing frontmatter",
			dirName: "plain",
			body:    "instructions only",
			wantErr: "frontmatter",
		},
		{
			name:    "directory mismatch",
			dirName: "expected-name",
			body:    testSkillMarkdown("different-name", "Description", "Instructions"),
			wantErr: "must match directory",
		},
		{
			name:    "unknown metadata field",
			dirName: "unknown-field",
			body: "---\nname: unknown-field\ndescription: Description\ntrigger: hidden\n---\n" +
				"Instructions\n",
			wantErr: "field trigger not found",
		},
		{
			name:    "blank description",
			dirName: "blank-description",
			body:    testSkillMarkdown("blank-description", "   ", "Instructions"),
			wantErr: "description is blank",
		},
		{
			name:    "blank instructions",
			dirName: "blank-instructions",
			body:    testSkillMarkdown("blank-instructions", "Description", "   "),
			wantErr: "instructions are blank",
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			dir := t.TempDir()
			skillDir := filepath.Join(dir, test.dirName)

			if err := os.MkdirAll(skillDir, 0o750); err != nil {
				t.Fatalf("MkdirAll() error = %v", err)
			}

			if err := os.WriteFile(filepath.Join(skillDir, FileName), []byte(test.body), 0o600); err != nil {
				t.Fatalf("WriteFile() error = %v", err)
			}

			_, err := LoadDir(dir)
			if err == nil || !strings.Contains(err.Error(), test.wantErr) {
				t.Fatalf("LoadDir() error = %v, want containing %q", err, test.wantErr)
			}
		})
	}
}

func TestLoadDirRejectsSkillFileSymlink(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	target := filepath.Join(dir, "target.md")

	if err := os.WriteFile(target, []byte(testSkillMarkdown("linked", "Description", "Instructions")), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	skillDir := filepath.Join(dir, "linked")
	if err := os.MkdirAll(skillDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	if err := os.Symlink(target, filepath.Join(skillDir, FileName)); err != nil {
		t.Fatalf("Symlink() error = %v", err)
	}

	_, err := LoadDir(dir)
	if err == nil || !strings.Contains(err.Error(), "must not be a symlink") {
		t.Fatalf("LoadDir() error = %v, want symlink rejection", err)
	}
}

func writeTestSkill(t *testing.T, root, name, description, instructions string) {
	t.Helper()

	dir := filepath.Join(root, name)
	if err := os.MkdirAll(dir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	if err := os.WriteFile(filepath.Join(dir, FileName), []byte(testSkillMarkdown(name, description, instructions)), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}
}

func testSkillMarkdown(name, description, instructions string) string {
	return "---\nname: " + name + "\ndescription: " + description + "\n---\n" + instructions + "\n"
}
