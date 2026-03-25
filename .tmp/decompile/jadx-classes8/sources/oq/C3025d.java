package oq;

import eq.Response;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: oq.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChgLogMetaJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Loq/d;", "Loq/r;", "Leq/E;", "Ljq/k;", "request", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3025d extends r<Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3025d(jq.k kVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "request");
        Intrinsics.j(eVar, "setting");
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        Long l;
        Long l2;
        Long l3;
        Integer num;
        String str;
        Long l4;
        String str2;
        LocoBody body = getRequest().getBody();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("chatId");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            l = (Long) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("chatId");
            if (!(obj2 instanceof Long)) {
                obj2 = null;
            }
            l = (Long) obj2;
        }
        if (l == null) {
            throw new NoSuchElementException("\"chatId\" not found");
        }
        long jLongValue = l.longValue();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("logId");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            l2 = (Long) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("logId");
            if (!(obj4 instanceof Long)) {
                obj4 = null;
            }
            l2 = (Long) obj4;
        }
        if (l2 == null) {
            throw new NoSuchElementException("\"logId\" not found");
        }
        long jLongValue2 = l2.longValue();
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("linkId");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            l3 = (Long) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("linkId");
            if (!(obj6 instanceof Long)) {
                obj6 = null;
            }
            l3 = (Long) obj6;
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("type");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("type");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num = (Integer) obj8;
        }
        if (num == null) {
            throw new NoSuchElementException("\"type\" not found");
        }
        int iIntValue = num.intValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("content");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body.getBson().get("content");
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            str = (String) obj10;
        }
        if (str == null) {
            throw new NoSuchElementException("\"content\" not found");
        }
        if (Intrinsics.e(Reflection.c(Long.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("revision");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            l4 = (Long) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = body.getBson().get("revision");
            if (!(obj12 instanceof Long)) {
                obj12 = null;
            }
            l4 = (Long) obj12;
        }
        if (l4 == null) {
            throw new NoSuchElementException("\"revision\" not found");
        }
        long jLongValue3 = l4.longValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("extra");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            str2 = (String) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = body.getBson().get("extra");
            if (!(obj14 instanceof String)) {
                obj14 = null;
            }
            str2 = (String) obj14;
        }
        return new Response(jLongValue, jLongValue2, l3, iIntValue, str, jLongValue3, str2);
    }
}
