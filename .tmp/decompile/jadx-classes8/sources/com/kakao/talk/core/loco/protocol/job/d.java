package com.kakao.talk.core.loco.protocol.job;

import com.kakao.talk.core.loco.exception.LocoException;
import com.kakao.talk.core.loco.model.protocol.GetConf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jq.LocoBody;
import jq.k;
import jq.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GetConfJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 12\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00012BG\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0094@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\"\u001a\u00020!*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020$*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020'*\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020**\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/d;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$a;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "<init>", "(Lcom/kakao/talk/core/loco/model/protocol/GetConf$a;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob$d;", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljq/a;", "", "key", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "z", "(Ljq/a;Ljava/lang/String;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TicketInfo;", "", "cellular", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "x", "(Ljq/a;Ljava/lang/String;Z)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$ConnInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "B", "(Ljq/a;Ljava/lang/String;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "y", "(Ljq/a;Ljava/lang/String;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$EtcInfo;", "Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "A", "(Ljq/a;Ljava/lang/String;)Lcom/kakao/talk/core/loco/model/protocol/GetConf$Response$TrailerHighInfo;", "Ljq/d;", "h", "()Ljq/d;", "method", "j", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d extends LocoJob<GetConf.Request, GetConf.Response> {

    /* JADX INFO: compiled from: GetConfJob.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.GetConfJob", f = "GetConfJob.kt", l = {34, 37}, m = "prepare")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return d.this.r(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(GetConf.Request request, qq.e eVar, Kz0.g gVar, Function1<? super k, k> function1, Function1<? super l, l> function12) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
    }

    public final GetConf.Response.TrailerHighInfo A(LocoBody locoBody, String str) {
        LocoBody locoBody2;
        Integer num;
        Integer num2;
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
            throw new LocoException();
        }
        GetConf.Response.TrailerHighInfo trailerHighInfoC = com.kakao.talk.core.loco.model.protocol.a.c(GetConf.Response.TrailerHighInfo.INSTANCE);
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody2.getBson().get("vBitrate");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody2.getBson().get("vBitrate");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : trailerHighInfoC.getVideoTranscodingBitrate();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody2.getBson().get("vResolution");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody2.getBson().get("vResolution");
            num2 = (Integer) (obj6 instanceof Integer ? obj6 : null);
        }
        return new GetConf.Response.TrailerHighInfo(iIntValue, num2 != null ? num2.intValue() : trailerHighInfoC.getVideoTranscodingResolution());
    }

    public final GetConf.Response.TrailerInfo B(LocoBody locoBody, String str) {
        LocoBody locoBody2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        Integer num13;
        Integer num14;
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
            throw new LocoException();
        }
        GetConf.Response.TrailerInfo trailerInfoD = com.kakao.talk.core.loco.model.protocol.a.d(GetConf.Response.TrailerInfo.INSTANCE);
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody2.getBson().get("tokenExpireTime");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody2.getBson().get("tokenExpireTime");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : trailerInfoD.getTokenExpireTime();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody2.getBson().get("resolution");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody2.getBson().get("resolution");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num2 = (Integer) obj6;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : trailerInfoD.getResolution();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody2.getBson().get("compRatio");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num3 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody2.getBson().get("compRatio");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num3 = (Integer) obj8;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : trailerInfoD.getCompRatio();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody2.getBson().get("resolutionHD");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            num4 = (Integer) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody2.getBson().get("resolutionHD");
            if (!(obj10 instanceof Integer)) {
                obj10 = null;
            }
            num4 = (Integer) obj10;
        }
        int iIntValue4 = num4 != null ? num4.intValue() : trailerInfoD.getResolutionHD();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody2.getBson().get("compRatioHD");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            num5 = (Integer) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody2.getBson().get("compRatioHD");
            if (!(obj12 instanceof Integer)) {
                obj12 = null;
            }
            num5 = (Integer) obj12;
        }
        int iIntValue5 = num5 != null ? num5.intValue() : trailerInfoD.getCompRatioHD();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody2.getBson().get("concurrentDownLimit");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            num6 = (Integer) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = locoBody2.getBson().get("concurrentDownLimit");
            if (!(obj14 instanceof Integer)) {
                obj14 = null;
            }
            num6 = (Integer) obj14;
        }
        int iIntValue6 = num6 != null ? num6.intValue() : trailerInfoD.getConcurrentDownLimit();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody2.getBson().get("concurrentUpLimit");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            num7 = (Integer) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody2.getBson().get("concurrentUpLimit");
            if (!(obj16 instanceof Integer)) {
                obj16 = null;
            }
            num7 = (Integer) obj16;
        }
        int iIntValue7 = num7 != null ? num7.intValue() : trailerInfoD.getConcurrentUpLimit();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody2.getBson().get("maxRelaySize");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            num8 = (Integer) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = locoBody2.getBson().get("maxRelaySize");
            if (!(obj18 instanceof Integer)) {
                obj18 = null;
            }
            num8 = (Integer) obj18;
        }
        int iIntValue8 = num8 != null ? num8.intValue() : trailerInfoD.getMaxRelaySize();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj19 = locoBody2.getBson().get("downCheckSize");
            dA0.g gVar10 = obj19 instanceof dA0.g ? (dA0.g) obj19 : null;
            num9 = (Integer) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj20 = locoBody2.getBson().get("downCheckSize");
            if (!(obj20 instanceof Integer)) {
                obj20 = null;
            }
            num9 = (Integer) obj20;
        }
        int iIntValue9 = num9 != null ? num9.intValue() : trailerInfoD.getDownCheckSize();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody2.getBson().get("upMaxSize");
            dA0.g gVar11 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            num10 = (Integer) (gVar11 != null ? new LocoBody(gVar11) : null);
        } else {
            Object obj22 = locoBody2.getBson().get("upMaxSize");
            if (!(obj22 instanceof Integer)) {
                obj22 = null;
            }
            num10 = (Integer) obj22;
        }
        int iIntValue10 = num10 != null ? num10.intValue() : trailerInfoD.getUpMaxSize();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj23 = locoBody2.getBson().get("videoUpMaxSize");
            dA0.g gVar12 = obj23 instanceof dA0.g ? (dA0.g) obj23 : null;
            num11 = (Integer) (gVar12 != null ? new LocoBody(gVar12) : null);
        } else {
            Object obj24 = locoBody2.getBson().get("videoUpMaxSize");
            if (!(obj24 instanceof Integer)) {
                obj24 = null;
            }
            num11 = (Integer) obj24;
        }
        int iIntValue11 = num11 != null ? num11.intValue() : trailerInfoD.getVideoUpMaxSize();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj25 = locoBody2.getBson().get("vBitrate");
            dA0.g gVar13 = obj25 instanceof dA0.g ? (dA0.g) obj25 : null;
            num12 = (Integer) (gVar13 != null ? new LocoBody(gVar13) : null);
        } else {
            Object obj26 = locoBody2.getBson().get("vBitrate");
            if (!(obj26 instanceof Integer)) {
                obj26 = null;
            }
            num12 = (Integer) obj26;
        }
        int iIntValue12 = num12 != null ? num12.intValue() : trailerInfoD.getVideoTranscodingBitrate();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj27 = locoBody2.getBson().get("vResolution");
            dA0.g gVar14 = obj27 instanceof dA0.g ? (dA0.g) obj27 : null;
            num13 = (Integer) (gVar14 != null ? new LocoBody(gVar14) : null);
        } else {
            Object obj28 = locoBody2.getBson().get("vResolution");
            if (!(obj28 instanceof Integer)) {
                obj28 = null;
            }
            num13 = (Integer) obj28;
        }
        int iIntValue13 = num13 != null ? num13.intValue() : trailerInfoD.getVideoTranscodingResolution();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj29 = locoBody2.getBson().get("contentExpireTime");
            dA0.g gVar15 = obj29 instanceof dA0.g ? (dA0.g) obj29 : null;
            num14 = (Integer) (gVar15 != null ? new LocoBody(gVar15) : null);
        } else {
            Object obj30 = locoBody2.getBson().get("contentExpireTime");
            if (!(obj30 instanceof Integer)) {
                obj30 = null;
            }
            num14 = (Integer) obj30;
        }
        return new GetConf.Response.TrailerInfo(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8, iIntValue9, iIntValue10, iIntValue11, iIntValue12, iIntValue13, num14 != null ? num14.intValue() : trailerInfoD.getContentExpireTime());
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("MCCMNC", i().getMccmnc());
        aVar.h("os", i().getOs());
        aVar.h("userId", Long.valueOf(i().getUserId()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.GETCONF;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(l lVar, Continuation<? super GetConf.Response> continuation) {
        Integer num;
        LocoBody body = lVar.getBody();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("revision");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("revision");
            num = (Integer) (obj2 instanceof Integer ? obj2 : null);
        }
        return new GetConf.Response(num != null ? num.intValue() : 0, z(body, "ticket"), x(body, "3g", true), x(body, "wifi", false), B(body, "trailer"), A(body, "trailer.h"), y(body, "etc"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
    
        if (r6 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object r(kotlin.coroutines.Continuation<? super com.kakao.talk.core.loco.protocol.job.LocoJob.d> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.kakao.talk.core.loco.protocol.job.d.b
            if (r0 == 0) goto L13
            r0 = r6
            com.kakao.talk.core.loco.protocol.job.d$b r0 = (com.kakao.talk.core.loco.protocol.job.d.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakao.talk.core.loco.protocol.job.d$b r0 = new com.kakao.talk.core.loco.protocol.job.d$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r6)
            goto L71
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            com.kakao.talk.core.loco.protocol.job.d r5 = (com.kakao.talk.core.loco.protocol.job.d) r5
            kotlin.ResultKt.b(r6)
            goto L52
        L3c:
            kotlin.ResultKt.b(r6)
            qq.e r6 = r5.getSetting()
            uy0.g r6 = r6.c()
            r0.C = r5
            r0.F = r4
            java.lang.Object r6 = uy0.i.G(r6, r0)
            if (r6 != r1) goto L52
            goto L70
        L52:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L5d
            com.kakao.talk.core.loco.protocol.job.LocoJob$d$a r5 = com.kakao.talk.core.loco.protocol.job.LocoJob.d.a.a
            return r5
        L5d:
            qq.e r5 = r5.getSetting()
            uy0.g r5 = r5.d()
            r6 = 0
            r0.C = r6
            r0.F = r3
            java.lang.Object r6 = uy0.i.G(r5, r0)
            if (r6 != r1) goto L71
        L70:
            return r1
        L71:
            com.kakao.talk.core.loco.protocol.job.LocoJob$d$b r5 = new com.kakao.talk.core.loco.protocol.job.LocoJob$d$b
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.loco.protocol.job.d.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final GetConf.Response.ConnInfo x(LocoBody locoBody, String str, boolean z) throws NoWhenBranchMatchedException {
        LocoBody locoBody2;
        GetConf.Response.ConnInfo connInfoG;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        List<Integer> listJ;
        Integer num9;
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
            throw new LocoException();
        }
        if (z) {
            connInfoG = com.kakao.talk.core.loco.model.protocol.a.f(GetConf.Response.ConnInfo.INSTANCE);
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            connInfoG = com.kakao.talk.core.loco.model.protocol.a.g(GetConf.Response.ConnInfo.INSTANCE);
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody2.getBson().get("bgKeepItv");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody2.getBson().get("bgKeepItv");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : connInfoG.getBgKeepItv();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody2.getBson().get("bgReconnItv");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody2.getBson().get("bgReconnItv");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num2 = (Integer) obj6;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : connInfoG.getBgReconnItv();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj7 = locoBody2.getBson().get("bgPingItv");
            dA0.g gVar4 = obj7 instanceof dA0.g ? (dA0.g) obj7 : null;
            num3 = (Integer) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj8 = locoBody2.getBson().get("bgPingItv");
            if (!(obj8 instanceof Integer)) {
                obj8 = null;
            }
            num3 = (Integer) obj8;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : connInfoG.getBgPingItv();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj9 = locoBody2.getBson().get("fgPingItv");
            dA0.g gVar5 = obj9 instanceof dA0.g ? (dA0.g) obj9 : null;
            num4 = (Integer) (gVar5 != null ? new LocoBody(gVar5) : null);
        } else {
            Object obj10 = locoBody2.getBson().get("fgPingItv");
            if (!(obj10 instanceof Integer)) {
                obj10 = null;
            }
            num4 = (Integer) obj10;
        }
        int iIntValue4 = num4 != null ? num4.intValue() : connInfoG.getFgPingItv();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody2.getBson().get("connTimeout");
            dA0.g gVar6 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            num5 = (Integer) (gVar6 != null ? new LocoBody(gVar6) : null);
        } else {
            Object obj12 = locoBody2.getBson().get("connTimeout");
            if (!(obj12 instanceof Integer)) {
                obj12 = null;
            }
            num5 = (Integer) obj12;
        }
        int iIntValue5 = num5 != null ? num5.intValue() : connInfoG.getConnTimeout();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj13 = locoBody2.getBson().get("recvHeaderTimeout");
            dA0.g gVar7 = obj13 instanceof dA0.g ? (dA0.g) obj13 : null;
            num6 = (Integer) (gVar7 != null ? new LocoBody(gVar7) : null);
        } else {
            Object obj14 = locoBody2.getBson().get("recvHeaderTimeout");
            if (!(obj14 instanceof Integer)) {
                obj14 = null;
            }
            num6 = (Integer) obj14;
        }
        int iIntValue6 = num6 != null ? num6.intValue() : connInfoG.getRecvHeaderTimeout();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj15 = locoBody2.getBson().get("inSegTimeout");
            dA0.g gVar8 = obj15 instanceof dA0.g ? (dA0.g) obj15 : null;
            num7 = (Integer) (gVar8 != null ? new LocoBody(gVar8) : null);
        } else {
            Object obj16 = locoBody2.getBson().get("inSegTimeout");
            if (!(obj16 instanceof Integer)) {
                obj16 = null;
            }
            num7 = (Integer) obj16;
        }
        int iIntValue7 = num7 != null ? num7.intValue() : connInfoG.getInSegTimeout();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj17 = locoBody2.getBson().get("outSegTimeout");
            dA0.g gVar9 = obj17 instanceof dA0.g ? (dA0.g) obj17 : null;
            num8 = (Integer) (gVar9 != null ? new LocoBody(gVar9) : null);
        } else {
            Object obj18 = locoBody2.getBson().get("outSegTimeout");
            if (!(obj18 instanceof Integer)) {
                obj18 = null;
            }
            num8 = (Integer) obj18;
        }
        int iIntValue8 = num8 != null ? num8.intValue() : connInfoG.getOutSegTimeout();
        Object obj19 = locoBody2.getBson().get("ports");
        List list = obj19 instanceof List ? (List) obj19 : null;
        if (list == null) {
            listJ = null;
            break;
        }
        List list2 = list;
        listJ = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj20 : list2) {
            if (!(obj20 instanceof Integer)) {
                obj20 = null;
            }
            Integer num10 = (Integer) obj20;
            if (num10 == null) {
                listJ = null;
                break;
            }
            listJ.add(num10);
        }
        if (listJ == null) {
            listJ = connInfoG.j();
        }
        List<Integer> list3 = listJ;
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj21 = locoBody2.getBson().get("blockSendBufSize");
            dA0.g gVar10 = obj21 instanceof dA0.g ? (dA0.g) obj21 : null;
            num9 = (Integer) (gVar10 != null ? new LocoBody(gVar10) : null);
        } else {
            Object obj22 = locoBody2.getBson().get("blockSendBufSize");
            num9 = (Integer) (!(obj22 instanceof Integer) ? null : obj22);
        }
        return new GetConf.Response.ConnInfo(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, iIntValue8, list3, num9 != null ? num9.intValue() : connInfoG.getBlockSendBufSize());
    }

    public final GetConf.Response.EtcInfo y(LocoBody locoBody, String str) {
        LocoBody locoBody2;
        Integer num;
        Integer num2;
        List<String> listC;
        List<String> listD;
        String connectivityCheckUrl;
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
            throw new LocoException();
        }
        GetConf.Response.EtcInfo etcInfoA = com.kakao.talk.core.loco.model.protocol.a.a(GetConf.Response.EtcInfo.INSTANCE);
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj3 = locoBody2.getBson().get("writeRetryTimeout");
            dA0.g gVar2 = obj3 instanceof dA0.g ? (dA0.g) obj3 : null;
            num = (Integer) (gVar2 != null ? new LocoBody(gVar2) : null);
        } else {
            Object obj4 = locoBody2.getBson().get("writeRetryTimeout");
            if (!(obj4 instanceof Integer)) {
                obj4 = null;
            }
            num = (Integer) obj4;
        }
        int iIntValue = num != null ? num.intValue() : etcInfoA.getWriteRetryTimeout();
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj5 = locoBody2.getBson().get("wakeLockTimeout");
            dA0.g gVar3 = obj5 instanceof dA0.g ? (dA0.g) obj5 : null;
            num2 = (Integer) (gVar3 != null ? new LocoBody(gVar3) : null);
        } else {
            Object obj6 = locoBody2.getBson().get("wakeLockTimeout");
            if (!(obj6 instanceof Integer)) {
                obj6 = null;
            }
            num2 = (Integer) obj6;
        }
        int iIntValue2 = num2 != null ? num2.intValue() : etcInfoA.getWakeLockTimeout();
        Object obj7 = locoBody2.getBson().get("tracerouteHost");
        List list = obj7 instanceof List ? (List) obj7 : null;
        if (list == null) {
            listC = null;
            break;
        }
        List list2 = list;
        listC = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj8 : list2) {
            if (!(obj8 instanceof String)) {
                obj8 = null;
            }
            String str2 = (String) obj8;
            if (str2 == null) {
                listC = null;
                break;
            }
            listC.add(str2);
        }
        if (listC == null) {
            listC = etcInfoA.c();
        }
        List<String> list3 = listC;
        Object obj9 = locoBody2.getBson().get("tracerouteHost6");
        List list4 = obj9 instanceof List ? (List) obj9 : null;
        if (list4 == null) {
            listD = null;
            break;
        }
        List list5 = list4;
        listD = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (Object obj10 : list5) {
            if (!(obj10 instanceof String)) {
                obj10 = null;
            }
            String str3 = (String) obj10;
            if (str3 == null) {
                listD = null;
                break;
            }
            listD.add(str3);
        }
        if (listD == null) {
            listD = etcInfoA.d();
        }
        List<String> list6 = listD;
        if (Intrinsics.e(Reflection.c(String.class), Reflection.c(LocoBody.class))) {
            Object obj11 = locoBody2.getBson().get("connectivityCheckUrl");
            dA0.g gVar4 = obj11 instanceof dA0.g ? (dA0.g) obj11 : null;
            connectivityCheckUrl = (String) (gVar4 != null ? new LocoBody(gVar4) : null);
        } else {
            Object obj12 = locoBody2.getBson().get("connectivityCheckUrl");
            connectivityCheckUrl = (String) (obj12 instanceof String ? obj12 : null);
        }
        if (connectivityCheckUrl == null) {
            connectivityCheckUrl = etcInfoA.getConnectivityCheckUrl();
        }
        return new GetConf.Response.EtcInfo(iIntValue, iIntValue2, list3, list6, connectivityCheckUrl);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final GetConf.Response.TicketInfo z(LocoBody locoBody, String str) throws NoWhenBranchMatchedException {
        LocoBody locoBody2;
        List<String> listB;
        List<String> listC = null;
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
            throw new LocoException();
        }
        GetConf.Response.TicketInfo ticketInfoB = com.kakao.talk.core.loco.model.protocol.a.b(GetConf.Response.TicketInfo.INSTANCE);
        Object obj3 = locoBody2.getBson().get("lsl");
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list == null) {
            listB = null;
            break;
        }
        List list2 = list;
        listB = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj4 : list2) {
            if (!(obj4 instanceof String)) {
                obj4 = null;
            }
            String str2 = (String) obj4;
            if (str2 == null) {
                listB = null;
                break;
            }
            listB.add(str2);
        }
        if (listB == null) {
            listB = ticketInfoB.b();
        }
        Object obj5 = locoBody2.getBson().get("lsl6");
        List list3 = obj5 instanceof List ? (List) obj5 : null;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
            Iterator it = list4.iterator();
            while (true) {
                if (!it.hasNext()) {
                    listC = arrayList;
                    break;
                }
                Object next = it.next();
                if (!(next instanceof String)) {
                    next = null;
                }
                String str3 = (String) next;
                if (str3 == null) {
                    break;
                }
                arrayList.add(str3);
            }
        }
        if (listC == null) {
            listC = ticketInfoB.c();
        }
        return new GetConf.Response.TicketInfo(listB, listC);
    }
}
