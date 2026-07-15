# 릴리즈 버전 관리

ChatBotGo의 현재 릴리즈 버전 단일 기준은 저장소 루트의 `VERSION`입니다. 값은 `v` 접두사
없는 안정 SemVer `MAJOR.MINOR.PATCH` 형식으로 관리하며 Git tag에는 `v` 접두사를 붙입니다.
배포 build metadata와 container image label도 이 값을 사용합니다.

## 버전 변경 기준

- `MAJOR`: 호환되지 않는 webhook, 설정, 저장소 또는 운영 계약 변경
- `MINOR`: 하위 호환 기능 추가
- `PATCH`: 하위 호환 수정과 보안·운영 안정화
- 문서만 바뀌고 배포 artifact가 달라지지 않으면 버전을 올리지 않습니다.

## 릴리즈 절차

1. `VERSION`을 변경합니다.
2. `CHANGELOG.md`의 `미출시` 항목을 `## v<version> - YYYY-MM-DD` 구간으로 옮깁니다.
3. `bash scripts/check-release-version.sh`와 저장소의 전체 pre-push gate를 통과시킵니다.
4. 검증된 릴리즈 commit을 `main`에 반영합니다.
5. 해당 commit에 annotated tag `v<version>`을 만들고 같은 이름의 tag가 이미 없는지 확인한
   뒤 별도 승인된 publish 절차로 push합니다.

버전 관리 도입 전 이력은 `CHANGELOG.md`의 실제 날짜·commit SHA 기준점을 유지합니다.
과거 기준점에 추정 SemVer나 새 tag를 소급해서 붙이지 않습니다.
