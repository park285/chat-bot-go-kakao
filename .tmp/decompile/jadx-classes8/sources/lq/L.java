package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import cq.ChatData;
import eq.Request;
import eq.Response;
import java.util.ArrayList;
import java.util.List;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import pq.C3060a;

/* JADX INFO: compiled from: LChatListJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Llq/L;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/N0;", "Leq/O0;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/N0;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/m;", "status", "", "u", "(Ljq/m;)Z", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class L extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("chatIds", i().a());
        aVar.h("maxIds", i().d());
        aVar.h("lastTokenId", Long.valueOf(i().getLastTokenId()));
        aVar.h("lastChatId", Long.valueOf(i().getLastChatId()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.LCHATLIST;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Integer num;
        List listEmptyList;
        List listEmptyList2;
        Boolean bool;
        Long l;
        Integer num2;
        Long l2;
        Integer num3;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("mcmRevision");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("mcmRevision");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        List<ChatData> listB = C3060a.b(body, "chatDatas");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        List<ChatData> list = listB;
        Object obj3 = body.getBson().get("delChatIds");
        List list2 = obj3 instanceof List ? (List) obj3 : null;
        if (list2 == null) {
            listEmptyList = null;
            break;
        }
        List list3 = list2;
        listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (Object obj4 : list3) {
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            Long l3 = (Long) obj4;
            if (l3 == null) {
                listEmptyList = null;
                break;
            }
            listEmptyList.add(l3);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Object obj5 = body.getBson().get("kc");
        List list4 = obj5 instanceof List ? (List) obj5 : null;
        if (list4 == null) {
            listEmptyList2 = null;
            break;
        }
        List list5 = list4;
        listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (Object obj6 : list5) {
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            Long l4 = (Long) obj6;
            if (l4 == null) {
                listEmptyList2 = null;
                break;
            }
            listEmptyList2.add(l4);
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("eof");
            dA0.g gVar2 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            bool = (Boolean) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj8 = body.getBson().get("eof");
            if (!(obj8 instanceof Boolean)) {
                obj8 = null;
            }
            bool = (Boolean) obj8;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("lastTokenId");
            dA0.g gVar3 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            l = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj10 = body.getBson().get("lastTokenId");
            if (!(obj10 instanceof Long)) {
                obj10 = null;
            }
            l = (Long) obj10;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("lbk");
            dA0.g gVar4 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            num2 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj12 = body.getBson().get("lbk");
            if (!(obj12 instanceof Integer)) {
                obj12 = null;
            }
            num2 = (Integer) obj12;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("lastChatId");
            dA0.g gVar5 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            l2 = (Long) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj14 = body.getBson().get("lastChatId");
            if (!(obj14 instanceof Long)) {
                obj14 = null;
            }
            l2 = (Long) obj14;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj15 = body.getBson().get("ltk");
            dA0.g gVar6 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            num3 = (Integer) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj16 = body.getBson().get("ltk");
            num3 = (Integer) (obj16 instanceof Integer ? obj16 : null);
        }
        return new Response(iIntValue, list, listEmptyList, listEmptyList2, zBooleanValue, jLongValue, iIntValue2, jLongValue2, num3 != null ? num3.intValue() : -1);
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public boolean u(jq.m status) {
        return super.u(status) || status == jq.m.PartialFail;
    }
}
