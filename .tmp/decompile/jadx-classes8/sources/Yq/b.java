package Yq;

import Yq.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000e\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b \u0010\u0016R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0016R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u00148F¢\u0006\u0006\u001a\u0004\b%\u0010\u0016R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b'\u0010\u0012R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b)\u0010\u0012R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u00148F¢\u0006\u0006\u001a\u0004\b,\u0010\u0016R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b.\u0010\u0012R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148F¢\u0006\u0006\u001a\u0004\b0\u0010\u0016R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148F¢\u0006\u0006\u001a\u0004\b2\u0010\u0016R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\t0\u00148F¢\u0006\u0006\u001a\u0004\b4\u0010\u0016R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020+0\u00148F¢\u0006\u0006\u001a\u0004\b6\u0010\u0016R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020+0\u00148F¢\u0006\u0006\u001a\u0004\b8\u0010\u0016¨\u0006:"}, d2 = {"LYq/b;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "", "phoneNumber", "", "t", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoneNumbers", "", "a", "Lc3/h;", "LZ40/b;", "f", "()LZ40/b;", "oldIdentifiedPhoneNumber", "LZ40/a;", "k", "()LZ40/a;", "requestedPhoneNumbers", "s", "isPasscodeTimeOut", "i", "rawAuthenticationStatus", "j", "rawAuthenticationViewData", "e", "needToReauthenticate", "q", "isEnterReAuthentication", "r", "isExceedRequestSMS", "", "c", "authRequestRetryTime", "l", "signupSession", "b", "authMethod", "", "g", "passcodeTimeoutAt", "m", "smsRequestToken", "d", "invalidateAuthMessage", "h", "pnChangedAuthMessage", "p", "isAuthenticationAtInstall", "o", "tryRestorationUserId", "n", "tryRestorationAccountId", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: compiled from: Authentication.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.Authentication", f = "Authentication.kt", l = {55, 56}, m = "addRequestedPhoneNumbers")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return b.this.a(null, this);
        }
    }

    /* JADX INFO: renamed from: Yq.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Authentication.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.Authentication", f = "Authentication.kt", l = {45}, m = "isRequestedPhoneNumbers")
    public static final class C0198b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public C0198b(Continuation<? super C0198b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.t(null, this);
        }
    }

    public b(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
    
        if (r5.set(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Yq.b.a
            if (r0 == 0) goto L13
            r0 = r7
            Yq.b$a r0 = (Yq.b.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Yq.b$a r0 = new Yq.b$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r7)
            goto L81
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.D
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r0.C
            Yq.b r5 = (Yq.b) r5
            kotlin.ResultKt.b(r7)
            goto L59
        L41:
            kotlin.ResultKt.b(r7)
            Z40.a r7 = r5.k()
            uy0.g r7 = r7.invoke()
            r0.C = r5
            r0.D = r6
            r0.G = r4
            java.lang.Object r7 = uy0.i.G(r7, r0)
            if (r7 != r1) goto L59
            goto L80
        L59:
            java.lang.String r7 = (java.lang.String) r7
            Z40.a r5 = r5.k()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            r2.append(r6)
            java.lang.String r6 = ","
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r7 = 0
            r0.C = r7
            r0.D = r7
            r0.G = r3
            java.lang.Object r5 = r5.set(r6, r0)
            if (r5 != r1) goto L81
        L80:
            return r1
        L81:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.b.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Z40.b<String> b() {
        return Z40.d.m(this.dataStore, j.a.a.e());
    }

    public final Z40.a<Integer> c() {
        return Z40.d.h(this.dataStore, j.a.a.f(), 0);
    }

    public final Z40.a<String> d() {
        return Z40.d.l(this.dataStore, j.a.a.B(), "");
    }

    public final Z40.a<Boolean> e() {
        return Z40.d.a(this.dataStore, j.a.a.O(), false);
    }

    public final Z40.b<String> f() {
        return Z40.d.m(this.dataStore, j.a.a.R());
    }

    public final Z40.a<Long> g() {
        return Z40.d.j(this.dataStore, j.a.a.W(), 0L);
    }

    public final Z40.a<String> h() {
        return Z40.d.l(this.dataStore, j.a.a.b0(), "");
    }

    public final Z40.b<String> i() {
        return Z40.c.a(this.dataStore, j.a.a.h());
    }

    public final Z40.b<String> j() {
        return Z40.c.a(this.dataStore, j.a.a.i());
    }

    public final Z40.a<String> k() {
        return Z40.d.l(this.dataStore, j.a.a.f0(), "");
    }

    public final Z40.b<String> l() {
        return Z40.c.a(this.dataStore, j.a.a.m0());
    }

    public final Z40.b<String> m() {
        return Z40.c.a(this.dataStore, j.a.a.p0());
    }

    public final Z40.a<Long> n() {
        return Z40.d.j(this.dataStore, j.a.a.r0(), 0L);
    }

    public final Z40.a<Long> o() {
        return Z40.d.j(this.dataStore, j.a.a.s0(), 0L);
    }

    public final Z40.a<Boolean> p() {
        return Z40.d.a(this.dataStore, j.a.a.g(), true);
    }

    public final Z40.a<Boolean> q() {
        return Z40.d.a(this.dataStore, j.a.a.s(), false);
    }

    public final Z40.a<Boolean> r() {
        return Z40.d.a(this.dataStore, j.a.a.t(), false);
    }

    public final Z40.a<Boolean> s() {
        return Z40.d.a(this.dataStore, j.a.a.V(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Yq.b.C0198b
            if (r0 == 0) goto L13
            r0 = r7
            Yq.b$b r0 = (Yq.b.C0198b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Yq.b$b r0 = new Yq.b$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.C
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.b(r7)
            goto L56
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.b(r7)
            if (r6 == 0) goto L6a
            boolean r7 = kotlin.text.StringsKt__StringsKt.z0(r6)
            if (r7 == 0) goto L43
            goto L6a
        L43:
            Z40.a r5 = r5.k()
            uy0.g r5 = r5.invoke()
            r0.C = r6
            r0.F = r3
            java.lang.Object r7 = uy0.i.G(r5, r0)
            if (r7 != r1) goto L56
            return r1
        L56:
            java.lang.String r7 = (java.lang.String) r7
            boolean r5 = kotlin.text.StringsKt__StringsKt.z0(r7)
            if (r5 == 0) goto L5f
            goto L65
        L5f:
            r5 = 2
            r0 = 0
            boolean r4 = kotlin.text.StringsKt__StringsKt.f0(r7, r6, r4, r5, r0)
        L65:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r5
        L6a:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.b.t(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
