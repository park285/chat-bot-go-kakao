package y90;

import android.content.Context;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.model.Prompt;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.n;
import ry0.p;
import w90.k;

/* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J8\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u001d\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u0013*\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R.\u0010=\u001a\u0004\u0018\u00010\u00132\b\u00109\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b4\u0010<\"\u0004\b2\u0010*¨\u0006>"}, d2 = {"Ly90/b;", "Ly90/a;", "Lw90/b;", "getKakaoAuthCode", "Lw90/f;", "getKakaoToken", "Lw90/k;", "getRefreshKakaoToken", "Lw90/d;", "getKakaoScopes", "Ls90/b;", "preference", "<init>", "(Lw90/b;Lw90/f;Lw90/k;Lw90/d;Ls90/b;)V", "Landroid/content/Context;", "context", "", "", "serviceTerms", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "l", "(Landroid/content/Context;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "n", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authCode", "scope", "prompt", "m", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "o", "()Z", "Lkotlin/Result;", "q", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kakaoTokenEntity", "", "k", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;)V", "j", "()V", "Lcom/kakao/sdk/auth/model/OAuthToken;", "d", "(Lcom/kakao/sdk/auth/model/OAuthToken;)Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "Lw90/b;", "b", "Lw90/f;", "c", "Lw90/k;", "Lw90/d;", "e", "Ls90/b;", "value", "f", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "()Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "kakaoToken", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b implements y90.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final w90.b getKakaoAuthCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final w90.f getKakaoToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final k getRefreshKakaoToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final w90.d getKakaoScopes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final s90.b preference;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public PayKakaoTokenEntity kakaoToken;

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[El0.f.values().length];
            try {
                iArr[El0.f.TALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[El0.f.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[El0.f.BIZ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[El0.f.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: y90.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.kakaotoken.PayKakaoTokenManagerImpl", f = "PayKakaoTokenManagerImpl.kt", l = {226}, m = "getKakaoAuthCode-0E7RQCE")
    public static final class C0512b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0512b(Continuation<? super C0512b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objQ = b.this.q(null, null, this);
            return objQ == rx0.a.f() ? objQ : Result.a(objQ);
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function2<OAuthToken, Throwable, Unit> {
        public final /* synthetic */ AtomicBoolean C;
        public final /* synthetic */ b D;
        public final /* synthetic */ n<PayKakaoTokenEntity> E;

        /* JADX WARN: Multi-variable type inference failed */
        public c(AtomicBoolean atomicBoolean, b bVar, n<? super PayKakaoTokenEntity> nVar) {
            this.C = atomicBoolean;
            this.D = bVar;
            this.E = nVar;
        }

        public final void a(OAuthToken oAuthToken, Throwable th) {
            if (oAuthToken == null) {
                if (th != null) {
                    n<PayKakaoTokenEntity> nVar = this.E;
                    Result.Companion companion = Result.D;
                    nVar.resumeWith(Result.b(ResultKt.a(th)));
                    return;
                }
                return;
            }
            if (this.C.getAndSet(true)) {
                return;
            }
            PayKakaoTokenEntity payKakaoTokenEntityD = this.D.d(oAuthToken);
            b bVar = this.D;
            n<PayKakaoTokenEntity> nVar2 = this.E;
            bVar.b(payKakaoTokenEntityD);
            nVar2.resumeWith(Result.b(payKakaoTokenEntityD));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((OAuthToken) obj, (Throwable) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.kakaotoken.PayKakaoTokenManagerImpl", f = "PayKakaoTokenManagerImpl.kt", l = {91, 89}, m = "loginWithKakaoRestApi")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public /* synthetic */ Object F;
        public int H;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return b.this.m(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements Function2<OAuthToken, Throwable, Unit> {
        public final /* synthetic */ AtomicBoolean C;
        public final /* synthetic */ b D;
        public final /* synthetic */ n<PayKakaoTokenEntity> E;

        /* JADX WARN: Multi-variable type inference failed */
        public e(AtomicBoolean atomicBoolean, b bVar, n<? super PayKakaoTokenEntity> nVar) {
            this.C = atomicBoolean;
            this.D = bVar;
            this.E = nVar;
        }

        public final void a(OAuthToken oAuthToken, Throwable th) {
            if (oAuthToken == null) {
                if (th != null) {
                    n<PayKakaoTokenEntity> nVar = this.E;
                    Result.Companion companion = Result.D;
                    nVar.resumeWith(Result.b(ResultKt.a(th)));
                    return;
                }
                return;
            }
            if (this.C.getAndSet(true)) {
                return;
            }
            PayKakaoTokenEntity payKakaoTokenEntityD = this.D.d(oAuthToken);
            b bVar = this.D;
            n<PayKakaoTokenEntity> nVar2 = this.E;
            bVar.b(payKakaoTokenEntityD);
            nVar2.resumeWith(Result.b(payKakaoTokenEntityD));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((OAuthToken) obj, (Throwable) obj2);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.kakaotoken.PayKakaoTokenManagerImpl", f = "PayKakaoTokenManagerImpl.kt", l = {127, 145, 259}, m = "refreshToken")
    public static final class f extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.p(this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements Function2<OAuthToken, Throwable, Unit> {
        public final /* synthetic */ n<PayKakaoTokenEntity> D;

        /* JADX WARN: Multi-variable type inference failed */
        public g(n<? super PayKakaoTokenEntity> nVar) {
            this.D = nVar;
        }

        public final void a(OAuthToken oAuthToken, Throwable th) {
            if (oAuthToken != null) {
                PayKakaoTokenEntity payKakaoTokenEntityD = b.this.d(oAuthToken);
                b bVar = b.this;
                n<PayKakaoTokenEntity> nVar = this.D;
                bVar.b(payKakaoTokenEntityD);
                nVar.resumeWith(Result.b(payKakaoTokenEntityD));
                return;
            }
            if (th != null) {
                n<PayKakaoTokenEntity> nVar2 = this.D;
                Result.Companion companion = Result.D;
                nVar2.resumeWith(Result.b(ResultKt.a(th)));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((OAuthToken) obj, (Throwable) obj2);
            return Unit.a;
        }
    }

    public b(w90.b bVar, w90.f fVar, k kVar, w90.d dVar, s90.b bVar2) {
        Intrinsics.j(bVar, "getKakaoAuthCode");
        Intrinsics.j(fVar, "getKakaoToken");
        Intrinsics.j(kVar, "getRefreshKakaoToken");
        Intrinsics.j(dVar, "getKakaoScopes");
        Intrinsics.j(bVar2, "preference");
        this.getKakaoAuthCode = bVar;
        this.getKakaoToken = fVar;
        this.getRefreshKakaoToken = kVar;
        this.getKakaoScopes = dVar;
        this.preference = bVar2;
    }

    public void b(PayKakaoTokenEntity payKakaoTokenEntity) {
        if (payKakaoTokenEntity != null) {
            s90.b bVar = this.preference;
            Ry0.b bVarG = zl0.e.a.g();
            bVarG.a();
            bVar.k(bVarG.b(PayKakaoTokenEntity.INSTANCE.serializer(), payKakaoTokenEntity));
        } else {
            this.preference.k("");
        }
        this.kakaoToken = payKakaoTokenEntity;
    }

    @Override // y90.a
    public PayKakaoTokenEntity c() {
        String strC = this.preference.c();
        if (strC.length() == 0) {
            strC = null;
        }
        if (strC == null) {
            return null;
        }
        Ry0.b bVarG = zl0.e.a.g();
        String strC2 = this.preference.c();
        bVarG.a();
        return (PayKakaoTokenEntity) bVarG.c(PayKakaoTokenEntity.INSTANCE.serializer(), strC2);
    }

    public final PayKakaoTokenEntity d(OAuthToken oAuthToken) {
        Date dateF;
        String strE;
        Date dateD;
        String strC;
        String str = (oAuthToken == null || (strC = oAuthToken.c()) == null) ? "" : strC;
        long time = 0;
        long time2 = (oAuthToken == null || (dateD = oAuthToken.d()) == null) ? 0L : dateD.getTime();
        String str2 = (oAuthToken == null || (strE = oAuthToken.e()) == null) ? "" : strE;
        if (oAuthToken != null && (dateF = oAuthToken.f()) != null) {
            time = dateF.getTime();
        }
        return new PayKakaoTokenEntity((String) null, str, str2, time, time2, (String) null, (List) null, false, 225, (DefaultConstructorMarker) null);
    }

    @Override // y90.a
    public void j() {
        b(null);
    }

    @Override // y90.a
    public void k(PayKakaoTokenEntity kakaoTokenEntity) {
        b(kakaoTokenEntity);
    }

    @Override // y90.a
    public Object l(Context context, List<String> list, Continuation<? super PayKakaoTokenEntity> continuation) {
        p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        com.kakao.sdk.user.a.g(com.kakao.sdk.user.a.d.a(), context, 0, (String) null, (List) null, list, new e(new AtomicBoolean(false), this, pVar), 14, (Object) null);
        pVar.P(y90.c.C);
        Object objT = pVar.t();
        if (objT == rx0.a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // y90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(java.lang.String r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof y90.b.d
            if (r0 == 0) goto L13
            r0 = r9
            y90.b$d r0 = (y90.b.d) r0
            int r1 = r0.H
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.H = r1
            goto L18
        L13:
            y90.b$d r0 = new y90.b$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.F
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.H
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.C
            y90.b r5 = (y90.b) r5
            kotlin.ResultKt.b(r9)
            goto L82
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            java.lang.Object r5 = r0.E
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r0.D
            w90.f r6 = (w90.f) r6
            java.lang.Object r7 = r0.C
            y90.b r7 = (y90.b) r7
            kotlin.ResultKt.b(r9)
            kotlin.Result r9 = (kotlin.Result) r9
            java.lang.Object r8 = r9.j()
            goto L69
        L4e:
            kotlin.ResultKt.b(r9)
            w90.f r9 = r5.getKakaoToken
            java.lang.String r2 = "authorization_code"
            if (r6 != 0) goto L72
            r0.C = r5
            r0.D = r9
            r0.E = r2
            r0.H = r4
            java.lang.Object r8 = r5.q(r7, r8, r0)
            if (r8 != r1) goto L66
            goto L81
        L66:
            r7 = r5
            r6 = r9
            r5 = r2
        L69:
            kotlin.ResultKt.b(r8)
            java.lang.String r8 = (java.lang.String) r8
            r2 = r5
            r9 = r6
            r5 = r7
            r6 = r8
        L72:
            r0.C = r5
            r7 = 0
            r0.D = r7
            r0.E = r7
            r0.H = r3
            java.lang.Object r9 = r9.a(r2, r6, r0)
            if (r9 != r1) goto L82
        L81:
            return r1
        L82:
            r6 = r9
            com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r6
            r5.b(r6)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y90.b.m(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // y90.a
    public Object n(Context context, List<? extends Prompt> list, List<String> list2, Continuation<? super PayKakaoTokenEntity> continuation) {
        p pVar = new p(IntrinsicsKt__IntrinsicsJvmKt.c(continuation), 1);
        pVar.A();
        com.kakao.sdk.user.a.e(com.kakao.sdk.user.a.d.a(), context, list, (String) null, (String) null, (List) null, list2, new c(new AtomicBoolean(false), this, pVar), 28, (Object) null);
        pVar.P(y90.c.C);
        Object objT = pVar.t();
        if (objT == rx0.a.f()) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }

    @Override // y90.a
    public boolean o() {
        return c() != null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (r1 == r2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0131, code lost:
    
        if (r1 == r2) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // y90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r22) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y90.b.p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // y90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.String>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof y90.b.C0512b
            if (r0 == 0) goto L14
            r0 = r12
            y90.b$b r0 = (y90.b.C0512b) r0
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
            y90.b$b r0 = new y90.b$b
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.E
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            kotlin.ResultKt.b(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r9 = r12.j()
            return r9
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            kotlin.ResultKt.b(r12)
            w90.b r1 = r9.getKakaoAuthCode
            r6.E = r2
            java.lang.String r2 = "code"
            r4 = 0
            r7 = 4
            r8 = 0
            r5 = r10
            r3 = r11
            java.lang.Object r9 = w90.b.b(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L4e
            return r0
        L4e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y90.b.q(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
