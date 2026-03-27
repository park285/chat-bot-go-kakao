package com.kakao.talk.core.loco.protocol.job;

import eq.Request;
import eq.Response;
import jq.LocoBody;
import jq.k;
import jq.l;
import jq.v;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: CheckInJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001d2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001eBG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/c;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/z;", "Leq/A;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Leq/z;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/v;", "d", "()Ljq/v;", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/d;", "h", "()Ljq/d;", "method", "j", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c extends LocoJob<Request, Response> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Request request, qq.e eVar, Kz0.g gVar, Function1<? super k, k> function1, Function1<? super l, l> function12) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public v d() {
        return new v.CollapsedBy(h().hashCode());
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("userId", Long.valueOf(i().getUserId()));
        aVar.h("os", i().getOs());
        aVar.h("ntype", Integer.valueOf(i().getNetworkType()));
        aVar.h("appVer", i().getAppVersion());
        aVar.h("lang", i().getLanguage());
        if (i().getUseSubDevice()) {
            aVar.h("useSub", Boolean.TRUE);
        }
        if (!StringsKt__StringsKt.z0(i().getMccmnc())) {
            aVar.h("MCCMNC", i().getMccmnc());
        }
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.CHECKIN;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(l lVar, Continuation<? super Response> continuation) {
        String str;
        String str2;
        Integer num;
        Integer num2;
        String str3;
        String str4;
        Integer num3;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("host");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            str = (String) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("host");
            if (!(obj2 instanceof String)) {
                obj2 = null;
            }
            str = (String) obj2;
        }
        if (str == null) {
            str = "";
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj3 = body.getBson().get("host6");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            str2 = (String) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = body.getBson().get("host6");
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            str2 = (String) obj4;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = body.getBson().get("port");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = body.getBson().get("port");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num = (Integer) obj6;
        }
        int iIntValue = num != null ? num.intValue() : 0;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = body.getBson().get("cacheExpire");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num2 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = body.getBson().get("cacheExpire");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num2 = (Integer) obj8;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj9 = body.getBson().get("vsshost");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            str3 = (String) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = body.getBson().get("vsshost");
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            str3 = (String) obj10;
        }
        if (str3 == null) {
            str3 = "";
        }
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj11 = body.getBson().get("vsshost6");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            str4 = (String) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = body.getBson().get("vsshost6");
            if (!(obj12 instanceof String)) {
                obj12 = null;
            }
            str4 = (String) obj12;
        }
        String str5 = str4 != null ? str4 : "";
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj13 = body.getBson().get("vssport");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            num3 = (Integer) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = body.getBson().get("vssport");
            num3 = (Integer) (obj14 instanceof Integer ? obj14 : null);
        }
        return new Response(str, str2, iIntValue, iIntValue2, str3, str5, num3 != null ? num3.intValue() : 0);
    }
}
