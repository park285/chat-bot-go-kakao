package oq;

import cq.ChatLog;
import eq.Response;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: oq.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompleteJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Loq/h;", "Loq/r;", "Leq/I;", "Ljq/k;", "locoReq", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/a;", "", "key", "Lcq/d;", "d", "(Ljq/a;Ljava/lang/String;)Lcq/d;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3029h extends r<Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3029h(jq.k kVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "locoReq");
        Intrinsics.j(eVar, "setting");
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        return new Response(c(getRequest()), d(getRequest().getBody(), "chatLog"));
    }

    public final ChatLog d(LocoBody locoBody, String str) {
        LocoBody locoBody2;
        Integer num;
        Long l;
        Long l2;
        Long l3;
        Integer num2;
        Long l4;
        String str2;
        String str3;
        Integer num3;
        Long l5;
        String str4;
        Long l6;
        Integer num4;
        String str5;
        Integer num5;
        Integer num6;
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
        if (locoBody2 == null) {
            return null;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody2.getBson().get("type");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody2.getBson().get("type");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody2.getBson().get("logId");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody2.getBson().get("logId");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l = (Long) obj6;
        }
        long jLongValue = l != null ? l.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody2.getBson().get("chatId");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            l2 = (Long) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody2.getBson().get("chatId");
            if (!(obj8 instanceof Long)) {
                obj8 = null;
            }
            l2 = (Long) obj8;
        }
        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody2.getBson().get("authorId");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            l3 = (Long) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody2.getBson().get("authorId");
            if (!(obj10 instanceof Long)) {
                obj10 = null;
            }
            l3 = (Long) obj10;
        }
        long jLongValue3 = l3 != null ? l3.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody2.getBson().get("scope");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            num2 = (Integer) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody2.getBson().get("scope");
            if (!(obj12 instanceof Integer)) {
                obj12 = null;
            }
            num2 = (Integer) obj12;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : 1;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody2.getBson().get("threadId");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            l4 = (Long) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = locoBody2.getBson().get("threadId");
            if (!(obj14 instanceof Long)) {
                obj14 = null;
            }
            l4 = (Long) obj14;
        }
        Long l7 = l4;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody2.getBson().get("message");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            str2 = (String) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody2.getBson().get("message");
            if (!(obj16 instanceof String)) {
                obj16 = null;
            }
            str2 = (String) obj16;
        }
        String str6 = str2;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody2.getBson().get("attachment");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            str3 = (String) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = locoBody2.getBson().get("attachment");
            if (!(obj18 instanceof String)) {
                obj18 = null;
            }
            str3 = (String) obj18;
        }
        String str7 = str3;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody2.getBson().get("sendAt");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            num3 = (Integer) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = locoBody2.getBson().get("sendAt");
            if (!(obj20 instanceof Integer)) {
                obj20 = null;
            }
            num3 = (Integer) obj20;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody2.getBson().get("msgId");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            l5 = (Long) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = locoBody2.getBson().get("msgId");
            if (!(obj22 instanceof Long)) {
                obj22 = null;
            }
            l5 = (Long) obj22;
        }
        long jLongValue4 = l5 != null ? l5.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj23 = locoBody2.getBson().get("sInfo");
            dA0.g gVar12 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            str4 = (String) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj24 = locoBody2.getBson().get("sInfo");
            if (!(obj24 instanceof String)) {
                obj24 = null;
            }
            str4 = (String) obj24;
        }
        String str8 = str4;
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj25 = locoBody2.getBson().get("prevId");
            dA0.g gVar13 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            l6 = (Long) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj26 = locoBody2.getBson().get("prevId");
            if (!(obj26 instanceof Long)) {
                obj26 = null;
            }
            l6 = (Long) obj26;
        }
        long jLongValue5 = l6 != null ? l6.longValue() : 0L;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj27 = locoBody2.getBson().get("referer");
            dA0.g gVar14 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            num4 = (Integer) (gVar14 != null ? new LocoBody(gVar14) : null);
        } else {
            Object obj28 = locoBody2.getBson().get("referer");
            if (!(obj28 instanceof Integer)) {
                obj28 = null;
            }
            num4 = (Integer) obj28;
        }
        int iIntValue4 = num4 != null ? num4.intValue() : 0;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj29 = locoBody2.getBson().get("supplement");
            dA0.g gVar15 = obj29 instanceof dA0.g ? (dA0.g) obj29 : null;
            str5 = (String) (gVar15 != null ? new LocoBody(gVar15) : null);
        } else {
            Object obj30 = locoBody2.getBson().get("supplement");
            if (!(obj30 instanceof String)) {
                obj30 = null;
            }
            str5 = (String) obj30;
        }
        String str9 = str5;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj31 = locoBody2.getBson().get("msgTtl");
            dA0.g gVar16 = obj31 instanceof dA0.g ? (dA0.g) obj31 : null;
            num5 = (Integer) (gVar16 != null ? new LocoBody(gVar16) : null);
        } else {
            Object obj32 = locoBody2.getBson().get("msgTtl");
            if (!(obj32 instanceof Integer)) {
                obj32 = null;
            }
            num5 = (Integer) obj32;
        }
        Integer num7 = num5;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj33 = locoBody2.getBson().get("revision");
            dA0.g gVar17 = obj33 instanceof dA0.g ? (dA0.g) obj33 : null;
            num6 = (Integer) (gVar17 != null ? new LocoBody(gVar17) : null);
        } else {
            Object obj34 = locoBody2.getBson().get("revision");
            num6 = (Integer) (!(obj34 instanceof Integer) ? null : obj34);
        }
        return new ChatLog(jLongValue, jLongValue4, jLongValue2, jLongValue5, iIntValue, jLongValue3, iIntValue2, l7, str6, iIntValue3, str7, str8, iIntValue4, num7, num6 != null ? num6.intValue() : 0, str9);
    }
}
