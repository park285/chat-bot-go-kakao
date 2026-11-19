package dbmigrate

import (
	"bytes"
	"errors"
	"fmt"
	"io/fs"
	"regexp"
	"slices"
	"strconv"
	"strings"

	shareddb "github.com/park285/shared-go/v2/pkg/dbmigrate"

	"github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

type release struct {
	files       fs.FS
	names       []string
	checks      []stepRequirement
	runtimeRole string
}

type stepRequirement struct {
	index int
	query string
}

var stepName = regexp.MustCompile(`^\d{4}_[a-z0-9_]+\.sql$`)

func loadRelease(files, requirements fs.FS) (release, error) {
	entries, err := fs.ReadDir(files, ".")
	if err != nil {
		return release{}, fmt.Errorf("list active migrations: %w", err)
	}

	for _, entry := range entries {
		if entry.Name() == shareddb.ManifestName && !entry.Type().IsRegular() {
			return release{}, errors.New("migration manifest must be a regular file")
		}
	}

	names, err := shareddb.Manifest(files)
	if err != nil {
		return release{}, fmt.Errorf("read active migrations: %w", err)
	}

	if names[0] != migrations.BaselineName {
		return release{}, errors.New("active manifest must start at the ChatBotGo baseline")
	}

	i := 0

	for _, entry := range entries {
		name := entry.Name()
		if !strings.HasSuffix(name, ".sql") {
			continue
		}

		if !entry.Type().IsRegular() || !stepName.MatchString(name) || i == len(names) || name != names[i] {
			return release{}, fmt.Errorf("migration file %q does not match the ordered manifest", name)
		}

		number, parseErr := strconv.Atoi(name[:4])
		if parseErr != nil || number != 55+i {
			return release{}, fmt.Errorf("non-consecutive migration %q", name)
		}

		i++
	}

	if i != len(names) {
		return release{}, fmt.Errorf("missing migration file %q", names[i])
	}

	checks, err := loadRequirements(requirements, names)
	if err != nil {
		return release{}, err
	}

	return release{files: files, names: names, checks: checks}, nil
}

func loadRequirements(files fs.FS, names []string) ([]stepRequirement, error) {
	entries, err := fs.ReadDir(files, "queries")
	if err != nil {
		return nil, fmt.Errorf("list schema requirements: %w", err)
	}

	var checks []stepRequirement

	for _, entry := range entries {
		step, found := strings.CutPrefix(entry.Name(), "after_")
		if !found {
			continue
		}

		i, ok := slices.BinarySearch(names, step)
		if !ok || i == 0 || !entry.Type().IsRegular() {
			return nil, fmt.Errorf("schema requirement %q has no regular increment", entry.Name())
		}

		raw, err := fs.ReadFile(files, "queries/"+entry.Name())
		if err != nil {
			return nil, fmt.Errorf("read schema requirement %q: %w", entry.Name(), err)
		}

		if len(bytes.TrimSpace(raw)) == 0 {
			return nil, fmt.Errorf("empty schema requirement %q", entry.Name())
		}

		checks = append(checks, stepRequirement{index: i, query: string(raw)})
	}

	return checks, nil
}

func stepBlock(sql []byte) (string, error) {
	if len(bytes.TrimSpace(sql)) == 0 {
		return "", errors.New("empty migration SQL")
	}

	outer := absentDelimiter(sql, "$chatbotgo_step")
	inner := absentDelimiter(sql, "$chatbotgo_sql")

	return "SET LOCAL search_path TO public, pg_temp; SET LOCAL check_function_bodies TO on; DO " + outer + " BEGIN EXECUTE " + inner + string(sql) + inner + "; END " + outer, nil
}

func absentDelimiter(sql []byte, prefix string) string {
	for {
		tag := prefix + "$"
		if !bytes.Contains(sql, []byte(tag)) {
			return tag
		}

		prefix += "_"
	}
}
