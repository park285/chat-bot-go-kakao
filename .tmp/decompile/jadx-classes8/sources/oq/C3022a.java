package oq;

import eq.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: oq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BlSyncJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Loq/a;", "Loq/r;", "Leq/n;", "Ljq/k;", "request", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3022a extends r<Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3022a(jq.k kVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "request");
        Intrinsics.j(eVar, "setting");
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        Integer num;
        Boolean bool;
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        Integer num2;
        Boolean bool2;
        List listEmptyList4;
        List listEmptyList5;
        LocoBody body = getRequest().getBody();
        List listEmptyList6 = null;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("r");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("r");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        Integer num3 = num;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("f");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            bool = (Boolean) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("f");
            if (!(obj4 instanceof Boolean)) {
                obj4 = null;
            }
            bool = (Boolean) obj4;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj5 = body.getBson().get("l");
        List list = obj5 instanceof List ? (List) obj5 : null;
        if (list == null) {
            listEmptyList = null;
            break;
        }
        List list2 = list;
        listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj6 : list2) {
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            Long l = (Long) obj6;
            if (l == null) {
                listEmptyList = null;
                break;
            }
            listEmptyList.add(l);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Object obj7 = body.getBson().get("ts");
        List list3 = obj7 instanceof List ? (List) obj7 : null;
        if (list3 == null) {
            listEmptyList2 = null;
            break;
        }
        List list4 = list3;
        listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        for (Object obj8 : list4) {
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            Integer num4 = (Integer) obj8;
            if (num4 == null) {
                listEmptyList2 = null;
                break;
            }
            listEmptyList2.add(num4);
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        Object obj9 = body.getBson().get("dl");
        List list5 = obj9 instanceof List ? (List) obj9 : null;
        if (list5 == null) {
            listEmptyList3 = null;
            break;
        }
        List list6 = list5;
        listEmptyList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
        for (Object obj10 : list6) {
            if (!(obj10 instanceof Long)) {
                obj10 = null;
            }
            Long l2 = (Long) obj10;
            if (l2 == null) {
                listEmptyList3 = null;
                break;
            }
            listEmptyList3.add(l2);
        }
        if (listEmptyList3 == null) {
            listEmptyList3 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("pr");
            dA0.g gVar3 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj12 = body.getBson().get("pr");
            if (!(obj12 instanceof Integer)) {
                obj12 = null;
            }
            num2 = (Integer) obj12;
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("pf");
            dA0.g gVar4 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            bool2 = (Boolean) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj14 = body.getBson().get("pf");
            if (!(obj14 instanceof Boolean)) {
                obj14 = null;
            }
            bool2 = (Boolean) obj14;
        }
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object obj15 = body.getBson().get("pl");
        List list7 = obj15 instanceof List ? (List) obj15 : null;
        if (list7 == null) {
            listEmptyList4 = null;
            break;
        }
        List list8 = list7;
        listEmptyList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
        for (Object obj16 : list8) {
            if (!(obj16 instanceof Long)) {
                obj16 = null;
            }
            Long l3 = (Long) obj16;
            if (l3 == null) {
                listEmptyList4 = null;
                break;
            }
            listEmptyList4.add(l3);
        }
        if (listEmptyList4 == null) {
            listEmptyList4 = CollectionsKt.emptyList();
        }
        List list9 = listEmptyList4;
        Object obj17 = body.getBson().get("pts");
        List list10 = obj17 instanceof List ? (List) obj17 : null;
        if (list10 == null) {
            listEmptyList5 = null;
            break;
        }
        List list11 = list10;
        listEmptyList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list11, 10));
        for (Object obj18 : list11) {
            if (!(obj18 instanceof Integer)) {
                obj18 = null;
            }
            Integer num5 = (Integer) obj18;
            if (num5 == null) {
                listEmptyList5 = null;
                break;
            }
            listEmptyList5.add(num5);
        }
        if (listEmptyList5 == null) {
            listEmptyList5 = CollectionsKt.emptyList();
        }
        List list12 = listEmptyList5;
        Object obj19 = body.getBson().get("pdl");
        List list13 = obj19 instanceof List ? (List) obj19 : null;
        if (list13 != null) {
            List list14 = list13;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list14, 10));
            Iterator it = list14.iterator();
            while (true) {
                if (!it.hasNext()) {
                    listEmptyList6 = arrayList;
                    break;
                }
                Object next = it.next();
                if (!(next instanceof Long)) {
                    next = null;
                }
                Long l4 = (Long) next;
                if (l4 == null) {
                    break;
                }
                arrayList.add(l4);
            }
        }
        if (listEmptyList6 == null) {
            listEmptyList6 = CollectionsKt.emptyList();
        }
        return new Response(num3, zBooleanValue, listEmptyList, listEmptyList2, listEmptyList3, num2, zBooleanValue2, list9, list12, listEmptyList6);
    }
}
