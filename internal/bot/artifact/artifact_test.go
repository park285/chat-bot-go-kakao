package artifact

import (
	"encoding/csv"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestPrepareHTMLPreservesApprovedContentAndDropsUnsafeURLs(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "report.html",
		Content:  `<section onclick="steal()"><h1>보고서</h1><script>alert(1)</script><p style="background:url(https://evil.example/x)">본문</p><a href="javascript:alert(1)">unsafe</a><a href="https://example.com/report">source</a><img src="https://evil.example/pixel"><img src="data:image/png;base64,AAAA">TAIL</section>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Equal(t, "text/html", prepared.ContentType)
	assert.Contains(t, output, `Content-Security-Policy`)
	assert.Contains(t, output, "<h1>보고서</h1>")
	assert.Contains(t, output, `<p style="background:url(https://evil.example/x)">본문</p>`)
	assert.Contains(t, output, `<script>alert(1)</script>`)
	assert.Contains(t, output, `onclick="steal()"`)
	assert.Contains(t, output, `style=`)
	assert.Contains(t, output, `href="https://example.com/report"`)
	assert.Contains(t, output, `rel="noopener noreferrer"`)
	assert.Contains(t, output, `<img src="https://evil.example/pixel">`)
	assert.Contains(t, output, "TAIL")
	assert.NotContains(t, output, "javascript:")
	assert.NotContains(t, output, "data:image")
}

func TestPrepareCSVNormalizesAndEscapesSpreadsheetFormulas(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatCSV,
		FileName: "report.csv",
		Content:  "name,value\nformula,=1+1\ncommand,@SUM(A1:A2)\nnegative,-42\nobscured,\ufeff=2+2\ntext,safe\n",
	})
	require.NoError(t, err)
	require.Equal(t, "text/csv", prepared.ContentType)

	rows, err := csv.NewReader(strings.NewReader(string(prepared.Content))).ReadAll()
	require.NoError(t, err)
	require.Len(t, rows, 6)
	assert.Equal(t, "'=1+1", rows[1][1])
	assert.Equal(t, "'@SUM(A1:A2)", rows[2][1])
	assert.Equal(t, "'-42", rows[3][1])
	assert.Equal(t, "'\ufeff=2+2", rows[4][1])
	assert.Equal(t, "safe", rows[5][1])
}

func TestPrepareCodeUsesAllowlistedLanguageContract(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatCode,
		FileName: "hello.go",
		Language: "go",
		Content:  "package main\n",
	})
	require.NoError(t, err)
	assert.Equal(t, "text/x-go", prepared.ContentType)
	assert.Equal(t, "hello.go", prepared.FileName)
	assert.Equal(t, FormatCode, prepared.Format)
}

func TestPrepareRejectsBidiFilenameSpoofing(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatCode,
		FileName: "report\u202etxt.sh",
		Language: "bash",
		Content:  "echo safe",
	})
	require.NoError(t, err)
	assert.Equal(t, "artifact.sh", prepared.FileName)
}

func TestPrepareCanonicalizesGeneratedArtifactMetadata(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name            string
		request         Request
		wantFormat      Format
		wantFileName    string
		wantContentType string
	}{
		{
			name:            "markdown extension alias",
			request:         Request{Format: FormatCode, FileName: "guide.markdown", Language: "markdown", Content: "# Guide"},
			wantFormat:      FormatCode,
			wantFileName:    "guide.md",
			wantContentType: "text/markdown",
		},
		{
			name:            "code extension from language",
			request:         Request{Format: FormatCode, FileName: "main.py", Language: "go", Content: "package main"},
			wantFormat:      FormatCode,
			wantFileName:    "main.go",
			wantContentType: "text/x-go",
		},
		{
			name:            "non-code language ignored",
			request:         Request{Format: FormatHTML, FileName: "report.svg", Language: "javascript", Content: "<p>report</p>"},
			wantFormat:      FormatHTML,
			wantFileName:    "report.html",
			wantContentType: "text/html",
		},
		{
			name:            "unsafe file name discarded",
			request:         Request{Format: FormatTXT, FileName: "../secret.exe", Content: "report"},
			wantFormat:      FormatTXT,
			wantFileName:    "artifact.txt",
			wantContentType: contentTypeText,
		},
		{
			name:            "code language inferred from extension",
			request:         Request{Format: FormatCode, FileName: "script.py", Content: "print('ok')"},
			wantFormat:      FormatCode,
			wantFileName:    "script.py",
			wantContentType: "text/x-python",
		},
		{
			name:            "unknown code contract downgraded to text",
			request:         Request{Format: FormatCode, FileName: "program.bf", Language: "brainfuck", Content: "+[-->-[>>+>-----<<]<--<---]>-.>>>+."},
			wantFormat:      FormatTXT,
			wantFileName:    "program.txt",
			wantContentType: contentTypeText,
		},
		{
			name:            "missing code metadata downgraded to safe default",
			request:         Request{Format: FormatCode, Content: "plain source"},
			wantFormat:      FormatTXT,
			wantFileName:    "artifact.txt",
			wantContentType: contentTypeText,
		},
	}

	for _, testCase := range tests {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			prepared, err := Prepare(testCase.request)
			require.NoError(t, err)
			assert.Equal(t, testCase.wantFormat, prepared.Format)
			assert.Equal(t, testCase.wantFileName, prepared.FileName)
			assert.Equal(t, testCase.wantContentType, prepared.ContentType)
		})
	}
}

func TestPrepareCanonicalizesEverySupportedCodeExtension(t *testing.T) {
	t.Parallel()

	for language, contract := range codeContracts {
		t.Run(language, func(t *testing.T) {
			t.Parallel()

			prepared, err := Prepare(Request{
				Format:   FormatCode,
				FileName: "source.wrong",
				Language: language,
				Content:  "source",
			})
			require.NoError(t, err)
			assert.Equal(t, "source"+contract.extension, prepared.FileName)
			assert.Equal(t, contract.contentType, prepared.ContentType)
		})
	}
}

func TestPrepareDiscardsUnsafeGeneratedFileNames(t *testing.T) {
	t.Parallel()

	fileNames := []string{
		"",
		".",
		"..",
		"../secret.txt",
		`folder\secret.txt`,
		`quote".txt`,
		"semi;.txt",
		"line\nbreak.txt",
		strings.Repeat("a", maxFileNameBytes+1) + ".txt",
	}

	for _, fileName := range fileNames {
		prepared, err := Prepare(Request{Format: FormatTXT, FileName: fileName, Content: "safe"})
		require.NoError(t, err)
		assert.Equal(t, "artifact.txt", prepared.FileName)
	}
}

func TestPrepareRejectsUnsafeContentOrUnsupportedFormat(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		request Request
		wantErr string
	}{
		{name: "unknown format", request: Request{Format: "pdf", FileName: "report.pdf", Content: "x"}, wantErr: "format"},
		{name: "invalid csv", request: Request{Format: FormatCSV, FileName: "x.csv", Content: `"unterminated`}, wantErr: "CSV"},
		{name: "binary text", request: Request{Format: FormatTXT, FileName: "x.txt", Content: "a\x00b"}, wantErr: "NUL"},
		{name: "oversized", request: Request{Format: FormatTXT, FileName: "x.txt", Content: strings.Repeat("x", MaxSourceBytes+1)}, wantErr: "too large"},
	}

	for _, testCase := range tests {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			_, err := Prepare(testCase.request)
			require.ErrorContains(t, err, testCase.wantErr)
		})
	}
}

func TestPreparedCloneDoesNotAliasContent(t *testing.T) {
	t.Parallel()

	original := &Prepared{Format: FormatTXT, FileName: "x.txt", ContentType: contentTypeText, Content: []byte("original")}
	clone := original.Clone()
	require.NotNil(t, clone)

	clone.Content[0] = 'X'
	assert.Equal(t, "original", string(original.Content))
	assert.Equal(t, "Xriginal", string(clone.Content))
}

func TestRestoreValidatesPersistedArtifactContract(t *testing.T) {
	t.Parallel()

	restored, err := Restore(FormatCode, "main.go", "text/x-go", []byte("package main\n"))
	require.NoError(t, err)
	assert.Equal(t, "main.go", restored.FileName)

	_, err = Restore(FormatCode, "main.go", contentTypeText, []byte("package main\n"))
	require.ErrorContains(t, err, "content type")

	_, err = Restore(FormatTXT, "../secret.txt", contentTypeText, []byte("secret"))
	require.ErrorContains(t, err, "file name")

	_, err = Restore(FormatTXT, "report.svg", contentTypeText, []byte("report"))
	require.ErrorContains(t, err, "extension")
}

var benchmarkArtifact *Prepared

func BenchmarkPrepareHTMLNearLimit(b *testing.B) {
	source := strings.Repeat("<p>bounded artifact content</p>", 3800)
	request := Request{Format: FormatHTML, FileName: "benchmark.html", Content: source}

	b.ReportAllocs()
	b.SetBytes(int64(len(source)))

	for b.Loop() {
		prepared, err := Prepare(request)
		if err != nil {
			b.Fatalf("Prepare() error = %v", err)
		}

		benchmarkArtifact = prepared
	}
}
