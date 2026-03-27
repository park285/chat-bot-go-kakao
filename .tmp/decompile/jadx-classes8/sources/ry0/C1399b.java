package ry0;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.b;
import kotlinx.coroutines.CoroutineExceptionHandler;
import ry0.A0;
import ry0.K;
import ry0.L;
import ry0.M;
import ry0.N;
import ry0.V0;
import ry0.d0;
import ry0.s0;

/* JADX INFO: renamed from: Yp.b, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a?\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00002\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001b\u0010\u0015\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"Lry0/K;", "e", "()Lry0/K;", "Lry0/L;", "name", "dispatcher", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext;", "", "", "exceptionHandler", "c", "(Lry0/L;Lry0/K;Lkotlin/jvm/functions/Function2;)Lkotlin/coroutines/CoroutineContext;", "", "a", "I", "POOL_SIZE", "Lry0/M;", "b", "Lkotlin/Lazy;", "()Lry0/M;", "sessionScope", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1399b {
    public static final int a = b.h(Runtime.getRuntime().availableProcessors(), 2);
    public static final Lazy b = LazyKt__LazyJVMKt.b(new Function0() { // from class: Yp.a
        public final Object invoke() {
            return C1399b.f();
        }
    });

    /* JADX INFO: renamed from: Yp.b$a */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Yp/b$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public final /* synthetic */ Function2 C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CoroutineExceptionHandler.a aVar, Function2 function2) {
            super(aVar);
            this.C = function2;
        }

        public void handleException(CoroutineContext context, Throwable exception) {
            Function2 function2 = this.C;
            if (function2 != null) {
                function2.invoke(context, exception);
            }
            L l = context.get(L.D);
            if (l != null) {
                l.F();
            }
            nx0.b.b(exception);
        }
    }

    public static final M b() {
        return (M) b.getValue();
    }

    public static final CoroutineContext c(L l, K k, Function2<? super CoroutineContext, ? super Throwable, Unit> function2) {
        Intrinsics.j(l, "name");
        Intrinsics.j(k, "dispatcher");
        return V0.b((A0) null, 1, (Object) null).plus(l).plus(k).plus(new a(CoroutineExceptionHandler.M0, function2));
    }

    public static /* synthetic */ CoroutineContext d(L l, K k, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            k = e();
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        return c(l, k, function2);
    }

    public static final K e() {
        int i = a;
        return s0.c(new ThreadPoolExecutor(i, i, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque()));
    }

    public static final M f() {
        return N.a(d(new L("LocoSession"), K.j0(d0.b(), 1, (String) null, 2, (Object) null), null, 4, null));
    }
}
