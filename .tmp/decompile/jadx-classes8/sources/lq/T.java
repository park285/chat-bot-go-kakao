package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import eq.Request;
import eq.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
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

/* JADX INFO: compiled from: MemListJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Llq/T;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/d1;", "Leq/e1;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/d1;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class T extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("token", Long.valueOf(i().getToken()));
        aVar.h("excludeMe", Boolean.valueOf(i().getExcludeMe()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.MEMLIST;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        String str;
        List listEmptyList;
        Long l;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("type");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            str = (String) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("type");
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str = (String) obj2;
        }
        if (str == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        Object obj3 = body.getBson().get("memberIds");
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list == null) {
            listEmptyList = null;
            break;
        }
        List list2 = list;
        listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj4 : list2) {
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            Long l2 = (Long) obj4;
            if (l2 == null) {
                listEmptyList = null;
                break;
            }
            listEmptyList.add(l2);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("token");
            dA0.g gVar2 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l = (Long) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj6 = body.getBson().get("token");
            l = (Long) (obj6 instanceof Long ? obj6 : null);
        }
        return new Response(str, listEmptyList, l != null ? l.longValue() : 0L);
    }
}
