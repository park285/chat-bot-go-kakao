package com.kakao.talk.core.loco.protocol.job;

import com.kakao.talk.core.loco.protocol.job.e;
import eq.Request;
import java.util.Set;
import jq.LocoBody;
import jq.k;
import jq.l;
import jq.v;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MsgJob.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \"2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$B3\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0094@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010¨\u0006%"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/e;", "Lcom/kakao/talk/core/loco/protocol/job/LocoJob;", "Leq/n1;", "", "request", "Lqq/e;", "setting", "Lfq/g;", "client", "Lkotlin/Function1;", "Ljq/k;", "hookOnReq", "<init>", "(Leq/n1;Lqq/e;Lfq/g;Lkotlin/jvm/functions/Function1;)V", "", "o", "()Z", "Ljq/v;", "d", "()Ljq/v;", "Ljq/k$a;", "e", "(Ljq/k$a;)Ljq/k$a;", "Ljq/l;", "response", "q", "(Ljq/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "Ljq/v;", "collapsing", "Ljq/d;", "h", "()Ljq/d;", "method", "k", "throwIfNotAcceptableStatus", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends LocoJob<Request, Unit> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final v collapsing;

    /* JADX INFO: renamed from: com.kakao.talk.core.loco.protocol.job.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MsgJob.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/loco/protocol/job/e$a;", "", "<init>", "()V", "", "packetId", "Lkotlin/Function1;", "Ljq/k;", "hook", "c", "(ILkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final k d(int i, Function1 function1, k kVar) {
            Intrinsics.j(kVar, "req");
            k.a aVar = new k.a(kVar.getHeader().getMethod(), i, kVar.getHeader().getStatus());
            Set<String> setKeySet = kVar.getBody().getBson().keySet();
            Intrinsics.i(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                Intrinsics.g(str);
                LocoBody body = kVar.getBody();
                Object locoBody = null;
                if (Intrinsics.e(Reflection.c(Object.class), Reflection.c(LocoBody.class))) {
                    Object obj = body.getBson().get(str);
                    dA0.g gVar = obj instanceof dA0.g ? (dA0.g) obj : null;
                    if (gVar != null) {
                        locoBody = new LocoBody(gVar);
                    }
                } else {
                    Object obj2 = body.getBson().get(str);
                    if (obj2 != null) {
                        locoBody = obj2;
                    }
                }
                aVar.h(str, locoBody);
            }
            return (k) function1.invoke(aVar.d());
        }

        public final Function1<k, k> c(final int packetId, final Function1<? super k, k> hook) {
            return new Function1() { // from class: lq.a0
                public final Object invoke(Object obj) {
                    return e.Companion.d(packetId, hook, (jq.k) obj);
                }
            };
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Request request, qq.e eVar, Kz0.g gVar, Function1<? super k, k> function1) {
        super(request, eVar, gVar, INSTANCE.c(request.getPacketId(), function1), null, 16, null);
        Intrinsics.j(request, "request");
        Intrinsics.j(eVar, "setting");
        Intrinsics.j(gVar, "client");
        Intrinsics.j(function1, "hookOnReq");
        this.collapsing = !Intrinsics.e(request.getCorrelationKey(), gVar.o()) ? v.a.a : v.d.a;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /* JADX INFO: renamed from: d, reason: from getter */
    public v getCollapsing() {
        return this.collapsing;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public k.a e(k.a aVar) {
        Intrinsics.j(aVar, "<this>");
        aVar.h("notiRead", Boolean.valueOf(i().getNotiRead()));
        return aVar;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public jq.d h() {
        return jq.d.MSG;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    /* JADX INFO: renamed from: k */
    public boolean getThrowIfNotAcceptableStatus() {
        return false;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public boolean o() {
        return true;
    }

    @Override // com.kakao.talk.core.loco.protocol.job.LocoJob
    public Object q(l lVar, Continuation<? super Unit> continuation) {
        return Unit.a;
    }
}
