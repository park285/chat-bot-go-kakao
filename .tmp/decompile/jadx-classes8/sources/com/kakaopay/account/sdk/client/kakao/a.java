package com.kakaopay.account.sdk.client.kakao;

import Cy0.g;
import d90.a;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC2882d;
import w90.f;
import w90.k;

/* JADX INFO: compiled from: PayKakaoOAuthRestClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u001b\u001a\u00020\u00152\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0096@¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\"\u0010#J9\u0010'\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020$0\u000e2\u0006\u0010%\u001a\u00020\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b'\u0010(J*\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00130)2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/kakaopay/account/sdk/client/kakao/a;", "Lh90/a;", "Lw90/b;", "getKakaoAuthCode", "Lw90/f;", "getKakaoToken", "Lw90/k;", "getRefreshKakaoToken", "Lw90/d;", "getKakaoScopes", "Lk90/d;", "accountPreferenceStorageV2", "<init>", "(Lw90/b;Lw90/f;Lw90/k;Lw90/d;Lk90/d;)V", "Lq/c;", "Ld90/c$b;", "launcher", "Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;", "type", "", "prompt", "", "c", "(Lq/c;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Intent;", "Landroid/content/Context;", "context", "f", "(Lq/c;Landroid/content/Context;Lcom/kakaopay/account/sdk/client/kakao/PayKakaoLoginType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "refresh", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "a", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld90/a$b;", "requiredTerms", "scopes", "e", "(Lq/c;ZLjava/lang/String;Ljava/lang/String;)V", "Lkotlin/Result;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw90/b;", "Lw90/f;", "Lw90/k;", "Lw90/d;", "Lk90/d;", "LCy0/a;", "g", "LCy0/a;", "tokenMutex", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a implements h90.a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final w90.b getKakaoAuthCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final f getKakaoToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final k getRefreshKakaoToken;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final w90.d getKakaoScopes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC2882d accountPreferenceStorageV2;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Cy0.a tokenMutex;

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.kakao.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayKakaoOAuthRestClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.kakao.PayKakaoOAuthRestClient", f = "PayKakaoOAuthRestClient.kt", l = {169, 175}, m = "authorize-0E7RQCE")
    public static final class C0343a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0343a(Continuation<? super C0343a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            Object objB = a.this.b(null, null, this);
            return objB == rx0.a.f() ? objB : Result.a(objB);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthRestClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.kakao.PayKakaoOAuthRestClient", f = "PayKakaoOAuthRestClient.kt", l = {65, 70, 74}, m = "login")
    public static final class b extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return a.this.c(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthRestClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.kakao.PayKakaoOAuthRestClient", f = "PayKakaoOAuthRestClient.kt", l = {103, 108, 112}, m = "login")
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
            return a.this.f(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayKakaoOAuthRestClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.kakao.PayKakaoOAuthRestClient", f = "PayKakaoOAuthRestClient.kt", l = {192, 120, 135, 136}, m = "token")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public boolean E;
        public /* synthetic */ Object F;
        public int H;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.F = obj;
            this.H |= Integer.MIN_VALUE;
            return a.this.a(false, this);
        }
    }

    public a(w90.b bVar, f fVar, k kVar, w90.d dVar, InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(bVar, "getKakaoAuthCode");
        Intrinsics.j(fVar, "getKakaoToken");
        Intrinsics.j(kVar, "getRefreshKakaoToken");
        Intrinsics.j(dVar, "getKakaoScopes");
        Intrinsics.j(interfaceC2882d, "accountPreferenceStorageV2");
        this.getKakaoAuthCode = bVar;
        this.getKakaoToken = fVar;
        this.getRefreshKakaoToken = kVar;
        this.getKakaoScopes = dVar;
        this.accountPreferenceStorageV2 = interfaceC2882d;
        this.tokenMutex = g.b(false, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:15:0x0035, B:52:0x00d8, B:22:0x004e, B:48:0x00c5, B:25:0x005d, B:36:0x009e, B:39:0x00a4, B:42:0x00ab, B:44:0x00b1, B:53:0x00dc, B:54:0x00e1, B:57:0x00e6, B:58:0x00eb, B:32:0x0089), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // h90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(boolean r10, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity> r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.kakao.a.a(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // h90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.String>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof com.kakaopay.account.sdk.client.kakao.a.C0343a
            if (r0 == 0) goto L14
            r0 = r12
            com.kakaopay.account.sdk.client.kakao.a$a r0 = (com.kakaopay.account.sdk.client.kakao.a.C0343a) r0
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
            com.kakaopay.account.sdk.client.kakao.a$a r0 = new com.kakaopay.account.sdk.client.kakao.a$a
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.C
            java.lang.Object r0 = rx0.a.f()
            int r1 = r6.E
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3c
            if (r1 == r3) goto L2a
            if (r1 != r2) goto L34
        L2a:
            kotlin.ResultKt.b(r12)
            kotlin.Result r12 = (kotlin.Result) r12
            java.lang.Object r9 = r12.j()
            return r9
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.b(r12)
            com.kakaopay.account.sdk.client.a$a r12 = com.kakaopay.account.sdk.client.a.INSTANCE
            com.kakaopay.account.sdk.client.a r12 = r12.a()
            boolean r12 = r12.p()
            if (r12 == 0) goto L5e
            w90.b r1 = r9.getKakaoAuthCode
            r6.E = r3
            java.lang.String r2 = "code"
            r4 = 0
            r7 = 4
            r8 = 0
            r3 = r10
            r5 = r11
            java.lang.Object r9 = w90.b.b(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r9 != r0) goto L5d
            goto L74
        L5d:
            return r9
        L5e:
            r3 = r10
            r5 = r11
            n90.f$a r9 = ry0.C2995f.INSTANCE
            n90.f r9 = r9.a()
            if (r3 != 0) goto L6b
            java.lang.String r10 = "none"
            goto L6c
        L6b:
            r10 = r3
        L6c:
            r6.E = r2
            java.lang.Object r9 = r9.s(r5, r10, r6)
            if (r9 != r0) goto L75
        L74:
            return r0
        L75:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.kakao.a.b(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        if (r7.n((com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r11, r0) != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3 A[PHI: r7 r11
      0x00c3: PHI (r7v9 'this' com.kakaopay.account.sdk.client.kakao.a) = (r7v8 'this' com.kakaopay.account.sdk.client.kakao.a), (r7v16 'this' com.kakaopay.account.sdk.client.kakao.a) binds: [B:37:0x00c0, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x00c3: PHI (r11v7 java.lang.Object) = (r11v6 java.lang.Object), (r11v1 java.lang.Object) binds: [B:37:0x00c0, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // h90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(q.c<d90.c.Input> r8, com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.kakao.a.c(q.c, com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // h90.a
    public Object d(Continuation<? super Unit> continuation) {
        Object objN = this.accountPreferenceStorageV2.n(null, continuation);
        return objN == rx0.a.f() ? objN : Unit.a;
    }

    @Override // h90.a
    public void e(q.c<a.Input> launcher, boolean requiredTerms, String prompt, String scopes) {
        Intrinsics.j(launcher, "launcher");
        launcher.b(new a.Input(requiredTerms, scopes, prompt));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00af, code lost:
    
        if (r7.n((com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity) r12, r0) != r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2 A[PHI: r7 r12
      0x00a2: PHI (r7v10 'this' com.kakaopay.account.sdk.client.kakao.a) = (r7v9 'this' com.kakaopay.account.sdk.client.kakao.a), (r7v17 'this' com.kakaopay.account.sdk.client.kakao.a) binds: [B:34:0x009f, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x00a2: PHI (r12v7 java.lang.Object) = (r12v6 java.lang.Object), (r12v1 java.lang.Object) binds: [B:34:0x009f, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // h90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(q.c<android.content.Intent> r8, android.content.Context r9, com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType r10, java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.kakao.a.f(q.c, android.content.Context, com.kakaopay.account.sdk.client.kakao.PayKakaoLoginType, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
