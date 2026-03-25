package com.kakaopay.account.sdk.client;

import El0.d;
import El0.f;
import com.kakaopay.account.sdk.client.a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PayOAuth.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\rR\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u0019\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010<\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R\u0011\u0010>\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b=\u00105R\u0011\u0010@\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b?\u00105¨\u0006B"}, d2 = {"Lcom/kakaopay/account/sdk/client/a;", "", "<init>", "()V", "Li90/b;", "type", "", "A", "(Li90/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv90/c;", "component", "", "s", "(Lv90/c;)V", "talkKey", "appKey", "l", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "Lv90/c;", "k", "()Lv90/c;", "w", "Lcom/kakaopay/account/sdk/client/pay/a;", "b", "Lkotlin/Lazy;", "j", "()Lcom/kakaopay/account/sdk/client/pay/a;", "client", "Lh90/a;", "c", "o", "()Lh90/a;", "kakaoClient", "Ll90/a;", "d", "q", "()Ll90/a;", "userProvider", "Lm90/a;", "e", "r", "()Lm90/a;", "uuidProvider", "Le90/a;", "f", "getCookieClient", "()Le90/a;", "cookieClient", "", "g", "Z", "m", "()Z", "setForegroundChecked", "(Z)V", "foregroundChecked", "h", "u", "x", "isTalkPayFeatureFlagChecked", "p", "oAuthFeatureFlag", "n", "jsapiFeatureFlag", "i", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;
    public static final Lazy<a> k = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.b
        public final Object invoke() {
            return a.t();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public v90.c component;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy client = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.c
        public final Object invoke() {
            return a.h(this.C);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy kakaoClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.d
        public final Object invoke() {
            return a.v(this.C);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Lazy userProvider = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.e
        public final Object invoke() {
            return a.y(this.C);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy uuidProvider = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.f
        public final Object invoke() {
            return a.z(this.C);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Lazy cookieClient = LazyKt__LazyJVMKt.b(new Function0() { // from class: c90.g
        public final Object invoke() {
            return a.i(this.C);
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean foregroundChecked;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isTalkPayFeatureFlagChecked;

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: PayOAuth.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/kakaopay/account/sdk/client/a$a;", "", "<init>", "()V", "Lcom/kakaopay/account/sdk/client/a;", "instance$delegate", "Lkotlin/Lazy;", "a", "()Lcom/kakaopay/account/sdk/client/a;", "getInstance$annotations", "instance", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return (a) a.k.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PayOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.TALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: PayOAuth.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.PayOAuth", f = "PayOAuth.kt", l = {58}, m = "xAuthorize")
    public static final class c extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.A(null, this);
        }
    }

    public static final com.kakaopay.account.sdk.client.pay.a h(a aVar) {
        return aVar.k().d();
    }

    public static final e90.a i(a aVar) {
        return aVar.k().i();
    }

    public static final a t() {
        return new a();
    }

    public static final h90.a v(a aVar) {
        return aVar.k().e();
    }

    public static final l90.a y(a aVar) {
        return aVar.k().f();
    }

    public static final m90.a z(a aVar) {
        return aVar.k().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(i90.b r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.kakaopay.account.sdk.client.a.c
            if (r0 == 0) goto L13
            r0 = r6
            com.kakaopay.account.sdk.client.a$c r0 = (com.kakaopay.account.sdk.client.a.c) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.client.a$c r0 = new com.kakaopay.account.sdk.client.a$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.C
            com.kakaopay.account.sdk.client.a r4 = (com.kakaopay.account.sdk.client.a) r4
            kotlin.ResultKt.b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4b
        L2d:
            r5 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.b(r6)
            kotlin.Result$Companion r6 = kotlin.Result.D     // Catch: java.lang.Throwable -> L2d
            com.kakaopay.account.sdk.client.pay.a r6 = r4.j()     // Catch: java.lang.Throwable -> L2d
            r0.C = r4     // Catch: java.lang.Throwable -> L2d
            r0.F = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r6 = r6.g(r5, r0)     // Catch: java.lang.Throwable -> L2d
            if (r6 != r1) goto L4b
            return r1
        L4b:
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6     // Catch: java.lang.Throwable -> L2d
            com.kakaopay.account.sdk.login.data.model.PayTokenEntity r5 = r6.getAccessToken()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = r5.getToken()     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r5 = kotlin.Result.b(r5)     // Catch: java.lang.Throwable -> L2d
            goto L64
        L5a:
            kotlin.Result$Companion r6 = kotlin.Result.D
            java.lang.Object r5 = kotlin.ResultKt.a(r5)
            java.lang.Object r5 = kotlin.Result.b(r5)
        L64:
            java.lang.Throwable r6 = kotlin.Result.e(r5)
            r0 = 0
            if (r6 != 0) goto L6c
            goto L71
        L6c:
            boolean r5 = r6 instanceof com.kakaopay.shared.error.exception.PayKickOutException
            if (r5 != 0) goto L9b
            r5 = r0
        L71:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L96
            m90.a r4 = r4.r()
            java.lang.String r4 = r4.b()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "PayAuth "
            r6.append(r0)
            r6.append(r5)
            java.lang.String r5 = "-"
            r6.append(r5)
            r6.append(r4)
            java.lang.String r0 = r6.toString()
        L96:
            if (r0 != 0) goto L9a
            java.lang.String r0 = ""
        L9a:
            return r0
        L9b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.a.A(i90.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final com.kakaopay.account.sdk.client.pay.a j() {
        return (com.kakaopay.account.sdk.client.pay.a) this.client.getValue();
    }

    public final v90.c k() {
        v90.c cVar = this.component;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("component");
        return null;
    }

    public final String l(String talkKey, String appKey) {
        int i = b.a[d.a.f().ordinal()];
        return i != 1 ? i != 2 ? "" : appKey : talkKey;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getForegroundChecked() {
        return this.foregroundChecked;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n() {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.a.n():boolean");
    }

    public final h90.a o() {
        return (h90.a) this.kakaoClient.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p() {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.a.p():boolean");
    }

    public final l90.a q() {
        return (l90.a) this.userProvider.getValue();
    }

    public final m90.a r() {
        return (m90.a) this.uuidProvider.getValue();
    }

    public final void s(v90.c component) {
        Intrinsics.j(component, "component");
        w(component);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsTalkPayFeatureFlagChecked() {
        return this.isTalkPayFeatureFlagChecked;
    }

    public final void w(v90.c cVar) {
        Intrinsics.j(cVar, "<set-?>");
        this.component = cVar;
    }

    public final void x(boolean z) {
        this.isTalkPayFeatureFlagChecked = z;
    }
}
