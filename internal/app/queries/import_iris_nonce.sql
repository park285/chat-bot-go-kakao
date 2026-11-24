INSERT INTO public.iris_nonce(scope,nonce_key,expires_at) VALUES ('chatbotgo',$1,$2)
RETURNING scope='chatbotgo' AND nonce_key=$1 AND expires_at=$2
