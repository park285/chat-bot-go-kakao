const NEWLINE_MARK: char = '\u{23ce}';
const TRUNCATION_MARK: &str = " \u{2026}[truncated]";

pub fn sanitize_context(value: &str, max_chars: usize) -> String {
    sanitize_counted(value, max_chars).0
}

pub(super) fn sanitize_counted(value: &str, max_chars: usize) -> (String, usize) {
    if max_chars == 0 {
        return (String::new(), 0);
    }
    let mut consumed = 0_usize;
    let mut writer = Writer::new(max_chars);
    let mut chars = value
        .trim_matches(|value: char| value.is_whitespace() || value.is_control())
        .chars()
        .filter(|value| value.is_whitespace() || !value.is_control())
        .peekable();
    while let Some(value) = chars.next() {
        consumed += 1;
        if value == '\r' {
            chars.next_if_eq(&'\n');
        }
        let flowing = match value {
            '\r' | '\n' => writer.newline(),
            '<' => writer.push('\u{ff1c}'),
            '>' => writer.push('\u{ff1e}'),
            '&' => writer.push('\u{ff06}'),
            value if value.is_whitespace() => writer.space(),
            value => writer.push(value),
        };
        if !flowing {
            break;
        }
    }
    (writer.finish(), consumed)
}

struct Writer {
    text: String,
    written: usize,
    limit: usize,
    pending_space: bool,
    truncated: bool,
}

impl Writer {
    const fn new(limit: usize) -> Self {
        Self {
            text: String::new(),
            written: 0,
            limit,
            pending_space: false,
            truncated: false,
        }
    }

    const fn space(&mut self) -> bool {
        self.pending_space = !self.text.is_empty();
        true
    }

    fn newline(&mut self) -> bool {
        self.space();
        let flowing = self.push(NEWLINE_MARK);
        self.space();
        flowing
    }

    fn push(&mut self, value: char) -> bool {
        if self.pending_space {
            if !self.emit(' ') {
                return false;
            }
            self.pending_space = false;
        }
        self.emit(value)
    }

    fn emit(&mut self, value: char) -> bool {
        if self.written == self.limit {
            self.truncated = true;
            return false;
        }
        self.text.push(value);
        self.written += 1;
        true
    }

    fn finish(mut self) -> String {
        if self.truncated {
            self.text.push_str(TRUNCATION_MARK);
        }
        self.text
    }
}
