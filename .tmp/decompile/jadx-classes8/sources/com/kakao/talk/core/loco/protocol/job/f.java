package com.kakao.talk.core.loco.protocol.job;

import cq.ChatLog;
import cq.PubKeyInfo;
import eq.Request;
import eq.Response;
import java.util.List;
import java.util.Map;
import jq.LocoBody;
import jq.k;
import jq.l;
import jq.m;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import pq.p;

/* JADX INFO: compiled from: SAddMemJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/f;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/K1;", "Leq/L1;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/K1;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/m;", "status", "", "u", "(Ljq/m;)Z", "Ljq/d;", "h", "()Ljq/d;", "method", "j", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class f extends LocoJob<Request, Response> {
    public static final List<m> k = CollectionsKt.listOf(new m[]{m.PubKeyRenewalRequired, m.SKeyExpired});

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Request request, qq.e eVar, Kz0.g gVar, Function1<? super k, k> function1, Function1<? super l, l> function12) {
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
        aVar.h("memberIds", i().b());
        aVar.h("st", Long.valueOf(i().getSKeyToken()));
        aVar.h("pt", Long.valueOf(i().getPubKeyToken()));
        aVar.h("sc", Long.valueOf(i().getSChatToken()));
        aVar.h("s", i().getSignature());
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.SADDMEM;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(l lVar, Continuation<? super Response> continuation) {
        Integer num;
        String str;
        Long l;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("status");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("status");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        int iIntValue = num != null ? num.intValue() : m.Undefined.getStatus();
        Map map = body.getBson().toMap();
        Intrinsics.h(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        ChatLog chatLogB = pq.d.b(body, "chatLog");
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("warningMsg");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("warningMsg");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("sc");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("sc");
            l = (Long) (obj6 instanceof Long ? obj6 : null);
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        List<PubKeyInfo> listB = p.b(body, "pi");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        return new Response(iIntValue, map, chatLogB, str2, jLongValue, listB);
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public boolean u(m status) {
        return CollectionsKt.contains(k, status) || super.u(status);
    }
}
