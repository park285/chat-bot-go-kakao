use std::collections::{BTreeMap, HashMap};
use std::fmt;

use super::raw::{Key, Mapping, Raw};

pub(super) type Table = BTreeMap<String, Node>;

#[derive(Clone, Debug, PartialEq)]
pub(super) enum Node {
    Text(String),
    Table(Table),
    List(Vec<Self>),
    Null,
    Other(&'static str),
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub struct MergeError;

impl fmt::Display for MergeError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str("map merge requires map or sequence of maps as the value")
    }
}

impl std::error::Error for MergeError {}

type Group<'a> = Vec<(String, &'a Raw)>;

pub(super) fn decode(raw: &Raw) -> Result<Option<Node>, MergeError> {
    Ok(Some(match raw {
        Raw::Text(text) => Node::Text(text.clone()),
        Raw::Null => Node::Null,
        Raw::Skip => return Ok(None),
        Raw::Other(kind) => Node::Other(kind),
        Raw::List(items) => Node::List(
            items
                .iter()
                .filter_map(|item| decode(item).transpose())
                .collect::<Result<_, _>>()?,
        ),
        Raw::Map(mapping) => Node::Table(decode_mapping(mapping)?),
    }))
}

fn decode_mapping(mapping: &Mapping) -> Result<Table, MergeError> {
    let string_keys = mapping.entries.iter().all(|(key, _)| key.is_text());
    let mut table = Table::new();
    for (name, value) in effective(mapping, string_keys)? {
        if let Some(node) = decode(value)? {
            table.insert(name, node);
        }
    }
    Ok(table)
}

fn effective(mapping: &Mapping, string_keys: bool) -> Result<Group<'_>, MergeError> {
    let target = named(&mapping.entries, string_keys);
    let Some(directive) = &mapping.merge else {
        return Ok(target);
    };
    let candidates = match directive.as_ref() {
        Raw::List(items) => items.iter().collect(),
        single => vec![single],
    };
    let mut groups = vec![target];
    for candidate in candidates {
        let Raw::Map(source) = candidate else {
            return Err(MergeError);
        };
        groups.push(effective(source, string_keys)?);
    }
    Ok(first_owner(groups))
}

fn named(entries: &[(Key, Raw)], string_keys: bool) -> Group<'_> {
    entries
        .iter()
        .filter_map(|(key, value)| key.name(string_keys).map(|name| (name, value)))
        .collect()
}

fn first_owner(groups: Vec<Group<'_>>) -> Group<'_> {
    let mut owners = HashMap::new();
    for (index, group) in groups.iter().enumerate() {
        for (name, _) in group {
            owners.entry(name.clone()).or_insert(index);
        }
    }
    let owners = &owners;
    groups
        .into_iter()
        .enumerate()
        .flat_map(|(index, group)| {
            group
                .into_iter()
                .filter(move |(name, _)| owners.get(name) == Some(&index))
        })
        .collect()
}
