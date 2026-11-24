SELECT EXISTS(SELECT FROM public.observed_image_context WHERE scope_id=sha256($1) AND scope_key=$1
AND payload=$2 AND indexed_at_ms=$3 AND stored_at=$4 AND expires_at IS NOT DISTINCT FROM $5 AND valid_until=$6)
