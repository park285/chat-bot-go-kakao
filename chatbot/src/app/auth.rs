use aws_lc_rs::digest::{SHA256, digest};
use http::HeaderMap;
use http::header::AUTHORIZATION;

pub(super) struct BearerToken {
    token: Option<Vec<u8>>,
}

impl BearerToken {
    pub(super) fn new(token: &str) -> Self {
        Self {
            token: (!token.trim().is_empty()).then(|| token.as_bytes().to_vec()),
        }
    }

    pub(super) fn admits(&self, headers: &HeaderMap) -> bool {
        let (Some(token), Some(value)) = (&self.token, headers.get(AUTHORIZATION)) else {
            return false;
        };
        let value = value.as_bytes();
        value
            .iter()
            .position(|byte| *byte == b' ')
            .is_some_and(|space| {
                value[..space].eq_ignore_ascii_case(b"Bearer")
                    && constant_time_eq(&value[space + 1..], token)
            })
    }
}

fn constant_time_eq(left: &[u8], right: &[u8]) -> bool {
    let (left_digest, right_digest) = (digest(&SHA256, left), digest(&SHA256, right));
    let difference = left_digest
        .as_ref()
        .iter()
        .zip(right_digest.as_ref())
        .fold(0_u8, |difference, (left, right)| {
            difference | (left ^ right)
        });
    difference == 0 && left.len() == right.len()
}
