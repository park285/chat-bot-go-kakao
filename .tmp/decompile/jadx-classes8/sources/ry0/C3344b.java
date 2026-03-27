package ry0;

import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p90.PayAccountEntity;
import rx0.a;
import ry0.O;
import ry0.d0;
import ry0.i;
import w90.h;
import w90.j;
import w90.m;

/* JADX INFO: renamed from: z90.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayTokenManagerImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u001eB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u001d\u0010\u0015J\"\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u001e\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u001f\u0010 J2\u0010#\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b#\u0010$J0\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u000e2\u0006\u0010%\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b'\u0010\u001cJ\"\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010%\u001a\u00020\f2\u0006\u0010(\u001a\u00020\fH\u0096@¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020,H\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010.J\u0010\u00102\u001a\u000201H\u0096@¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u0018\u00108\u001a\u0002012\u0006\u00107\u001a\u000206H\u0096@¢\u0006\u0004\b8\u00109J\u001f\u0010=\u001a\u00020,2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u0016\u00107\u001a\u0004\u0018\u0001068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lz90/b;", "Lz90/a;", "Lw90/h;", "payIndependenceRepository", "Lw90/m;", "payTokenAuthorizationRepository", "Lw90/j;", "payPolicyRepository", "Lry0/M;", "coroutineScope", "<init>", "(Lw90/h;Lw90/m;Lw90/j;Lry0/M;)V", "", "xVersion", "", "p", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xTokenTransactionId", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp90/m;", "payLoginType", "m", "(Ljava/lang/String;Lp90/m;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "a", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginType", "thirdPartyToken", "g", "(Ljava/lang/String;Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenTransactionId", "Lp90/c;", "i", "policyTransactionId", "Lp90/r;", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "k", "()Z", "l", "n", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "()V", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "payToken", "s", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "time", "interval", "r", "(JJ)Z", "Lw90/h;", "Lw90/m;", "Lw90/j;", "Lry0/M;", "h", "()Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3344b implements InterfaceC3343a {
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final h payIndependenceRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final m payTokenAuthorizationRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final j payPolicyRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ry0.M coroutineScope;

    /* JADX INFO: renamed from: z90.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl", f = "PayTokenManagerImpl.kt", l = {75, 82}, m = "postPolicySignInConfirm")
    public static final class C0515b extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public C0515b(Continuation<? super C0515b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C3344b.this.m(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: z90.b$c */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl", f = "PayTokenManagerImpl.kt", l = {39, 40}, m = "refreshToken")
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
            return C3344b.this.p(null, this);
        }
    }

    /* JADX INFO: renamed from: z90.b$d */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl", f = "PayTokenManagerImpl.kt", l = {177}, m = "removeAccessToken")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C3344b.this.o(this);
        }
    }

    /* JADX INFO: renamed from: z90.b$e, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl$removeToken$1", f = "PayTokenManagerImpl.kt", l = {185}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3344b.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            try {
                if (i == 0) {
                    ResultKt.b(obj);
                    C3344b c3344b = C3344b.this;
                    Result.Companion companion = Result.D;
                    m mVar = c3344b.payTokenAuthorizationRepository;
                    this.C = 1;
                    if (mVar.i(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                Result.b(Unit.a);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                Result.b(ResultKt.a(th));
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: z90.b$f */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl", f = "PayTokenManagerImpl.kt", l = {131}, m = "requestPolicy")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return C3344b.this.f(null, null, this);
        }
    }

    /* JADX INFO: renamed from: z90.b$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayTokenManagerImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.token.paytoken.PayTokenManagerImpl$saveToken$2", f = "PayTokenManagerImpl.kt", l = {192}, m = "invokeSuspend")
    public static final class C3345g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ PayIndependenceTokenEntity E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3345g(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super C3345g> continuation) {
            super(2, continuation);
            this.E = payIndependenceTokenEntity;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3344b.this.new C3345g(this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                m mVar = C3344b.this.payTokenAuthorizationRepository;
                PayIndependenceTokenEntity payIndependenceTokenEntity = this.E;
                this.C = 1;
                if (mVar.a(payIndependenceTokenEntity, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public C3344b(h hVar, m mVar, j jVar, ry0.M m) {
        Intrinsics.j(hVar, "payIndependenceRepository");
        Intrinsics.j(mVar, "payTokenAuthorizationRepository");
        Intrinsics.j(jVar, "payPolicyRepository");
        Intrinsics.j(m, "coroutineScope");
        this.payIndependenceRepository = hVar;
        this.payTokenAuthorizationRepository = mVar;
        this.payPolicyRepository = jVar;
        this.coroutineScope = m;
    }

    @Override // ry0.InterfaceC3343a
    public Object a(String str, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.a(str, paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public Object b(String str, String str2, String str3, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.b(str, str2, str3, paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public Object c(String str, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.c(str, paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public Object d(PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.d(paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public Object e(String str, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.e(str, paySceneType, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC3343a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super p90.PayPolicyTransactionEntity> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ry0.C3344b.f
            if (r0 == 0) goto L13
            r0 = r7
            z90.b$f r0 = (ry0.C3344b.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            z90.b$f r0 = new z90.b$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            w90.j r4 = r4.payPolicyRepository
            r0.E = r3
            java.lang.Object r7 = r4.f(r5, r6, r0)
            if (r7 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse) r7
            if (r7 == 0) goto L48
            p90.r r4 = u90.b.e(r7)
            return r4
        L48:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3344b.f(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC3343a
    public Object g(String str, p90.m mVar, String str2, PaySceneType paySceneType, Continuation<? super String> continuation) {
        return this.payIndependenceRepository.g(str, mVar, str2, paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public PayIndependenceTokenEntity h() {
        return this.payTokenAuthorizationRepository.b();
    }

    @Override // ry0.InterfaceC3343a
    public Object i(String str, p90.m mVar, PaySceneType paySceneType, Continuation<? super List<PayAccountEntity>> continuation) {
        return this.payIndependenceRepository.i(str, mVar, paySceneType, continuation);
    }

    @Override // ry0.InterfaceC3343a
    public void j() {
        i.d(this.coroutineScope, (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    @Override // ry0.InterfaceC3343a
    public boolean k() {
        PayIndependenceTokenEntity payIndependenceTokenEntityH = h();
        if (payIndependenceTokenEntityH != null) {
            return r(payIndependenceTokenEntityH.getRefreshToken().getExpiresAt(), 0L);
        }
        return true;
    }

    @Override // ry0.InterfaceC3343a
    public boolean l() {
        PayIndependenceTokenEntity payIndependenceTokenEntityH = h();
        if (payIndependenceTokenEntityH != null) {
            return r(payIndependenceTokenEntityH.getAccessToken().getExpiresAt(), 43200000L);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // ry0.InterfaceC3343a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(java.lang.String r17, p90.m r18, com.kakaopay.account.sdk.login.data.model.PaySceneType r19, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof ry0.C3344b.C0515b
            if (r2 == 0) goto L17
            r2 = r1
            z90.b$b r2 = (ry0.C3344b.C0515b) r2
            int r3 = r2.G
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.G = r3
            goto L1c
        L17:
            z90.b$b r2 = new z90.b$b
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.E
            java.lang.Object r3 = rx0.a.f()
            int r4 = r2.G
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L49
            if (r4 == r6) goto L3a
            if (r4 != r5) goto L32
            java.lang.Object r0 = r2.C
            kotlin.ResultKt.b(r1)
            goto L88
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            java.lang.Object r0 = r2.D
            p90.m r0 = (p90.m) r0
            java.lang.Object r4 = r2.C
            z90.b r4 = (ry0.C3344b) r4
            kotlin.ResultKt.b(r1)
            r15 = r4
            r4 = r0
            r0 = r15
            goto L61
        L49:
            kotlin.ResultKt.b(r1)
            w90.h r1 = r0.payIndependenceRepository
            r2.C = r0
            r4 = r18
            r2.D = r4
            r2.G = r6
            r6 = r17
            r7 = r19
            java.lang.Object r1 = r1.f(r6, r7, r2)
            if (r1 != r3) goto L61
            goto L86
        L61:
            r6 = r1
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6
            p90.m$a r7 = p90.m.a.b
            boolean r4 = kotlin.jvm.internal.Intrinsics.e(r4, r7)
            if (r4 == 0) goto L79
            r13 = 55
            r14 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 1
            r11 = 0
            r12 = 0
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.c(r6, r7, r8, r9, r10, r11, r12, r13, r14)
        L79:
            r2.C = r1
            r4 = 0
            r2.D = r4
            r2.G = r5
            java.lang.Object r0 = r0.s(r6, r2)
            if (r0 != r3) goto L87
        L86:
            return r3
        L87:
            r0 = r1
        L88:
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r0 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r0
            java.util.List r0 = r0.i()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3344b.m(java.lang.String, p90.m, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC3343a
    public boolean n() {
        if (h() != null) {
            return !r(r0.getAccessToken().getExpiresAt(), 0L);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC3343a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof ry0.C3344b.d
            if (r0 == 0) goto L13
            r0 = r14
            z90.b$d r0 = (ry0.C3344b.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            z90.b$d r0 = new z90.b$d
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r14)     // Catch: java.lang.Throwable -> L6b
            goto L63
        L29:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L31:
            kotlin.ResultKt.b(r14)
            kotlin.Result$Companion r14 = kotlin.Result.D     // Catch: java.lang.Throwable -> L6b
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r4 = r13.h()     // Catch: java.lang.Throwable -> L6b
            if (r4 == 0) goto L66
            com.kakaopay.account.sdk.login.data.model.PayTokenEntity r14 = r4.getAccessToken()     // Catch: java.lang.Throwable -> L6b
            com.kakaopay.account.sdk.login.data.model.PayTokenEntity r2 = r4.getAccessToken()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r2 = r2.getToken()     // Catch: java.lang.Throwable -> L6b
            r5 = 0
            com.kakaopay.account.sdk.login.data.model.PayTokenEntity r6 = r14.a(r2, r5)     // Catch: java.lang.Throwable -> L6b
            r11 = 61
            r12 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r14 = com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity.c(r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L6b
            r0.E = r3     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r13 = r13.s(r14, r0)     // Catch: java.lang.Throwable -> L6b
            if (r13 != r1) goto L63
            return r1
        L63:
            kotlin.Unit r13 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L6b
            goto L67
        L66:
            r13 = 0
        L67:
            kotlin.Result.b(r13)     // Catch: java.lang.Throwable -> L6b
            goto L76
        L6b:
            r0 = move-exception
            r13 = r0
            kotlin.Result$Companion r14 = kotlin.Result.D
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            kotlin.Result.b(r13)
        L76:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3344b.o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayException */
    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [com.kakaopay.account.sdk.login.PayOAuthRefreshTokenNotFoundException] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC3343a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(java.lang.String r7, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r8) throws com.kakaopay.shared.error.exception.PayException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof ry0.C3344b.c
            if (r0 == 0) goto L13
            r0 = r8
            z90.b$c r0 = (ry0.C3344b.c) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            z90.b$c r0 = new z90.b$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r6 = r0.C
            kotlin.ResultKt.b(r8)
            goto L71
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            java.lang.Object r6 = r0.C
            z90.b r6 = (ry0.C3344b) r6
            kotlin.ResultKt.b(r8)
            goto L62
        L3e:
            kotlin.ResultKt.b(r8)
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r8 = r6.h()
            if (r8 == 0) goto L78
            com.kakaopay.account.sdk.login.data.model.PayTokenEntity r8 = r8.getRefreshToken()
            if (r8 == 0) goto L78
            java.lang.String r8 = r8.getToken()
            if (r8 == 0) goto L78
            w90.h r2 = r6.payIndependenceRepository
            com.kakaopay.account.sdk.login.data.model.PaySceneType$Refresh r5 = com.kakaopay.account.sdk.login.data.model.PaySceneType.Refresh.D
            r0.C = r6
            r0.F = r4
            java.lang.Object r8 = r2.h(r5, r8, r7, r0)
            if (r8 != r1) goto L62
            goto L6f
        L62:
            r7 = r8
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r7 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r7
            r0.C = r8
            r0.F = r3
            java.lang.Object r6 = r6.s(r7, r0)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            r6 = r8
        L71:
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6
            java.util.List r6 = r6.i()
            return r6
        L78:
            com.kakaopay.account.sdk.login.PayOAuthRefreshTokenNotFoundException r6 = com.kakaopay.account.sdk.login.PayOAuthRefreshTokenNotFoundException.N
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C3344b.p(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean r(long time, long interval) {
        return time <= 0 || time - System.currentTimeMillis() <= interval;
    }

    public Object s(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super Unit> continuation) {
        Object objG = i.g(d0.b(), new C3345g(payIndependenceTokenEntity, null), continuation);
        return objG == a.f() ? objG : Unit.a;
    }
}
