package pq;

import cq.PubKeyInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PubKeyInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljq/a;", "", "key", "", "Lcq/p;", "b", "(Ljq/a;Ljava/lang/String;)Ljava/util/List;", "a", "(Ljq/a;)Lcq/p;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class p {
    public static final PubKeyInfo a(LocoBody locoBody) {
        Long l;
        String str;
        String str2;
        Long l2;
        String str3;
        Intrinsics.j(locoBody, "<this>");
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("u");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("u");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"u\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("ek");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("ek");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        if (str == null) {
            throw new NoSuchElementException("\"ek\" not found");
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("sk");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str2 = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("sk");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str2 = (String) obj6;
        }
        if (str2 == null) {
            throw new NoSuchElementException("\"sk\" not found");
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody.getBson().get("pt");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            l2 = (Long) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody.getBson().get("pt");
            if (!(obj8 instanceof Long)) {
                obj8 = null;
            }
            l2 = (Long) obj8;
        }
        if (l2 == null) {
            throw new NoSuchElementException("\"pt\" not found");
        }
        long jLongValue2 = l2.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody.getBson().get("cs");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str3 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody.getBson().get("cs");
            str3 = (String) (obj10 instanceof String ? obj10 : null);
        }
        if (str3 == null) {
            str3 = "";
        }
        return new PubKeyInfo(jLongValue, str, str2, jLongValue2, str3);
    }

    public static final List<PubKeyInfo> b(LocoBody locoBody, String str) {
        ArrayList arrayList;
        Intrinsics.j(locoBody, "<this>");
        Intrinsics.j(str, "key");
        Object obj = locoBody.getBson().get(str);
        ArrayList arrayList2 = null;
        List list = obj instanceof List ? (List) obj : null;
        if (list == null) {
            arrayList = null;
            break;
        }
        List list2 = list;
        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj2 : list2) {
            if (!(obj2 instanceof dA0.g)) {
                obj2 = null;
            }
            dA0.g gVar = (dA0.g) obj2;
            if (gVar == null) {
                arrayList = null;
                break;
            }
            arrayList.add(gVar);
        }
        if (arrayList != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList3.add(new LocoBody((dA0.g) it.next()));
            }
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(a((LocoBody) it2.next()));
            }
        }
        return arrayList2;
    }
}
