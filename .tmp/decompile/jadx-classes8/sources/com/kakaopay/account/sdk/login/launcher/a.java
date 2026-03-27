package com.kakaopay.account.sdk.login.launcher;

import Cy0.g;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.x;

/* JADX INFO: compiled from: PayKakaoTermsLauncher.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0003R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/kakaopay/account/sdk/login/launcher/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "scope", "a", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "result", "", "b", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "d", "LCy0/a;", "LCy0/a;", "mutex", "", "Lry0/x;", "Ljava/util/List;", "waitingRequests", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isRunning", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Cy0.a mutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final List<x<String>> waitingRequests = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static AtomicBoolean isRunning = new AtomicBoolean(false);
    public static final int e = 8;

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.login.launcher.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayKakaoTermsLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.launcher.PayKakaoTermsLauncher", f = "PayKakaoTermsLauncher.kt", l = {70, 31}, m = "launchForKakaoTerms")
    public static final class C0348a extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public /* synthetic */ Object G;
        public int I;

        public C0348a(Continuation<? super C0348a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.G = obj;
            this.I |= Integer.MIN_VALUE;
            return a.this.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoTermsLauncher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.launcher.PayKakaoTermsLauncher", f = "PayKakaoTermsLauncher.kt", l = {70}, m = "onAuthCodeResult")
    public static final class b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return a.this.b(null, this);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:(1:(2:12|13)(2:14|15))(1:16))(3:17|(1:20)|37)|41|21|(1:23)|26|29|(1:31)|35|(1:37)(1:38)) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r7, java.lang.String r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.kakaopay.account.sdk.login.launcher.a.C0348a
            if (r0 == 0) goto L13
            r0 = r9
            com.kakaopay.account.sdk.login.launcher.a$a r0 = (com.kakaopay.account.sdk.login.launcher.a.C0348a) r0
            int r1 = r0.I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.I = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.login.launcher.a$a r0 = new com.kakaopay.account.sdk.login.launcher.a$a
            r0.<init>(r9)
        L18:
            java.lang.Object r6 = r0.G
            java.lang.Object r9 = rx0.a.f()
            int r1 = r0.I
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L4c
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.b(r6)
            return r6
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            java.lang.Object r7 = r0.F
            Cy0.a r7 = (Cy0.a) r7
            java.lang.Object r8 = r0.E
            ry0.x r8 = (ry0.x) r8
            java.lang.Object r1 = r0.D
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r0.C
            android.content.Context r3 = (android.content.Context) r3
            kotlin.ResultKt.b(r6)
            r6 = r1
            r1 = r7
            r7 = r3
            goto L69
        L4c:
            kotlin.ResultKt.b(r6)
            ry0.x r6 = ry0.z.b(r4, r3, r4)
            Cy0.a r1 = com.kakaopay.account.sdk.login.launcher.a.mutex
            r0.C = r7
            r0.D = r8
            r0.E = r6
            r0.F = r1
            r0.I = r3
            java.lang.Object r3 = r1.j(r4, r0)
            if (r3 != r9) goto L66
            goto Lb5
        L66:
            r5 = r8
            r8 = r6
            r6 = r5
        L69:
            kotlin.Result$Companion r3 = kotlin.Result.D     // Catch: java.lang.Throwable -> L7e
            java.util.List<ry0.x<java.lang.String>> r3 = com.kakaopay.account.sdk.login.launcher.a.waitingRequests     // Catch: java.lang.Throwable -> L7e
            r3.add(r8)     // Catch: java.lang.Throwable -> L7e
            java.util.concurrent.atomic.AtomicBoolean r3 = com.kakaopay.account.sdk.login.launcher.a.isRunning     // Catch: java.lang.Throwable -> L7e
            boolean r3 = r3.get()     // Catch: java.lang.Throwable -> L7e
            if (r3 != 0) goto L80
            com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity$a r3 = com.kakaopay.account.sdk.login.launcher.PayAccountBridgeActivity.INSTANCE     // Catch: java.lang.Throwable -> L7e
            r3.a(r7, r6)     // Catch: java.lang.Throwable -> L7e
            goto L80
        L7e:
            r6 = move-exception
            goto L87
        L80:
            kotlin.Unit r6 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r6 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> L7e
            goto L91
        L87:
            kotlin.Result$Companion r7 = kotlin.Result.D     // Catch: java.lang.Throwable -> La0
            java.lang.Object r6 = kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> La0
            java.lang.Object r6 = kotlin.Result.b(r6)     // Catch: java.lang.Throwable -> La0
        L91:
            java.lang.Throwable r6 = kotlin.Result.e(r6)     // Catch: java.lang.Throwable -> La0
            if (r6 == 0) goto La2
            java.util.List<ry0.x<java.lang.String>> r7 = com.kakaopay.account.sdk.login.launcher.a.waitingRequests     // Catch: java.lang.Throwable -> La0
            r7.clear()     // Catch: java.lang.Throwable -> La0
            r8.a(r6)     // Catch: java.lang.Throwable -> La0
            goto La2
        La0:
            r6 = move-exception
            goto Lb7
        La2:
            r1.k(r4)
            r0.C = r4
            r0.D = r4
            r0.E = r4
            r0.F = r4
            r0.I = r2
            java.lang.Object r6 = r8.d(r0)
            if (r6 != r9) goto Lb6
        Lb5:
            return r9
        Lb6:
            return r6
        Lb7:
            r1.k(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.login.launcher.a.a(android.content.Context, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.kakaopay.account.sdk.login.launcher.a.b
            if (r0 == 0) goto L13
            r0 = r6
            com.kakaopay.account.sdk.login.launcher.a$b r0 = (com.kakaopay.account.sdk.login.launcher.a.b) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.login.launcher.a$b r0 = new com.kakaopay.account.sdk.login.launcher.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.E
            java.lang.Object r6 = rx0.a.f()
            int r1 = r0.G
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L38
            if (r1 != r2) goto L30
            java.lang.Object r5 = r0.D
            Cy0.a r5 = (Cy0.a) r5
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r4)
            goto L4c
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            kotlin.ResultKt.b(r4)
            Cy0.a r4 = com.kakaopay.account.sdk.login.launcher.a.mutex
            r0.C = r5
            r0.D = r4
            r0.G = r2
            java.lang.Object r0 = r4.j(r3, r0)
            if (r0 != r6) goto L4a
            return r6
        L4a:
            r6 = r5
            r5 = r4
        L4c:
            java.util.List<ry0.x<java.lang.String>> r4 = com.kakaopay.account.sdk.login.launcher.a.waitingRequests     // Catch: java.lang.Throwable -> L7d
            r0 = r4
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L7d
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)     // Catch: java.lang.Throwable -> L7d
            r4.clear()     // Catch: java.lang.Throwable -> L7d
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Throwable -> L7d
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L7d
        L5e:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L83
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L7d
            ry0.x r0 = (ry0.x) r0     // Catch: java.lang.Throwable -> L7d
            boolean r1 = r0.isCancelled()     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L5e
            java.lang.Throwable r1 = kotlin.Result.e(r6)     // Catch: java.lang.Throwable -> L7d
            if (r1 != 0) goto L7f
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L7d
            r0.A(r1)     // Catch: java.lang.Throwable -> L7d
            goto L5e
        L7d:
            r4 = move-exception
            goto L8f
        L7f:
            r0.a(r1)     // Catch: java.lang.Throwable -> L7d
            goto L5e
        L83:
            java.util.concurrent.atomic.AtomicBoolean r4 = com.kakaopay.account.sdk.login.launcher.a.isRunning     // Catch: java.lang.Throwable -> L7d
            r6 = 0
            r4.set(r6)     // Catch: java.lang.Throwable -> L7d
            kotlin.Unit r4 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L7d
            r5.k(r3)
            return r4
        L8f:
            r5.k(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.login.launcher.a.b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c() {
        isRunning.set(true);
    }

    public final void d() {
        isRunning.set(false);
    }
}
