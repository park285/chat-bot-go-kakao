package moderncheck

type GrepRule struct {
	Description string
	Patterns    []string
	FileGlobs   []string
}

func GrepRules() []GrepRule {
	return []GrepRule{
		{
			Description: "io/ioutil must not be used",
			Patterns:    []string{"io/ioutil"},
			FileGlobs:   []string{"*.go"},
		},
		{
			Description: "GOEXPERIMENT=greenteagc must be removed on Go 1.26",
			Patterns:    []string{"GOEXPERIMENT=greenteagc", "greenteagc"},
			FileGlobs:   []string{"*.go", "*.sh", "*.yml", "*.yaml", ".env*", "Dockerfile*", "**/Dockerfile*", "docker-compose*.yml", "go.mod", "go.sum"},
		},
		{
			Description: "hostport fmt.Sprintf pattern must be removed",
			Patterns:    []string{`fmt.Sprintf("%s:%d"`},
			FileGlobs:   []string{"*.go"},
		},
		{
			Description: "addr colon detection must be removed",
			Patterns:    []string{`strings.Contains(addr, ":")`},
			FileGlobs:   []string{"*.go"},
		},
	}
}
