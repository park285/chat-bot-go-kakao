package latex

import "strings"

var namedMathValues = map[string]mathValue{
	"displaystyle": {}, "quad": {text: " "}, "qquad": {text: " "},
	"sum": {text: "Σ", atoms: 1, limit: true}, "prod": {text: "Π", atoms: 1, limit: true},
	"int": {text: "∫", atoms: 1}, "oint": {text: "∮", atoms: 1},
	"sin": {text: "sin", atoms: 1}, "cos": {text: "cos", atoms: 1}, "tan": {text: "tan", atoms: 1},
	"cot": {text: "cot", atoms: 1}, "sec": {text: "sec", atoms: 1}, "csc": {text: "csc", atoms: 1},
	"log": {text: "log", atoms: 1}, "ln": {text: "ln", atoms: 1}, "exp": {text: "exp", atoms: 1},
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

	if symbol, ok := latexSymbols[name]; ok {
		if strings.ContainsAny(symbol, "≤≥≈≠×÷·→←↔⇒⇐⟺∪∩∈∉⊂⊃⊆⊇±∓") {
			return mathValue{text: " " + symbol + " ", compound: true}, true
		}

		return mathValue{text: symbol, atoms: 1}, true
	}

	if value, ok := namedMathValues[name]; ok {
		return value, true
	}

	return p.structuredCommand(name, depth)
}

func (p *mathParser) structuredCommand(name string, depth int) (mathValue, bool) {
	switch name {
	case "frac", "dfrac", "binom":
		left, ok := p.argument(depth)
		if !ok {
			return mathValue{}, false
		}

		right, ok := p.argument(depth)
		if !ok {
			return mathValue{}, false
		}

		if name == "binom" {
			return mathValue{text: "C(" + left.text + ", " + right.text + ")", atoms: 1}, true
		}

		return mathValue{text: groupedFraction(left) + "/" + groupedFraction(right), atoms: 1, compound: true}, true
	case "sqrt":
		return p.sqrt(depth)
	case "boxed":
		value, ok := p.argument(depth)
		return mathValue{text: "[" + value.text + "]", atoms: 1}, ok
	case "left", "right":
		return p.delimiter()
	case "text", "operatorname":
		text, ok := p.rawGroup()
		return mathValue{text: text, atoms: 1}, ok
	case "textcolor":
		if _, ok := p.rawGroup(); !ok {
			return mathValue{}, false
		}

		return p.argument(depth)
	case "mathbf", "mathbb", "mathcal", "mathfrak":
		value, ok := p.argument(depth)

		value.text = mapLatexFont(name, value.text)

		return value, ok
	case "begin":
		return p.environment(depth)
	}

	if mark, ok := latexDecorationMap[name]; ok {
		value, valid := p.argument(depth)

		value.text += mark

		return value, valid
	}

	return mathValue{}, false
}

func isCommandLetter(char byte) bool { return char >= 'a' && char <= 'z' || char >= 'A' && char <= 'Z' }

func (p *mathParser) delimiter() (mathValue, bool) {
	p.skipSpaces()

	if p.pos >= len(p.input) {
		return mathValue{}, false
	}

	if p.input[p.pos] == '\\' {
		p.pos++
		if p.pos >= len(p.input) || !strings.ContainsRune("{}|", rune(p.input[p.pos])) {
			return mathValue{}, false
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

	if strings.ContainsRune("{}%$#_&|", rune(char)) {
		return mathValue{text: string(char), atoms: 1}, true
	}

	if strings.ContainsRune(",;! ", rune(char)) {
		return mathValue{text: " "}, true
	}

	return mathValue{}, false
}

func (p *mathParser) sqrt(depth int) (mathValue, bool) {
	p.skipSpaces()

	root := "√"

	if p.pos < len(p.input) && p.input[p.pos] == '[' {
		p.pos++

		index := strings.IndexByte(p.input[p.pos:], ']')

		if index < 0 {
			return mathValue{}, false
		}

		degree := p.input[p.pos : p.pos+index]

		p.pos += index + 1

		switch degree {
		case "3":
			root = "∛"
		case "4":
			root = "∜"
		default:
			root = degree + "√"
		}
	}

	value, ok := p.argument(depth)

	return mathValue{text: root + "(" + value.text + ")", atoms: 1}, ok
}
