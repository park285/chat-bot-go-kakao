package pq;

import cq.ChatInfo;
import cq.ChatInfoMember;
import cq.ChatLog;
import cq.ChatMeta;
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

/* JADX INFO: renamed from: pq.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljq/a;", "", "key", "Lcq/b;", "b", "(Ljq/a;Ljava/lang/String;)Lcq/b;", "a", "(Ljq/a;)Lcq/b;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3061b {
    public static final ChatInfo a(LocoBody locoBody) {
        Long l;
        String str;
        Integer num;
        Integer num2;
        Long l2;
        Long l3;
        Boolean bool;
        Integer num3;
        Long l4;
        Integer num4;
        Long l5;
        long j;
        long j2;
        long j3;
        ArrayList arrayList;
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
        String str2 = str;
        if (str2 == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody.getBson().get("activeMembersCount");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody.getBson().get("activeMembersCount");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num = (Integer) obj6;
        }
        if (num == null) {
            throw new NoSuchElementException("\"activeMembersCount\" not found");
        }
        int iIntValue = num.intValue();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody.getBson().get("newMessageCount");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num2 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody.getBson().get("newMessageCount");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num2 = (Integer) obj8;
        }
        if (num2 == null) {
            throw new NoSuchElementException("\"newMessageCount\" not found");
        }
        int iIntValue2 = num2.intValue();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody.getBson().get("inviterId");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            l2 = (Long) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody.getBson().get("inviterId");
            if (!(obj10 instanceof Long)) {
                obj10 = null;
            }
            l2 = (Long) obj10;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody.getBson().get("lastSeenLogId");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            l3 = (Long) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody.getBson().get("lastSeenLogId");
            if (!(obj12 instanceof Long)) {
                obj12 = null;
            }
            l3 = (Long) obj12;
        }
        long jLongValue3 = l3 != null ? l3.longValue() : 0L;
        ChatLog chatLogB = d.b(locoBody, "lastChatLog");
        List<ChatInfoMember> listB = c.b(locoBody, "displayMembers");
        if (listB == null) {
            listB = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Boolean.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody.getBson().get("pushAlert");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            bool = (Boolean) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = locoBody.getBson().get("pushAlert");
            if (!(obj14 instanceof Boolean)) {
                obj14 = null;
            }
            bool = (Boolean) obj14;
        }
        if (bool == null) {
            throw new NoSuchElementException("\"pushAlert\" not found");
        }
        boolean zBooleanValue = bool.booleanValue();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody.getBson().get("joinedAtForNewMem");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            num3 = (Integer) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody.getBson().get("joinedAtForNewMem");
            if (!(obj16 instanceof Integer)) {
                obj16 = null;
            }
            num3 = (Integer) obj16;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        List<ChatMeta> listC = e.c(locoBody, "chatMetas");
        if (listC == null) {
            listC = CollectionsKt.emptyList();
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody.getBson().get("li");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            l4 = (Long) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = locoBody.getBson().get("li");
            if (!(obj18 instanceof Long)) {
                obj18 = null;
            }
            l4 = (Long) obj18;
        }
        long jLongValue4 = l4 != null ? l4.longValue() : -1L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody.getBson().get("otk");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            num4 = (Integer) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = locoBody.getBson().get("otk");
            if (!(obj20 instanceof Integer)) {
                obj20 = null;
            }
            num4 = (Integer) obj20;
        }
        int iIntValue4 = num4 != null ? num4.intValue() : -1;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody.getBson().get("o");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            l5 = (Long) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = locoBody.getBson().get("o");
            if (!(obj22 instanceof Long)) {
                obj22 = null;
            }
            l5 = (Long) obj22;
        }
        long jLongValue5 = l5 != null ? l5.longValue() : 0L;
        Object obj23 = locoBody.getBson().get("bmids");
        List list = obj23 instanceof List ? (List) obj23 : null;
        if (list == null) {
            j = jLongValue4;
            j2 = jLongValue2;
            j3 = jLongValue3;
            arrayList = null;
            break;
        }
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj24 : list2) {
            if (!(obj24 instanceof Long)) {
                obj24 = null;
            }
            Long l6 = (Long) obj24;
            if (l6 == null) {
                j = jLongValue4;
                j2 = jLongValue2;
                j3 = jLongValue3;
                arrayList = null;
                break;
            }
            arrayList2.add(l6);
        }
        arrayList = arrayList2;
        j = jLongValue4;
        j2 = jLongValue2;
        j3 = jLongValue3;
        return new ChatInfo(jLongValue, str2, iIntValue, iIntValue2, j2, j3, chatLogB, listB, zBooleanValue, iIntValue3, listC, j, iIntValue4, jLongValue5, arrayList);
    }

    public static final ChatInfo b(LocoBody locoBody, String str) {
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
