package oq;

import eq.Response;
import java.util.NoSuchElementException;
import jq.LocoBody;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: oq.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KickOutJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Loq/m;", "Loq/r;", "Leq/J0;", "Ljq/k;", "request", "Lqq/e;", "setting", "<init>", "(Ljq/k;Lqq/e;)V", "Lkotlin/time/Duration;", "timeout", "a", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3034m extends r<Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3034m(jq.k kVar, qq.e eVar) {
        super(kVar, eVar);
        Intrinsics.j(kVar, "request");
        Intrinsics.j(eVar, "setting");
    }

    @Override // lq.F
    public Object a(long j, Continuation<? super Response> continuation) {
        Integer num;
        String str;
        String str2;
        String str3;
        LocoBody body = getRequest().getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("reason");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("reason");
            if (!(obj2 instanceof Integer)) {
                obj2 = null;
            }
            num = (Integer) obj2;
        }
        if (num == null) {
            throw new NoSuchElementException("\"reason\" not found");
        }
        int iIntValue = num.intValue();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("errMsg");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("errMsg");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str = (String) obj4;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("errUrl");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            str2 = (String) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("errUrl");
            if (!(obj6 instanceof String)) {
                obj6 = null;
            }
            str2 = (String) obj6;
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("errUrlLabel");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            str3 = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("errUrlLabel");
            str3 = (String) (obj8 instanceof String ? obj8 : null);
        }
        return new Response(iIntValue, str, str2, str3);
    }
}
