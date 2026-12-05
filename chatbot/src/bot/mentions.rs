#[cfg(test)]
mod tests;

use std::collections::HashSet;

use crate::bot::types::IncomingMentionTarget;

const MAX_MENTION_TARGETS: usize = 8;
const MAX_USER_ID_DIGITS: usize = 20;
const MENTION_SIGIL: char = '@';

fn canonical_user_id(raw: &str) -> Option<String> {
    let raw = raw.trim();
    if raw.is_empty() || raw.len() > MAX_USER_ID_DIGITS || !raw.bytes().all(|b| b.is_ascii_digit())
    {
        return None;
    }
    raw.parse::<u64>()
        .ok()
        .filter(|value| *value != 0)
        .map(|value| value.to_string())
}

pub fn normalized_targets(targets: &[IncomingMentionTarget]) -> Vec<IncomingMentionTarget> {
    let mut seen = HashSet::with_capacity(targets.len().min(MAX_MENTION_TARGETS));
    targets
        .iter()
        .filter_map(|target| {
            let user_id = canonical_user_id(&target.user_id)?;
            seen.insert(user_id.clone()).then(|| IncomingMentionTarget {
                user_id,
                nickname: target.nickname.trim().to_owned(),
                at: target.at.clone(),
                len: target.len,
            })
        })
        .take(MAX_MENTION_TARGETS)
        .collect()
}

pub fn targets_with_prompt_names(
    prompt: &str,
    targets: &[IncomingMentionTarget],
) -> Vec<IncomingMentionTarget> {
    let chars: Vec<char> = prompt.chars().collect();
    normalized_targets(targets)
        .into_iter()
        .enumerate()
        .filter(|(ordinal, target)| has_prompt_name(&chars, target, *ordinal))
        .map(|(_, target)| target)
        .collect()
}

fn has_prompt_name(chars: &[char], target: &IncomingMentionTarget, ordinal: usize) -> bool {
    if chars.is_empty() || target.len <= 0 {
        return false;
    }
    target
        .at
        .iter()
        .any(|at| name_at(chars, *at, target.len).is_some())
        || name_by_ordinal(chars, ordinal, target.len).is_some()
}

fn name_by_ordinal(chars: &[char], ordinal: usize, len: i64) -> Option<String> {
    let (at, _) = chars
        .iter()
        .enumerate()
        .filter(|(_, ch)| **ch == MENTION_SIGIL)
        .nth(ordinal)?;
    name_at(chars, i64::try_from(at).ok()?, len)
}

fn name_at(chars: &[char], at: i64, len: i64) -> Option<String> {
    let at = usize::try_from(at).ok().filter(|at| *at < chars.len())?;
    let len = usize::try_from(len).ok().filter(|len| *len > 0)?;
    let start = if chars[at] == MENTION_SIGIL {
        at + 1
    } else if at > 0 && chars[at - 1] == MENTION_SIGIL {
        at
    } else {
        return None;
    };
    let end = start.checked_add(len).filter(|end| *end <= chars.len())?;
    if start >= chars.len() {
        return None;
    }
    let name: String = chars[start..end].iter().collect();
    let name = name.trim();
    (!name.is_empty()).then(|| name.to_owned())
}
