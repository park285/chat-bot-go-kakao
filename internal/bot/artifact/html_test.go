package artifact

import (
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
	xhtml "golang.org/x/net/html"
	"golang.org/x/net/html/atom"
)

func TestPrepareHTMLPreservesMathJaxAndRichElements(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "math.html",
		Content:  `<link rel="stylesheet" href="https://cdn.example.test/math.css"><script defer src="https://cdn.jsdelivr.net/npm/mathjax@3/es5/tex-mml-chtml.js"></script><style>.formula{color:blue}</style><img class="diagram" src="https://cdn.example.test/diagram.svg" width="320" height="180" alt="diagram"><svg viewBox="0 0 10 10"><g id="plot"><path d="M0 0L10 10"></path></g></svg><math display="block"><mrow><mi>x</mi><mo>=</mo><mn>1</mn></mrow></math>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, `<link rel="stylesheet" href="https://cdn.example.test/math.css">`)
	assert.Contains(t, output, `<script defer="" src="https://cdn.jsdelivr.net/npm/mathjax@3/es5/tex-mml-chtml.js"></script>`)
	assert.Contains(t, output, `<style>.formula{color:blue}</style>`)
	assert.Contains(t, output, `<img class="diagram" src="https://cdn.example.test/diagram.svg" width="320" height="180" alt="diagram">`)
	assert.Contains(t, output, `<svg viewBox="0 0 10 10">`)
	assert.Contains(t, output, `<path d="M0 0L10 10"></path>`)
	assert.Contains(t, output, `<math display="block"><mrow><mi>x</mi><mo>=</mo><mn>1</mn></mrow></math>`)
}

func TestPrepareHTMLPreservesRawTextScriptAndStyleBodies(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "raw.html",
		Content:  `<script>const value = "<tag>&"; alert(value);</script><style>.x::before{content:"<"}</style>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, `<script>const value = "<tag>&"; alert(value);</script>`)
	assert.Contains(t, output, `<style>.x::before{content:"<"}</style>`)
}

func TestPrepareHTMLForeignStyleEscapesEntityEncodedMarkup(t *testing.T) {
	t.Parallel()

	contextNode := &xhtml.Node{Type: xhtml.ElementNode, Data: "div", DataAtom: atom.Div}
	nodes, err := xhtml.ParseFragment(strings.NewReader(`<svg><style>&lt;/style&gt;&lt;iframe src="https://evil.example/frame"&gt;</style></svg>`), contextNode)
	require.NoError(t, err)
	require.Len(t, nodes, 1)
	require.Equal(t, "svg", nodes[0].Namespace)
	require.NotNil(t, nodes[0].FirstChild)
	require.Equal(t, "svg", nodes[0].FirstChild.Namespace)

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "foreign.html",
		Content:  `<svg><style>&lt;/style&gt;&lt;iframe src="https://evil.example/frame"&gt;</style></svg>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, `&lt;/style&gt;&lt;iframe src=&#34;https://evil.example/frame&#34;&gt;`)
	assert.NotContains(t, output, `<iframe`)
}

func TestPrepareHTMLDropsBlockedSubtrees(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "blocked.html",
		Content:  `<base href="https://evil.example/"><meta name="evil-input" content="0;url=https://evil.example/"><iframe src="https://evil.example/frame">iframe text</iframe><object data="https://evil.example/object">object text</object><embed src="https://evil.example/embed"><form action="https://evil.example/submit"><input value="secret"><button>send</button><select><option>choice</option></select><textarea>secret</textarea></form><p>kept</p>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, "<p>kept</p>")

	for _, blocked := range []string{"<base", `<meta name="evil-input"`, "<iframe", "iframe text", "<object", "object text", "<embed", "<form", "<input", "<button", "<select", "<option", "<textarea", "evil.example"} {
		assert.NotContains(t, output, blocked)
	}
}

func TestPrepareHTMLURLSchemePolicy(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "links.html",
		Content:  `<a href="mailto:user@example.test">mail</a><a href="#section">section</a><a href="javascript:alert(1)">bad</a><img src="https://example.test/image.png"><img src="http://example.test/insecure.png"><img src="data:image/png;base64,AAAA"><img src="javascript:alert(1)">`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, `href="mailto:user@example.test"`)
	assert.Contains(t, output, `href="#section"`)
	assert.Contains(t, output, `src="https://example.test/image.png"`)
	assert.NotContains(t, output, "http://")
	assert.NotContains(t, output, "javascript:")
	assert.NotContains(t, output, "data:image")
}

func TestPrepareHTMLExternalLinkAlwaysEnforcesSafeRel(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "links.html",
		Content:  `<a href="https://example.test/report" target="_blank" rel="author noopener">report</a>`,
	})
	require.NoError(t, err)

	output := string(prepared.Content)
	assert.Contains(t, output, `rel="author noopener noreferrer"`)
}

func TestPrepareHTMLMaxSourceBytesFitsStoredLimit(t *testing.T) {
	t.Parallel()

	prepared, err := Prepare(Request{
		Format:   FormatHTML,
		FileName: "limit.html",
		Content:  strings.Repeat("x", MaxSourceBytes),
	})
	require.NoError(t, err)
	assert.LessOrEqual(t, len(prepared.Content), MaxStoredBytes)

	_, err = Prepare(Request{
		Format:   FormatHTML,
		FileName: "oversized.html",
		Content:  strings.Repeat("x", MaxSourceBytes+1),
	})
	assert.ErrorContains(t, err, "too large")
}
