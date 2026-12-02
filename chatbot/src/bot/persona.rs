mod registry;
#[cfg(test)]
mod tests;

use std::collections::HashMap;
use std::sync::LazyLock;

use crate::platform::gotext;

pub use registry::{
    DeveloperParts, Registry, RegistryError, SharedDeveloperError, validate_shared_developer,
};

const MAX_LOWERCASE_SHRINK: usize = 3;

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq, Hash)]
pub enum PersonaId {
    #[default]
    Default,
    Sosuke,
    Miku,
}

impl PersonaId {
    pub const ALL: [Self; 3] = [Self::Default, Self::Sosuke, Self::Miku];

    pub const fn stored(self) -> &'static str {
        match self {
            Self::Default => "",
            Self::Sosuke => "sosuke",
            Self::Miku => "miku",
        }
    }

    pub fn from_stored(id: &str) -> Option<Self> {
        Self::ALL.into_iter().find(|persona| persona.stored() == id)
    }

    pub const fn display_name(self) -> &'static str {
        match self {
            Self::Default => "카푸봇",
            Self::Sosuke => "Aizen Sousuke",
            Self::Miku => "Hatsune Miku",
        }
    }

    pub const fn aliases(self) -> &'static [&'static str] {
        match self {
            Self::Default => &["기본", "카푸봇", "default", "kapubot"],
            Self::Sosuke => &["소스케", "아이젠", "아이젠 소스케", "sosuke", "aizen"],
            Self::Miku => &["미쿠", "하츠네 미쿠", "하츠네미쿠", "miku"],
        }
    }

    const fn config_key(self) -> &'static str {
        match self {
            Self::Default => "default",
            Self::Sosuke => "sosuke",
            Self::Miku => "miku",
        }
    }

    const fn index(self) -> usize {
        match self {
            Self::Default => 0,
            Self::Sosuke => 1,
            Self::Miku => 2,
        }
    }
}

struct AliasIndex {
    personas: HashMap<String, PersonaId>,
    longest: usize,
}

static ALIASES: LazyLock<AliasIndex> = LazyLock::new(|| {
    let personas: HashMap<String, PersonaId> = PersonaId::ALL
        .into_iter()
        .flat_map(|persona| {
            std::iter::once(persona.display_name())
                .chain(persona.aliases().iter().copied())
                .map(move |alias| (normalize(alias), persona))
        })
        .collect();
    let longest = personas.keys().map(String::len).max().unwrap_or(0);
    AliasIndex { personas, longest }
});

pub fn resolve(name: &str) -> Option<PersonaId> {
    let trimmed = name.trim();
    if trimmed.len() > ALIASES.longest * MAX_LOWERCASE_SHRINK {
        return None;
    }
    ALIASES.personas.get(&gotext::lower(trimmed)).copied()
}

fn normalize(name: &str) -> String {
    gotext::lower(name.trim())
}
