package artifact

import (
	"errors"
	"fmt"
	stdhtml "html"
	"net/url"
	"strconv"
	"strings"

	"golang.org/x/net/html"
	"golang.org/x/net/html/atom"
)

const htmlPrefix = `<!doctype html><html><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><meta http-equiv="Content-Security-Policy" content="default-src 'none'; style-src 'unsafe-inline'; base-uri 'none'; form-action 'none'"><style>body{max-width:960px;margin:40px auto;padding:0 20px;color:#1f2937;font:16px/1.65 system-ui,sans-serif}pre,code{font-family:ui-monospace,monospace}pre{overflow:auto;padding:16px;background:#f3f4f6;border-radius:8px}table{border-collapse:collapse;width:100%}th,td{border:1px solid #d1d5db;padding:8px;text-align:left}blockquote{margin-left:0;padding-left:16px;border-left:4px solid #d1d5db}a{color:#1d4ed8}</style></head><body>`

var allowedHTMLTags = map[string]bool{
	"a": true, "article": true, "b": true, "blockquote": true, "br": true,
	"code": true, "del": true, "div": true, "em": true, "footer": true,
	"h1": true, "h2": true, "h3": true, "h4": true, "h5": true, "h6": true,
	"header": true, "hr": true, "i": true, "li": true, "main": true,
	"ol": true, "p": true, "pre": true, "s": true, "section": true,
	"span": true, "strong": true, "table": true, "tbody": true, "td": true,
	"tfoot": true, "th": true, "thead": true, "tr": true, "u": true, "ul": true,
}

var droppedHTMLSubtrees = map[string]bool{
	"audio": true, "base": true, "button": true, "canvas": true, "embed": true,
	"form": true, "iframe": true, "img": true, "input": true, "link": true,
	"math": true, "meta": true, "object": true, "option": true, "script": true,
	"select": true, "source": true, "style": true, "svg": true, "textarea": true,
	"video": true,
}

func sanitizeHTML(source string) ([]byte, error) {
	contextNode := &html.Node{Type: html.ElementNode, Data: "div", DataAtom: atom.Div}

	nodes, err := html.ParseFragment(strings.NewReader(source), contextNode)
	if err != nil {
		return nil, fmt.Errorf("parse fragment: %w", err)
	}

	var output strings.Builder

	output.Grow(len(source) + len(htmlPrefix) + 32)
	output.WriteString(htmlPrefix)

	for _, node := range nodes {
		renderSanitizedNode(&output, node)
	}

	output.WriteString("</body></html>")

	if output.Len() > MaxStoredBytes {
		return nil, errors.New("sanitized HTML is too large")
	}

	return []byte(output.String()), nil
}

func renderSanitizedNode(output *strings.Builder, node *html.Node) {
	if node == nil {
		return
	}

	switch node.Type {
	case html.TextNode:
		output.WriteString(stdhtml.EscapeString(node.Data))
	case html.ElementNode:
		tag := strings.ToLower(node.Data)
		if droppedHTMLSubtrees[tag] {
			return
		}

		if !allowedHTMLTags[tag] {
			renderSanitizedChildren(output, node)

			return
		}

		output.WriteByte('<')
		output.WriteString(tag)
		renderSanitizedAttributes(output, tag, node.Attr)
		output.WriteByte('>')

		if tag == "br" || tag == "hr" {
			return
		}

		renderSanitizedChildren(output, node)
		output.WriteString("</")
		output.WriteString(tag)
		output.WriteByte('>')
	default:
		renderSanitizedChildren(output, node)
	}
}

func renderSanitizedChildren(output *strings.Builder, node *html.Node) {
	for child := node.FirstChild; child != nil; child = child.NextSibling {
		renderSanitizedNode(output, child)
	}
}

func renderSanitizedAttributes(output *strings.Builder, tag string, attributes []html.Attribute) {
	for _, attribute := range attributes {
		key := strings.ToLower(strings.TrimSpace(attribute.Key))
		value := strings.TrimSpace(attribute.Val)

		switch {
		case tag == "a" && key == "href":
			if href, ok := safeHTMLHref(value); ok {
				writeHTMLAttribute(output, "href", href)
				writeHTMLAttribute(output, "rel", "noopener noreferrer")
			}
		case (tag == "td" || tag == "th") && (key == "colspan" || key == "rowspan"):
			if span, err := strconv.Atoi(value); err == nil && span >= 1 && span <= 100 {
				writeHTMLAttribute(output, key, strconv.Itoa(span))
			}
		case key == "aria-label":
			if value != "" && len(value) <= 200 {
				writeHTMLAttribute(output, key, value)
			}
		}
	}
}

func safeHTMLHref(raw string) (string, bool) {
	if strings.HasPrefix(raw, "#") && len(raw) > 1 {
		return raw, true
	}

	parsed, err := url.Parse(raw)
	if err != nil || parsed.Host == "" && parsed.Scheme != "mailto" {
		return "", false
	}

	switch strings.ToLower(parsed.Scheme) {
	case "http", "https", "mailto":
		return parsed.String(), true
	default:
		return "", false
	}
}

func writeHTMLAttribute(output *strings.Builder, key, value string) {
	output.WriteByte(' ')
	output.WriteString(key)
	output.WriteString(`="`)
	output.WriteString(stdhtml.EscapeString(value))
	output.WriteByte('"')
}
