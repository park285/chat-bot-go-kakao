package analytics

import (
	"math/big"
	"testing"
)

func TestEstimatedCostIsExactCanonicalDecimal(t *testing.T) {
	cases := []struct {
		halves string
		want   string
	}{
		{"0", "0"},
		{"1", "0.0000000005"},
		{"2", "0.000000001"},
		{"3", "0.0000000015"},
		{"20", "0.00000001"},
		{"2000000000", "1"},
		{"1999999998", "0.999999999"},
		{"24717751539723", "12358.8757698615"},
		{"200000000000000000000000000000", "100000000000000000000"},
	}

	for _, c := range cases {
		halves, ok := new(big.Int).SetString(c.halves, 10)
		if !ok {
			t.Fatalf("bad halves %q", c.halves)
		}

		acc := &accumulator{}
		acc.add(&observationRow{outcome: testSucceededOutcome}, rowCost{halves: halves, complete: true})

		metrics, err := acc.metrics()
		if err != nil {
			t.Fatal(err)
		}

		if metrics.EstimatedCostUSD == nil {
			t.Fatalf("halves %s: cost = nil", c.halves)
		}

		if *metrics.EstimatedCostUSD != c.want {
			t.Errorf("halves %s: cost = %s, want %s", c.halves, *metrics.EstimatedCostUSD, c.want)
		}
	}
}
