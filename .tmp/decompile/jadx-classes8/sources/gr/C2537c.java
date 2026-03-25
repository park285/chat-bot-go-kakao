package gr;

import com.kakao.talk.core.tracker.data.model.EventRequest;
import com.kakao.talk.core.tracker.data.model.Props;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ry0.C0989d;

/* JADX INFO: renamed from: gr.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "timeStamp", "", "pageId", "actionId", "Lorg/json/JSONObject;", "meta", "Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "a", "(JLjava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)Lcom/kakao/talk/core/tracker/data/model/EventRequest;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2537c {
    public static final EventRequest a(long j, String str, String str2, JSONObject jSONObject) {
        Intrinsics.j(str2, "actionId");
        Intrinsics.j(jSONObject, "meta");
        Map mapG = e50.a.g(jSONObject);
        Intrinsics.h(mapG, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        return new EventRequest(j, String.valueOf(C0989d.a(Kp.b.a).getUserId()), new Props("self", str, str2, mapG));
    }
}
