package main

import (
	"fmt"
	"os"
	"time"

	"github.com/park285/shared-go/pkg/healthprobe"
)

func main() {
	if len(os.Args) == 2 && os.Args[1] == "--smoke" {
		runSmoke()

		return
	}

	if len(os.Args) != 2 {
		_, _ = fmt.Fprintln(os.Stderr, "usage: healthcheck <url>|--smoke")

		os.Exit(2)
	}

	if err := healthprobe.CheckURL(os.Args[1]); err != nil {
		_, _ = fmt.Fprintln(os.Stderr, err)

		os.Exit(1)
	}
}

func runSmoke() {
	for _, name := range []string{"Asia/Seoul", "Asia/Tokyo", "UTC"} {
		if _, err := time.LoadLocation(name); err != nil {
			fmt.Fprintf(os.Stderr, "load location %s: %v\n", name, err)
			os.Exit(1)
		}
	}

	_, _ = fmt.Fprintln(os.Stdout, "smoke ok")
}
