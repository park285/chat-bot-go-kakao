package t90;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J4\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u001b\u0010\u0017J\"\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u001c\u0010\u0017J\"\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u001d\u0010\u0017J0\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"¨\u0006#"}, d2 = {"Lt90/c;", "Lw90/h;", "Lq90/b;", "payIndependenceRemoteDataSource", "<init>", "(Lq90/b;)V", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "refreshToken", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "h", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "xTokenTransactionId", "Lp90/m;", "loginType", "thirdPartyToken", "g", "(Ljava/lang/String;Lp90/m;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "c", "a", "", "Lp90/c;", "i", "(Ljava/lang/String;Lp90/m;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq90/b;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c implements w90.h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q90.b payIndependenceRemoteDataSource;

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {104}, m = "getAccounts")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.i(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {57}, m = "getAuthTransactionId")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: t90.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {74}, m = "getPolicySignInTransactionId")
    public static final class C0494c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0494c(Continuation<? super C0494c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.b(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {85}, m = "getPolicySignUpTransactionId")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {35}, m = "getTransactionId")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.d(null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {80}, m = "postPolicySignInConfirm")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.f(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {92}, m = "postPolicySignUpConfirm")
    public static final class g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {49}, m = "putTransactionId")
    public static final class h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.g(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayIndependenceRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayIndependenceRepositoryImpl", f = "PayIndependenceRepositoryImpl.kt", l = {29}, m = "refreshToken")
    public static final class i extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return c.this.h(null, null, null, this);
        }
    }

    public c(q90.b bVar) {
        Intrinsics.j(bVar, "payIndependenceRemoteDataSource");
        this.payIndependenceRemoteDataSource = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof t90.c.g
            if (r0 == 0) goto L13
            r0 = r7
            t90.c$g r0 = (t90.c.g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$g r0 = new t90.c$g
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r6 == 0) goto L3d
            java.lang.String r6 = r6.getName()
            goto L3e
        L3d:
            r6 = 0
        L3e:
            r0.E = r3
            java.lang.Object r7 = r4.b(r5, r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.kakaopay.account.sdk.login.data.net.response.PayAccountIdResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PayAccountIdResponse) r7
            java.lang.String r4 = r7.getPayAccountId()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.a(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r5, java.lang.String r6, java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof t90.c.C0494c
            if (r0 == 0) goto L13
            r0 = r9
            t90.c$c r0 = (t90.c.C0494c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$c r0 = new t90.c$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r9)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r9)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            com.kakaopay.account.sdk.login.data.net.request.PayAccountIdRequest r9 = new com.kakaopay.account.sdk.login.data.net.request.PayAccountIdRequest
            r9.<init>(r7)
            if (r8 == 0) goto L42
            java.lang.String r7 = r8.getName()
            goto L43
        L42:
            r7 = 0
        L43:
            retrofit2.d r4 = r4.c(r5, r6, r9, r7)
            r0.E = r3
            java.lang.Object r9 = ry0.C2991b.a(r4, r0)
            if (r9 != r1) goto L50
            return r1
        L50:
            retrofit2.w r9 = (retrofit2.w) r9
            java.lang.Object r4 = r9.a()
            com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse) r4
            if (r4 == 0) goto L61
            java.lang.String r4 = r4.getPolicyTransactionId()
            if (r4 == 0) goto L61
            return r4
        L61:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.b(java.lang.String, java.lang.String, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof t90.c.d
            if (r0 == 0) goto L13
            r0 = r7
            t90.c$d r0 = (t90.c.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$d r0 = new t90.c$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r6 == 0) goto L3d
            java.lang.String r6 = r6.getName()
            goto L3e
        L3d:
            r6 = 0
        L3e:
            r0.E = r3
            java.lang.Object r7 = r4.h(r5, r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse) r7
            java.lang.String r4 = r7.getPolicyTransactionId()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.c(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(com.kakaopay.account.sdk.login.data.model.PaySceneType r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof t90.c.e
            if (r0 == 0) goto L13
            r0 = r6
            t90.c$e r0 = (t90.c.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$e r0 = new t90.c$e
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L4b
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r5 == 0) goto L3d
            java.lang.String r5 = r5.getName()
            goto L3e
        L3d:
            r5 = 0
        L3e:
            retrofit2.d r4 = r4.i(r5)
            r0.E = r3
            java.lang.Object r6 = ry0.C2991b.a(r4, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            retrofit2.w r6 = (retrofit2.w) r6
            java.lang.Object r4 = r6.a()
            com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse) r4
            if (r4 == 0) goto L5c
            java.lang.String r4 = r4.getTransactionId()
            if (r4 == 0) goto L5c
            return r4
        L5c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.d(com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof t90.c.b
            if (r0 == 0) goto L13
            r0 = r7
            t90.c$b r0 = (t90.c.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$b r0 = new t90.c$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r6 == 0) goto L3d
            java.lang.String r6 = r6.getName()
            goto L3e
        L3d:
            r6 = 0
        L3e:
            r0.E = r3
            java.lang.Object r7 = r4.d(r5, r6, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            com.kakaopay.account.sdk.login.data.net.response.PayAuthTransactionResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PayAuthTransactionResponse) r7
            java.lang.String r4 = r7.getTransactionId()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.e(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof t90.c.f
            if (r0 == 0) goto L13
            r0 = r7
            t90.c$f r0 = (t90.c.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$f r0 = new t90.c$f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L4b
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r6 == 0) goto L3d
            java.lang.String r6 = r6.getName()
            goto L3e
        L3d:
            r6 = 0
        L3e:
            retrofit2.d r4 = r4.e(r5, r6)
            r0.E = r3
            java.lang.Object r7 = ry0.C2991b.a(r4, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            retrofit2.w r7 = (retrofit2.w) r7
            java.lang.Object r4 = r7.a()
            com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse) r4
            if (r4 == 0) goto L5c
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r4 = u90.b.a(r4)
            if (r4 == 0) goto L5c
            return r4
        L5c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.f(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(java.lang.String r5, p90.m r6, java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof t90.c.h
            if (r0 == 0) goto L13
            r0 = r9
            t90.c$h r0 = (t90.c.h) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$h r0 = new t90.c$h
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r9)
            goto L54
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r9)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            com.kakaopay.account.sdk.login.data.net.request.PayPutTokenTransactionRequest r9 = new com.kakaopay.account.sdk.login.data.net.request.PayPutTokenTransactionRequest
            java.lang.String r6 = r6.getName()
            r9.<init>(r6, r7)
            if (r8 == 0) goto L46
            java.lang.String r6 = r8.getName()
            goto L47
        L46:
            r6 = 0
        L47:
            retrofit2.d r4 = r4.f(r5, r9, r6)
            r0.E = r3
            java.lang.Object r9 = ry0.C2991b.a(r4, r0)
            if (r9 != r1) goto L54
            return r1
        L54:
            retrofit2.w r9 = (retrofit2.w) r9
            java.lang.Object r4 = r9.a()
            com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse) r4
            if (r4 == 0) goto L65
            java.lang.String r4 = r4.getTransactionId()
            if (r4 == 0) goto L65
            return r4
        L65:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.g(java.lang.String, p90.m, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(com.kakaopay.account.sdk.login.data.model.PaySceneType r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof t90.c.i
            if (r0 == 0) goto L13
            r0 = r8
            t90.c$i r0 = (t90.c.i) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.c$i r0 = new t90.c$i
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r8)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r8)
            q90.b r4 = r4.payIndependenceRemoteDataSource
            if (r5 == 0) goto L3d
            java.lang.String r5 = r5.getName()
            goto L3e
        L3d:
            r5 = 0
        L3e:
            com.kakaopay.account.sdk.login.data.net.request.PayTokenRefreshRequest r8 = new com.kakaopay.account.sdk.login.data.net.request.PayTokenRefreshRequest
            r8.<init>(r6)
            retrofit2.d r4 = r4.g(r5, r7, r8)
            r0.E = r3
            java.lang.Object r8 = ry0.C2991b.a(r4, r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            retrofit2.w r8 = (retrofit2.w) r8
            java.lang.Object r4 = r8.a()
            com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse) r4
            if (r4 == 0) goto L61
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r4 = u90.b.b(r4)
            if (r4 == 0) goto L61
            return r4
        L61:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.h(com.kakaopay.account.sdk.login.data.model.PaySceneType, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // w90.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(java.lang.String r17, p90.m r18, com.kakaopay.account.sdk.login.data.model.PaySceneType r19, kotlin.coroutines.Continuation<? super java.util.List<p90.PayAccountEntity>> r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof t90.c.a
            if (r2 == 0) goto L17
            r2 = r1
            t90.c$a r2 = (t90.c.a) r2
            int r3 = r2.E
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.E = r3
            goto L1c
        L17:
            t90.c$a r2 = new t90.c$a
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.C
            java.lang.Object r3 = rx0.a.f()
            int r4 = r2.E
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.b(r1)
            goto L56
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.b(r1)
            q90.b r0 = r0.payIndependenceRemoteDataSource
            java.lang.String r1 = r18.getName()
            if (r19 == 0) goto L47
            java.lang.String r4 = r19.getName()
        L44:
            r6 = r17
            goto L49
        L47:
            r4 = 0
            goto L44
        L49:
            retrofit2.d r0 = r0.a(r6, r1, r4)
            r2.E = r5
            java.lang.Object r1 = ry0.C2991b.a(r0, r2)
            if (r1 != r3) goto L56
            return r3
        L56:
            retrofit2.w r1 = (retrofit2.w) r1
            java.lang.Object r0 = r1.a()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lb6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L71:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb5
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse r3 = (com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse) r3
            java.lang.String r4 = r3.getLastAccessAt()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "T"
            java.lang.String r6 = " "
            r7 = 0
            java.lang.String r10 = iy0.s.S(r4, r5, r6, r7, r8, r9)
            java.lang.String r2 = "."
            java.lang.String[] r11 = new java.lang.String[]{r2}
            r14 = 6
            r15 = 0
            r12 = 0
            r13 = 0
            java.util.List r2 = kotlin.text.StringsKt__StringsKt.h1(r10, r11, r12, r13, r14, r15)
            java.lang.Object r2 = kotlin.collections.CollectionsKt.first(r2)
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r9 = 27
            r10 = 0
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse r2 = com.kakaopay.account.sdk.login.data.net.response.PayAccountResponse.c(r3, r4, r5, r6, r7, r8, r9, r10)
            p90.c r2 = u90.a.b(r2)
            r1.add(r2)
            goto L71
        Lb5:
            return r1
        Lb6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.c.i(java.lang.String, p90.m, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
