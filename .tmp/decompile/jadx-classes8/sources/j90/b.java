package j90;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\"\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001a\u0010\u0016J\"\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001b\u0010\u0016J\"\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001c\u0010\u0016J2\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001f\u0010\u0019J0\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010&¨\u0006'"}, d2 = {"Lj90/b;", "Lj90/a;", "Lq90/b;", "oAuthRemote", "Lq90/d;", "policyRemote", "Lk90/d;", "storage", "<init>", "(Lq90/b;Lq90/d;Lk90/d;)V", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "", "refreshToken", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "h", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenTransactionId", "e", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payAccountId", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "c", "a", "loginType", "thirdPartyToken", "i", "", "Lp90/c;", "j", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq90/b;", "Lq90/d;", "Lk90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b implements j90.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q90.b oAuthRemote;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final q90.d policyRemote;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC2882d storage;

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {48}, m = "getAuthTransactionId")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.e(null, null, this);
        }
    }

    /* JADX INFO: renamed from: j90.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {60}, m = "getPolicySignInTransactionId")
    public static final class C0419b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0419b(Continuation<? super C0419b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.b(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {73}, m = "getPolicySignUpTransactionId")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {43}, m = "getTransactionId")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.d(null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {97}, m = "payAccounts")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.j(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {66, 67}, m = "postPolicySignInConfirm")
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
            return b.this.f(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {80}, m = "postPolicySignUpConfirm")
    public static final class g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.a(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {88}, m = "putTransactionId")
    public static final class h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.i(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOAuthRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.repository.PayOAuthRepositoryImpl", f = "PayOAuthRepositoryImpl.kt", l = {30, 32}, m = "refreshToken")
    public static final class i extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.h(null, null, null, this);
        }
    }

    public b(q90.b bVar, q90.d dVar, InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(bVar, "oAuthRemote");
        Intrinsics.j(dVar, "policyRemote");
        Intrinsics.j(interfaceC2882d, "storage");
        this.oAuthRemote = bVar;
        this.policyRemote = dVar;
        this.storage = interfaceC2882d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof j90.b.g
            if (r0 == 0) goto L13
            r0 = r7
            j90.b$g r0 = (j90.b.g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$g r0 = new j90.b$g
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
            q90.b r4 = r4.oAuthRemote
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
        throw new UnsupportedOperationException("Method not decompiled: j90.b.a(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r5, java.lang.String r6, java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof j90.b.C0419b
            if (r0 == 0) goto L13
            r0 = r9
            j90.b$b r0 = (j90.b.C0419b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$b r0 = new j90.b$b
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
            q90.b r4 = r4.oAuthRemote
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
        throw new UnsupportedOperationException("Method not decompiled: j90.b.b(java.lang.String, java.lang.String, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof j90.b.c
            if (r0 == 0) goto L13
            r0 = r7
            j90.b$c r0 = (j90.b.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$c r0 = new j90.b$c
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
            q90.b r4 = r4.oAuthRemote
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
        throw new UnsupportedOperationException("Method not decompiled: j90.b.c(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(com.kakaopay.account.sdk.login.data.model.PaySceneType r5, kotlin.coroutines.Continuation<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof j90.b.d
            if (r0 == 0) goto L13
            r0 = r6
            j90.b$d r0 = (j90.b.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$d r0 = new j90.b$d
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
            q90.b r4 = r4.oAuthRemote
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
        throw new UnsupportedOperationException("Method not decompiled: j90.b.d(com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(java.lang.String r5, com.kakaopay.account.sdk.login.data.model.PaySceneType r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof j90.b.a
            if (r0 == 0) goto L13
            r0 = r7
            j90.b$a r0 = (j90.b.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$a r0 = new j90.b$a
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
            q90.b r4 = r4.oAuthRemote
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
        throw new UnsupportedOperationException("Method not decompiled: j90.b.e(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof j90.b.f
            if (r0 == 0) goto L13
            r0 = r9
            j90.b$f r0 = (j90.b.f) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            j90.b$f r0 = new j90.b$f
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.C
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6
            kotlin.ResultKt.b(r9)
            goto L79
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            java.lang.Object r6 = r0.C
            j90.b r6 = (j90.b) r6
            kotlin.ResultKt.b(r9)
            goto L5d
        L41:
            kotlin.ResultKt.b(r9)
            q90.b r9 = r6.oAuthRemote
            if (r8 == 0) goto L4d
            java.lang.String r8 = r8.getName()
            goto L4e
        L4d:
            r8 = r3
        L4e:
            retrofit2.d r7 = r9.e(r7, r8)
            r0.C = r6
            r0.F = r5
            java.lang.Object r9 = ry0.C2991b.a(r7, r0)
            if (r9 != r1) goto L5d
            goto L77
        L5d:
            retrofit2.w r9 = (retrofit2.w) r9
            java.lang.Object r7 = r9.a()
            com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PaySignInResponse) r7
            if (r7 == 0) goto L6b
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r3 = u90.b.a(r7)
        L6b:
            k90.d r6 = r6.storage
            r0.C = r3
            r0.F = r4
            java.lang.Object r6 = r6.p(r3, r0)
            if (r6 != r1) goto L78
        L77:
            return r1
        L78:
            r6 = r3
        L79:
            if (r6 == 0) goto L7c
            return r6
        L7c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.b.f(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(com.kakaopay.account.sdk.login.data.model.PaySceneType r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof j90.b.i
            if (r0 == 0) goto L13
            r0 = r10
            j90.b$i r0 = (j90.b.i) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            j90.b$i r0 = new j90.b$i
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.C
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r6 = (com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity) r6
            kotlin.ResultKt.b(r10)
            goto L7e
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L39:
            java.lang.Object r6 = r0.C
            j90.b r6 = (j90.b) r6
            kotlin.ResultKt.b(r10)
            goto L62
        L41:
            kotlin.ResultKt.b(r10)
            q90.b r10 = r6.oAuthRemote
            if (r7 == 0) goto L4d
            java.lang.String r7 = r7.getName()
            goto L4e
        L4d:
            r7 = r3
        L4e:
            com.kakaopay.account.sdk.login.data.net.request.PayTokenRefreshRequest r2 = new com.kakaopay.account.sdk.login.data.net.request.PayTokenRefreshRequest
            r2.<init>(r8)
            retrofit2.d r7 = r10.g(r7, r9, r2)
            r0.C = r6
            r0.F = r5
            java.lang.Object r10 = ry0.C2991b.a(r7, r0)
            if (r10 != r1) goto L62
            goto L7c
        L62:
            retrofit2.w r10 = (retrofit2.w) r10
            java.lang.Object r7 = r10.a()
            com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse r7 = (com.kakaopay.account.sdk.login.data.net.response.PayTokenRefreshResponse) r7
            if (r7 == 0) goto L70
            com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity r3 = u90.b.b(r7)
        L70:
            k90.d r6 = r6.storage
            r0.C = r3
            r0.F = r4
            java.lang.Object r6 = r6.p(r3, r0)
            if (r6 != r1) goto L7d
        L7c:
            return r1
        L7d:
            r6 = r3
        L7e:
            if (r6 == 0) goto L81
            return r6
        L81:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.b.h(com.kakaopay.account.sdk.login.data.model.PaySceneType, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(java.lang.String r5, java.lang.String r6, java.lang.String r7, com.kakaopay.account.sdk.login.data.model.PaySceneType r8, kotlin.coroutines.Continuation<? super java.lang.String> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof j90.b.h
            if (r0 == 0) goto L13
            r0 = r9
            j90.b$h r0 = (j90.b.h) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            j90.b$h r0 = new j90.b$h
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
            q90.b r4 = r4.oAuthRemote
            com.kakaopay.account.sdk.login.data.net.request.PayPutTokenTransactionRequest r9 = new com.kakaopay.account.sdk.login.data.net.request.PayPutTokenTransactionRequest
            r9.<init>(r6, r7)
            if (r8 == 0) goto L42
            java.lang.String r6 = r8.getName()
            goto L43
        L42:
            r6 = 0
        L43:
            retrofit2.d r4 = r4.f(r5, r9, r6)
            r0.E = r3
            java.lang.Object r9 = ry0.C2991b.a(r4, r0)
            if (r9 != r1) goto L50
            return r1
        L50:
            retrofit2.w r9 = (retrofit2.w) r9
            java.lang.Object r4 = r9.a()
            com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse r4 = (com.kakaopay.account.sdk.login.data.net.response.PayTokenTransactionResponse) r4
            if (r4 == 0) goto L61
            java.lang.String r4 = r4.getTransactionId()
            if (r4 == 0) goto L61
            return r4
        L61:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.b.i(java.lang.String, java.lang.String, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // j90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(java.lang.String r17, java.lang.String r18, com.kakaopay.account.sdk.login.data.model.PaySceneType r19, kotlin.coroutines.Continuation<? super java.util.List<p90.PayAccountEntity>> r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof j90.b.e
            if (r2 == 0) goto L17
            r2 = r1
            j90.b$e r2 = (j90.b.e) r2
            int r3 = r2.E
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.E = r3
            goto L1c
        L17:
            j90.b$e r2 = new j90.b$e
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.C
            java.lang.Object r3 = rx0.a.f()
            int r4 = r2.E
            r5 = 1
            if (r4 == 0) goto L35
            if (r4 != r5) goto L2d
            kotlin.ResultKt.b(r1)
            goto L54
        L2d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L35:
            kotlin.ResultKt.b(r1)
            q90.b r0 = r0.oAuthRemote
            if (r19 == 0) goto L45
            java.lang.String r1 = r19.getName()
        L40:
            r4 = r17
            r6 = r18
            goto L47
        L45:
            r1 = 0
            goto L40
        L47:
            retrofit2.d r0 = r0.a(r4, r6, r1)
            r2.E = r5
            java.lang.Object r1 = ry0.C2991b.a(r0, r2)
            if (r1 != r3) goto L54
            return r3
        L54:
            retrofit2.w r1 = (retrofit2.w) r1
            java.lang.Object r0 = r1.a()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto Lb4
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L6f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lb3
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
            goto L6f
        Lb3:
            return r1
        Lb4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "일시적인 오류가 발생 했어요.\n다시 시도 해주세요."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j90.b.j(java.lang.String, java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
