package lq;

import com.kakao.talk.core.loco.protocol.job.LocoJob;
import eq.Request;
import eq.Response;
import java.util.concurrent.atomic.AtomicReference;
import jq.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: lq.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DownJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B_\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\fH\u0094@¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u00188TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001a¨\u0006'"}, d2 = {"Llq/q;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/U;", "Leq/V;", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "Ljq/l;", "hookOnRes", "LKz0/L;", "output", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljq/n;", "onProgress", "<init>", "(Leq/U;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LKz0/L;Ljava/util/concurrent/atomic/AtomicReference;)V", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "", "p", "()Z", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "LKz0/L;", "k", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljq/d;", "h", "()Ljq/d;", "method", "throwIfNotAcceptableStatus", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2919q extends LocoJob<Request, Response> {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Kz0.L output;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AtomicReference<jq.n> onProgress;

    /* JADX INFO: renamed from: lq.q$a */
    /* JADX INFO: compiled from: DownJob.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.protocol.job.DownJob", f = "DownJob.kt", l = {58}, m = "onResponse")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public int F;
        public /* synthetic */ Object G;
        public int I;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return C2919q.this.q(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2919q(Request request, qq.e eVar, Kz0.g gVar, Function1<? super jq.k, jq.k> function1, Function1<? super jq.l, jq.l> function12, Kz0.L l, AtomicReference<jq.n> atomicReference) {
        super(request, eVar, gVar, function1, function12);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        Intrinsics.j(function12, "hookOnRes");
        Intrinsics.j(l, "output");
        Intrinsics.j(atomicReference, "onProgress");
        this.output = l;
        this.onProgress = atomicReference;
    }

    public static final Unit y(C2919q c2919q, long j, long j2) {
        jq.n nVar = c2919q.onProgress.get();
        if (nVar != null) {
            nVar.onProgress(j, j2);
        }
        return Unit.a;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("u", Long.valueOf(i().getUserId()));
        aVar.h("k", i().getToken());
        aVar.h("o", Long.valueOf(i().getOffset()));
        aVar.h("mm", i().getMccmnc());
        aVar.h("nt", Integer.valueOf(i().getNetworkType()));
        aVar.h("os", i().getOs());
        aVar.h("av", i().getAppVersion());
        aVar.h("c", Long.valueOf(i().getChatId()));
        aVar.h("rt", Boolean.valueOf(i().getRealTime()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.DOWN;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /* JADX INFO: renamed from: k */
    public boolean getThrowIfNotAcceptableStatus() {
        return false;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public boolean p() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(jq.l r7, kotlin.coroutines.Continuation<? super eq.Response> r8) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lq.C2919q.q(jq.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
