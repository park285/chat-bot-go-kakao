package types

import "time"

var KSTZone = time.FixedZone("KST", 9*60*60)

func KSTDate(t time.Time) time.Time {
	year, month, day := t.In(KSTZone).Date()

	return time.Date(year, month, day, 0, 0, 0, 0, KSTZone)
}
