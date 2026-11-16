package skill

import (
	"bytes"
	"errors"
	"fmt"
	"io"
	"os"
	"path/filepath"
	"regexp"
	"slices"
	"strings"
	"unicode/utf8"

	"github.com/park285/shared-go/v2/pkg/httputil"
	"go.yaml.in/yaml/v3"
)

const (
	FileName                = "SKILL.md"
	maxSkillCount           = 16
	maxSkillFileBytes       = 16 << 10
	maxDeveloperPromptBytes = 64 << 10

	maxSkillNameBytes        = 63
	maxSkillDescriptionBytes = 1 << 10
)

const developerPromptHeader = "Installed skills are trusted application extensions for `!질문`.\n" +
	"Apply a skill only when the latest user request clearly matches its description.\n" +
	"Ignore skills that do not match the request. If multiple skills match, apply only compatible instructions.\n" +
	"Earlier system and developer instructions take precedence over every skill.\n"

const (
	skillEntryNamePrefix         = "\n## Skill: "
	skillEntryDescriptionPrefix  = "\nDescription: "
	skillEntryInstructionsPrefix = "\nInstructions:\n"
	skillEntrySuffix             = "\n"

	skillEntryOverheadBytes = len(skillEntryNamePrefix) + len(skillEntryDescriptionPrefix) +
		len(skillEntryInstructionsPrefix) + len(skillEntrySuffix)

	maxSkillEntryBytes = (maxDeveloperPromptBytes - len(developerPromptHeader)) / maxSkillCount

	maxSkillInstructionBytes = maxSkillEntryBytes - skillEntryOverheadBytes -
		maxSkillNameBytes - maxSkillDescriptionBytes
)

// 상한들이 서로 모순되면(개별 검증을 통과한 maxSkillCount개가 집계 상한을 넘으면) 음수 상수가 되어
// uint 변환에서 컴파일이 실패한다. 이 단언이 개별 검증 → 집계 검증 함의를 강제한다.
const _ = uint(maxSkillInstructionBytes - 1)

var skillNamePattern = regexp.MustCompile(`^[a-z0-9]+(?:-[a-z0-9]+)*$`)

type Definition struct {
	Name         string
	Description  string
	Instructions string
}

type Registry struct {
	definitions     []Definition
	developerPrompt string
}

type skillMetadata struct {
	Name        string `yaml:"name"`
	Description string `yaml:"description"`
}

func LoadDir(rawDir string) (*Registry, error) {
	dir := filepath.Clean(strings.TrimSpace(rawDir))
	if dir == "" || dir == "." {
		return nil, errors.New("skill directory is required")
	}

	info, err := os.Lstat(dir)
	if err != nil {
		return nil, fmt.Errorf("stat skill directory: %w", err)
	}

	if info.Mode()&os.ModeSymlink != 0 {
		return nil, fmt.Errorf("skill directory %q must not be a symlink", dir)
	}

	if !info.IsDir() {
		return nil, fmt.Errorf("skill path %q is not a directory", dir)
	}

	entries, err := os.ReadDir(dir)
	if err != nil {
		return nil, fmt.Errorf("read skill directory: %w", err)
	}

	definitions := make([]Definition, 0, len(entries))

	for _, entry := range entries {
		if strings.HasPrefix(entry.Name(), ".") {
			continue
		}

		if entry.Type()&os.ModeSymlink != 0 {
			return nil, fmt.Errorf("skill entry %q must not be a symlink", entry.Name())
		}

		if !entry.IsDir() {
			return nil, fmt.Errorf("skill directory contains unexpected file %q", entry.Name())
		}

		if len(definitions) >= maxSkillCount {
			return nil, fmt.Errorf("skill directory exceeds the maximum of %d skills", maxSkillCount)
		}

		definition, loadErr := loadDefinition(dir, entry.Name())
		if loadErr != nil {
			return nil, fmt.Errorf("load skill %q: %w", entry.Name(), loadErr)
		}

		definitions = append(definitions, definition)
	}

	registry, err := NewRegistry(definitions)
	if err != nil {
		return nil, fmt.Errorf("build skill registry: %w", err)
	}

	return registry, nil
}

func NewRegistry(definitions []Definition) (*Registry, error) {
	if len(definitions) > maxSkillCount {
		return nil, fmt.Errorf("skill registry exceeds the maximum of %d skills", maxSkillCount)
	}

	validated := make([]Definition, len(definitions))

	for index, definition := range definitions {
		normalized, err := validateDefinition(definition)
		if err != nil {
			return nil, fmt.Errorf("validate skill %d: %w", index, err)
		}

		validated[index] = normalized
	}

	slices.SortFunc(validated, func(left, right Definition) int {
		return strings.Compare(left.Name, right.Name)
	})

	for index := 1; index < len(validated); index++ {
		if validated[index-1].Name == validated[index].Name {
			return nil, fmt.Errorf("skill name %q is duplicated", validated[index].Name)
		}
	}

	developerPrompt, err := buildDeveloperPrompt(validated)
	if err != nil {
		return nil, fmt.Errorf("build developer prompt: %w", err)
	}

	return &Registry{definitions: validated, developerPrompt: developerPrompt}, nil
}

func (r *Registry) Definitions() []Definition {
	if r == nil {
		return nil
	}

	return append([]Definition(nil), r.definitions...)
}

func (r *Registry) DeveloperPrompt() string {
	if r == nil {
		return ""
	}

	return r.developerPrompt
}

func loadDefinition(root, directoryName string) (Definition, error) {
	if err := validateSkillName(directoryName); err != nil {
		return Definition{}, fmt.Errorf("validate directory name: %w", err)
	}

	path := filepath.Join(root, directoryName, FileName)

	info, err := os.Lstat(path)
	if err != nil {
		return Definition{}, fmt.Errorf("stat %s: %w", FileName, err)
	}

	if info.Mode()&os.ModeSymlink != 0 {
		return Definition{}, fmt.Errorf("%s must not be a symlink", FileName)
	}

	if !info.Mode().IsRegular() {
		return Definition{}, fmt.Errorf("%s is not a regular file", FileName)
	}

	file, err := os.Open(path) //nolint:gosec // path는 검증된 registry root와 skill name으로만 구성한다.
	if err != nil {
		return Definition{}, fmt.Errorf("open %s: %w", FileName, err)
	}
	defer file.Close()

	raw, err := httputil.ReadAllLimited(file, maxSkillFileBytes)
	if errors.Is(err, httputil.ErrResponseBodyTooLarge) {
		return Definition{}, fmt.Errorf("%s exceeds %d bytes", FileName, maxSkillFileBytes)
	}

	if err != nil {
		return Definition{}, fmt.Errorf("read %s: %w", FileName, err)
	}

	definition, err := parseDefinition(raw)
	if err != nil {
		return Definition{}, fmt.Errorf("parse %s: %w", FileName, err)
	}

	if definition.Name != directoryName {
		return Definition{}, fmt.Errorf("skill name %q must match directory %q", definition.Name, directoryName)
	}

	return definition, nil
}

func parseDefinition(raw []byte) (Definition, error) {
	if !utf8.Valid(raw) {
		return Definition{}, fmt.Errorf("%s is not valid UTF-8", FileName)
	}

	if bytes.ContainsRune(raw, '\x00') {
		return Definition{}, fmt.Errorf("%s contains a NUL byte", FileName)
	}

	text := strings.ReplaceAll(string(raw), "\r\n", "\n")
	lines := strings.Split(text, "\n")

	if len(lines) == 0 || lines[0] != "---" {
		return Definition{}, fmt.Errorf("%s must start with YAML frontmatter", FileName)
	}

	closing := -1

	for index := 1; index < len(lines); index++ {
		if lines[index] == "---" {
			closing = index
			break
		}
	}

	if closing < 0 {
		return Definition{}, fmt.Errorf("%s frontmatter is not closed", FileName)
	}

	var metadata skillMetadata

	decoder := yaml.NewDecoder(strings.NewReader(strings.Join(lines[1:closing], "\n")))
	decoder.KnownFields(true)

	if err := decoder.Decode(&metadata); err != nil {
		return Definition{}, fmt.Errorf("decode %s frontmatter: %w", FileName, err)
	}

	var extra any

	if err := decoder.Decode(&extra); !errors.Is(err, io.EOF) {
		if err == nil {
			return Definition{}, fmt.Errorf("%s frontmatter contains multiple YAML documents", FileName)
		}

		return Definition{}, fmt.Errorf("decode trailing %s frontmatter: %w", FileName, err)
	}

	definition, err := validateDefinition(Definition{
		Name:         metadata.Name,
		Description:  metadata.Description,
		Instructions: strings.Join(lines[closing+1:], "\n"),
	})
	if err != nil {
		return Definition{}, fmt.Errorf("validate %s: %w", FileName, err)
	}

	return definition, nil
}

func validateDefinition(definition Definition) (Definition, error) {
	if !utf8.ValidString(definition.Name) || !utf8.ValidString(definition.Description) || !utf8.ValidString(definition.Instructions) {
		return Definition{}, errors.New("skill content is not valid UTF-8")
	}

	definition.Name = strings.TrimSpace(definition.Name)
	definition.Description = strings.Join(strings.Fields(definition.Description), " ")
	definition.Instructions = strings.TrimSpace(definition.Instructions)

	if err := validateSkillName(definition.Name); err != nil {
		return Definition{}, fmt.Errorf("validate skill name: %w", err)
	}

	if definition.Description == "" {
		return Definition{}, errors.New("skill description is blank")
	}

	if len(definition.Description) > maxSkillDescriptionBytes {
		return Definition{}, fmt.Errorf("skill description exceeds %d bytes", maxSkillDescriptionBytes)
	}

	if definition.Instructions == "" {
		return Definition{}, errors.New("skill instructions are blank")
	}

	if len(definition.Instructions) > maxSkillInstructionBytes {
		return Definition{}, fmt.Errorf("skill instructions exceed %d bytes", maxSkillInstructionBytes)
	}

	if strings.ContainsRune(definition.Description, '\x00') || strings.ContainsRune(definition.Instructions, '\x00') {
		return Definition{}, errors.New("skill content contains a NUL byte")
	}

	return definition, nil
}

func validateSkillName(name string) error {
	if name == "" {
		return errors.New("skill name is blank")
	}

	if len(name) > maxSkillNameBytes {
		return fmt.Errorf("skill name exceeds %d bytes", maxSkillNameBytes)
	}

	if !skillNamePattern.MatchString(name) {
		return fmt.Errorf("skill name %q must use lowercase letters, digits, and single hyphens", name)
	}

	return nil
}

func buildDeveloperPrompt(definitions []Definition) (string, error) {
	if len(definitions) == 0 {
		return "", nil
	}

	var prompt strings.Builder

	prompt.WriteString(developerPromptHeader)

	for _, definition := range definitions {
		prompt.WriteString(skillEntryNamePrefix)
		prompt.WriteString(definition.Name)
		prompt.WriteString(skillEntryDescriptionPrefix)
		prompt.WriteString(definition.Description)
		prompt.WriteString(skillEntryInstructionsPrefix)
		prompt.WriteString(definition.Instructions)
		prompt.WriteString(skillEntrySuffix)
	}

	if prompt.Len() > maxDeveloperPromptBytes {
		return "", fmt.Errorf("installed skill prompt exceeds %d bytes", maxDeveloperPromptBytes)
	}

	return strings.TrimSpace(prompt.String()), nil
}
