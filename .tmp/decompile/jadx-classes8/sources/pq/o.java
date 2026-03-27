package pq;

import cq.OpenLinkUser;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OpenLinkUser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljq/a;", "", "key", "Lcq/o;", "b", "(Ljq/a;Ljava/lang/String;)Lcq/o;", "a", "(Ljq/a;)Lcq/o;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class o {
    public static final OpenLinkUser a(LocoBody locoBody) {
        Long l;
        Integer num;
        Integer num2;
        Integer num3;
        String str;
        String str2;
        String str3;
        String str4;
        Long l2;
        Long l3;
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
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("opt");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("opt");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : -1;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("ptp");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("ptp");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num2 = (Integer) obj6;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody.getBson().get("lmt");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num3 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody.getBson().get("lmt");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num3 = (Integer) obj8;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody.getBson().get("nn");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody.getBson().get("nn");
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            str = (String) obj10;
        }
        if (str == null) {
            throw new NoSuchElementException("\"nn\" not found");
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody.getBson().get("pi");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            str2 = (String) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody.getBson().get("pi");
            if (!(obj12 instanceof String)) {
                obj12 = null;
            }
            str2 = (String) obj12;
        }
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
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody.getBson().get("opi");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            str4 = (String) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody.getBson().get("opi");
            if (!(obj16 instanceof String)) {
                obj16 = null;
            }
            str4 = (String) obj16;
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody.getBson().get("pli");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            l2 = (Long) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = locoBody.getBson().get("pli");
            if (!(obj18 instanceof Long)) {
                obj18 = null;
            }
            l2 = (Long) obj18;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody.getBson().get("pv");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            l3 = (Long) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = locoBody.getBson().get("pv");
            l3 = (Long) (obj20 instanceof Long ? obj20 : null);
        }
        return new OpenLinkUser(jLongValue, iIntValue, num2, num3, str, str2, str3, str4, jLongValue2, l3 != null ? l3.longValue() : 0L);
    }

    public static final OpenLinkUser b(LocoBody locoBody, String str) {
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
}
