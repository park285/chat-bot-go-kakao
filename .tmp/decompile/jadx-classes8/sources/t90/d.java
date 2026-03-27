package t90;

import android.net.Uri;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenAuthEntity;
import com.kakaopay.account.sdk.login.data.net.response.PayKakaoTokenAuthResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import retrofit2.w;
import ry0.n;
import ry0.p;
import w90.i;

/* JADX INFO: compiled from: PayKakaoAuthRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lt90/d;", "Lw90/i;", "Lq90/c;", "remote", "", "uri", "kakaoKey", "<init>", "(Lq90/c;Ljava/lang/String;Ljava/lang/String;)V", "responseType", "prompt", "state", "scope", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenAuthEntity;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "grantType", "code", "Lp90/k;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshToken", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq90/c;", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d implements i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q90.c remote;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String uri;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String kakaoKey;

    /* JADX INFO: compiled from: PayKakaoAuthRepositoryImpl.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"t90/d$a", "Lretrofit2/f;", "Ljava/lang/Void;", "Lretrofit2/d;", "call", "Lretrofit2/w;", "response", "", "onResponse", "(Lretrofit2/d;Lretrofit2/w;)V", "", "t", "onFailure", "(Lretrofit2/d;Ljava/lang/Throwable;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements retrofit2.f<Void> {
        public final /* synthetic */ n<PayKakaoTokenAuthEntity> C;
        public final /* synthetic */ String D;

        /* JADX WARN: Multi-variable type inference failed */
        public a(n<? super PayKakaoTokenAuthEntity> nVar, String str) {
            this.C = nVar;
            this.D = str;
        }

        public void onFailure(retrofit2.d<Void> call, Throwable t) {
            Intrinsics.j(call, "call");
            Intrinsics.j(t, "t");
            n<PayKakaoTokenAuthEntity> nVar = this.C;
            Result.Companion companion = Result.D;
            nVar.resumeWith(Result.b(ResultKt.a(t)));
        }

        public void onResponse(retrofit2.d<Void> call, w<Void> response) {
            Intrinsics.j(call, "call");
            Intrinsics.j(response, "response");
            if (response.b() != 302) {
                n<PayKakaoTokenAuthEntity> nVar = this.C;
                Result.Companion companion = Result.D;
                nVar.resumeWith(Result.b(ResultKt.a(new Exception("Not http status 302"))));
                return;
            }
            String strA = response.f().a("Location");
            if (strA == null || strA.length() == 0) {
                new PayKakaoTokenAuthResponse((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
            }
            Uri uri = Uri.parse(strA);
            Intrinsics.i(uri, "parse(...)");
            PayKakaoTokenAuthResponse payKakaoTokenAuthResponseA = r90.b.a(uri);
            n<PayKakaoTokenAuthEntity> nVar2 = this.C;
            String str = this.D;
            Result.Companion companion2 = Result.D;
            nVar2.resumeWith(Result.b(u90.d.b(payKakaoTokenAuthResponseA, str)));
        }
    }

    /* JADX INFO: compiled from: PayKakaoAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayKakaoAuthRepositoryImpl", f = "PayKakaoAuthRepositoryImpl.kt", l = {73}, m = "kakaoToken")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayKakaoAuthRepositoryImpl", f = "PayKakaoAuthRepositoryImpl.kt", l = {77}, m = "refreshKakaoToken")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.c(null, this);
        }
    }

    public d(q90.c cVar, String str, String str2) {
        Intrinsics.j(cVar, "remote");
        Intrinsics.j(str, "uri");
        Intrinsics.j(str2, "kakaoKey");
        this.remote = cVar;
        this.uri = str;
        this.kakaoKey = str2;
    }

    @Override // w90.i
    public Object a(String str, String str2, String str3, String str4, Continuation<? super PayKakaoTokenAuthEntity> continuation) {
        p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        this.remote.c(str, getKakaoKey(), getUri(), str2, str4, String.valueOf(System.currentTimeMillis())).j0(new a(pVar, str4));
        Object objT = pVar.t();
        if (objT == rx0.a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // w90.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super p90.PayKakaoAuthTokenEntity> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof t90.d.b
            if (r0 == 0) goto L14
            r0 = r10
            t90.d$b r0 = (t90.d.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            t90.d$b r0 = new t90.d$b
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r10)
            goto L47
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.b(r10)
            q90.c r1 = r7.remote
            java.lang.String r3 = r7.kakaoKey
            java.lang.String r4 = r7.uri
            r6.E = r2
            r2 = r8
            r5 = r9
            java.lang.Object r10 = r1.a(r2, r3, r4, r5, r6)
            if (r10 != r0) goto L47
            return r0
        L47:
            com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse r10 = (com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse) r10
            p90.k r7 = u90.d.c(r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.d.b(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // w90.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r9, kotlin.coroutines.Continuation<? super p90.PayKakaoAuthTokenEntity> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof t90.d.c
            if (r0 == 0) goto L14
            r0 = r10
            t90.d$c r0 = (t90.d.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.E = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            t90.d$c r0 = new t90.d$c
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r5.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r5.E
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.b(r10)
            goto L47
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.b(r10)
            q90.c r1 = r8.remote
            java.lang.String r3 = r8.kakaoKey
            r5.E = r2
            r2 = 0
            r6 = 1
            r7 = 0
            r4 = r9
            java.lang.Object r10 = q90.c.a.a(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L47
            return r0
        L47:
            com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse r10 = (com.kakaopay.account.sdk.login.data.net.response.PayKakaoAuthCodeTokenResponse) r10
            p90.k r8 = u90.d.c(r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.d.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getKakaoKey() {
        return this.kakaoKey;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getUri() {
        return this.uri;
    }
}
