package com.kakao.talk.drawer.expiring;

import android.content.Context;
import com.kakao.talk.drawer.expiring.b;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import ry0.A0;
import ry0.C3127g;
import ry0.L;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: compiled from: ExpiringMediaLauncher.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/talk/drawer/expiring/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "f", "(Landroid/content/Context;)V", "d", "LrA/g;", "b", "Lkotlin/Lazy;", "e", "()LrA/g;", "configRepository", "Lry0/A0;", "c", "Lry0/A0;", "job", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static A0 job;
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy configRepository = LazyKt__LazyJVMKt.b(new Function0() { // from class: Vt.e
        public final Object invoke() {
            return b.c();
        }
    });
    public static final int d = 8;

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExpiringMediaLauncher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaLauncher$launch$2", f = "ExpiringMediaLauncher.kt", l = {49, 55, 86, 63}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C0313b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public /* synthetic */ Object F;
        public final /* synthetic */ Context G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0313b(Context context, Continuation<? super C0313b> continuation) {
            super(2, continuation);
            this.G = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0313b c0313b = new C0313b(this.G, continuation);
            c0313b.F = obj;
            return c0313b;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x011a A[PHI: r1 r5
          0x011a: PHI (r1v7 V5.O) = (r1v4 V5.O), (r1v9 V5.O) binds: [B:36:0x00e9, B:46:0x0118] A[DONT_GENERATE, DONT_INLINE]
          0x011a: PHI (r5v4 ry0.M) = (r5v2 ry0.M), (r5v5 ry0.M) binds: [B:36:0x00e9, B:46:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x013a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
            /*
                Method dump skipped, instruction units count: 329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.b.C0313b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final C3127g c() {
        return new C3127g(null, 1, null);
    }

    public final void d() {
        A0 a0 = job;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        job = null;
    }

    public final C3127g e() {
        return (C3127g) configRepository.getValue();
    }

    public final void f(Context context) {
        Intrinsics.j(context, "context");
        A0 a0 = job;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
        job = i.d(N.a(d0.b().plus(new L("ExpiringMediaLauncher")).plus(new a(CoroutineExceptionHandler.M0))), (CoroutineContext) null, (O) null, new C0313b(context, null), 3, (Object) null);
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kakao/talk/drawer/expiring/b$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.a aVar) {
            super(aVar);
        }

        public void handleException(CoroutineContext context, Throwable exception) {
        }
    }
}
