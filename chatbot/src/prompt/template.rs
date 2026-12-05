use std::collections::BTreeSet;
use std::fmt;

pub const MAX_RENDERED_BYTES: usize = 4 << 20;

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Template<'t> {
    pieces: Vec<Piece<'t>>,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
enum Piece<'t> {
    Text(&'t str),
    Value(&'t str),
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub enum TemplateError {
    UnclosedPlaceholder { at: usize },
    UnexpectedClose { at: usize },
    InvalidName { at: usize },
    MissingValue(String),
    UnusedValue(String),
    DuplicateValue(String),
    Placeholder(String),
    TooLarge { bytes: usize },
}

impl fmt::Display for TemplateError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::UnclosedPlaceholder { at } => {
                write!(
                    formatter,
                    "invalid template: missing '}}' for '{{' at byte {at}"
                )
            }
            Self::UnexpectedClose { at } => {
                write!(formatter, "invalid template: unexpected '}}' at byte {at}")
            }
            Self::InvalidName { at } => write!(
                formatter,
                "invalid template: placeholder at byte {at} is not an identifier"
            ),
            Self::MissingValue(name) => write!(formatter, "missing template value for {name:?}"),
            Self::UnusedValue(name) => {
                write!(formatter, "template has no placeholder for value {name:?}")
            }
            Self::DuplicateValue(name) => {
                write!(formatter, "template value {name:?} is given more than once")
            }
            Self::Placeholder(name) => write!(
                formatter,
                "static prompt must not contain template variables {name:?}"
            ),
            Self::TooLarge { bytes } => write!(
                formatter,
                "rendered template needs {bytes} bytes, over the {MAX_RENDERED_BYTES} byte limit"
            ),
        }
    }
}

impl std::error::Error for TemplateError {}

impl<'t> Template<'t> {
    pub fn parse(source: &'t str) -> Result<Self, TemplateError> {
        let mut pieces = Vec::new();
        let mut index = 0;
        while let Some(offset) = source[index..].find(['{', '}']) {
            let at = index + offset;
            push_text(&mut pieces, &source[index..at]);
            let (piece, next) = parse_brace(source, at)?;
            pieces.push(piece);
            index = next;
        }
        push_text(&mut pieces, &source[index..]);
        Ok(Self { pieces })
    }

    pub fn variables(&self) -> Vec<&'t str> {
        self.names().collect::<BTreeSet<_>>().into_iter().collect()
    }

    pub fn render(&self, values: &[(&str, &str)]) -> Result<String, TemplateError> {
        self.check_values(values)?;
        let mut bytes = 0_usize;
        for piece in &self.pieces {
            bytes = bytes.saturating_add(piece.resolve(values)?.len());
        }
        if bytes > MAX_RENDERED_BYTES {
            return Err(TemplateError::TooLarge { bytes });
        }
        let mut rendered = String::with_capacity(bytes);
        for piece in &self.pieces {
            rendered.push_str(piece.resolve(values)?);
        }
        Ok(rendered)
    }

    pub fn render_static(&self) -> Result<String, TemplateError> {
        match self.names().next() {
            Some(name) => Err(TemplateError::Placeholder(name.to_owned())),
            None => self.render(&[]),
        }
    }

    fn names(&self) -> impl Iterator<Item = &'t str> + '_ {
        self.pieces.iter().filter_map(|piece| match piece {
            Piece::Value(name) => Some(*name),
            Piece::Text(_) => None,
        })
    }

    fn check_values(&self, values: &[(&str, &str)]) -> Result<(), TemplateError> {
        for (index, (name, _)) in values.iter().enumerate() {
            if values[..index].iter().any(|(earlier, _)| earlier == name) {
                return Err(TemplateError::DuplicateValue((*name).to_owned()));
            }
            if !self.names().any(|used| used == *name) {
                return Err(TemplateError::UnusedValue((*name).to_owned()));
            }
        }
        Ok(())
    }
}

impl<'t> Piece<'t> {
    fn resolve<'v>(&self, values: &[(&str, &'v str)]) -> Result<&'v str, TemplateError>
    where
        't: 'v,
    {
        match *self {
            Self::Text(text) => Ok(text),
            Self::Value(name) => values
                .iter()
                .find(|(candidate, _)| *candidate == name)
                .map(|(_, value)| *value)
                .ok_or_else(|| TemplateError::MissingValue(name.to_owned())),
        }
    }
}

fn push_text<'t>(pieces: &mut Vec<Piece<'t>>, text: &'t str) {
    if !text.is_empty() {
        pieces.push(Piece::Text(text));
    }
}

fn parse_brace(source: &str, at: usize) -> Result<(Piece<'_>, usize), TemplateError> {
    let brace = source.as_bytes()[at];
    if source.as_bytes().get(at + 1) == Some(&brace) {
        return Ok((Piece::Text(&source[at..=at]), at + 2));
    }
    if brace == b'}' {
        return Err(TemplateError::UnexpectedClose { at });
    }
    let end = source[at + 1..]
        .find('}')
        .ok_or(TemplateError::UnclosedPlaceholder { at })?
        + at
        + 1;
    let name = &source[at + 1..end];
    if !is_identifier(name) {
        return Err(TemplateError::InvalidName { at });
    }
    Ok((Piece::Value(name), end + 1))
}

fn is_identifier(name: &str) -> bool {
    let mut bytes = name.bytes();
    bytes
        .next()
        .is_some_and(|first| first == b'_' || first.is_ascii_alphabetic())
        && bytes.all(|byte| byte == b'_' || byte.is_ascii_alphanumeric())
}
