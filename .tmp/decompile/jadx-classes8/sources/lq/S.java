package lq;

import com.kakao.talk.core.loco.exception.LocoException;
import com.kakao.talk.core.loco.protocol.job.LocoJob;
import eq.Request;
import eq.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MShipJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u00020\u0016\"\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llq/S;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/b1;", "Leq/c1;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/b1;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "sizes", "", "x", "([I)V", "Ljq/d;", "h", "()Ljq/d;", "method", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class S extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12) {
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
        aVar.h("c", Long.valueOf(i().getChatId()));
        aVar.h("sl", i().e());
        aVar.h("t", Integer.valueOf(i().getLogType()));
        aVar.h("csl", i().b());
        if (i().c() != null) {
            aVar.h("el", i().c());
        }
        if (i().getExtra() != null) {
            aVar.h("ex", i().getExtra());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.MSHIP;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        LocoBody body = lVar.getBody();
        Object obj = body.getBson().get("kl");
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            arrayList = null;
            break;
        }
        List list2 = list;
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj2 : list2) {
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            String str = (String) obj2;
            if (str == null) {
                arrayList = null;
                break;
            }
            arrayList6.add(str);
        }
        arrayList = arrayList6;
        if (arrayList == null) {
            throw new NoSuchElementException("\"kl\" not found");
        }
        Object obj3 = body.getBson().get("pl");
        List list3 = obj3 instanceof List ? (List) obj3 : null;
        if (list3 == null) {
            arrayList2 = null;
            break;
        }
        List list4 = list3;
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (Object obj4 : list4) {
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            Integer num = (Integer) obj4;
            if (num == null) {
                arrayList2 = null;
                break;
            }
            arrayList7.add(num);
        }
        arrayList2 = arrayList7;
        if (arrayList2 == null) {
            throw new NoSuchElementException("\"pl\" not found");
        }
        Object obj5 = body.getBson().get("vhl");
        List list5 = obj5 instanceof List ? (List) obj5 : null;
        if (list5 == null) {
            arrayList3 = null;
            break;
        }
        List list6 = list5;
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
        for (Object obj6 : list6) {
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            String str2 = (String) obj6;
            if (str2 == null) {
                arrayList3 = null;
                break;
            }
            arrayList8.add(str2);
        }
        arrayList3 = arrayList8;
        if (arrayList3 == null) {
            throw new NoSuchElementException("\"vhl\" not found");
        }
        Object obj7 = body.getBson().get("vh6l");
        List list7 = obj7 instanceof List ? (List) obj7 : null;
        if (list7 == null) {
            arrayList4 = null;
            break;
        }
        List list8 = list7;
        ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
        for (Object obj8 : list8) {
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            String str3 = (String) obj8;
            if (str3 == null) {
                arrayList4 = null;
                break;
            }
            arrayList9.add(str3);
        }
        arrayList4 = arrayList9;
        if (arrayList4 == null) {
            throw new NoSuchElementException("\"vh6l\" not found");
        }
        Object obj9 = body.getBson().get("mtl");
        List list9 = obj9 instanceof List ? (List) obj9 : null;
        if (list9 == null) {
            arrayList5 = null;
            break;
        }
        List list10 = list9;
        ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
        for (Object obj10 : list10) {
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            String str4 = (String) obj10;
            if (str4 == null) {
                arrayList5 = null;
                break;
            }
            arrayList10.add(str4);
        }
        arrayList5 = arrayList10;
        if (arrayList5 != null) {
            x(arrayList.size(), arrayList2.size(), arrayList3.size(), arrayList4.size(), arrayList5.size());
            return new Response(arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
        }
        throw new NoSuchElementException("\"mtl\" not found");
    }

    public final void x(int... sizes) {
        int length = sizes.length;
        for (int i = 1; i < length; i++) {
            if (ArraysKt___ArraysKt.v0(sizes) != sizes[i]) {
                throw new LocoException();
            }
        }
    }
}
