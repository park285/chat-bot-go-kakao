package pq;

import cq.Member;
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

/* JADX INFO: compiled from: Member.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljq/a;", "", "key", "", "Lcq/i;", "b", "(Ljq/a;Ljava/lang/String;)Ljava/util/List;", "a", "(Ljq/a;)Lcq/i;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j {
    public static final Member a(LocoBody locoBody) {
        Long l;
        String str;
        Integer num;
        String str2;
        String str3;
        String str4;
        long j;
        String str5;
        int i;
        Boolean bool;
        String str6;
        String str7;
        long j2;
        int i2;
        int i3;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("userId");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("userId");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"userId\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("nickName");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("nickName");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        if (str == null) {
            throw new NoSuchElementException("\"nickName\" not found");
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("type");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("type");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num = (Integer) obj6;
        }
        if (num == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        int iIntValue = num.intValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody.getBson().get("profileImageUrl");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            str2 = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody.getBson().get("profileImageUrl");
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            str2 = (String) obj8;
        }
        if (str2 == null) {
            if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
                Object obj9 = locoBody.getBson().get("pi");
                dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
                str2 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
            } else {
                Object obj10 = locoBody.getBson().get("pi");
                if (!(obj10 instanceof String)) {
                    obj10 = null;
                }
                str2 = (String) obj10;
            }
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody.getBson().get("fullProfileImageUrl");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            str3 = (String) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody.getBson().get("fullProfileImageUrl");
            if (!(obj12 instanceof String)) {
                obj12 = null;
            }
            str3 = (String) obj12;
        }
        if (str3 == null) {
            if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
                Object obj13 = locoBody.getBson().get("fpi");
                dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
                str3 = (String) (gVar7 != null ? new LocoBody(gVar7) : null);
            } else {
                Object obj14 = locoBody.getBson().get("fpi");
                if (!(obj14 instanceof String)) {
                    obj14 = null;
                }
                str3 = (String) obj14;
            }
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody.getBson().get("originalProfileImageUrl");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            str4 = (String) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody.getBson().get("originalProfileImageUrl");
            if (!(obj16 instanceof String)) {
                obj16 = null;
            }
            str4 = (String) obj16;
        }
        if (str4 == null) {
            if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
                Object obj17 = locoBody.getBson().get("opi");
                dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
                str4 = (String) (gVar9 != null ? new LocoBody(gVar9) : null);
            } else {
                Object obj18 = locoBody.getBson().get("opi");
                if (!(obj18 instanceof String)) {
                    obj18 = null;
                }
                str4 = (String) obj18;
            }
        }
        String str8 = str4;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody.getBson().get("accountId");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            j = (Long) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = locoBody.getBson().get("accountId");
            if (!(obj20 instanceof Long)) {
                obj20 = null;
            }
            j = (Long) obj20;
        }
        if (j == null) {
            j = 0L;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody.getBson().get("countryIso");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            str5 = (String) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = locoBody.getBson().get("countryIso");
            if (!(obj22 instanceof String)) {
                obj22 = null;
            }
            str5 = (String) obj22;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj23 = locoBody.getBson().get("ut");
            dA0.g gVar12 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            i = (Integer) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj24 = locoBody.getBson().get("ut");
            if (!(obj24 instanceof Integer)) {
                obj24 = null;
            }
            i = (Integer) obj24;
        }
        if (i == null) {
            i = 0;
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj25 = locoBody.getBson().get("suspended");
            dA0.g gVar13 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            bool = (Boolean) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj26 = locoBody.getBson().get("suspended");
            if (!(obj26 instanceof Boolean)) {
                obj26 = null;
            }
            bool = (Boolean) obj26;
        }
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj27 = locoBody.getBson().get("suspicion");
            dA0.g gVar14 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            str6 = (String) (gVar14 != null ? new LocoBody(gVar14) : null);
        } else {
            Object obj28 = locoBody.getBson().get("suspicion");
            if (!(obj28 instanceof String)) {
                obj28 = null;
            }
            str6 = (String) obj28;
        }
        if (str6 == null) {
            str6 = "UNKNOWN";
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj29 = locoBody.getBson().get("accessPermit");
            dA0.g gVar15 = obj29 instanceof dA0.g ? (dA0.g) obj29 : null;
            str7 = (String) (gVar15 != null ? new LocoBody(gVar15) : null);
        } else {
            Object obj30 = locoBody.getBson().get("accessPermit");
            if (!(obj30 instanceof String)) {
                obj30 = null;
            }
            str7 = (String) obj30;
        }
        String str9 = str6;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj31 = locoBody.getBson().get("pli");
            dA0.g gVar16 = obj31 instanceof dA0.g ? (dA0.g) obj31 : null;
            j2 = (Long) (gVar16 != null ? new LocoBody(gVar16) : null);
        } else {
            Object obj32 = locoBody.getBson().get("pli");
            if (!(obj32 instanceof Long)) {
                obj32 = null;
            }
            j2 = (Long) obj32;
        }
        if (j2 == null) {
            j2 = 0L;
        }
        Long l2 = j2;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj33 = locoBody.getBson().get("mt");
            dA0.g gVar17 = obj33 instanceof dA0.g ? (dA0.g) obj33 : null;
            i2 = (Integer) (gVar17 != null ? new LocoBody(gVar17) : null);
        } else {
            Object obj34 = locoBody.getBson().get("mt");
            if (!(obj34 instanceof Integer)) {
                obj34 = null;
            }
            i2 = (Integer) obj34;
        }
        if (i2 == null) {
            i2 = 0;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj35 = locoBody.getBson().get("ptp");
            dA0.g gVar18 = obj35 instanceof dA0.g ? (dA0.g) obj35 : null;
            i3 = (Integer) (gVar18 != null ? new LocoBody(gVar18) : null);
        } else {
            Object obj36 = locoBody.getBson().get("ptp");
            if (!(obj36 instanceof Integer)) {
                obj36 = null;
            }
            i3 = (Integer) obj36;
        }
        if (i3 == null) {
            i3 = -1;
        }
        return new Member(jLongValue, str, iIntValue, str2, str3, str8, j, str5, i, bool, str9, str7, l2, i2, i3);
    }

    public static final List<Member> b(LocoBody locoBody, String str) {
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
