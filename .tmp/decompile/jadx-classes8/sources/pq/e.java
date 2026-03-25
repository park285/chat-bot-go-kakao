package pq;

import cq.ChatMeta;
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

/* JADX INFO: compiled from: ChatMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljq/a;", "", "key", "", "Lcq/e;", "c", "(Ljq/a;Ljava/lang/String;)Ljava/util/List;", "b", "(Ljq/a;Ljava/lang/String;)Lcq/e;", "a", "(Ljq/a;)Lcq/e;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {
    public static final ChatMeta a(LocoBody locoBody) {
        Integer num;
        Long l;
        Long l2;
        String str;
        Integer num2;
        Boolean bool;
        Boolean bool2;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("type");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("type");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        if (num == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        int iIntValue = num.intValue();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("revision");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            l = (Long) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("revision");
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            l = (Long) obj4;
        }
        if (l == null) {
            throw new NoSuchElementException("\"revision\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("authorId");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l2 = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("authorId");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l2 = (Long) obj6;
        }
        if (l2 == null) {
            throw new NoSuchElementException("\"authorId\" not found");
        }
        long jLongValue2 = l2.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody.getBson().get("content");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            str = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody.getBson().get("content");
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            str = (String) obj8;
        }
        String str2 = str;
        if (str2 == null) {
            throw new NoSuchElementException("\"content\" not found");
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody.getBson().get("updatedAt");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            num2 = (Integer) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody.getBson().get("updatedAt");
            if (!(obj10 instanceof Integer)) {
                obj10 = null;
            }
            num2 = (Integer) obj10;
        }
        if (num2 == null) {
            throw new NoSuchElementException("\"updatedAt\" not found");
        }
        int iIntValue2 = num2.intValue();
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody.getBson().get("neverShowAgain");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            bool = (Boolean) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody.getBson().get("neverShowAgain");
            if (!(obj12 instanceof Boolean)) {
                obj12 = null;
            }
            bool = (Boolean) obj12;
        }
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody.getBson().get("iconMode");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            bool2 = (Boolean) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = locoBody.getBson().get("iconMode");
            bool2 = (Boolean) (obj14 instanceof Boolean ? obj14 : null);
        }
        if (bool2 == null) {
            bool2 = Boolean.FALSE;
        }
        return new ChatMeta(iIntValue, jLongValue, jLongValue2, str2, iIntValue2, bool, bool2);
    }

    public static final ChatMeta b(LocoBody locoBody, String str) {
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

    public static final List<ChatMeta> c(LocoBody locoBody, String str) {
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
