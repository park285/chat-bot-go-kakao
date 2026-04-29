package plaintext

import "regexp"

var (
	reLatexDisplayWrap = regexp.MustCompile(`(?s)\$\$(.+?)\$\$|\\\[(.+?)\\\]`)
	reLatexInlineWrap  = regexp.MustCompile(`\$(.+?)\$|\\\((.+?)\\\)`)
	reLatexAlignEnv    = regexp.MustCompile(`(?s)\\begin\{align\*?\}\s*(.*?)\s*\\end\{align\*?\}`)
	reLatexGatherEnv   = regexp.MustCompile(`(?s)\\begin\{gather\*?\}\s*(.*?)\s*\\end\{gather\*?\}`)
	reLatexCasesEnv    = regexp.MustCompile(`(?s)\\begin\{cases\}\s*(.*?)\s*\\end\{cases\}`)
	reLatexPMatrixEnv  = regexp.MustCompile(`(?s)\\begin\{pmatrix\}\s*(.*?)\s*\\end\{pmatrix\}`)
	reLatexBMatrixEnv  = regexp.MustCompile(`(?s)\\begin\{bmatrix\}\s*(.*?)\s*\\end\{bmatrix\}`)
	reLatexTextColor   = regexp.MustCompile(`\\textcolor\{[^}]+\}\{([^}]*)\}`)
	reLatexText        = regexp.MustCompile(`\\text\{([^}]*)\}`)
	reLatexOperator    = regexp.MustCompile(`\\operatorname\{([^}]*)\}`)
	reLatexLimit       = regexp.MustCompile(`\\(sum|prod)_\{([^}]*)\}\^\{([^}]*)\}`)
	reLatexIntegral    = regexp.MustCompile(`\\(o?int)(?:_([A-Za-z]))?`)
	reLatexSubBraced   = regexp.MustCompile(`_\{([^}]*)\}`)
	reLatexSubSingle   = regexp.MustCompile(`_([A-Za-z0-9+\-=()])`)
	reLatexSupBraced   = regexp.MustCompile(`\^\{([^}]*)\}`)
	reLatexSupSingle   = regexp.MustCompile(`\^([A-Za-z0-9+\-=()])`)
	reLatexFont        = regexp.MustCompile(`\\(mathbf|mathbb|mathcal|mathfrak)\{([^}]*)\}`)
	reLatexDecoration  = regexp.MustCompile(`\\(overline|widehat|widetilde|vec|bar|dot|ddot|hat|tilde)\{([^}]*)\}`)
	reLatexBoxed       = regexp.MustCompile(`\\boxed\{([^}]*)\}`)
	reLatexLineBreak   = regexp.MustCompile(`\\\\`)
	reLatexWhitespace  = regexp.MustCompile(`\s+`)
	reLatexOperators   = regexp.MustCompile(`\s*([+\-=<>≤≥≈≠×÷·∫∮ΣΠ→←↔⇒⇐⟺∪∩∈∉⊂⊃⊆⊇])\s*`)
)
