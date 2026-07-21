package config

func loadRetiredImageEnvValues() map[string]string {
	values := make(map[string]string, len(retiredImageRoutingEnvKeys()))
	for _, key := range retiredImageRoutingEnvKeys() {
		values[key] = ""
	}

	return values
}
