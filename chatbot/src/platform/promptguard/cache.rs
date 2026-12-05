use std::collections::{HashMap, VecDeque};
use std::sync::{Mutex, PoisonError};
use std::time::{Duration, Instant};

use super::types::Evaluation;

#[cfg(test)]
mod tests;

#[derive(Debug)]
struct Entry {
    value: Evaluation,
    expires_at: Instant,
    stamp: u64,
}

#[derive(Debug)]
struct Record {
    expires_at: Instant,
    stamp: u64,
    key: String,
}

#[derive(Debug, Default)]
struct Entries {
    values: HashMap<String, Entry>,
    order: VecDeque<Record>,
    next_stamp: u64,
}

impl Entries {
    fn expire(&mut self, now: Instant) {
        while self
            .order
            .front()
            .is_some_and(|record| now > record.expires_at)
        {
            self.pop_oldest();
        }
    }

    fn evict_oldest(&mut self) {
        while !self.order.is_empty() {
            if self.pop_oldest() {
                return;
            }
        }
    }

    fn pop_oldest(&mut self) -> bool {
        let Some(record) = self.order.pop_front() else {
            return false;
        };
        let current = self
            .values
            .get(&record.key)
            .is_some_and(|entry| entry.stamp == record.stamp);
        if current {
            self.values.remove(&record.key);
        }
        current
    }
}

#[derive(Debug)]
pub struct TtlCache {
    entries: Mutex<Entries>,
    max_size: usize,
    ttl: Duration,
}

impl TtlCache {
    pub fn new(max_size: usize, ttl: Duration) -> Self {
        Self {
            entries: Mutex::new(Entries::default()),
            max_size: max_size.max(1),
            ttl,
        }
    }

    pub fn get(&self, key: &str, now: Instant) -> Option<Evaluation> {
        let mut entries = self.entries.lock().unwrap_or_else(PoisonError::into_inner);
        let entry = entries.values.get(key)?;
        if now > entry.expires_at {
            entries.values.remove(key);
            return None;
        }
        Some(entry.value.clone())
    }

    pub fn set(&self, key: String, value: Evaluation, now: Instant) {
        let mut entries = self.entries.lock().unwrap_or_else(PoisonError::into_inner);
        entries.expire(now);
        if !entries.values.contains_key(&key) && entries.values.len() >= self.max_size {
            entries.evict_oldest();
        }
        let expires_at = now + self.ttl;
        let stamp = entries.next_stamp;
        entries.next_stamp = stamp.wrapping_add(1);
        entries.order.push_back(Record {
            expires_at,
            stamp,
            key: key.clone(),
        });
        entries.values.insert(
            key,
            Entry {
                value,
                expires_at,
                stamp,
            },
        );
    }

    #[cfg(test)]
    pub fn entry_count(&self) -> usize {
        self.entries
            .lock()
            .unwrap_or_else(PoisonError::into_inner)
            .values
            .len()
    }
}
