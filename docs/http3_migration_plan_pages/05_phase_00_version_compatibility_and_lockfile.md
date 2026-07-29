# Iris ↔ chat-bot-go-kakao HTTP/3 전환 재작성 계획서

> Page 05/18 · 원문 라인 169-264
> 이전: [3. Transport contract](04_page_03_transport_contract.md) | [인덱스](00_index.md) | 다음: [5. Phase 1 — chatbotgo HTTP/3 webhook server 추가](06_phase_01_chatbotgo_h3_webhook_server.md)

## 4. Phase 0 — 버전 호환성 확정과 lockfile 정리

### 목표

HTTP/3 라이브러리를 최신으로 쓰되, 빌드 가능한 호환 세트를 먼저 확정합니다. 이 단계 없이는 Rust 쪽에서 타입 불일치가 날 가능성이 큽니다.

### 작업 파일

```text
chat-bot-go-kakao/go.mod
chat-bot-go-kakao/go.sum
/root/work/Iris/native/Cargo.toml
/root/work/Iris/native/iris-runtime/Cargo.toml
/root/work/Iris/native/Cargo.lock
docs/archive/http3-version-lock.md
```

### 실행 명령

```bash
# Go toolchain 확인
go env GOVERSION

# quic-go 최신 태그 확인 후 적용
go list -m -versions github.com/quic-go/quic-go
go get github.com/quic-go/quic-go@latest
go list -m github.com/quic-go/quic-go
go mod tidy

# Rust crate 후보 확인
cargo search h3 --limit 5
cargo search h3-quinn --limit 5
cargo search quinn --limit 5

# 적용 후 중복 quinn 검사
cargo metadata --manifest-path /root/work/Iris/native/Cargo.toml --format-version=1 > /tmp/iris-cargo-metadata.json
cargo tree --manifest-path /root/work/Iris/native/Cargo.toml -d | rg 'quinn|rustls|h3' || true
```

### 코드 레벨 결정 diff

`h3-quinn`이 `quinn 0.11.x`만 지원하는 상태라면 아래처럼 `quinn`을 호환 버전으로 맞춥니다. `quinn 0.12.x`를 강제로 쓰지 않습니다.

```diff
--- a/native/Cargo.toml
+++ b/native/Cargo.toml
@@
 [workspace.dependencies]
+h3 = "0.0.8"
+h3-quinn = "0.0.10"
+# h3-quinn이 의존하는 quinn major/minor와 반드시 맞춘다.
+# 실행 시점에 h3-quinn이 quinn 0.12를 지원하면 이 값을 올린다.
+quinn = { version = "0.11.7", default-features = false, features = ["runtime-tokio", "rustls-ring"] }
+rustls = { version = "0.23", default-features = false, features = ["ring", "std", "logging"] }
+rustls-pemfile = "2"
+rcgen = "0.14"
```

```diff
--- a/native/iris-runtime/Cargo.toml
+++ b/native/iris-runtime/Cargo.toml
@@
 [dependencies]
+h3 = { workspace = true }
+h3-quinn = { workspace = true }
+quinn = { workspace = true }
+rustls = { workspace = true }
+rustls-pemfile = { workspace = true }
+
+[dev-dependencies]
+rcgen = { workspace = true }
```

Go는 특정 버전을 문서에 박아두기보다 `@latest`로 resolve한 뒤 `go.mod`에 실제 버전을 고정합니다.

```diff
--- a/go.mod
+++ b/go.mod
@@
 require (
+    github.com/quic-go/quic-go vX.Y.Z
 )
```

### 수용 기준

```bash
go test ./... -run '^$'
cargo check --manifest-path /root/work/Iris/native/Cargo.toml --workspace
cargo tree --manifest-path /root/work/Iris/native/Cargo.toml -d | rg 'quinn|rustls' && exit 1 || true
```

`cargo tree -d`에서 `quinn`이 두 버전 이상 나오면 이 phase는 실패입니다.

---


---

## 이 페이지를 LLM에게 넘길 때의 작업 경계

- 이 페이지 안의 작업만 완료합니다.
- 이전/다음 Phase를 임의로 구현하지 않습니다.
- diff 결정사항을 먼저 반영하고, 수용 기준의 테스트 명령까지 실행합니다.
- 테스트가 실패하면 실패 로그와 수정 후보를 이 페이지 하단에 기록합니다.

## Phase 0 실행 기록

실행일: 2026-05-10

확정 버전:

```text
github.com/quic-go/quic-go v0.59.0
h3 0.0.8
h3-quinn 0.0.10
quinn 0.11.9
rustls 0.23.40
rustls-pemfile 2.2.0
rcgen 0.14.7
```

검증 결과:

```bash
GOWORK=off /usr/local/go/bin/go test ./... -run '^$'
cargo check --manifest-path /root/work/Iris/native/Cargo.toml --workspace
cargo tree --manifest-path /root/work/Iris/native/Cargo.toml -i quinn
cargo tree --manifest-path /root/work/Iris/native/Cargo.toml -i rustls
jq -r '.packages[] | select(.name=="h3" or .name=="h3-quinn" or .name=="quinn" or .name=="rustls" or .name=="rustls-pemfile" or .name=="rcgen") | [.name,.version] | @tsv' /tmp/iris-cargo-metadata.json | sort -u
```

위 검증은 통과했습니다. `/root/work/go.work`가 sibling module을 포함하므로 Go 검증은 `GOWORK=off`로 실행했습니다.

주의: 원래 수용 기준의 `cargo tree --manifest-path /root/work/Iris/native/Cargo.toml -d | rg 'quinn|rustls' && exit 1 || true` 명령은 `cargo tree -d`의 중복 패키지 부모 경로까지 검색해 false positive가 납니다. 현재 중복으로 보고되는 항목은 `getrandom`, `hashbrown`, `windows-sys`, `windows-targets` 계열이며, `quinn`과 `rustls` 자체는 각각 단일 버전입니다.
