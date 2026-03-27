package pq;

import cq.VoiceRoomInfo;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VoiceRoomInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljq/a;", "", "key", "Lcq/r;", "b", "(Ljq/a;Ljava/lang/String;)Lcq/r;", "a", "(Ljq/a;)Lcq/r;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class r {
    public static final VoiceRoomInfo a(LocoBody locoBody) {
        Boolean bool;
        Long l;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("liveon");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            bool = (Boolean) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("liveon");
            if (!(obj2 instanceof Boolean)) {
                obj2 = null;
            }
            bool = (Boolean) obj2;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("callId");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            l = (Long) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("callId");
            l = (Long) (obj4 instanceof Long ? obj4 : null);
        }
        return new VoiceRoomInfo(zBooleanValue, l != null ? l.longValue() : 0L);
    }

    public static final VoiceRoomInfo b(LocoBody locoBody, String str) {
        LocoBody locoBody2;
        Intrinsics.j(locoBody, "<this>");
        Intrinsics.j(str, "key");
        if (Intrinsics.e(Reflection.c(LocoBody.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get(str);
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            locoBody2 = gVar != null ? new LocoBody(gVar) : null;
        } else {
            Object obj2 = locoBody.getBson().get(str);
            if (!(obj2 instanceof LocoBody)) {
                obj2 = null;
            }
            locoBody2 = (LocoBody) obj2;
        }
        if (locoBody2 != null) {
            return a(locoBody2);
        }
        return null;
    }
}
