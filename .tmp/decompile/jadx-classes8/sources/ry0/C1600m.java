package ry0;

import Xq.y2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import rx0.a;
import ry0.InterfaceC1595h;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: aq.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Laq/j;", "a", "Lkotlin/Lazy;", "c", "()Laq/j;", "locoInspection", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1600m {
    public static final Lazy a = LazyKt__LazyJVMKt.b(new Function0() { // from class: aq.k
        public final Object invoke() {
            return C1600m.d();
        }
    });

    /* JADX INFO: renamed from: aq.m$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: LocoInspection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.loco.inspection.LocoInspectionKt$locoInspection$2$1$1", f = "LocoInspection.kt", l = {18}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Boolean>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = y2.C.L().m().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super Boolean> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final C1597j c() {
        return (C1597j) a.getValue();
    }

    public static final C1597j d() {
        return new C1597j(new C1593f(new Function0() { // from class: aq.l
            public final Object invoke() {
                return C1600m.e();
            }
        }), new C1588a());
    }

    public static final InterfaceC1595h.b e() {
        return ((Boolean) i.f((CoroutineContext) null, new M(null), 1, (Object) null)).booleanValue() ? InterfaceC1595h.b.ALL : InterfaceC1595h.b.BOARDING;
    }
}
