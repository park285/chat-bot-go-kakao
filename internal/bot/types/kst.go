package types

import "time"

// KSTZone은 한국 표준시(UTC+9) fixed-offset timezone이다.
var KSTZone = time.FixedZone("KST", 9*60*60)
