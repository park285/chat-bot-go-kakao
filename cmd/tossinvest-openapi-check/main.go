package main

import (
	"flag"
	"fmt"
	"os"
)

func main() {
	specPath := flag.String("spec", "", "path to an explicitly supplied official Toss OpenAPI JSON file")

	flag.Parse()

	if *specPath == "" {
		fmt.Fprintln(os.Stderr, "-spec is required")
		os.Exit(2)
	}

	if err := CheckOpenAPISpec(*specPath); err != nil {
		fmt.Fprintf(os.Stderr, "Toss OpenAPI conformance: FAIL: %v\n", err)
		os.Exit(1)
	}

	fmt.Println("Toss OpenAPI conformance: PASS")
}
