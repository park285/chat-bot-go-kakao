use std::fmt;
use std::io;

use super::{
    FILE_NAME, MAX_DEVELOPER_PROMPT_BYTES, MAX_SKILL_COUNT, MAX_SKILL_DESCRIPTION_BYTES,
    MAX_SKILL_FILE_BYTES, MAX_SKILL_INSTRUCTION_BYTES, MAX_SKILL_NAME_BYTES,
};

#[derive(Debug)]
pub enum Error {
    DirectoryRequired,
    StatDirectory(io::Error),
    DirectorySymlink(String),
    NotDirectory(String),
    ReadDirectory(io::Error),
    EntrySymlink(String),
    UnexpectedFile(String),
    TooManyInDirectory,
    Load { skill: String, source: FileError },
    Build(RegistryError),
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::DirectoryRequired => formatter.write_str("skill directory is required"),
            Self::StatDirectory(_) => formatter.write_str("stat skill directory"),
            Self::DirectorySymlink(dir) => {
                write!(formatter, "skill directory {dir:?} must not be a symlink")
            }
            Self::NotDirectory(dir) => write!(formatter, "skill path {dir:?} is not a directory"),
            Self::ReadDirectory(_) => formatter.write_str("read skill directory"),
            Self::EntrySymlink(name) => {
                write!(formatter, "skill entry {name:?} must not be a symlink")
            }
            Self::UnexpectedFile(name) => {
                write!(
                    formatter,
                    "skill directory contains unexpected file {name:?}"
                )
            }
            Self::TooManyInDirectory => write!(
                formatter,
                "skill directory exceeds the maximum of {MAX_SKILL_COUNT} skills"
            ),
            Self::Load { skill, .. } => write!(formatter, "load skill {skill:?}"),
            Self::Build(_) => formatter.write_str("build skill registry"),
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::StatDirectory(error) | Self::ReadDirectory(error) => Some(error),
            Self::Load { source, .. } => Some(source),
            Self::Build(error) => Some(error),
            _ => None,
        }
    }
}

#[derive(Debug)]
pub enum FileError {
    DirectoryName(NameError),
    Stat(io::Error),
    Symlink,
    NotRegular,
    Open(io::Error),
    TooLarge,
    Read(io::Error),
    InvalidUtf8,
    Nul,
    MissingFrontmatter,
    UnclosedFrontmatter,
    Decode(Option<yaml_serde::Error>),
    MultipleDocuments,
    Trailing(yaml_serde::Error),
    Invalid(Invalid),
    NameMismatch { name: String, directory: String },
}

impl fmt::Display for FileError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::DirectoryName(error) => write!(formatter, "validate directory name: {error}"),
            Self::Stat(_) => write!(formatter, "stat {FILE_NAME}"),
            Self::Symlink => write!(formatter, "{FILE_NAME} must not be a symlink"),
            Self::NotRegular => write!(formatter, "{FILE_NAME} is not a regular file"),
            Self::Open(_) => write!(formatter, "open {FILE_NAME}"),
            Self::TooLarge => write!(
                formatter,
                "{FILE_NAME} exceeds {MAX_SKILL_FILE_BYTES} bytes"
            ),
            Self::Read(_) => write!(formatter, "read {FILE_NAME}"),
            Self::NameMismatch { name, directory } => write!(
                formatter,
                "skill name {name:?} must match directory {directory:?}"
            ),
            parse => write!(formatter, "parse {FILE_NAME}: {}", ParseDisplay(parse)),
        }
    }
}

struct ParseDisplay<'a>(&'a FileError);

impl fmt::Display for ParseDisplay<'_> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self.0 {
            FileError::InvalidUtf8 => write!(formatter, "{FILE_NAME} is not valid UTF-8"),
            FileError::Nul => write!(formatter, "{FILE_NAME} contains a NUL byte"),
            FileError::MissingFrontmatter => {
                write!(formatter, "{FILE_NAME} must start with YAML frontmatter")
            }
            FileError::UnclosedFrontmatter => {
                write!(formatter, "{FILE_NAME} frontmatter is not closed")
            }
            FileError::Decode(None) => write!(formatter, "decode {FILE_NAME} frontmatter: EOF"),
            FileError::Decode(Some(_)) => write!(formatter, "decode {FILE_NAME} frontmatter"),
            FileError::MultipleDocuments => write!(
                formatter,
                "{FILE_NAME} frontmatter contains multiple YAML documents"
            ),
            FileError::Trailing(_) => {
                write!(formatter, "decode trailing {FILE_NAME} frontmatter")
            }
            FileError::Invalid(invalid) => write!(formatter, "validate {FILE_NAME}: {invalid}"),
            _ => Ok(()),
        }
    }
}

impl std::error::Error for FileError {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Stat(error) | Self::Open(error) | Self::Read(error) => Some(error),
            Self::Decode(Some(error)) | Self::Trailing(error) => Some(error),
            _ => None,
        }
    }
}

#[derive(Debug, Clone, PartialEq, Eq)]
pub enum RegistryError {
    TooMany,
    Validate(usize, Invalid),
    Duplicate(String),
    PromptTooLarge,
}

impl fmt::Display for RegistryError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::TooMany => write!(
                formatter,
                "skill registry exceeds the maximum of {MAX_SKILL_COUNT} skills"
            ),
            Self::Validate(index, invalid) => {
                write!(formatter, "validate skill {index}: {invalid}")
            }
            Self::Duplicate(name) => write!(formatter, "skill name {name:?} is duplicated"),
            Self::PromptTooLarge => write!(
                formatter,
                "build developer prompt: installed skill prompt exceeds {MAX_DEVELOPER_PROMPT_BYTES} bytes"
            ),
        }
    }
}

impl std::error::Error for RegistryError {}

#[derive(Debug, Clone, PartialEq, Eq)]
pub enum Invalid {
    Name(NameError),
    BlankDescription,
    DescriptionTooLong,
    BlankInstructions,
    InstructionsTooLong,
    Nul,
}

impl fmt::Display for Invalid {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Name(error) => write!(formatter, "validate skill name: {error}"),
            Self::BlankDescription => formatter.write_str("skill description is blank"),
            Self::DescriptionTooLong => write!(
                formatter,
                "skill description exceeds {MAX_SKILL_DESCRIPTION_BYTES} bytes"
            ),
            Self::BlankInstructions => formatter.write_str("skill instructions are blank"),
            Self::InstructionsTooLong => write!(
                formatter,
                "skill instructions exceed {MAX_SKILL_INSTRUCTION_BYTES} bytes"
            ),
            Self::Nul => formatter.write_str("skill content contains a NUL byte"),
        }
    }
}

#[derive(Debug, Clone, PartialEq, Eq)]
pub enum NameError {
    Blank,
    TooLong,
    Pattern(String),
}

impl fmt::Display for NameError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Blank => formatter.write_str("skill name is blank"),
            Self::TooLong => write!(formatter, "skill name exceeds {MAX_SKILL_NAME_BYTES} bytes"),
            Self::Pattern(name) => write!(
                formatter,
                "skill name {name:?} must use lowercase letters, digits, and single hyphens"
            ),
        }
    }
}
