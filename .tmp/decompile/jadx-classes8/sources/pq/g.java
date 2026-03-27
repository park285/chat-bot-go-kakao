package pq;

import cq.ChatMeta;
import cq.ChatRoom;
import cq.InviteInfo;
import cq.Member;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatRoom.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljq/a;", "", "key", "Lcq/g;", "b", "(Ljq/a;Ljava/lang/String;)Lcq/g;", "a", "(Ljq/a;)Lcq/g;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {
    public static final ChatRoom a(LocoBody locoBody) {
        Long l;
        String str;
        Long l2;
        List listEmptyList;
        List listEmptyList2;
        Long l3;
        String str2;
        String str3;
        Boolean bool;
        Boolean bool2;
        String str4;
        int i;
        String str5;
        int i2;
        Boolean bool3;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = locoBody.getBson().get("chatId");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = locoBody.getBson().get("chatId");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"chatId\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody.getBson().get("type");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody.getBson().get("type");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        if (str == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("o");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l2 = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("o");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l2 = (Long) obj6;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        List<Member> listB = j.b(locoBody, "members");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        List<Member> list = listB;
        Object obj7 = locoBody.getBson().get("activeMemberIds");
        List list2 = obj7 instanceof List ? (List) obj7 : null;
        if (list2 == null) {
            listEmptyList = null;
            break;
        }
        List list3 = list2;
        listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (Object obj8 : list3) {
            if (!(obj8 instanceof Long)) {
                obj8 = null;
            }
            Long l4 = (Long) obj8;
            if (l4 == null) {
                listEmptyList = null;
                break;
            }
            listEmptyList.add(l4);
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Object obj9 = locoBody.getBson().get("watermarks");
        List list4 = obj9 instanceof List ? (List) obj9 : null;
        if (list4 == null) {
            listEmptyList2 = null;
            break;
        }
        List list5 = list4;
        listEmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (Object obj10 : list5) {
            if (!(obj10 instanceof Long)) {
                obj10 = null;
            }
            Long l5 = (Long) obj10;
            if (l5 == null) {
                listEmptyList2 = null;
                break;
            }
            listEmptyList2.add(l5);
        }
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody.getBson().get("lastLogId");
            dA0.g gVar4 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            l3 = (Long) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj12 = locoBody.getBson().get("lastLogId");
            if (!(obj12 instanceof Long)) {
                obj12 = null;
            }
            l3 = (Long) obj12;
        }
        long jLongValue3 = l3 != null ? l3.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody.getBson().get("metaRevisions");
            dA0.g gVar5 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            str2 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj14 = locoBody.getBson().get("metaRevisions");
            if (!(obj14 instanceof String)) {
                obj14 = null;
            }
            str2 = (String) obj14;
        }
        String str6 = str2;
        List<ChatMeta> listC = e.c(locoBody, "metas");
        if (listC == null) {
            listC = CollectionsKt.emptyList();
        }
        List<ChatMeta> list6 = listC;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody.getBson().get("pct");
            dA0.g gVar6 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            str3 = (String) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj16 = locoBody.getBson().get("pct");
            if (!(obj16 instanceof String)) {
                obj16 = null;
            }
            str3 = (String) obj16;
        }
        String str7 = str3;
        List<InviteInfo> listB2 = h.b(locoBody, "ii");
        if (listB2 == null) {
            listB2 = CollectionsKt.emptyList();
        }
        List<InviteInfo> list7 = listB2;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody.getBson().get("notiRead");
            dA0.g gVar7 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            bool = (Boolean) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj18 = locoBody.getBson().get("notiRead");
            if (!(obj18 instanceof Boolean)) {
                obj18 = null;
            }
            bool = (Boolean) obj18;
        }
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody.getBson().get("ef");
            dA0.g gVar8 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            bool2 = (Boolean) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj20 = locoBody.getBson().get("ef");
            if (!(obj20 instanceof Boolean)) {
                obj20 = null;
            }
            bool2 = (Boolean) obj20;
        }
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody.getBson().get("mr");
            dA0.g gVar9 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            str4 = (String) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj22 = locoBody.getBson().get("mr");
            if (!(obj22 instanceof String)) {
                obj22 = null;
            }
            str4 = (String) obj22;
        }
        String str8 = str4;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj23 = locoBody.getBson().get("lastUpdatedAt");
            dA0.g gVar10 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            i = (Integer) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj24 = locoBody.getBson().get("lastUpdatedAt");
            if (!(obj24 instanceof Integer)) {
                obj24 = null;
            }
            i = (Integer) obj24;
        }
        if (i == null) {
            i = 0;
        }
        Integer num = i;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj25 = locoBody.getBson().get("lastMessage");
            dA0.g gVar11 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            str5 = (String) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj26 = locoBody.getBson().get("lastMessage");
            if (!(obj26 instanceof String)) {
                obj26 = null;
            }
            str5 = (String) obj26;
        }
        String str9 = str5;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj27 = locoBody.getBson().get("newMessageCount");
            dA0.g gVar12 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            i2 = (Integer) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj28 = locoBody.getBson().get("newMessageCount");
            if (!(obj28 instanceof Integer)) {
                obj28 = null;
            }
            i2 = (Integer) obj28;
        }
        if (i2 == null) {
            i2 = 0;
        }
        Integer num2 = i2;
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj29 = locoBody.getBson().get("pushAlert");
            dA0.g gVar13 = obj29 instanceof dA0.g ? (dA0.g) obj29 : null;
            bool3 = (Boolean) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj30 = locoBody.getBson().get("pushAlert");
            bool3 = (Boolean) (!(obj30 instanceof Boolean) ? null : obj30);
        }
        if (bool3 == null) {
            bool3 = Boolean.FALSE;
        }
        return new ChatRoom(jLongValue, str, jLongValue2, list, listEmptyList, listEmptyList2, jLongValue3, str6, list6, str7, list7, zBooleanValue, zBooleanValue2, str8, num, str9, num2, bool3);
    }

    public static final ChatRoom b(LocoBody locoBody, String str) {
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
