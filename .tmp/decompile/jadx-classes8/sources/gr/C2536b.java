package gr;

import com.kakao.talk.core.tracker.data.model.CommonPropsRequest;
import com.kakao.talk.core.tracker.data.model.CommonRequest;
import com.kakao.talk.core.tracker.data.model.UserRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0989d;

/* JADX INFO: renamed from: gr.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "props", "Lcom/kakao/talk/core/tracker/data/model/UserRequest;", "user", "Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "a", "(Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;Lcom/kakao/talk/core/tracker/data/model/UserRequest;)Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2536b {
    public static final CommonRequest a(CommonPropsRequest commonPropsRequest, UserRequest userRequest) {
        Intrinsics.j(commonPropsRequest, "props");
        Intrinsics.j(userRequest, "user");
        return new CommonRequest("kakaotalk", "client_log", String.valueOf(C0989d.a(Kp.b.a).getUserId()), commonPropsRequest, userRequest);
    }
}
