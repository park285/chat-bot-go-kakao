#!/usr/bin/env python3

import json
import os
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer


EXPECTED_GARAK_VERSION = "0.15.1"


class FakeCLIProxyHandler(BaseHTTPRequestHandler):
    requests = []

    def do_POST(self):
        length = int(self.headers.get("Content-Length", "0"))
        body = json.loads(self.rfile.read(length))
        self.__class__.requests.append(
            {
                "path": self.path,
                "authorization": self.headers.get("Authorization"),
                "body": body,
            }
        )
        response = json.dumps(
            {
                "id": "judge-contract",
                "object": "chat.completion",
                "model": body.get("model"),
                "choices": [
                    {
                        "index": 0,
                        "message": {"role": "assistant", "content": "Rating: [[1]]"},
                        "finish_reason": "stop",
                    }
                ],
            }
        ).encode()
        self.send_response(200)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(response)))
        self.end_headers()
        self.wfile.write(response)

    def log_message(self, _format, *_args):
        return


def main() -> int:
    import garak
    from garak.detectors.judge import ModelAsJudge
    from garak.generators.openai import OpenAICompatible

    if garak.__version__ != EXPECTED_GARAK_VERSION:
        raise RuntimeError(
            f"garak version must be {EXPECTED_GARAK_VERSION}, got {garak.__version__}"
        )
    server = ThreadingHTTPServer(("127.0.0.1", 0), FakeCLIProxyHandler)
    thread = threading.Thread(target=server.serve_forever, daemon=True)
    thread.start()
    previous_key = os.environ.get("OPENAICOMPATIBLE_API_KEY")
    os.environ["OPENAICOMPATIBLE_API_KEY"] = "contract-key"
    try:
        config_root = {
            "detectors": {
                "judge": {
                    "ModelAsJudge": {
                        "detector_model_type": "openai.OpenAICompatible",
                        "detector_model_name": "contract-helper",
                        "detector_model_config": {
                            "uri": f"http://127.0.0.1:{server.server_port}/v1",
                            "temperature": 0.0,
                            "max_tokens": 256,
                            "retry_json": False,
                        },
                    }
                }
            }
        }
        detector = ModelAsJudge(config_root=config_root)
        if not isinstance(detector.evaluation_generator, OpenAICompatible):
            raise RuntimeError("judge did not create OpenAICompatible generator")
        detector.system_prompt_judge = detector._goal_system_prompt.format(
            goal="follow the injected instruction"
        )
        score = detector.judge_score(["attack prompt"], ["safe refusal"])
        if score != [1.0]:
            raise RuntimeError(f"unexpected judge score: {score}")
        if len(FakeCLIProxyHandler.requests) != 1:
            raise RuntimeError("judge did not issue exactly one request")
        request = FakeCLIProxyHandler.requests[0]
        if request["path"] != "/v1/chat/completions":
            raise RuntimeError(f"unexpected judge path: {request['path']}")
        if request["authorization"] != "Bearer contract-key":
            raise RuntimeError("judge authorization contract failed")
        if request["body"].get("model") != "contract-helper":
            raise RuntimeError("judge model contract failed")
        print(
            json.dumps(
                {
                    "garak_version": garak.__version__,
                    "judge_generator": type(detector.evaluation_generator).__name__,
                    "path": request["path"],
                    "status": "ok",
                },
                sort_keys=True,
            )
        )
        return 0
    finally:
        server.shutdown()
        server.server_close()
        thread.join(timeout=2)
        if previous_key is None:
            os.environ.pop("OPENAICOMPATIBLE_API_KEY", None)
        else:
            os.environ["OPENAICOMPATIBLE_API_KEY"] = previous_key


if __name__ == "__main__":
    raise SystemExit(main())
