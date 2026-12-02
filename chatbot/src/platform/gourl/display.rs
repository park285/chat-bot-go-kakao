use std::borrow::Cow;
use std::fmt::{self, Write as _};

use super::Url;
use super::escape::{Encoding, escaped, valid_encoded};

impl fmt::Display for Url<'_> {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        if !self.scheme.is_empty() {
            formatter.write_str(&self.scheme)?;
            formatter.write_char(':')?;
        }
        if self.opaque.is_empty() {
            self.write_authority(formatter)?;
            self.write_path(formatter)?;
        } else {
            formatter.write_str(self.opaque)?;
        }
        if self.force_query || !self.raw_query.is_empty() {
            formatter.write_char('?')?;
            formatter.write_str(self.raw_query)?;
        }
        if !self.fragment.is_empty() {
            formatter.write_char('#')?;
            self.write_fragment(formatter)?;
        }
        Ok(())
    }
}

impl Url<'_> {
    fn has_authority(&self) -> bool {
        !self.host.is_empty() || self.user.is_some()
    }

    fn write_authority(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        let present = !self.scheme.is_empty() || self.has_authority();
        if !present || (self.omit_host && !self.has_authority()) {
            return Ok(());
        }
        if self.has_authority() || !self.path.is_empty() {
            formatter.write_str("//")?;
        }
        if let Some(user) = &self.user {
            write!(formatter, "{user}@")?;
        }
        escaped(&self.host, Encoding::Host).try_for_each(|c| formatter.write_char(c))
    }

    fn escaped_path(&self) -> Cow<'_, str> {
        if !self.raw_path.is_empty() && valid_encoded(self.raw_path, Encoding::Path) {
            Cow::Borrowed(self.raw_path)
        } else if self.path.as_ref() == b"*" {
            Cow::Borrowed("*")
        } else {
            Cow::Owned(escaped(&self.path, Encoding::Path).collect())
        }
    }

    fn write_path(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        let escaped_path = self.escaped_path();
        let mut path = escaped_path.as_ref();
        if self.omit_host && !self.has_authority() && path.starts_with("//") {
            formatter.write_str("%2F")?;
            path = &path[1..];
        }
        if !path.is_empty() && !path.starts_with('/') && !self.host.is_empty() {
            formatter.write_char('/')?;
        }
        let first_segment = path.split_once('/').map_or(path, |(segment, _)| segment);
        if self.scheme.is_empty() && !self.has_authority() && first_segment.contains(':') {
            formatter.write_str("./")?;
        }
        formatter.write_str(path)
    }

    fn write_fragment(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        if !self.raw_fragment.is_empty() && valid_encoded(self.raw_fragment, Encoding::Fragment) {
            return formatter.write_str(self.raw_fragment);
        }
        escaped(&self.fragment, Encoding::Fragment).try_for_each(|c| formatter.write_char(c))
    }
}
