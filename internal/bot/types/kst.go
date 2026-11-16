package types

import "time"

// KSTZone은 한국 표준시(UTC+9) fixed-offset timezone이다.
var KSTZone = time.FixedZone("KST", 9*60*60)

// KSTDate는 t가 속한 KST 날짜의 0시를 KSTZone 기준으로 돌려준다.
func KSTDate(t time.Time) time.Time {
	year, month, day := t.In(KSTZone).Date()

	return time.Date(year, month, day, 0, 0, 0, 0, KSTZone)
}
