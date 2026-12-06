use std::collections::HashMap;
use std::collections::hash_map::Entry;
use std::sync::Arc;

use super::manifest::{CategorySpec, ItemSpec, Manifest};
use super::root::{PackRoot, clean_relative};
use super::{Error, MAX_IMAGE_BYTES};
use crate::platform::errorchain::Chain;
use crate::platform::jsonstrict::JsonObject;
use crate::platform::plaintext::lower;

const RESERVED_TOKENS: [&str; 6] = ["목록", "리스트", "카테고리", "분류", "도움", "사용법"];

pub fn normalize_token(raw: &str) -> String {
    lower(raw.trim())
}

pub fn is_reserved(raw: &str) -> bool {
    RESERVED_TOKENS.contains(&normalize_token(raw).as_str())
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct KeySummary {
    pub key: String,
    pub count: usize,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct CategorySummary {
    pub command: String,
    pub name: String,
    pub aliases: Vec<String>,
    pub image_count: usize,
    pub keys: Vec<KeySummary>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct CatalogSummary {
    pub pack: String,
    pub command: String,
    pub total_count: usize,
    pub key_count: usize,
    pub categories: Vec<CategorySummary>,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Item {
    pub key: String,
    pub category: usize,
    pub file: usize,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Scope<'a> {
    All,
    Category(usize),
    Key(&'a str),
}

pub type Resolved<'a> = (Scope<'a>, &'a [usize]);

#[derive(Debug)]
pub struct Catalog {
    pub command: String,
    pub categories: Vec<CategorySummary>,
    pub items: Vec<Item>,
    pub files: Vec<Arc<str>>,
    all: Vec<usize>,
    by_token: HashMap<String, usize>,
    items_by_category: Vec<Vec<usize>>,
    items_by_key: HashMap<String, Vec<usize>>,
}

impl Catalog {
    pub fn compile(manifest: Manifest, root: &PackRoot) -> Result<Self, Error> {
        if manifest.version != 1 {
            return Err(invalid("unsupported version"));
        }
        let command = manifest.command.trim().to_owned();
        if command.is_empty() {
            return Err(invalid("command is required"));
        }
        if manifest.items.is_empty() {
            return Err(invalid("items must not be empty"));
        }
        let categories = Categories::index(&manifest.categories)?;
        let mut builder = Builder::new(categories);
        for (index, JsonObject(raw)) in manifest.items.into_iter().enumerate() {
            builder
                .add(&raw, root)
                .map_err(|detail| invalid(&format!("item[{index}]: {detail}")))?;
        }
        Ok(builder.finish(command))
    }

    pub fn summary(&self, pack: &str) -> CatalogSummary {
        CatalogSummary {
            pack: pack.to_owned(),
            command: self.command.clone(),
            total_count: self.items.len(),
            key_count: self.items_by_key.len(),
            categories: self.categories.clone(),
        }
    }

    pub fn category(&self, query: &str) -> Option<&CategorySummary> {
        let token = normalize_token(query);
        if token.is_empty() {
            return None;
        }
        self.by_token
            .get(&token)
            .and_then(|index| self.categories.get(*index))
    }

    pub fn resolve(&self, token: &str) -> Option<Resolved<'_>> {
        if token.is_empty() {
            return Some((Scope::All, self.all.as_slice())).filter(|(_, items)| !items.is_empty());
        }
        if let Some(category) = self.by_token.get(token) {
            let items = self.items_by_category[*category].as_slice();
            return (!items.is_empty()).then_some((Scope::Category(*category), items));
        }
        self.items_by_key
            .get_key_value(token)
            .filter(|(_, items)| !items.is_empty())
            .map(|(key, items)| (Scope::Key(key.as_str()), items.as_slice()))
    }
}

fn invalid(detail: &str) -> Error {
    Error::InvalidManifest(detail.to_owned())
}

struct Categories {
    names: Vec<String>,
    aliases: Vec<Vec<String>>,
    by_token: HashMap<String, usize>,
    by_name: HashMap<String, usize>,
}

impl Categories {
    fn index(specs: &[JsonObject<CategorySpec>]) -> Result<Self, Error> {
        let mut categories = Self {
            names: Vec::with_capacity(specs.len()),
            aliases: Vec::with_capacity(specs.len()),
            by_token: HashMap::new(),
            by_name: HashMap::new(),
        };
        for JsonObject(spec) in specs {
            categories.add(spec)?;
        }
        Ok(categories)
    }

    fn add(&mut self, spec: &CategorySpec) -> Result<(), Error> {
        let index = self.names.len();
        let name = spec.name.trim().to_owned();
        let token = usable_token(&name)
            .ok_or_else(|| invalid(&format!("invalid category name {:?}", spec.name)))?;
        if self.by_token.contains_key(&token) {
            return Err(invalid(&format!("duplicate category token {name:?}")));
        }
        let mut aliases = Vec::with_capacity(spec.aliases.len());
        for alias in &spec.aliases {
            let trimmed = alias.trim();
            let alias_token = usable_token(trimmed)
                .ok_or_else(|| invalid(&format!("invalid category alias {alias:?}")))?;
            if self.by_token.insert(alias_token, index).is_some() {
                return Err(invalid(&format!("duplicate category alias {alias:?}")));
            }
            aliases.push(trimmed.to_owned());
        }
        self.by_token.insert(token, index);
        self.by_name.insert(name.clone(), index);
        self.names.push(name);
        self.aliases.push(aliases);
        Ok(())
    }
}

fn usable_token(raw: &str) -> Option<String> {
    let token = normalize_token(raw);
    (!token.is_empty() && !is_reserved(&token)).then_some(token)
}

struct Builder {
    categories: Categories,
    items: Vec<Item>,
    files: Vec<Arc<str>>,
    file_ids: HashMap<Arc<str>, usize>,
    items_by_key: HashMap<String, Vec<usize>>,
    owner_by_key: HashMap<String, KeySlot>,
    keys_by_category: Vec<Vec<KeySummary>>,
}

impl Builder {
    fn new(categories: Categories) -> Self {
        let count = categories.names.len();
        Self {
            categories,
            items: Vec::new(),
            files: Vec::new(),
            file_ids: HashMap::new(),
            items_by_key: HashMap::new(),
            owner_by_key: HashMap::new(),
            keys_by_category: vec![Vec::new(); count],
        }
    }

    fn add(&mut self, raw: &ItemSpec, root: &PackRoot) -> Result<(), String> {
        let key = raw.key.trim();
        let token = normalize_token(key);
        if token.is_empty() || is_reserved(&token) {
            return Err(format!("invalid key {:?}", raw.key));
        }
        if self.categories.by_token.contains_key(&token) {
            return Err(format!("key {:?} collides with category", raw.key));
        }
        let category = *self
            .categories
            .by_name
            .get(raw.category.trim())
            .ok_or_else(|| format!("unknown category {:?}", raw.category))?;
        let file = self.file(raw.file.trim(), root)?;
        let slot = self.claim_key(&token, key, category)?;
        self.keys_by_category[category][slot.position].count += 1;
        let index = self.items.len();
        self.items.push(Item {
            key: key.to_owned(),
            category,
            file,
        });
        self.items_by_key.entry(token).or_default().push(index);
        Ok(())
    }

    fn claim_key(&mut self, token: &str, key: &str, category: usize) -> Result<KeySlot, String> {
        let keys = &mut self.keys_by_category[category];
        match self.owner_by_key.entry(token.to_owned()) {
            Entry::Occupied(owner) if owner.get().category != category => Err(format!(
                "key {key:?} spans categories {:?} and {:?}",
                self.categories.names[owner.get().category],
                self.categories.names[category]
            )),
            Entry::Occupied(owner) => Ok(*owner.get()),
            Entry::Vacant(vacant) => {
                keys.push(KeySummary {
                    key: key.to_owned(),
                    count: 0,
                });
                Ok(*vacant.insert(KeySlot {
                    category,
                    position: keys.len() - 1,
                }))
            }
        }
    }

    fn file(&mut self, raw: &str, root: &PackRoot) -> Result<usize, String> {
        let relative = clean_relative(raw).ok_or_else(|| format!("invalid file path {raw:?}"))?;
        if let Some(id) = self.file_ids.get(relative.as_str()) {
            return Ok(*id);
        }
        let metadata = root
            .stat(&relative)
            .map_err(|error| format!("stat file {relative:?}: {error}", error = Chain(&error)))?;
        if !metadata.is_file() || metadata.len() == 0 || metadata.len() > MAX_IMAGE_BYTES {
            return Err(format!("invalid file {relative:?}"));
        }
        let id = self.files.len();
        let relative: Arc<str> = relative.into();
        self.files.push(Arc::clone(&relative));
        self.file_ids.insert(relative, id);
        Ok(id)
    }

    fn finish(self, command: String) -> Catalog {
        let mut items_by_category = vec![Vec::new(); self.categories.names.len()];
        for (index, item) in self.items.iter().enumerate() {
            items_by_category[item.category].push(index);
        }
        let categories = self
            .categories
            .names
            .into_iter()
            .zip(self.categories.aliases)
            .zip(self.keys_by_category)
            .zip(&items_by_category)
            .map(|(((name, aliases), keys), items)| CategorySummary {
                command: command.clone(),
                name,
                aliases,
                image_count: items.len(),
                keys,
            })
            .collect();
        Catalog {
            command,
            categories,
            all: (0..self.items.len()).collect(),
            items: self.items,
            files: self.files,
            by_token: self.categories.by_token,
            items_by_category,
            items_by_key: self.items_by_key,
        }
    }
}

#[derive(Clone, Copy)]
struct KeySlot {
    category: usize,
    position: usize,
}
