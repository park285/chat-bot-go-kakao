use std::net::{Ipv4Addr, Ipv6Addr};

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum IpAddress {
    V4(Ipv4Addr),
    V6 { address: Ipv6Addr, zoned: bool },
}

impl IpAddress {
    pub fn parse(text: &str) -> Option<Self> {
        match text
            .bytes()
            .find(|byte| matches!(byte, b'.' | b':' | b'%'))?
        {
            b'.' => text.parse().ok().map(Self::V4),
            b':' => {
                let (address, zoned) = match text.split_once('%') {
                    Some((_, "")) => return None,
                    Some((address, _)) => (address, true),
                    None => (text, false),
                };
                let address = address.parse().ok()?;
                Some(Self::V6 { address, zoned })
            }
            _ => None,
        }
    }
}
