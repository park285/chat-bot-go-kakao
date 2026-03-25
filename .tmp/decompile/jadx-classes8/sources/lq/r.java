package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.ChatLog;
import eq.Request;
import eq.Response;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ForwardJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/r;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/Y;", "Leq/Z;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/Y;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class r extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("chatId", Long.valueOf(i().getChatId()));
        aVar.h("msgId", Long.valueOf(i().getMsgId()));
        aVar.h("type", Integer.valueOf(i().getType()));
        if (i().getNoSeen() != null) {
            aVar.h("noSeen", i().getNoSeen());
        }
        aVar.h("extra", i().getExtra());
        if (i().getMsg() != null) {
            aVar.h("msg", i().getMsg());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.FORWARD;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Long l;
        Long l2;
        String str;
        Boolean bool;
        Boolean bool2;
        Long l3;
        LocoBody body = lVar.getBody();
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
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("logId");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            l2 = (Long) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("logId");
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            l2 = (Long) obj4;
        }
        if (l2 == null) {
            throw new NoSuchElementException("\"logId\" not found");
        }
        long jLongValue2 = l2.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("authorNicknmae");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("authorNicknmae");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str = (String) obj6;
        }
        ChatLog chatLogB = pq.d.b(body, "chatLog");
        if (chatLogB == null) {
            throw new NoSuchElementException();
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("noSeen");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            bool = (Boolean) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("noSeen");
            if (!(obj8 instanceof Boolean)) {
                obj8 = null;
            }
            bool = (Boolean) obj8;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("notiRead");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            bool2 = (Boolean) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body.getBson().get("notiRead");
            if (!(obj10 instanceof Boolean)) {
                obj10 = null;
            }
            bool2 = (Boolean) obj10;
        }
        Boolean bool3 = bool2;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("li");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            l3 = (Long) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = body.getBson().get("li");
            l3 = (Long) (obj12 instanceof Long ? obj12 : null);
        }
        return new Response(jLongValue, jLongValue2, str, chatLogB, zBooleanValue, bool3, l3);
    }
}
