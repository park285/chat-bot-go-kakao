package artifact

import (
	"encoding/csv"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestPrepareHTMLRemovesActiveContentAndExternalResources(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "report.html",
		Content:  `<section onclick="steal()"><h1>보고서</h1><script>alert(1)</script><p style="background:url(https://evil.example/x)">본문</p><a href="javascript:alert(1)">unsafe</a><a href="https://example.com/report">source</a><img src="https://evil.example/pixel">TAIL</section>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Equal(t, "text/html", prepared.ContentType)
	assert.Contains(t, output, `Content-Security-Policy`)
	assert.Contains(t, output, "<h1>보고서</h1>")
	assert.Contains(t, output, "<p>본문</p>")
	assert.Contains(t, output, `href="https://example.com/report"`)
	assert.Contains(t, output, `rel="noopener noreferrer"`)
	assert.Contains(t, output, "TAIL")
	assert.NotContains(t, output, "onclick")
	assert.NotContains(t, output, "javascript:")
	assert.NotContains(t, output, "evil.example")
	assert.NotContains(t, output, "alert(1)")
	assert.NotContains(t, output, "<img")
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

func TestPrepareRejectsUnsafeOrMismatchedRequests(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		request Request
		wantErr string
	}{
		{name: "path filename", request: Request{Format: FormatTXT, FileName: "../secret.txt", Content: "x"}, wantErr: "file name"},
		{name: "unknown format", request: Request{Format: "pdf", FileName: "report.pdf", Content: "x"}, wantErr: "format"},
		{name: "unknown language", request: Request{Format: FormatCode, FileName: "x.foo", Language: "unknown", Content: "x"}, wantErr: "language"},
		{name: "mismatched extension", request: Request{Format: FormatCode, FileName: "x.py", Language: "go", Content: "x"}, wantErr: "extension"},
		{name: "active html filename", request: Request{Format: FormatHTML, FileName: "x.svg", Content: "<p>x</p>"}, wantErr: "extension"},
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

	original := &Prepared{Format: FormatTXT, FileName: "x.txt", ContentType: "text/plain", Content: []byte("original")}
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

	_, err = Restore(FormatCode, "main.go", "text/plain", []byte("package main\n"))
	require.ErrorContains(t, err, "content type")
}

var benchmarkArtifact *Prepared

func BenchmarkPrepareHTMLNearLimit(b *testing.B) {
	source := strings.Repeat("<p>bounded artifact content</p>", 3800)
	request := Request{Format: FormatHTML, FileName: "benchmark.html", Content: source}

	b.ReportAllocs()
	b.SetBytes(int64(len(source)))

	for range b.N {
		prepared, err := Prepare(request)
		if err != nil {
			b.Fatalf("Prepare() error = %v", err)
		}

		benchmarkArtifact = prepared
	}
}
