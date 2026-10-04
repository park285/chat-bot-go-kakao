package latex

import (
	"strings"
	"unicode/utf8"
)

var namedMathValues = map[string]mathValue{
	"displaystyle": {}, "textstyle": {}, "scriptstyle": {}, "scriptscriptstyle": {}, "nonumber": {}, "notag": {},
	"quad": {text: " "}, "qquad": {text: " "}, "enspace": {text: " "}, "medspace": {text: " "}, "thickspace": {text: " "},
	"space": {text: " "}, "thinspace": {}, "negthinspace": {}, "negmedspace": {}, "negthickspace": {},
	"sum": {text: "∑", atoms: 1, limit: true, operator: true}, "prod": {text: "∏", atoms: 1, limit: true, operator: true},
	"coprod": {text: "∐", atoms: 1, limit: true, operator: true},
	"bigcup": {text: "⋃", atoms: 1, limit: true, operator: true}, "bigcap": {text: "⋂", atoms: 1, limit: true, operator: true},
	"bigoplus": {text: "⨁", atoms: 1, limit: true, operator: true}, "bigotimes": {text: "⨂", atoms: 1, limit: true, operator: true},
	"bigodot": {text: "⨀", atoms: 1, limit: true, operator: true}, "bigsqcup": {text: "⨆", atoms: 1, limit: true, operator: true},
	"bigvee": {text: "⋁", atoms: 1, limit: true, operator: true}, "bigwedge": {text: "⋀", atoms: 1, limit: true, operator: true},
	"biguplus": {text: "⨄", atoms: 1, limit: true, operator: true},
	"lim":      {text: "lim", atoms: 1, limit: true, operator: true}, "limsup": {text: "lim sup", atoms: 1, limit: true, operator: true},
	"liminf": {text: "lim inf", atoms: 1, limit: true, operator: true},
	"max":    {text: "max", atoms: 1, limit: true, operator: true}, "min": {text: "min", atoms: 1, limit: true, operator: true},
	"sup": {text: "sup", atoms: 1, limit: true, operator: true}, "inf": {text: "inf", atoms: 1, limit: true, operator: true},
	"det": {text: "det", atoms: 1, limit: true, operator: true}, "gcd": {text: "gcd", atoms: 1, limit: true, operator: true},
	"Pr":  {text: "Pr", atoms: 1, limit: true, operator: true},
	"int": {text: "∫", atoms: 1, operator: true}, "oint": {text: "∮", atoms: 1, operator: true},
	"iint": {text: "∬", atoms: 1, operator: true}, "iiint": {text: "∭", atoms: 1, operator: true}, "oiint": {text: "∯", atoms: 1, operator: true},
	"sin": {text: "sin", atoms: 1, operator: true}, "cos": {text: "cos", atoms: 1, operator: true}, "tan": {text: "tan", atoms: 1, operator: true},
	"cot": {text: "cot", atoms: 1, operator: true}, "sec": {text: "sec", atoms: 1, operator: true}, "csc": {text: "csc", atoms: 1, operator: true},
	"sinh": {text: "sinh", atoms: 1, operator: true}, "cosh": {text: "cosh", atoms: 1, operator: true}, "tanh": {text: "tanh", atoms: 1, operator: true},
	"coth": {text: "coth", atoms: 1, operator: true}, "arcsin": {text: "arcsin", atoms: 1, operator: true},
	"arccos": {text: "arccos", atoms: 1, operator: true}, "arctan": {text: "arctan", atoms: 1, operator: true},
	"log": {text: "log", atoms: 1, operator: true}, "ln": {text: "ln", atoms: 1, operator: true}, "lg": {text: "lg", atoms: 1, operator: true},
	"exp": {text: "exp", atoms: 1, operator: true}, "arg": {text: "arg", atoms: 1, operator: true}, "deg": {text: "deg", atoms: 1, operator: true},
	"dim": {text: "dim", atoms: 1, operator: true}, "ker": {text: "ker", atoms: 1, operator: true}, "hom": {text: "hom", atoms: 1, operator: true},
	"bmod": {text: "mod", atoms: 1, operator: true}, "mod": {text: "mod", atoms: 1, operator: true},
}

// negatedRelations는 \not 뒤 관계 기호의 부정형이며, 표에 없는 한 글자 기호는 결합용 사선을 붙인다.
var negatedRelations = map[string]string{
	"=": "≠", "∈": "∉", "≡": "≢", "<": "≮", ">": "≯", "≤": "≰", "≥": "≱", "⊂": "⊄", "⊃": "⊅", "⊆": "⊈", "⊇": "⊉",
	"∼": "≁", "≅": "≇", "≃": "≄", "≈": "≉", "∣": "∤", "∥": "∦", "∋": "∌", "→": "↛", "⇒": "⇏",
}

func (p *mathParser) command(depth int) (mathValue, bool) {
	if depth > maxMathDepth {
		return mathValue{}, false
	}

	start := p.pos
	for p.pos < len(p.input) && isCommandLetter(p.input[p.pos]) {
		p.pos++
	}

	name := p.input[start:p.pos]
	if name == "" {
		return p.escapedSymbol()
	}

	if symbol, ok := latexRelations[name]; ok {
		return mathValue{text: " " + symbol + " ", compound: true}, true
	}

	if symbol, ok := latexSymbols[name]; ok {
		return mathValue{text: symbol, atoms: 1}, true
	}

	if value, ok := namedMathValues[name]; ok {
		return value, true
	}

	return p.structuredCommand(name, depth)
}

func (p *mathParser) structuredCommand(name string, depth int) (mathValue, bool) {
	for _, handle := range []func(string, int) (mathValue, bool, bool){p.layoutCommand, p.fontCommand, p.annotationCommand} {
		if value, ok, handled := handle(name, depth); handled {
			return value, ok
		}
	}

	if mark, ok := latexDecorationMap[name]; ok {
		return p.decoration(name, mark, depth)
	}

	return mathValue{}, false
}

// layoutCommand는 분수·근호·괄호·환경처럼 식의 구조를 만드는 명령을 처리한다.
func (p *mathParser) layoutCommand(name string, depth int) (mathValue, bool, bool) {
	switch name {
	case "frac", "dfrac", "tfrac", "binom":
		value, ok := p.fraction(name, depth)
		return value, ok, true
	case "dbinom", "tbinom":
		value, ok := p.fraction("binom", depth)
		return value, ok, true
	case "cfrac":
		if !p.optionalPosition("lr") {
			return mathValue{}, false, true
		}

		value, ok := p.fraction(name, depth)

		return value, ok, true
	case "over", "choose":
		return mathValue{infix: name}, true, true
	case "sqrt":
		value, ok := p.sqrt(depth)
		return value, ok, true
	case "left", "right":
		value, ok := p.pairedDelimiter(name)
		return value, ok, true
	case "big", "Big", "bigg", "Bigg", "bigl", "bigr", "Bigl", "Bigr", "biggl", "biggr", "Biggl", "Biggr", "bigm", "Bigm", "biggm", "Biggm":
		// 크기 지정은 화면 평문에 의미가 없으므로 뒤따르는 구분자만 남긴다.
		value, ok := p.delimiter()
		return value, ok, true
	case "begin":
		value, ok := p.environment(depth)
		return value, ok, true
	case "not":
		value, ok := p.negated(depth)
		return value, ok, true
	}

	return mathValue{}, false, false
}

// fontCommand는 글꼴·텍스트 명령의 인자를 평문이나 유니코드 글꼴로 바꾼다.
func (p *mathParser) fontCommand(name string, depth int) (mathValue, bool, bool) {
	switch name {
	case "text", "textbf", "textit", "textrm", "textsf", "texttt", "textnormal", "textup", "textmd", "mbox", "emph":
		value, ok := p.textArgument(depth)
		return value, ok, true
	case "operatorname":
		value, ok := p.operatorName(depth)
		return value, ok, true
	case "textcolor":
		if _, ok := p.rawGroup(); !ok {
			return mathValue{}, false, true
		}

		value, ok := p.argument(depth)

		return value, ok, true
	case "mathit", "mathsf", "mathtt", "mathnormal", "underbrace", "overbrace":
		value, ok := p.argument(depth)
		return value, ok, true
	case "mathbf", "mathbb", "mathcal", "mathscr", "mathfrak", "mathrm", "boldsymbol", "bm", "pmb":
		font := name
		if font == "boldsymbol" || font == "bm" || font == "pmb" {
			font = "mathbf"
		}

		value, ok := p.argument(depth)

		value.text = mapLatexFont(font, value.text)

		return value, ok, true
	case "ce":
		raw, ok := p.rawGroup()
		return mathValue{text: renderChemistry(raw), atoms: 1, textMode: true}, ok, true
	}

	return mathValue{}, false, false
}

// annotationCommand는 상자·합동식·위아래 설명과 간격·참조처럼 본 식에 덧붙는 명령을 처리한다.
func (p *mathParser) annotationCommand(name string, depth int) (mathValue, bool, bool) {
	switch name {
	case "boxed":
		value, ok := p.argument(depth)
		return mathValue{text: "[" + value.text + "]", atoms: 1}, ok, true
	case "pmod", "pod":
		value, ok := p.argument(depth)

		if name == "pmod" {
			return mathValue{text: "(mod " + value.text + ")", atoms: 1, operator: true}, ok, true
		}

		return mathValue{text: "(" + value.text + ")", atoms: 1}, ok, true
	case "hspace", "vspace", "label", "color", "tag":
		value, ok := p.ignoredGroup(name)
		return value, ok, true
	case "phantom", "hphantom", "vphantom":
		_, ok := p.argument(depth)
		return mathValue{}, ok, true
	case "overset", "stackrel", "underset":
		value, ok := p.stacked(name, depth)
		return value, ok, true
	case "substack":
		value, ok := p.substack(depth)
		return value, ok, true
	case "xrightarrow", "xleftarrow":
		value, ok := p.extensibleArrow(name, depth)
		return value, ok, true
	}

	return mathValue{}, false, false
}

func (p *mathParser) decoration(name, mark string, depth int) (mathValue, bool) {
	value, valid := p.argument(depth)

	switch {
	case utf8.RuneCountInString(value.text) == 1 && !value.compound:
		value.text += mark
	case perRuneDecorations[name] && !value.compound && letterRun(value.text):
		// 선분 AB처럼 여러 글자에 걸친 윗줄·밑줄은 글자마다 결합 표시를 붙인다.
		value.text = markEachRune(value.text, mark)
		value.atoms, value.fraction = 1, false
	default:
		value.text = decorationName(name) + "(" + value.text + ")"
		value.atoms, value.compound, value.fraction = 1, false, false
	}

	return value, valid
}

func (p *mathParser) operatorName(depth int) (mathValue, bool) {
	limits := p.pos < len(p.input) && p.input[p.pos] == '*'
	if limits {
		p.pos++
	}

	value, ok := p.textArgument(depth)

	value.operator, value.limit, value.textMode = true, limits, false
	value.atoms = 1

	return value, ok && value.text != ""
}

func (p *mathParser) fraction(name string, depth int) (mathValue, bool) {
	left, ok := p.argument(depth)
	if !ok {
		return mathValue{}, false
	}

	right, ok := p.argument(depth)
	if !ok || left.text == "" || right.text == "" {
		return mathValue{}, false
	}

	if name == "binom" {
		return mathValue{text: "C(" + left.text + ", " + right.text + ")", atoms: 1}, true
	}

	return mathValue{text: groupedFraction(left) + "/" + groupedFraction(right), atoms: 1, compound: true, fraction: true}, true
}

func (p *mathParser) pairedDelimiter(name string) (mathValue, bool) {
	if name == "left" {
		p.leftDepth++
	} else {
		p.leftDepth--
	}

	if p.leftDepth < 0 || p.leftDepth > maxMathDepth {
		return mathValue{}, false
	}

	return p.delimiter()
}

func isCommandLetter(char byte) bool { return char >= 'a' && char <= 'z' || char >= 'A' && char <= 'Z' }

func (p *mathParser) delimiter() (mathValue, bool) {
	p.skipSpaces()

	if p.pos >= len(p.input) {
		return mathValue{}, false
	}

	if p.input[p.pos] == '\\' {
		p.pos++
		if p.pos < len(p.input) && isCommandLetter(p.input[p.pos]) {
			start := p.pos
			for p.pos < len(p.input) && isCommandLetter(p.input[p.pos]) {
				p.pos++
			}

			symbol, ok := latexSymbols[p.input[start:p.pos]]
			p.skipSpaces()

			return mathValue{text: symbol, atoms: 1}, ok && strings.ContainsAny(symbol, "|‖{}()[]⟨⟩⌊⌋⌈⌉")
		}

		return p.escapedSymbol()
	}

	char := p.input[p.pos]
	p.pos++

	if char == '.' {
		return mathValue{}, true
	}

	return mathValue{text: string(char), atoms: 1}, strings.ContainsRune("()[]|", rune(char))
}

func (p *mathParser) escapedSymbol() (mathValue, bool) {
	if p.pos >= len(p.input) {
		return mathValue{}, false
	}

	char := p.input[p.pos]
	p.pos++

	if char == '|' {
		return mathValue{text: "‖", atoms: 1}, true
	}

	if strings.ContainsRune("{}%$#_&|", rune(char)) {
		return mathValue{text: string(char), atoms: 1}, true
	}

	if strings.ContainsRune(",;:>! ", rune(char)) {
		return mathValue{text: " "}, true
	}

	// 환경 밖의 \\는 여러 줄 식의 줄바꿈이며 바로 붙은 [간격] 옵션은 버린다.
	if char == '\\' && p.lineBreaks {
		if option, _, found := strings.Cut(p.input[p.pos:], "]"); found && strings.HasPrefix(option, "[") && rowDimension.MatchString(strings.TrimSpace(option[1:])) {
			p.pos += len(option) + 1
		}

		return mathValue{text: "\n"}, true
	}

	return mathValue{}, false
}

func (p *mathParser) sqrt(depth int) (mathValue, bool) {
	p.skipSpaces()

	root := "√"

	if p.pos < len(p.input) && p.input[p.pos] == '[' {
		p.pos++

		degree, valid := p.sequence(']', depth+1)
		if !valid || degree.text == "" {
			return mathValue{}, false
		}

		switch degree.text {
		case "2":
			root = "√"
		case "3":
			root = "∛"
		case "4":
			root = "∜"
		default:
			root = "root[" + degree.text + "]"
		}
	}

	value, ok := p.argument(depth)

	// 숫자 하나나 글자 하나인 근호는 √2처럼 괄호 없이 쓰고, 뒤 항과의 경계는 mathAtomSeparator가 맡는다.
	if !strings.HasPrefix(root, "root[") && simpleRadicand(value) {
		return mathValue{text: root + value.text, atoms: 1, radical: true}, ok
	}

	return mathValue{text: root + "(" + value.text + ")", atoms: 1}, ok
}

func simpleRadicand(value mathValue) bool {
	if value.compound || value.fraction || value.text == "" {
		return false
	}

	if utf8.RuneCountInString(value.text) == 1 {
		return true
	}

	for _, char := range value.text {
		if (char < '0' || char > '9') && char != '.' {
			return false
		}
	}

	return true
}
