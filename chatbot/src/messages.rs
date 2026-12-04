mod node;
#[cfg(test)]
mod tests;

use std::fmt;
use std::fs;
use std::io;
use std::path::Path;

use serde::Deserialize;

use node::{Node, Table};

pub type Param<'a> = (&'a str, &'a dyn fmt::Display);

#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct Catalog {
    root: Table,
}

#[derive(Debug)]
pub enum ParseError {
    Yaml(yaml_serde::Error),
    Root(&'static str),
}

impl fmt::Display for ParseError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Yaml(source) => write!(formatter, "unmarshal yaml failed: {source}"),
            Self::Root(kind) => write!(formatter, "unexpected yaml root type: {kind}"),
        }
    }
}

impl std::error::Error for ParseError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Yaml(source) => Some(source),
            Self::Root(_) => None,
        }
    }
}

#[derive(Debug)]
pub enum LoadError {
    MissingPath,
    Stat(io::Error),
    NotRegularFile(String),
    Read(io::Error),
    Parse { path: String, source: ParseError },
}

impl fmt::Display for LoadError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::MissingPath => formatter.write_str("message template path is required"),
            Self::Stat(source) => write!(formatter, "stat message template file: {source}"),
            Self::NotRegularFile(path) => {
                write!(
                    formatter,
                    "message template path {path:?} is not a regular file"
                )
            }
            Self::Read(source) => write!(formatter, "read message template file: {source}"),
            Self::Parse { path, source } => {
                write!(
                    formatter,
                    "load message templates from path {path:?}: {source}"
                )
            }
        }
    }
}

impl std::error::Error for LoadError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::MissingPath | Self::NotRegularFile(_) => None,
            Self::Stat(source) | Self::Read(source) => Some(source),
            Self::Parse { source, .. } => Some(source),
        }
    }
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct MissingKey(pub String);

impl fmt::Display for MissingKey {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        write!(formatter, "missing message template key {:?}", self.0)
    }
}

impl std::error::Error for MissingKey {}

impl Catalog {
    pub fn from_path(path: &str) -> Result<Self, LoadError> {
        let path = clean_path(path.trim());
        if path == "." {
            return Err(LoadError::MissingPath);
        }
        let metadata = fs::metadata(Path::new(&path)).map_err(LoadError::Stat)?;
        if !metadata.is_file() {
            return Err(LoadError::NotRegularFile(path));
        }
        let yaml = fs::read_to_string(&path).map_err(LoadError::Read)?;
        Self::from_yaml(&yaml).map_err(|source| LoadError::Parse { path, source })
    }

    pub fn from_yaml(yaml: &str) -> Result<Self, ParseError> {
        let yaml = yaml.strip_prefix('\u{feff}').unwrap_or(yaml);
        let Some(document) = yaml_serde::Deserializer::from_str(yaml).next() else {
            return Ok(Self::default());
        };
        match Option::<Node>::deserialize(document).map_err(ParseError::Yaml)? {
            Some(Node::Table(root)) => Ok(Self { root }),
            None => Ok(Self::default()),
            Some(Node::Text(_)) => Err(ParseError::Root("string")),
        }
    }

    pub fn get(&self, key: &str, params: &[Param<'_>]) -> String {
        let Some(template) = self.lookup(key) else {
            return key.to_owned();
        };
        fill(template, params)
    }

    pub fn lookup(&self, key: &str) -> Option<&str> {
        match self.resolve(key)? {
            Node::Text(text) => Some(text),
            Node::Table(_) => None,
        }
    }

    pub fn child_keys(&self, key: &str) -> Option<Vec<&str>> {
        match self.resolve(key)? {
            Node::Table(table) => Some(table.keys().map(String::as_str).collect()),
            Node::Text(_) => None,
        }
    }

    pub fn require(&self, keys: &[&str]) -> Result<(), MissingKey> {
        match keys.iter().find(|key| self.lookup(key).is_none()) {
            Some(key) => Err(MissingKey((*key).to_owned())),
            None => Ok(()),
        }
    }

    fn resolve(&self, key: &str) -> Option<&Node> {
        if key.trim().is_empty() {
            return None;
        }
        let mut parts = key.split('.');
        let first = self.root.get(parts.next()?)?;
        parts.try_fold(first, |node, part| match node {
            Node::Table(table) => table.get(part),
            Node::Text(_) => None,
        })
    }
}

fn clean_path(path: &str) -> String {
    let rooted = path.starts_with('/');
    let mut parts: Vec<&str> = Vec::new();
    for part in path.split('/') {
        match part {
            "" | "." => {}
            ".." if parts.last().is_some_and(|last| *last != "..") => {
                parts.pop();
            }
            ".." if rooted => {}
            other => parts.push(other),
        }
    }
    let joined = parts.join("/");
    if rooted {
        format!("/{joined}")
    } else if joined.is_empty() {
        ".".to_owned()
    } else {
        joined
    }
}

pub fn fill(template: &str, params: &[Param<'_>]) -> String {
    let longest = params.iter().map(|(name, _)| name.len()).max().unwrap_or(0);
    let mut text = String::with_capacity(template.len());
    let mut rest = template;
    while let Some(open) = rest.find('{') {
        text.push_str(&rest[..open]);
        let after = &rest[open + 1..];
        let value = after
            .bytes()
            .take(longest + 1)
            .position(|byte| byte == b'}')
            .and_then(|close| {
                let name = &after[..close];
                let (_, value) = params.iter().find(|(candidate, _)| *candidate == name)?;
                Some((close, value))
            });
        if let Some((close, value)) = value {
            text.push_str(&value.to_string());
            rest = &after[close + 1..];
        } else {
            text.push('{');
            rest = after;
        }
    }
    text.push_str(rest);
    text
}
