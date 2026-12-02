#[cfg(test)]
mod tests;

use std::fmt;
use std::sync::LazyLock;

use regex::Regex;

use crate::platform::gourl::Url;

pub const MAX_VIDEOS: usize = 10;

const WATCH_URL: &str = "https://www.youtube.com/watch?v=";
const VIDEO_ID_LEN: usize = 11;
const KNOWN_HOSTS: [&str; 8] = [
    "youtube.com",
    "www.youtube.com",
    "m.youtube.com",
    "music.youtube.com",
    "youtu.be",
    "www.youtu.be",
    "youtube-nocookie.com",
    "www.youtube-nocookie.com",
];
const SHORT_LINK_HOSTS: [&str; 2] = ["youtu.be", "www.youtu.be"];
const VIDEO_PATH_KINDS: [&[u8]; 3] = [b"shorts", b"embed", b"live"];
const TRAILING_PUNCTUATION: [char; 6] = ['.', ',', ';', ':', '!', '?'];

static URL_PATTERN: LazyLock<Regex> = LazyLock::new(|| {
    Regex::new(r#"(?i)https?://[^\t\n\f\r <>"'()\[\]{}]+"#).expect("YouTube URL pattern compiles")
});

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Error {
    NotVideo,
    InvalidVideoUrl,
    TooManyVideos,
}

impl fmt::Display for Error {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.write_str(match self {
            Self::NotVideo => "not a supported YouTube video URL",
            Self::InvalidVideoUrl => "invalid YouTube video URL",
            Self::TooManyVideos => "at most ten YouTube videos can be attached to one request",
        })
    }
}

impl std::error::Error for Error {}

pub fn extract(text: &str) -> Result<Vec<String>, Error> {
    let mut videos = Vec::new();
    for found in URL_PATTERN.find_iter(text) {
        let canonical = match canonical_url(found.as_str().trim_end_matches(TRAILING_PUNCTUATION)) {
            Ok(canonical) => canonical,
            Err(Error::NotVideo) => continue,
            Err(error) => return Err(error),
        };
        if videos.contains(&canonical) {
            continue;
        }
        if videos.len() == MAX_VIDEOS {
            return Err(Error::TooManyVideos);
        }
        videos.push(canonical);
    }
    Ok(videos)
}

pub fn canonical_url(raw: &str) -> Result<String, Error> {
    let Ok(url) = Url::parse(raw) else {
        return Err(if recognized_authority(raw) {
            Error::InvalidVideoUrl
        } else {
            Error::NotVideo
        });
    };
    let host = known_host(url.hostname()).ok_or(Error::NotVideo)?;
    if !matches!(url.scheme(), "http" | "https") || url.user().is_some() || !url.port().is_empty() {
        return Err(Error::InvalidVideoUrl);
    }
    let id = video_id(host, &url)?;
    valid_video_id(&id)
        .map(|id| format!("{WATCH_URL}{id}"))
        .ok_or(Error::InvalidVideoUrl)
}

fn recognized_authority(raw: &str) -> bool {
    let Some((_, rest)) = raw.split_once("://") else {
        return false;
    };
    let authority = rest.split(['/', '?', '#']).next().unwrap_or(rest);
    let host = authority
        .rsplit_once('@')
        .map_or(authority, |(_, host)| host);
    let host = host.split_once(':').map_or(host, |(host, _)| host);
    known_host(host.as_bytes()).is_some()
}

fn known_host(host: &[u8]) -> Option<&'static str> {
    let lowered = ascii_lowercase(host)?;
    KNOWN_HOSTS.into_iter().find(|known| *known == lowered)
}

fn ascii_lowercase(raw: &[u8]) -> Option<String> {
    std::str::from_utf8(raw)
        .ok()?
        .chars()
        .map(|letter| match letter {
            '\u{130}' => Some('i'),
            '\u{212a}' => Some('k'),
            ascii if ascii.is_ascii() => Some(ascii.to_ascii_lowercase()),
            _ => None,
        })
        .collect()
}

fn video_id(host: &str, url: &Url<'_>) -> Result<Vec<u8>, Error> {
    let path = url.path();
    let path = path.strip_suffix(b"/").unwrap_or(path);
    let relative = path.strip_prefix(b"/").unwrap_or(path);
    if SHORT_LINK_HOSTS.contains(&host) {
        return Ok(relative.to_vec());
    }
    if path == b"/watch" {
        let ids: Vec<Vec<u8>> = url
            .query_pairs()
            .filter(|(name, _)| name.as_ref() == b"v")
            .map(|(_, id)| id.into_owned())
            .collect();
        return <[Vec<u8>; 1]>::try_from(ids)
            .map(|[id]| id)
            .map_err(|_| Error::InvalidVideoUrl);
    }
    let Some(slash) = relative.iter().position(|byte| *byte == b'/') else {
        return Err(Error::NotVideo);
    };
    let (kind, id) = (&relative[..slash], &relative[slash + 1..]);
    if VIDEO_PATH_KINDS.contains(&kind) {
        Ok(id.to_vec())
    } else {
        Err(Error::NotVideo)
    }
}

fn valid_video_id(id: &[u8]) -> Option<&str> {
    let valid = id.len() == VIDEO_ID_LEN
        && id
            .iter()
            .all(|byte| byte.is_ascii_alphanumeric() || matches!(byte, b'_' | b'-'));
    if valid {
        std::str::from_utf8(id).ok()
    } else {
        None
    }
}
