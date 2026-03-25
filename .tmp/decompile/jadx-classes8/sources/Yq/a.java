package Yq;

import Yq.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Account.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b:\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0013R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00108F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0013R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\n0\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020!0\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0013R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020!0\u00108F¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b*\u0010\u0019R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b0\u0010\u0019R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b2\u0010\u0013R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178F¢\u0006\u0006\u001a\u0004\b4\u0010\u0019R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178F¢\u0006\u0006\u001a\u0004\b6\u0010\u0019R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b8\u0010\u0019R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b:\u0010\u0013R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020!0\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0019R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0019R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00110\u00178F¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\bA\u0010\u0013R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\bC\u0010\u0013R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020!0\u00108F¢\u0006\u0006\u001a\u0004\bE\u0010\u0013R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bG\u0010\u0013R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\bI\u0010\u0013R\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bK\u0010\u0013R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\bM\u0010\u0013R\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\bO\u0010\u0013R\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0013R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\bS\u0010\u0019R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\bU\u0010\u0019R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\n0\u00178F¢\u0006\u0006\u001a\u0004\bW\u0010\u0019R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\u00108F¢\u0006\u0006\u001a\u0004\bY\u0010\u0013¨\u0006["}, d2 = {"LYq/a;", "", "Lc3/h;", "Lh3/f;", "dataStore", "<init>", "(Lc3/h;)V", "", "E", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "newEncryptedAuthToken", "K", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lc3/h;", "LZ40/a;", "", "m", "()LZ40/a;", "kakaoAccountAlertType", "l", "kakaoAccountAlertLocation", "LZ40/b;", "c", "()LZ40/b;", "contactCountry", "d", "customCountry", "B", "signupKaccountUrl", "A", "signupKaccountInduceInterval", "", "C", "signupShownTimeStamp", "v", "pch", "w", "pchLongType", "u", "oldUserId", "D", "uuid", "j", "identifiedPhoneNumber", "z", "rawPhoneNumber", "g", "formattedPstnPhoneNumber", "x", "phoneNumberStatus", "o", "kakaoAccountStatus", "p", "kakaoAccountStatusForSetting", "n", "kakaoAccountEmail", "G", "isKakaoAccountVerified", "b", "accountId", "accountDisplayId", "y", "rawDirtiedPhoneNumberFlag", "H", "isMemorialUser", "s", "noAuthNumberAtUsims", "q", "lastCheckedTimeStamp", "k", "kakaoAccountAccessToken", "F", "isAgreeAdidTerms", "h", "googleAdidPair", "I", "isSeenAccountNotice", "J", "isSeenNewAccountNotice", "r", "mccmnc", "e", "encryptedAuthToken", "f", "encryptedAuthTokenV2", "t", "oldEncryptedAuthToken", "i", "hashedRefreshToken", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final c3.h<h3.f> dataStore;

    /* JADX INFO: renamed from: Yq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Account.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.Account", f = "Account.kt", l = {133}, m = "hasUUID")
    public static final class C0197a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0197a(Continuation<? super C0197a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return a.this.E(this);
        }
    }

    /* JADX INFO: compiled from: Account.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.preferences.user.Account", f = "Account.kt", l = {377, 378}, m = "setEncryptedTokens")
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
            return a.this.K(null, this);
        }
    }

    public a(c3.h<h3.f> hVar) {
        Intrinsics.j(hVar, "dataStore");
        this.dataStore = hVar;
    }

    public final Z40.a<Integer> A() {
        return Z40.d.h(this.dataStore, j.a.a.k0(), Integer.MAX_VALUE);
    }

    public final Z40.a<String> B() {
        return Z40.d.l(this.dataStore, j.a.a.l0(), "");
    }

    public final Z40.a<Long> C() {
        return Z40.d.j(this.dataStore, j.a.a.n0(), 0L);
    }

    public final Z40.b<String> D() {
        return Z40.d.m(this.dataStore, j.a.a.v0());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object E(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof Yq.a.C0197a
            if (r0 == 0) goto L13
            r0 = r5
            Yq.a$a r0 = (Yq.a.C0197a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            Yq.a$a r0 = new Yq.a$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L45
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            Z40.b r4 = r4.D()
            uy0.g r4 = r4.invoke()
            r0.E = r3
            java.lang.Object r5 = uy0.i.G(r4, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r5 == 0) goto L52
            boolean r4 = kotlin.text.StringsKt__StringsKt.z0(r5)
            if (r4 == 0) goto L50
            goto L52
        L50:
            r4 = 0
            goto L53
        L52:
            r4 = r3
        L53:
            r4 = r4 ^ r3
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.a.E(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Z40.a<Boolean> F() {
        return Z40.d.a(this.dataStore, j.a.a.c(), true);
    }

    public final Z40.a<Boolean> G() {
        return Z40.d.a(this.dataStore, j.a.a.I(), false);
    }

    public final Z40.a<Boolean> H() {
        return Z40.d.a(this.dataStore, j.a.a.M(), false);
    }

    public final Z40.a<Boolean> I() {
        return Z40.d.a(this.dataStore, j.a.a.h0(), false);
    }

    public final Z40.a<Boolean> J() {
        return Z40.d.a(this.dataStore, j.a.a.i0(), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r5.set(r6, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof Yq.a.b
            if (r0 == 0) goto L13
            r0 = r7
            Yq.a$b r0 = (Yq.a.b) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Yq.a$b r0 = new Yq.a$b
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
            goto L67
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
            Yq.a r5 = (Yq.a) r5
            kotlin.ResultKt.b(r7)
            goto L55
        L41:
            kotlin.ResultKt.b(r7)
            Z40.b r7 = r5.e()
            r0.C = r5
            r0.D = r6
            r0.G = r4
            java.lang.Object r7 = r7.set(r6, r0)
            if (r7 != r1) goto L55
            goto L66
        L55:
            Z40.b r5 = r5.t()
            r7 = 0
            r0.C = r7
            r0.D = r7
            r0.G = r3
            java.lang.Object r5 = r5.set(r6, r0)
            if (r5 != r1) goto L67
        L66:
            return r1
        L67:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Yq.a.K(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Z40.b<String> a() {
        return Z40.c.a(this.dataStore, j.a.a.a());
    }

    public final Z40.b<Long> b() {
        return Z40.d.k(this.dataStore, j.a.a.b());
    }

    public final Z40.b<String> c() {
        return Z40.c.a(this.dataStore, j.a.a.m());
    }

    public final Z40.a<String> d() {
        return Z40.d.l(this.dataStore, j.a.a.n(), "");
    }

    public final Z40.b<String> e() {
        return Z40.c.a(this.dataStore, j.a.a.q());
    }

    public final Z40.b<String> f() {
        return Z40.c.a(this.dataStore, j.a.a.r());
    }

    public final Z40.b<String> g() {
        return Z40.c.a(this.dataStore, j.a.a.u());
    }

    public final Z40.a<String> h() {
        return Z40.d.l(this.dataStore, j.a.a.x(), "");
    }

    public final Z40.a<String> i() {
        return Z40.d.l(this.dataStore, j.a.a.z(), "");
    }

    public final Z40.b<String> j() {
        return Z40.c.a(this.dataStore, j.a.a.A());
    }

    public final Z40.a<String> k() {
        return Z40.d.l(this.dataStore, j.a.a.E(), "");
    }

    public final Z40.a<String> l() {
        return Z40.d.l(this.dataStore, j.a.a.C(), "");
    }

    public final Z40.a<Integer> m() {
        return Z40.d.h(this.dataStore, j.a.a.D(), 0);
    }

    public final Z40.b<String> n() {
        return Z40.c.a(this.dataStore, j.a.a.F());
    }

    public final Z40.b<Integer> o() {
        return Z40.d.i(this.dataStore, j.a.a.G());
    }

    public final Z40.b<Integer> p() {
        return Z40.d.i(this.dataStore, j.a.a.H());
    }

    public final Z40.a<Long> q() {
        return Z40.d.j(this.dataStore, j.a.a.J(), 0L);
    }

    public final Z40.a<String> r() {
        return Z40.d.l(this.dataStore, j.a.a.K(), "");
    }

    public final Z40.a<Boolean> s() {
        return Z40.d.a(this.dataStore, j.a.a.o0(), false);
    }

    public final Z40.b<String> t() {
        return Z40.c.a(this.dataStore, j.a.a.Q());
    }

    public final Z40.a<Long> u() {
        return Z40.d.j(this.dataStore, j.a.a.S(), 0L);
    }

    public final Z40.b<String> v() {
        return Z40.c.a(this.dataStore, j.a.a.X());
    }

    public final Z40.a<Long> w() {
        return Z40.d.j(this.dataStore, j.a.a.Y(), 0L);
    }

    public final Z40.a<Integer> x() {
        return Z40.d.h(this.dataStore, j.a.a.Z(), 99);
    }

    public final Z40.b<Integer> y() {
        return Z40.d.i(this.dataStore, j.a.a.p());
    }

    public final Z40.b<String> z() {
        return Z40.c.a(this.dataStore, j.a.a.e0());
    }
}
