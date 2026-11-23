SET LOCAL search_path TO public, pg_temp; SET LOCAL check_function_bodies TO on; DO {{outer}} BEGIN EXECUTE {{inner}}{{sql}}{{inner}}; END {{outer}}
