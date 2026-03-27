package gq;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;

/* JADX INFO: compiled from: NetworkConnectivityChecker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR*\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lgq/a;", "", "Lkotlin/Function0;", "", "networkConnectivityCheckUrl", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/time/Duration;", "networkConnectivityTimeout", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function1;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function0<String> networkConnectivityCheckUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function1<Continuation<? super Duration>, Object> networkConnectivityTimeout;

    /* JADX INFO: renamed from: gq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NetworkConnectivityChecker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.loco.net.connectivity.NetworkConnectivityChecker", f = "NetworkConnectivityChecker.kt", l = {20}, m = "check")
    public static final class C0359a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public C0359a(Continuation<? super C0359a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.a(this);
        }
    }

    public a(Function0<String> function0, Function1<? super Continuation<? super Duration>, ? extends Object> function1) {
        Intrinsics.j(function0, "networkConnectivityCheckUrl");
        Intrinsics.j(function1, "networkConnectivityTimeout");
        this.networkConnectivityCheckUrl = function0;
        this.networkConnectivityTimeout = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof gq.a.C0359a
            if (r0 == 0) goto L13
            r0 = r8
            gq.a$a r0 = (gq.a.C0359a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            gq.a$a r0 = new gq.a$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.C
            java.net.HttpURLConnection r7 = (java.net.HttpURLConnection) r7
            kotlin.ResultKt.b(r8)     // Catch: java.lang.Exception -> La0
            goto L7d
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.b(r8)
            kotlin.jvm.functions.Function0<java.lang.String> r8 = r7.networkConnectivityCheckUrl
            java.lang.Object r8 = r8.invoke()
            r2 = r8
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = kotlin.text.StringsKt__StringsKt.z0(r2)
            r5 = 0
            if (r2 != 0) goto L4a
            goto L4b
        L4a:
            r8 = r5
        L4b:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 != 0) goto L50
            return r5
        L50:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Exception -> La0
            r2.<init>(r8)     // Catch: java.lang.Exception -> La0
            java.net.URLConnection r8 = r2.openConnection()     // Catch: java.lang.Exception -> La0
            boolean r2 = r8 instanceof java.net.HttpURLConnection     // Catch: java.lang.Exception -> La0
            if (r2 == 0) goto L60
            java.net.HttpURLConnection r8 = (java.net.HttpURLConnection) r8     // Catch: java.lang.Exception -> La0
            goto L61
        L60:
            r8 = r5
        L61:
            if (r8 != 0) goto L68
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r3)     // Catch: java.lang.Exception -> La0
            return r7
        L68:
            java.lang.String r2 = "HEAD"
            r8.setRequestMethod(r2)     // Catch: java.lang.Exception -> La0
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.time.Duration>, java.lang.Object> r7 = r7.networkConnectivityTimeout     // Catch: java.lang.Exception -> La0
            r0.C = r8     // Catch: java.lang.Exception -> La0
            r0.F = r4     // Catch: java.lang.Exception -> La0
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Exception -> La0
            if (r7 != r1) goto L7a
            return r1
        L7a:
            r6 = r8
            r8 = r7
            r7 = r6
        L7d:
            kotlin.time.Duration r8 = (kotlin.time.Duration) r8     // Catch: java.lang.Exception -> La0
            long r0 = r8.W()     // Catch: java.lang.Exception -> La0
            long r0 = kotlin.time.Duration.r(r0)     // Catch: java.lang.Exception -> La0
            int r8 = (int) r0     // Catch: java.lang.Exception -> La0
            r7.setConnectTimeout(r8)     // Catch: java.lang.Exception -> La0
            r7.setReadTimeout(r8)     // Catch: java.lang.Exception -> La0
            int r8 = r7.getResponseCode()     // Catch: java.lang.Exception -> La0
            r0 = 200(0xc8, float:2.8E-43)
            if (r8 != r0) goto L97
            goto L98
        L97:
            r4 = r3
        L98:
            r7.disconnect()     // Catch: java.lang.Exception -> La0
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r4)     // Catch: java.lang.Exception -> La0
            return r7
        La0:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.a.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
