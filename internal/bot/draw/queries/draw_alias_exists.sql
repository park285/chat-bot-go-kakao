SELECT EXISTS(SELECT FROM public.draw_image_context WHERE scope_id=$1 AND owner_id=$2
AND payload=$3 AND stored_at=$4 AND expires_at IS NOT DISTINCT FROM $5 AND valid_until=$6)
