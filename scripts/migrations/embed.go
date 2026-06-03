// Package migrations는 chat-bot-go-kakao의 prod 스키마 마이그레이션 SQL을
// 바이너리에 임베드하여 컨테이너 런타임(repo 트리 부재)에서도 적용 가능하게 한다.
package migrations

import "embed"

// FS는 manifest.txt와 모든 마이그레이션 SQL 파일을 담는 임베드 파일시스템이다.
//
//go:embed manifest.txt *.sql
var FS embed.FS
