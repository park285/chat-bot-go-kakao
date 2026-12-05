use std::collections::{BTreeMap, HashMap};
use std::sync::Arc;

use super::{CachePath, Eviction, Lookup, Observer};

#[derive(Clone, Copy, Debug, PartialEq, Eq, Hash)]
pub struct Key {
    pub generation: u64,
    pub file: usize,
}

#[derive(Clone, Debug, PartialEq, Eq)]
pub struct Image {
    pub data: Arc<[u8]>,
    pub content_type: &'static str,
}

#[derive(Clone, Copy, Debug, Default, PartialEq, Eq)]
pub struct StatsSnapshot {
    pub hits: u64,
    pub misses: u64,
    pub evictions_count: u64,
    pub evictions_bytes: u64,
    pub entries: usize,
    pub bytes: usize,
}

struct Entry {
    image: Image,
    tick: u64,
}

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Admit {
    EvictingOlder,
    OnlyIfRoom,
}

#[derive(Default)]
struct Evicted {
    bytes: u64,
    count: u64,
}

pub struct ImageCache {
    observer: Option<Arc<dyn Observer>>,
    max_bytes: usize,
    max_entries: usize,
    entries: HashMap<Key, Entry>,
    order: BTreeMap<u64, Key>,
    next_tick: u64,
    stats: StatsSnapshot,
}

impl ImageCache {
    pub fn new(max_bytes: usize, max_entries: usize, observer: Option<Arc<dyn Observer>>) -> Self {
        Self {
            observer,
            max_bytes: max_bytes.max(1),
            max_entries: max_entries.max(1),
            entries: HashMap::new(),
            order: BTreeMap::new(),
            next_tick: 0,
            stats: StatsSnapshot::default(),
        }
    }

    pub fn lookup(&mut self, key: Key, path: CachePath) -> Option<Image> {
        let found = self.touch(key);
        let result = if found.is_some() {
            self.stats.hits += 1;
            Lookup::Hit
        } else {
            self.stats.misses += 1;
            Lookup::Miss
        };
        if let Some(observer) = &self.observer {
            observer.observe_emoticon_lookup(path, result);
        }
        found
    }

    pub fn peek(&mut self, key: Key) -> Option<Image> {
        self.touch(key)
    }

    fn touch(&mut self, key: Key) -> Option<Image> {
        let tick = self.tick();
        let entry = self.entries.get_mut(&key)?;
        self.order.remove(&entry.tick);
        entry.tick = tick;
        self.order.insert(tick, key);
        Some(entry.image.clone())
    }

    const fn tick(&mut self) -> u64 {
        self.next_tick += 1;
        self.next_tick
    }

    pub fn store(&mut self, key: Key, image: Image, admit: Admit) -> bool {
        let size = image.data.len();
        if size == 0 || size > self.max_bytes {
            return false;
        }
        let replaced = self.remove(key);
        let evicted = if admit == Admit::EvictingOlder {
            self.evict_for(size)
        } else {
            Evicted::default()
        };
        let fits = self.bytes() + size <= self.max_bytes && self.entries.len() < self.max_entries;
        if fits {
            let tick = self.tick();
            self.order.insert(tick, key);
            self.entries.insert(key, Entry { image, tick });
            self.stats.bytes += size;
        }
        if let Some(observer) = &self.observer {
            if fits || replaced || evicted.bytes + evicted.count > 0 {
                observer.observe_emoticon_cache_state(self.entries.len(), self.stats.bytes);
            }
            report_evictions(observer.as_ref(), &evicted);
        }
        fits
    }

    fn evict_for(&mut self, incoming: usize) -> Evicted {
        let mut evicted = Evicted::default();
        while let Some((_, oldest)) = self.order.first_key_value() {
            let over_bytes = self.bytes() + incoming > self.max_bytes;
            if !over_bytes && self.entries.len() < self.max_entries {
                break;
            }
            let oldest = *oldest;
            self.remove(oldest);
            if over_bytes {
                evicted.bytes += 1;
            } else {
                evicted.count += 1;
            }
        }
        self.stats.evictions_bytes += evicted.bytes;
        self.stats.evictions_count += evicted.count;
        evicted
    }

    fn remove(&mut self, key: Key) -> bool {
        let Some(entry) = self.entries.remove(&key) else {
            return false;
        };
        self.order.remove(&entry.tick);
        self.stats.bytes -= entry.image.data.len();
        true
    }

    pub fn evict_generation(&mut self, generation: u64) {
        let before = self.entries.len();
        let stale: Vec<Key> = self
            .entries
            .keys()
            .filter(|key| key.generation == generation)
            .copied()
            .collect();
        for key in stale {
            self.remove(key);
        }
        if let Some(observer) = self
            .observer
            .as_ref()
            .filter(|_| before != self.entries.len())
        {
            observer.observe_emoticon_cache_state(self.entries.len(), self.stats.bytes);
        }
    }

    pub fn is_full(&self) -> bool {
        self.bytes() >= self.max_bytes || self.entries.len() >= self.max_entries
    }

    const fn bytes(&self) -> usize {
        self.stats.bytes
    }

    pub fn snapshot(&self) -> StatsSnapshot {
        StatsSnapshot {
            entries: self.entries.len(),
            ..self.stats
        }
    }
}

fn report_evictions(observer: &dyn Observer, evicted: &Evicted) {
    for _ in 0..evicted.bytes {
        observer.observe_emoticon_eviction(Eviction::Bytes);
    }
    for _ in 0..evicted.count {
        observer.observe_emoticon_eviction(Eviction::Count);
    }
}
