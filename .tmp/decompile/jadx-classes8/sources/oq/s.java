package oq;

import com.kakao.talk.core.loco.exception.LocoException;
import eq.Response;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MInvoiceJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Loq/s;", "Loq/r;", "Leq/a1;", "Ljq/k;", "request", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class s extends r<Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(jq.k kVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "request");
        Intrinsics.j(eVar, "setting");
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        Long l;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List list;
        Integer num;
        LocoBody body = getRequest().getBody();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("c");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("c");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"c\" not found");
        }
        long jLongValue = l.longValue();
        Object obj3 = body.getBson().get("kl");
        List list2 = obj3 instanceof List ? (List) obj3 : null;
        if (list2 == null) {
            arrayList = null;
            break;
        }
        List list3 = list2;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (Object obj4 : list3) {
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            String str = (String) obj4;
            if (str == null) {
                arrayList = null;
                break;
            }
            arrayList.add(str);
        }
        if (arrayList == null) {
            throw new NoSuchElementException("\"kl\" not found");
        }
        Object obj5 = body.getBson().get("sl");
        List list4 = obj5 instanceof List ? (List) obj5 : null;
        if (list4 == null) {
            arrayList2 = null;
            break;
        }
        List list5 = list4;
        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (Object obj6 : list5) {
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            Long l2 = (Long) obj6;
            if (l2 == null) {
                arrayList2 = null;
                break;
            }
            arrayList2.add(l2);
        }
        if (arrayList2 == null) {
            throw new NoSuchElementException("\"sl\" not found");
        }
        Object obj7 = body.getBson().get("vhl");
        List list6 = obj7 instanceof List ? (List) obj7 : null;
        if (list6 == null) {
            arrayList3 = null;
            break;
        }
        List list7 = list6;
        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
        for (Object obj8 : list7) {
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            String str2 = (String) obj8;
            if (str2 == null) {
                arrayList3 = null;
                break;
            }
            arrayList3.add(str2);
        }
        if (arrayList3 == null) {
            throw new NoSuchElementException("\"vhl\" not found");
        }
        Object obj9 = body.getBson().get("vh6l");
        List list8 = obj9 instanceof List ? (List) obj9 : null;
        if (list8 == null) {
            arrayList4 = null;
            break;
        }
        List list9 = list8;
        arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10));
        for (Object obj10 : list9) {
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            String str3 = (String) obj10;
            if (str3 == null) {
                arrayList4 = null;
                break;
            }
            arrayList4.add(str3);
        }
        if (arrayList4 == null) {
            throw new NoSuchElementException("\"vh6l\" not found");
        }
        if (Intrinsics.e(Reflection.c(List.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("pl");
            dA0.g gVar2 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            list = (List) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj12 = body.getBson().get("pl");
            if (!(obj12 instanceof List)) {
                obj12 = null;
            }
            list = (List) obj12;
        }
        List list10 = list;
        if (list10 == null) {
            throw new NoSuchElementException("\"pl\" not found");
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("t");
            dA0.g gVar3 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            num = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj14 = body.getBson().get("t");
            num = (Integer) (obj14 instanceof Integer ? obj14 : null);
        }
        Response response = new Response(jLongValue, arrayList, arrayList2, arrayList3, arrayList4, list10, num != null ? num.intValue() : 27);
        int size = response.e().size();
        try {
            if (size <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            if (size != response.b().size()) {
                throw new IllegalStateException("Check failed.");
            }
            if (size != response.g().size()) {
                throw new IllegalStateException("Check failed.");
            }
            if (size != response.f().size()) {
                throw new IllegalStateException("Check failed.");
            }
            if (size == response.d().size()) {
                return response;
            }
            throw new IllegalStateException("Check failed.");
        } catch (IllegalStateException unused) {
            throw new LocoException();
        }
    }
}
