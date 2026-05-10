# HTTP/3 version lock

Phase 0 resolved the HTTP/3 dependency set on 2026-05-10.

## Go

```text
go env GOVERSION
go1.26.3

go list -m -versions github.com/quic-go/quic-go
latest selected: v0.59.0
```

Locked in `go.mod`:

```text
github.com/quic-go/quic-go v0.59.0
```

Go commands for this repository should use `GOWORK=off` when validating this lock, because `/root/work/go.work` includes unrelated sibling modules.

## Rust

Crate search results selected the latest compatible HTTP/3 stack for the Iris runtime:

```text
h3 = 0.0.8
h3-quinn = 0.0.10
quinn = 0.11.9
rustls = 0.23.40
rustls-pemfile = 2.2.0
rcgen = 0.14.7
```

`h3-quinn 0.0.10` depends on `h3 0.0.8` and `quinn ^0.11.7`, so `quinn 0.11.9` is the compatible `0.11.x` line. Do not force `quinn 0.12.x` unless `h3-quinn` publishes support for it.

Locked in `/root/work/Iris/native/Cargo.lock`:

```text
h3 0.0.8
h3-quinn 0.0.10
quinn 0.11.9
quinn-proto 0.11.14
quinn-udp 0.5.14
rustls 0.23.40
rustls-pemfile 2.2.0
rustls-pki-types 1.14.1
rustls-webpki 0.103.13
rcgen 0.14.7
```

`cargo tree -d` still reports unrelated duplicate transitive crates such as `getrandom` and `hashbrown`. It does not report multiple `quinn` or `rustls` package versions.
