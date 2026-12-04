use crate::platform::valkey::{SplitError, join_host_port, split_host_port};

#[test]
fn split_host_port_handles_brackets_and_missing_ports() {
    let accepted = [
        ("localhost:80", ("localhost", "80")),
        ("127.0.0.1:6379", ("127.0.0.1", "6379")),
        ("[::1]:80", ("::1", "80")),
        ("[fe80::1%lo0]:80", ("fe80::1%lo0", "80")),
        (":80", ("", "80")),
        ("host:", ("host", "")),
        ("[]:0", ("", "0")),
        ("[::1]:", ("::1", "")),
    ];
    for (input, want) in accepted {
        assert_eq!(split_host_port(input), Ok(want), "{input}");
    }
    let rejected = [
        ("localhost", SplitError::MissingPort),
        ("[::1]", SplitError::MissingPort),
        ("[::1]x", SplitError::MissingPort),
        ("::1:80", SplitError::TooManyColons),
        ("[::1]::80", SplitError::TooManyColons),
        ("[::1", SplitError::MissingBracket),
        ("[a]b]:80", SplitError::MissingPort),
        ("a[b:80", SplitError::UnexpectedBracket),
        ("a]b:80", SplitError::UnexpectedBracket),
        ("[a:b]c]:80", SplitError::MissingPort),
        ("", SplitError::MissingPort),
    ];
    for (input, want) in rejected {
        assert_eq!(split_host_port(input), Err(want), "{input}");
    }
}

#[test]
fn join_host_port_brackets_only_ipv6_literals() {
    assert_eq!(join_host_port("valkey", 6379), "valkey:6379");
    assert_eq!(join_host_port("::1", 6380), "[::1]:6380");
    assert_eq!(join_host_port("127.0.0.1", 1), "127.0.0.1:1");
}
