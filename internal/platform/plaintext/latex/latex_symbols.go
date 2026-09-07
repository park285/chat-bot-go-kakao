package latex

var latexSymbols = map[string]string{
	"alpha":          "α",
	"beta":           "β",
	"gamma":          "γ",
	"Gamma":          "Γ",
	"delta":          "δ",
	"Delta":          "Δ",
	"epsilon":        "ε",
	"theta":          "θ",
	"Theta":          "Θ",
	"lambda":         "λ",
	"Lambda":         "Λ",
	"mu":             "μ",
	"pi":             "π",
	"Pi":             "Π",
	"sigma":          "σ",
	"Sigma":          "Σ",
	"phi":            "φ",
	"Phi":            "Φ",
	"omega":          "ω",
	"Omega":          "Ω",
	"times":          "×",
	"cdot":           "·",
	"pm":             "±",
	"mp":             "∓",
	"div":            "÷",
	"neq":            "≠",
	"leq":            "≤",
	"geq":            "≥",
	"le":             "≤",
	"ge":             "≥",
	"approx":         "≈",
	"rightarrow":     "→",
	"to":             "→",
	"implies":        "⇒",
	"iff":            "⟺",
	"colon":          ":",
	"lvert":          "|",
	"rvert":          "|",
	"lVert":          "‖",
	"rVert":          "‖",
	"leftarrow":      "←",
	"leftrightarrow": "↔",
	"Rightarrow":     "⇒",
	"Leftarrow":      "⇐",
	"Leftrightarrow": "⟺",
	"infty":          "∞",
	"partial":        "∂",
	"nabla":          "∇",
	"forall":         "∀",
	"exists":         "∃",
	"in":             "∈",
	"notin":          "∉",
	"subseteq":       "⊆",
	"supseteq":       "⊇",
	"subset":         "⊂",
	"supset":         "⊃",
	"cup":            "∪",
	"cap":            "∩",
	"therefore":      "∴",
	"because":        "∵",
	"cdots":          "…",
	"dots":           "…",
	"ldots":          "…",
}

var latexSuperscriptMap = map[rune]rune{
	'A': 'ᴬ', 'B': 'ᴮ', 'D': 'ᴰ', 'E': 'ᴱ', 'G': 'ᴳ', 'H': 'ᴴ', 'I': 'ᴵ', 'J': 'ᴶ', 'K': 'ᴷ', 'L': 'ᴸ', 'M': 'ᴹ', 'N': 'ᴺ', 'O': 'ᴼ', 'P': 'ᴾ', 'R': 'ᴿ', 'T': 'ᵀ', 'U': 'ᵁ', 'V': 'ⱽ', 'W': 'ᵂ',
	'0': '⁰', '1': '¹', '2': '²', '3': '³', '4': '⁴',
	'5': '⁵', '6': '⁶', '7': '⁷', '8': '⁸', '9': '⁹',
	'+': '⁺', '-': '⁻', '=': '⁼', '(': '⁽', ')': '⁾',
	'a': 'ᵃ', 'b': 'ᵇ', 'c': 'ᶜ', 'd': 'ᵈ', 'e': 'ᵉ',
	'f': 'ᶠ', 'g': 'ᵍ', 'h': 'ʰ', 'i': 'ⁱ', 'j': 'ʲ',
	'k': 'ᵏ', 'l': 'ˡ', 'm': 'ᵐ', 'n': 'ⁿ', 'o': 'ᵒ',
	'p': 'ᵖ', 'r': 'ʳ', 's': 'ˢ', 't': 'ᵗ', 'u': 'ᵘ',
	'v': 'ᵛ', 'w': 'ʷ', 'x': 'ˣ', 'y': 'ʸ', 'z': 'ᶻ',
}

var latexSubscriptMap = map[rune]rune{
	'0': '₀', '1': '₁', '2': '₂', '3': '₃', '4': '₄',
	'5': '₅', '6': '₆', '7': '₇', '8': '₈', '9': '₉',
	'+': '₊', '-': '₋', '=': '₌', '(': '₍', ')': '₎',
	'a': 'ₐ', 'e': 'ₑ', 'h': 'ₕ', 'i': 'ᵢ', 'j': 'ⱼ',
	'k': 'ₖ', 'l': 'ₗ', 'm': 'ₘ', 'n': 'ₙ', 'o': 'ₒ',
	'p': 'ₚ', 'r': 'ᵣ', 's': 'ₛ', 't': 'ₜ', 'u': 'ᵤ',
	'v': 'ᵥ', 'x': 'ₓ',
}

var latexDecorationMap = map[string]string{
	"overline":  "\u0304",
	"widehat":   "\u0302",
	"widetilde": "\u0303",
	"vec":       "\u20d7",
	"bar":       "\u0304",
	"dot":       "\u0307",
	"ddot":      "\u0308",
	"hat":       "\u0302",
	"tilde":     "\u0303",
}

var (
	latexMathbbUpper   = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝔸𝔹ℂ𝔻𝔼𝔽𝔾ℍ𝕀𝕁𝕂𝕃𝕄ℕ𝕆ℙℚℝ𝕊𝕋𝕌𝕍𝕎𝕏𝕐ℤ")
	latexMathbbLower   = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝕒𝕓𝕔𝕕𝕖𝕗𝕘𝕙𝕚𝕛𝕜𝕝𝕞𝕟𝕠𝕡𝕢𝕣𝕤𝕥𝕦𝕧𝕨𝕩𝕪𝕫")
	latexMathcalUpper  = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝒜ℬ𝒞𝒟ℰℱ𝒢ℋℐ𝒥𝒦ℒℳ𝒩𝒪𝒫𝒬ℛ𝒮𝒯𝒰𝒱𝒲𝒳𝒴𝒵")
	latexMathcalLower  = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝒶𝒷𝒸𝒹𝑒𝒻𝑔𝒽𝒾𝒿𝓀𝓁𝓂𝓃𝑜𝓅𝓆𝓇𝓈𝓉𝓊𝓋𝓌𝓍𝓎𝓏")
	latexMathfrakUpper = makeLatexFontMap("ABCDEFGHIJKLMNOPQRSTUVWXYZ", "𝔄𝔅ℭ𝔇𝔈𝔉𝔊ℌℑ𝔍𝔎𝔏𝔐𝔑𝔒𝔓𝔔ℜ𝔖𝔗𝔘𝔙𝔚𝔛𝔜ℨ")
	latexMathfrakLower = makeLatexFontMap("abcdefghijklmnopqrstuvwxyz", "𝔞𝔟𝔠𝔡𝔢𝔣𝔤𝔥𝔦𝔧𝔨𝔩𝔪𝔫𝔬𝔭𝔮𝔯𝔰𝔱𝔲𝔳𝔴𝔵𝔶𝔷")
)
