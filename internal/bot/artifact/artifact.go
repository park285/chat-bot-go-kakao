package artifact

import (
	"bytes"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"unicode"
	"unicode/utf8"
)

type Format string

const (
	FormatHTML Format = "html"
	FormatTXT  Format = "txt"
	FormatCSV  Format = "csv"
	FormatCode Format = "code"

	MaxSourceBytes   = 128 * 1024
	MaxStoredBytes   = MaxSourceBytes + 2048
	maxFileNameBytes = 180
	maxCSVRows       = 5000
	maxCSVColumns    = 100
	contentTypeText  = "text/plain"
)

type Request struct {
	Format   Format
	FileName string
	Language string
	Content  string
}

type Prepared struct {
	Format      Format
	FileName    string
	ContentType string
	Content     []byte
}

func (p *Prepared) Clone() *Prepared {
	if p == nil {
		return nil
	}

	clone := *p

	clone.Content = bytes.Clone(p.Content)

	return &clone
}

func Restore(format Format, fileName, contentType string, content []byte) (*Prepared, error) {
	request := inferCodeLanguage(Request{Format: format, FileName: strings.TrimSpace(fileName)})

	extension, expectedContentType, err := resolveContract(request)
	if err != nil {
		return nil, fmt.Errorf("restore artifact contract: %w", err)
	}

	if validationErr := validateFileName(request.FileName, extension); validationErr != nil {
		return nil, fmt.Errorf("restore artifact file name: %w", validationErr)
	}

	if strings.TrimSpace(contentType) != expectedContentType {
		return nil, fmt.Errorf("restore artifact content type %q, want %q", contentType, expectedContentType)
	}

	if len(content) == 0 || len(content) > MaxStoredBytes {
		return nil, fmt.Errorf("restore artifact content length %d is outside 1..%d", len(content), MaxStoredBytes)
	}

	if !utf8.Valid(content) || bytes.IndexByte(content, 0) >= 0 {
		return nil, errors.New("restore artifact content must be non-binary UTF-8")
	}

	return &Prepared{
		Format:      format,
		FileName:    request.FileName,
		ContentType: expectedContentType,
		Content:     bytes.Clone(content),
	}, nil
}

func inferCodeLanguage(request Request) Request {
	if request.Format != FormatCode {
		return request
	}

	extension := strings.ToLower(filepath.Ext(request.FileName))

	for language, contract := range codeContracts {
		if contract.extension == extension {
			request.Language = language

			return request
		}
	}

	return request
}

type codeContract struct {
	extension   string
	contentType string
}

var codeContracts = map[string]codeContract{
	"bash":       {extension: ".sh", contentType: "text/x-shellscript"},
	"c":          {extension: ".c", contentType: "text/x-c"},
	"cpp":        {extension: ".cpp", contentType: "text/x-c++src"},
	"csharp":     {extension: ".cs", contentType: "text/x-csharp"},
	"go":         {extension: ".go", contentType: "text/x-go"},
	"java":       {extension: ".java", contentType: "text/x-java-source"},
	"javascript": {extension: ".js", contentType: "text/javascript"},
	"json":       {extension: ".json", contentType: "application/json"},
	"markdown":   {extension: ".md", contentType: "text/markdown"},
	"python":     {extension: ".py", contentType: "text/x-python"},
	"rust":       {extension: ".rs", contentType: "text/x-rust"},
	"sql":        {extension: ".sql", contentType: "application/sql"},
	"typescript": {extension: ".ts", contentType: "text/typescript"},
	"yaml":       {extension: ".yaml", contentType: "application/yaml"},
}

func Prepare(request Request) (*Prepared, error) {
	request.FileName = strings.TrimSpace(request.FileName)
	request.Language = strings.ToLower(strings.TrimSpace(request.Language))
	request = normalizeGeneratedContract(request)

	if err := validateSource(request.Content); err != nil {
		return nil, fmt.Errorf("validate artifact source: %w", err)
	}

	extension, contentType, err := resolveContract(request)
	if err != nil {
		return nil, fmt.Errorf("resolve artifact contract: %w", err)
	}

	request.FileName = normalizeGeneratedFileName(request.FileName, extension)

	if validationErr := validateFileName(request.FileName, extension); validationErr != nil {
		return nil, fmt.Errorf("validate artifact file name: %w", validationErr)
	}

	content, err := prepareContent(request)
	if err != nil {
		return nil, fmt.Errorf("prepare artifact content: %w", err)
	}

	return &Prepared{
		Format:      request.Format,
		FileName:    request.FileName,
		ContentType: contentType,
		Content:     content,
	}, nil
}

func normalizeGeneratedContract(request Request) Request {
	switch request.Format {
	case FormatHTML, FormatTXT, FormatCSV:
		request.Language = ""
	case FormatCode:
		if _, ok := codeContracts[request.Language]; ok {
			return request
		}

		inferred := inferCodeLanguage(request)
		if _, ok := codeContracts[inferred.Language]; ok {
			return inferred
		}

		request.Format = FormatTXT
		request.Language = ""
	}

	return request
}

func normalizeGeneratedFileName(fileName, expectedExtension string) string {
	fallback := "artifact" + expectedExtension

	if validateFileNameShape(fileName) != nil {
		return fallback
	}

	extension := filepath.Ext(fileName)
	if strings.EqualFold(extension, expectedExtension) {
		return fileName
	}

	baseName := strings.TrimSpace(strings.TrimSuffix(fileName, extension))
	if baseName == "" {
		return fallback
	}

	normalized := baseName + expectedExtension
	if validateFileName(normalized, expectedExtension) != nil {
		return fallback
	}

	return normalized
}

func validateSource(content string) error {
	if content == "" {
		return errors.New("content is required")
	}

	if len(content) > MaxSourceBytes {
		return fmt.Errorf("content is too large: %d bytes exceeds %d", len(content), MaxSourceBytes)
	}

	if !utf8.ValidString(content) {
		return errors.New("content must be valid UTF-8")
	}

	if strings.ContainsRune(content, '\x00') {
		return errors.New("content must not contain NUL")
	}

	return nil
}

func resolveContract(request Request) (string, string, error) {
	switch request.Format {
	case FormatHTML:
		if request.Language != "" {
			return "", "", errors.New("HTML artifact language must be empty")
		}

		return ".html", "text/html", nil
	case FormatTXT:
		if request.Language != "" {
			return "", "", errors.New("TXT artifact language must be empty")
		}

		return ".txt", contentTypeText, nil
	case FormatCSV:
		if request.Language != "" {
			return "", "", errors.New("CSV artifact language must be empty")
		}

		return ".csv", "text/csv", nil
	case FormatCode:
		contract, ok := codeContracts[request.Language]
		if !ok {
			return "", "", fmt.Errorf("unsupported code language %q", request.Language)
		}

		return contract.extension, contract.contentType, nil
	default:
		return "", "", fmt.Errorf("unsupported artifact format %q", request.Format)
	}
}

func validateFileName(fileName, expectedExtension string) error {
	if err := validateFileNameShape(fileName); err != nil {
		return fmt.Errorf("validate file name shape: %w", err)
	}

	if !strings.EqualFold(filepath.Ext(fileName), expectedExtension) {
		return fmt.Errorf("file name extension must be %q", expectedExtension)
	}

	return nil
}

func validateFileNameShape(fileName string) error {
	if fileName == "" || fileName == "." || fileName == ".." {
		return errors.New("file name is required")
	}

	if len(fileName) > maxFileNameBytes {
		return fmt.Errorf("file name exceeds %d bytes", maxFileNameBytes)
	}

	if strings.ContainsAny(fileName, `/\\";`) {
		return errors.New("file name contains a forbidden character")
	}

	for _, char := range fileName {
		if unicode.IsControl(char) || unicode.Is(unicode.Bidi_Control, char) {
			return errors.New("file name contains a control or bidi formatting character")
		}
	}

	return nil
}

func prepareContent(request Request) ([]byte, error) {
	switch request.Format {
	case FormatHTML:
		content, err := sanitizeHTML(request.Content)
		if err != nil {
			return nil, fmt.Errorf("sanitize HTML artifact: %w", err)
		}

		return content, nil
	case FormatCSV:
		content, err := normalizeCSV(request.Content)
		if err != nil {
			return nil, fmt.Errorf("normalize CSV artifact: %w", err)
		}

		return content, nil
	case FormatTXT, FormatCode:
		return []byte(request.Content), nil
	default:
		return nil, fmt.Errorf("prepare unsupported artifact format %q", request.Format)
	}
}
