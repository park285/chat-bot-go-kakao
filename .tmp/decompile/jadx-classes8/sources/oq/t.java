package oq;

import com.kakao.talk.core.loco.exception.LocoException;
import cq.ChatLog;
import eq.Response;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.LocoHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MsgJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Loq/t;", "Loq/r;", "Leq/o1;", "Ljq/k;", "request", "Lfq/g;", "client", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lfq/g;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "Ljava/lang/String;", "correlationKey", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class t extends r<Response> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String correlationKey;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(jq.k kVar, Kz0.g gVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "request");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(eVar, "setting");
        this.correlationKey = gVar.o();
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        Long l;
        String str;
        Boolean bool;
        Boolean bool2;
        LocoHeader header = getRequest().getHeader();
        LocoBody body = getRequest().getBody();
        int packetId = header.getPacketId();
        String str2 = this.correlationKey;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("chatId");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("chatId");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"chatId\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("authorNickname");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("authorNickname");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        ChatLog chatLogB = pq.d.b(body, "chatLog");
        if (chatLogB == null) {
            throw new LocoException("chatLog is required");
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("pushAlert");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            bool = (Boolean) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("pushAlert");
            if (!(obj6 instanceof Boolean)) {
                obj6 = null;
            }
            bool = (Boolean) obj6;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("noSeen");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            bool2 = (Boolean) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("noSeen");
            bool2 = (Boolean) (obj8 instanceof Boolean ? obj8 : null);
        }
        return new Response(packetId, str2, jLongValue, str, chatLogB, zBooleanValue, bool2 != null ? bool2.booleanValue() : false);
    }
}
