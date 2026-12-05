pub const MAX_DOLLAR_DEPTH: usize = 32;

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Token {
    pub text: String,
    pub line: usize,
    pub quoted: bool,
}

impl Token {
    fn word(text: &str, line: usize) -> Self {
        Self {
            text: text.to_ascii_lowercase(),
            line,
            quoted: false,
        }
    }

    const fn quoted(text: String, line: usize) -> Self {
        Self {
            text,
            line,
            quoted: true,
        }
    }
}

const fn ident_start(byte: u8) -> bool {
    byte.is_ascii_alphabetic() || byte == b'_'
}

const fn ident_continue(byte: u8) -> bool {
    ident_start(byte) || byte.is_ascii_digit()
}

fn dollar_tag(source: &[u8], start: usize) -> Option<usize> {
    let next = start + 1;
    if source.get(next).copied().is_some_and(ident_start) {
        let end = next
            + source[next..]
                .iter()
                .take_while(|byte| ident_continue(**byte))
                .count();
        return (source.get(end) == Some(&b'$')).then_some(end + 1);
    }
    (source.get(next) == Some(&b'$')).then_some(next + 1)
}

fn word_at(source: &[u8], at: usize) -> Option<usize> {
    let rest = &source[at..];
    match rest {
        [b'-', b'-', ..] => Some(
            at + rest
                .iter()
                .position(|byte| *byte == b'\n')
                .unwrap_or(rest.len()),
        ),
        [b'/', b'*', ..] => Some(at + 2),
        [b'\'' | b'"' | b'.' | b';' | b'(' | b')' | b',', ..] => Some(at + 1),
        [b'$', ..] => dollar_tag(source, at),
        [first, ..] if ident_start(*first) => Some(
            at + 1
                + rest[1..]
                    .iter()
                    .take_while(|byte| ident_continue(**byte) || **byte == b'$')
                    .count(),
        ),
        _ => None,
    }
}

fn next_word(source: &[u8], from: usize) -> Option<(usize, usize)> {
    (from..source.len()).find_map(|at| word_at(source, at).map(|end| (at, end)))
}

fn newlines(bytes: &[u8]) -> usize {
    bytes.split(|byte| *byte == b'\n').count() - 1
}

fn block_comment_end(source: &[u8], mut end: usize, line: usize) -> Result<usize, String> {
    let mut depth = 1_usize;
    while depth > 0 {
        let edge = (end..source.len().saturating_sub(1))
            .find(|at| matches!(&source[*at..*at + 2], b"/*" | b"*/"));
        let Some(edge) = edge else {
            return Err(format!("unterminated SQL comment at line {line}"));
        };
        if &source[edge..edge + 2] == b"/*" {
            depth += 1;
        } else {
            depth -= 1;
        }
        end = edge + 2;
    }
    Ok(end)
}

fn quoted_token(source: &[u8], start: usize, line: usize) -> Result<(Token, usize), String> {
    let quote = source[start];
    let escaped = quote == b'\'' && start > 0 && matches!(source[start - 1], b'E' | b'e');
    let mut at = start + 1;
    while at < source.len() {
        if escaped && source[at] == b'\\' {
            at += 2;
            continue;
        }
        if source[at] == quote {
            if source.get(at + 1) == Some(&quote) {
                at += 2;
                continue;
            }
            let value = if quote == b'"' {
                String::from_utf8_lossy(&source[start + 1..at]).replace("\"\"", "\"")
            } else {
                String::new()
            };
            return Ok((Token::quoted(value, line), at + 1));
        }
        at += 1;
    }
    Err(format!("unterminated SQL quote at line {line}"))
}

pub fn lex(source: &str, line: usize, bodies: bool) -> Result<Vec<Token>, String> {
    Lexer {
        text: source,
        bodies,
        depth: 0,
        tokens: Vec::new(),
    }
    .run(line)
}

struct Lexer<'a> {
    text: &'a str,
    bodies: bool,
    depth: usize,
    tokens: Vec<Token>,
}

impl Lexer<'_> {
    fn run(mut self, mut line: usize) -> Result<Vec<Token>, String> {
        let source = self.text.as_bytes();
        let mut at = 0;
        while let Some((start, mut end)) = next_word(source, at) {
            line += newlines(&source[at..start]);
            match &source[start..end] {
                [b'-', b'-', ..] => {}
                b"/*" => end = block_comment_end(source, end, line)?,
                b"'" | b"\"" => {
                    let (token, next) = quoted_token(source, start, line)?;
                    self.tokens.push(token);
                    end = next;
                }
                [b'$', ..] => end = self.dollar(start, end, line)?,
                word => self
                    .tokens
                    .push(Token::word(&String::from_utf8_lossy(word), line)),
            }
            line += newlines(&source[start..end]);
            at = end;
        }
        Ok(self.tokens)
    }

    fn dollar(&mut self, start: usize, end: usize, line: usize) -> Result<usize, String> {
        let tag = &self.text[start..end];
        let close = self.text[end..]
            .find(tag)
            .ok_or_else(|| format!("unterminated SQL dollar quote at line {line}"))?;
        if !self.bodies {
            self.tokens.push(Token::quoted(String::new(), line));
        } else if self.depth >= MAX_DOLLAR_DEPTH {
            return Err(format!(
                "SQL dollar quotes nest deeper than {MAX_DOLLAR_DEPTH} at line {line}"
            ));
        } else {
            let body = Lexer {
                text: &self.text[end..end + close],
                bodies: true,
                depth: self.depth + 1,
                tokens: Vec::new(),
            };
            self.tokens.extend(body.run(line)?);
        }
        Ok(end + close + tag.len())
    }
}

pub fn matches(tokens: &[Token], at: usize, words: &[&str]) -> bool {
    tokens.get(at..at + words.len()).is_some_and(|window| {
        window
            .iter()
            .zip(words)
            .all(|(token, word)| !token.quoted && token.text == *word)
    })
}

pub fn table_name(tokens: &[Token], mut at: usize) -> String {
    if matches(tokens, at, &["if", "exists"]) {
        at += 2;
    }
    if matches(tokens, at, &["only"]) {
        at += 1;
    }
    let Some(name) = tokens.get(at) else {
        return String::new();
    };
    match tokens.get(at + 2) {
        Some(table) if matches(tokens, at + 1, &["."]) => {
            if name.text == "public" {
                table.text.clone()
            } else {
                format!("{}.{}", name.text, table.text)
            }
        }
        _ => name.text.clone(),
    }
}

pub fn write_target(tokens: &[Token], at: usize) -> Option<String> {
    if matches(tokens, at, &["update"]) {
        return Some(table_name(tokens, at + 1));
    }
    [["insert", "into"], ["delete", "from"], ["merge", "into"]]
        .iter()
        .any(|words| matches(tokens, at, words))
        .then(|| table_name(tokens, at + 2))
}
