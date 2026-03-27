package lq;

import Kz0.C2515t;
import com.kakao.talk.core.loco.exception.LocoException;
import com.kakao.talk.core.loco.protocol.job.LocoJob;
import eq.AbstractC1996l2;
import eq.Request;
import eq.Response;
import java.util.concurrent.atomic.AtomicReference;
import jq.LocoBody;
import jq.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: PostJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B_\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010$¨\u0006&"}, d2 = {"Llq/g0;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/y1;", "Leq/z1;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "LKz0/g;", "input", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljq/n;", "onProgress", "<init>", "(Leq/y1;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LKz0/g;Ljava/util/concurrent/atomic/AtomicReference;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "LKz0/g;", "k", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljq/d;", "h", "()Ljq/d;", "method", "", "()Z", "throwIfNotAcceptableStatus", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g0 extends LocoJob<Request, Response> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Kz0.g input;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AtomicReference<jq.n> onProgress;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12, Kz0.g gVar2, AtomicReference<jq.n> atomicReference) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
        Intrinsics.j(gVar2, "input");
        Intrinsics.j(atomicReference, "onProgress");
        this.input = gVar2;
        this.onProgress = atomicReference;
    }

    public static final Unit y(g0 g0Var, long j, long j2, long j3) {
        jq.n nVar = g0Var.onProgress.get();
        if (nVar != null) {
            nVar.onProgress(j + j2, j3);
        }
        return Unit.a;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("u", Long.valueOf(i().getUserId()));
        aVar.h("k", i().getToken());
        aVar.h("t", Integer.valueOf(i().getLogType()));
        aVar.h("s", Long.valueOf(i().getSize()));
        aVar.h("c", Long.valueOf(i().getChatId()));
        aVar.h("mid", Long.valueOf(i().getMessageId()));
        aVar.h("w", Integer.valueOf(i().getWidth()));
        aVar.h("h", Integer.valueOf(i().getHeight()));
        aVar.h("mm", i().getMccmnc());
        aVar.h("nt", Integer.valueOf(i().getNetworkType()));
        aVar.h("os", i().getOs());
        aVar.h("av", i().getAppVersion());
        aVar.h("ex", i().getExtra());
        aVar.h("f", i().getFileName());
        aVar.h("sp", i().getSupplement());
        aVar.h("ns", Boolean.valueOf(i().getNoSeen()));
        aVar.h("dt", Integer.valueOf(i().getDeviceType()));
        aVar.h("scp", Integer.valueOf(i().getScope()));
        if (i().getThreadId() != null) {
            aVar.h("tid", i().getThreadId());
        }
        String featureStat = i().getFeatureStat();
        if (featureStat != null && !StringsKt__StringsKt.z0(featureStat)) {
            aVar.h("featureStat", i().getFeatureStat());
        }
        aVar.h("silence", Boolean.valueOf(i().getSilence()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.POST;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /* JADX INFO: renamed from: k */
    public boolean getThrowIfNotAcceptableStatus() {
        return false;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(jq.l lVar, Continuation<? super Response> continuation) {
        Integer num;
        Kz0.L lA;
        LocoBody body = lVar.getBody();
        AbstractC1996l2 abstractC1996l2T = t(lVar);
        if (abstractC1996l2T instanceof AbstractC1996l2.Error) {
            return new Response(abstractC1996l2T, 0L);
        }
        if (Intrinsics.e(Reflection.c(Integer.class), Reflection.c(LocoBody.class))) {
            Object obj = body.getBson().get("o");
            dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
            num = (Integer) (gVar != null ? new LocoBody(gVar) : null);
        } else {
            Object obj2 = body.getBson().get("o");
            num = (Integer) (obj2 instanceof Integer ? obj2 : null);
        }
        final long jIntValue = num != null ? num.intValue() : 0L;
        jq.n nVar = this.onProgress.get();
        if (nVar != null) {
            nVar.onProgress(jIntValue, i().getSize());
        }
        Kz0.L sink = lVar.getSink();
        if (sink == null || (lA = C2515t.a(sink, i().getSize(), new Function2() { // from class: lq.f0
            public final Object invoke(Object obj3, Object obj4) {
                return g0.y(this.C, jIntValue, ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        })) == null) {
            throw new LocoException("Response for stream needs sink");
        }
        Kz0.f fVarC = Kz0.z.c(lA);
        Kz0.g gVar2 = this.input;
        if (gVar2.request(jIntValue)) {
            gVar2.skip(jIntValue);
        }
        fVarC.V(gVar2);
        fVarC.flush();
        return new Response(abstractC1996l2T, jIntValue);
    }
}
