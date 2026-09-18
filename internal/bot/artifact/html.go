package artifact

import (
	"errors"
	"fmt"
	stdhtml "html"
	"net/url"
	"strings"

	"golang.org/x/net/html"
	"golang.org/x/net/html/atom"
)

// DEC-20260803: 생성 HTML의 script/CDN 실행은 승인된 기능이다. 격리 문서의 HTTPS 자원 허용을 보존한다.
const htmlPrefix = `<!doctype html><html><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><meta http-equiv="Content-Security-Policy" content="default-src 'none'; script-src https: 'unsafe-inline'; style-src https: 'unsafe-inline'; img-src https:; font-src https:; media-src https:; connect-src 'none'; frame-src 'none'; worker-src 'none'; object-src 'none'; base-uri 'none'; form-action 'none'"><style>body{max-width:960px;margin:40px auto;padding:0 20px;color:#1f2937;font:16px/1.65 system-ui,sans-serif}pre,code{font-family:ui-monospace,monospace}pre{overflow:auto;padding:16px;background:#f3f4f6;border-radius:8px}table{border-collapse:collapse;width:100%}th,td{border:1px solid #d1d5db;padding:8px;text-align:left}blockquote{margin-left:0;padding-left:16px;border-left:4px solid #d1d5db}a{color:#1d4ed8}</style></head><body>`

var droppedHTMLSubtrees = map[string]bool{
	"base": true, "button": true, "embed": true, "form": true, "iframe": true,
	"input": true, "meta": true, "object": true, "option": true, "select": true,
	"textarea": true,
}

var voidHTMLTags = map[string]bool{
	"area": true, "base": true, "br": true, "col": true, "embed": true,
	"hr": true, "img": true, "input": true, "link": true, "meta": true,
	"param": true, "source": true, "track": true, "wbr": true,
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

		output.WriteByte('<')
		output.WriteString(tag)
		renderSanitizedAttributes(output, tag, node.Attr)
		output.WriteByte('>')

		if voidHTMLTags[tag] {
			return
		}

		if node.Namespace == "" && (tag == "script" || tag == "style") {
			renderRawTextChildren(output, node)
		} else {
			renderSanitizedChildren(output, node)
		}

		output.WriteString("</")
		output.WriteString(tag)
		output.WriteByte('>')
	case html.ErrorNode, html.DocumentNode, html.CommentNode, html.DoctypeNode, html.RawNode:
		renderSanitizedChildren(output, node)
	}
}

func renderSanitizedChildren(output *strings.Builder, node *html.Node) {
	for child := node.FirstChild; child != nil; child = child.NextSibling {
		renderSanitizedNode(output, child)
	}
}

func renderRawTextChildren(output *strings.Builder, node *html.Node) {
	for child := node.FirstChild; child != nil; child = child.NextSibling {
		switch child.Type {
		case html.TextNode:
			output.WriteString(child.Data)
		case html.CommentNode:
			output.WriteString("<!--")
			output.WriteString(child.Data)
			output.WriteString("-->")
		case html.ErrorNode, html.DocumentNode, html.ElementNode, html.DoctypeNode, html.RawNode:
			renderSanitizedNode(output, child)
		}
	}
}

func renderSanitizedAttributes(output *strings.Builder, tag string, attributes []html.Attribute) {
	var (
		safeHref  bool
		hasRel    bool
		anchorRel string
	)

	for _, attribute := range attributes {
		key := strings.TrimSpace(attribute.Key)
		if key == "" {
			continue
		}

		normalizedKey := strings.ToLower(key)
		localKey := normalizedKey

		if _, suffix, found := strings.CutLast(localKey, ":"); found {
			localKey = suffix
		}

		attributeName := key

		if namespace := strings.TrimSpace(attribute.Namespace); namespace != "" {
			attributeName = namespace + ":" + key
		}

		value := attribute.Val

		switch localKey {
		case "href", "src":
			validated, ok := safeHTMLURL(value, localKey)
			if !ok {
				continue
			}

			value = validated

			if tag == "a" && localKey == "href" {
				safeHref = true
			}
		case "rel":
			if tag == "a" {
				hasRel = true
				anchorRel = value

				continue
			}
		}

		writeHTMLAttribute(output, attributeName, value)
	}

	if tag == "a" && (safeHref || hasRel) {
		if safeHref {
			anchorRel = enforceSafeAnchorRel(anchorRel)
		}

		writeHTMLAttribute(output, "rel", anchorRel)
	}
}

func enforceSafeAnchorRel(raw string) string {
	tokens := strings.Fields(raw)
	present := make(map[string]bool, len(tokens)+2)

	for _, token := range tokens {
		present[strings.ToLower(token)] = true
	}

	for _, required := range []string{"noopener", "noreferrer"} {
		if !present[required] {
			tokens = append(tokens, required)
		}
	}

	return strings.Join(tokens, " ")
}

func safeHTMLURL(raw, attribute string) (string, bool) {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return "", false
	}

	if attribute == "href" && strings.HasPrefix(raw, "#") && len(raw) > 1 {
		return raw, true
	}

	parsed, err := url.Parse(raw)
	if err != nil {
		return "", false
	}

	scheme := strings.ToLower(parsed.Scheme)
	switch scheme {
	case "https", "mailto":
		if scheme == "mailto" {
			if attribute != "href" {
				return "", false
			}
		} else if parsed.Host == "" {
			return "", false
		}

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
