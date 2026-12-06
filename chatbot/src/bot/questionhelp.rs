mod cards;
mod catalog;
mod limiter;
#[cfg(test)]
mod tests;

use std::fmt;

pub use cards::Card;
pub use catalog::{Catalog, CatalogCard, Entry};
pub use limiter::{DEFAULT_WINDOW, LimitError, Limiter};

const CATALOG_JSON: &str = include_str!("questionhelp/assets/catalog.json");

pub struct Help {
    catalog: Catalog,
    cards: Vec<Card>,
    plaintext: String,
}

impl Help {
    pub fn embedded() -> Result<Self, Error> {
        Self::assemble(CATALOG_JSON, &cards::EMBEDDED)
    }

    fn assemble(json: &str, assets: &[cards::Asset]) -> Result<Self, Error> {
        let catalog = catalog::parse(json)?;
        let cards = cards::approve(&catalog.cards, assets)?;
        let plaintext = catalog.plaintext();
        Ok(Self {
            catalog,
            cards,
            plaintext,
        })
    }

    pub const fn catalog(&self) -> &Catalog {
        &self.catalog
    }

    pub fn cards(&self) -> &[Card] {
        &self.cards
    }

    pub fn plaintext(&self) -> &str {
        &self.plaintext
    }
}

#[derive(Debug)]
pub enum Error {
    Parse(serde_json::Error),
    Invalid(String),
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Parse(_) => formatter.write_str("parse question help catalog"),
            Self::Invalid(problem) => formatter.write_str(problem),
        }
    }
}

impl std::error::Error for Error {
    fn source(&self) -> Option<&(dyn std::error::Error + 'static)> {
        match self {
            Self::Parse(error) => Some(error),
            Self::Invalid(_) => None,
        }
    }
}
