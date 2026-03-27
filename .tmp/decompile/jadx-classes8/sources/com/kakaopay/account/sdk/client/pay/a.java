package com.kakaopay.account.sdk.client.pay;

import android.content.Context;
import android.content.Intent;
import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PaySceneType;
import d90.e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC2882d;
import w90.j;

/* JADX INFO: compiled from: PayOauthClient.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0016\u001a\u00020\u00152\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\u00020\u00152\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b \u0010!J\u0018\u0010#\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\"H\u0086@¢\u0006\u0004\b#\u0010$J*\u0010*\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0082@¢\u0006\u0004\b*\u0010+J$\u0010,\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0082@¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00104¨\u00065"}, d2 = {"Lcom/kakaopay/account/sdk/client/pay/a;", "", "Le90/b;", "cookieClient", "Lh90/a;", "kakaoClient", "Lk90/d;", "storage", "Lj90/a;", "oauthRepository", "Lw90/j;", "policyRepository", "Lw90/a;", "accountRepository", "<init>", "(Le90/b;Lh90/a;Lk90/d;Lj90/a;Lw90/j;Lw90/a;)V", "Lq/c;", "Ld90/e$b;", "launcher", "Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;", "payLoginType", "", "e", "(Lq/c;Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;)V", "Landroid/content/Intent;", "Landroid/content/Context;", "context", "d", "(Lq/c;Landroid/content/Context;Lcom/kakaopay/account/sdk/client/pay/PayOAuthLoginType;)V", "Li90/b;", "type", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "g", "(Li90/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li90/a;", "b", "(Li90/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localPayToken", "", "xVersion", "Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;", "sceneType", "f", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/lang/String;Lcom/kakaopay/account/sdk/login/data/model/PaySceneType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Le90/b;", "Lh90/a;", "Lk90/d;", "Lj90/a;", "Lw90/j;", "Lw90/a;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final e90.b cookieClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final h90.a kakaoClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC2882d storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final j90.a oauthRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final j policyRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final w90.a accountRepository;

    /* JADX INFO: renamed from: com.kakaopay.account.sdk.client.pay.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0344a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i90.a.values().length];
            try {
                iArr[i90.a.ACCESS_TOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i90.a.ALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.PayOAuthClient", f = "PayOauthClient.kt", l = {138, 141, 146}, m = "clearToken")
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
            return a.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.PayOAuthClient", f = "PayOauthClient.kt", l = {214, 231, 236, 238, 240, 249, 257, 264, 269}, m = "fetchToken")
    public static final class c extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public Object G;
        public Object H;
        public Object I;
        public /* synthetic */ Object J;
        public int L;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.J = obj;
            this.L |= Integer.MIN_VALUE;
            return a.this.c(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PayOauthClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.pay.PayOAuthClient", f = "PayOauthClient.kt", l = {79, 360, 89, 98, 106, 122}, m = "token")
    public static final class d extends ContinuationImpl {
        public Object C;
        public Object D;
        public Object E;
        public Object F;
        public boolean G;
        public /* synthetic */ Object H;
        public int J;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.H = obj;
            this.J |= Integer.MIN_VALUE;
            return a.this.g(null, this);
        }
    }

    public a(e90.b bVar, h90.a aVar, InterfaceC2882d interfaceC2882d, j90.a aVar2, j jVar, w90.a aVar3) {
        Intrinsics.j(bVar, "cookieClient");
        Intrinsics.j(aVar, "kakaoClient");
        Intrinsics.j(interfaceC2882d, "storage");
        Intrinsics.j(aVar2, "oauthRepository");
        Intrinsics.j(jVar, "policyRepository");
        Intrinsics.j(aVar3, "accountRepository");
        this.cookieClient = bVar;
        this.kakaoClient = aVar;
        this.storage = interfaceC2882d;
        this.oauthRepository = aVar2;
        this.policyRepository = jVar;
        this.accountRepository = aVar3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r7.p(null, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (r7.j(r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009d, code lost:
    
        if (r6.i0(r0) == r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(i90.a r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) throws kotlin.NoWhenBranchMatchedException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.kakaopay.account.sdk.client.pay.a.b
            if (r0 == 0) goto L13
            r0 = r8
            com.kakaopay.account.sdk.client.pay.a$b r0 = (com.kakaopay.account.sdk.client.pay.a.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            com.kakaopay.account.sdk.client.pay.a$b r0 = new com.kakaopay.account.sdk.client.pay.a$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.C
            com.kakaopay.account.sdk.client.pay.a r6 = (com.kakaopay.account.sdk.client.pay.a) r6
            kotlin.ResultKt.b(r8)
            goto L64
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.b(r8)
            goto La0
        L3f:
            java.lang.Object r6 = r0.C
            com.kakaopay.account.sdk.client.pay.a r6 = (com.kakaopay.account.sdk.client.pay.a) r6
            kotlin.ResultKt.b(r8)
            goto L89
        L47:
            kotlin.ResultKt.b(r8)
            int[] r8 = com.kakaopay.account.sdk.client.pay.a.C0344a.a
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r5) goto L70
            if (r7 != r4) goto L6a
            k90.d r7 = r6.storage
            r0.C = r6
            r0.F = r3
            r8 = 0
            java.lang.Object r7 = r7.p(r8, r0)
            if (r7 != r1) goto L64
            goto L9f
        L64:
            e90.b r6 = r6.cookieClient
            r6.b()
            goto L8e
        L6a:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L70:
            com.kakaopay.account.sdk.client.a$a r7 = com.kakaopay.account.sdk.client.a.INSTANCE
            com.kakaopay.account.sdk.client.a r7 = r7.a()
            boolean r7 = r7.p()
            if (r7 == 0) goto L91
            k90.d r7 = r6.storage
            r0.C = r6
            r0.F = r5
            java.lang.Object r7 = r7.j(r0)
            if (r7 != r1) goto L89
            goto L9f
        L89:
            e90.b r6 = r6.cookieClient
            r6.b()
        L8e:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L91:
            n90.f$a r6 = ry0.C2995f.INSTANCE
            n90.f r6 = r6.a()
            r0.F = r4
            java.lang.Object r6 = r6.i0(r0)
            if (r6 != r1) goto La0
        L9f:
            return r1
        La0:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.pay.a.b(i90.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.kakaopay.shared.error.exception.PayKickOutException */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0270, code lost:
    
        if (r1 == r2) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0281 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:98:0x0273, B:18:0x0049, B:89:0x024c, B:91:0x0250, B:93:0x0256, B:95:0x025c, B:99:0x027a, B:100:0x0280, B:21:0x005b, B:86:0x0233, B:24:0x0071, B:80:0x0200, B:82:0x0208, B:101:0x0281, B:102:0x0287, B:28:0x008c, B:76:0x01e3, B:31:0x00b3, B:72:0x01b9, B:35:0x00ce, B:68:0x018e, B:38:0x00e8, B:64:0x0175, B:41:0x00fa, B:48:0x011d, B:50:0x0127, B:53:0x0136, B:56:0x0144, B:58:0x014a, B:103:0x0288, B:104:0x028e, B:52:0x012f, B:44:0x0103), top: B:111:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:98:0x0273, B:18:0x0049, B:89:0x024c, B:91:0x0250, B:93:0x0256, B:95:0x025c, B:99:0x027a, B:100:0x0280, B:21:0x005b, B:86:0x0233, B:24:0x0071, B:80:0x0200, B:82:0x0208, B:101:0x0281, B:102:0x0287, B:28:0x008c, B:76:0x01e3, B:31:0x00b3, B:72:0x01b9, B:35:0x00ce, B:68:0x018e, B:38:0x00e8, B:64:0x0175, B:41:0x00fa, B:48:0x011d, B:50:0x0127, B:53:0x0136, B:56:0x0144, B:58:0x014a, B:103:0x0288, B:104:0x028e, B:52:0x012f, B:44:0x0103), top: B:111:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012f A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:98:0x0273, B:18:0x0049, B:89:0x024c, B:91:0x0250, B:93:0x0256, B:95:0x025c, B:99:0x027a, B:100:0x0280, B:21:0x005b, B:86:0x0233, B:24:0x0071, B:80:0x0200, B:82:0x0208, B:101:0x0281, B:102:0x0287, B:28:0x008c, B:76:0x01e3, B:31:0x00b3, B:72:0x01b9, B:35:0x00ce, B:68:0x018e, B:38:0x00e8, B:64:0x0175, B:41:0x00fa, B:48:0x011d, B:50:0x0127, B:53:0x0136, B:56:0x0144, B:58:0x014a, B:103:0x0288, B:104:0x028e, B:52:0x012f, B:44:0x0103), top: B:111:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0208 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:98:0x0273, B:18:0x0049, B:89:0x024c, B:91:0x0250, B:93:0x0256, B:95:0x025c, B:99:0x027a, B:100:0x0280, B:21:0x005b, B:86:0x0233, B:24:0x0071, B:80:0x0200, B:82:0x0208, B:101:0x0281, B:102:0x0287, B:28:0x008c, B:76:0x01e3, B:31:0x00b3, B:72:0x01b9, B:35:0x00ce, B:68:0x018e, B:38:0x00e8, B:64:0x0175, B:41:0x00fa, B:48:0x011d, B:50:0x0127, B:53:0x0136, B:56:0x0144, B:58:0x014a, B:103:0x0288, B:104:0x028e, B:52:0x012f, B:44:0x0103), top: B:111:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x024c A[Catch: all -> 0x003a, PHI: r0 r1 r3 r4 r7
      0x024c: PHI (r0v38 kotlin.jvm.internal.Ref$ObjectRef) = (r0v35 kotlin.jvm.internal.Ref$ObjectRef), (r0v44 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:87:0x0249, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r1v34 java.lang.Object) = (r1v33 java.lang.Object), (r1v1 java.lang.Object) binds: [B:87:0x0249, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r3v37 com.kakaopay.account.sdk.client.pay.a) = (r3v34 com.kakaopay.account.sdk.client.pay.a), (r3v40 com.kakaopay.account.sdk.client.pay.a) binds: [B:87:0x0249, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r4v41 com.kakaopay.account.sdk.login.data.model.PaySceneType) = 
      (r4v38 com.kakaopay.account.sdk.login.data.model.PaySceneType)
      (r4v43 com.kakaopay.account.sdk.login.data.model.PaySceneType)
     binds: [B:87:0x0249, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x024c: PHI (r7v22 com.kakaopay.account.sdk.client.pay.a$c) = (r7v20 com.kakaopay.account.sdk.client.pay.a$c), (r7v23 com.kakaopay.account.sdk.client.pay.a$c) binds: [B:87:0x0249, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:98:0x0273, B:18:0x0049, B:89:0x024c, B:91:0x0250, B:93:0x0256, B:95:0x025c, B:99:0x027a, B:100:0x0280, B:21:0x005b, B:86:0x0233, B:24:0x0071, B:80:0x0200, B:82:0x0208, B:101:0x0281, B:102:0x0287, B:28:0x008c, B:76:0x01e3, B:31:0x00b3, B:72:0x01b9, B:35:0x00ce, B:68:0x018e, B:38:0x00e8, B:64:0x0175, B:41:0x00fa, B:48:0x011d, B:50:0x0127, B:53:0x0136, B:56:0x0144, B:58:0x014a, B:103:0x0288, B:104:0x028e, B:52:0x012f, B:44:0x0103), top: B:111:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r17, com.kakaopay.account.sdk.login.data.model.PaySceneType r18, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r19) throws com.kakaopay.shared.error.exception.PayKickOutException {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.pay.a.c(java.lang.String, com.kakaopay.account.sdk.login.data.model.PaySceneType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(q.c<Intent> launcher, Context context, PayOAuthLoginType payLoginType) {
        Intrinsics.j(launcher, "launcher");
        Intrinsics.j(context, "context");
        Intrinsics.j(payLoginType, "payLoginType");
        launcher.b(e.INSTANCE.a(context, new e.Input(payLoginType, PaySceneType.Login.D)));
    }

    public final void e(q.c<e.Input> launcher, PayOAuthLoginType payLoginType) {
        Intrinsics.j(launcher, "launcher");
        Intrinsics.j(payLoginType, "payLoginType");
        launcher.b(new e.Input(payLoginType, PaySceneType.Login.D));
    }

    public final Object f(PayIndependenceTokenEntity payIndependenceTokenEntity, String str, PaySceneType paySceneType, Continuation<? super PayIndependenceTokenEntity> continuation) {
        return this.oauthRepository.h(paySceneType, payIndependenceTokenEntity.getRefreshToken().getToken(), str, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ca, code lost:
    
        if (r9.e0(r10, r5, r2, r0) == r1) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d6 A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:97:0x01c5, B:77:0x0185, B:80:0x018c, B:82:0x0190, B:84:0x0199, B:86:0x019f, B:91:0x01ac, B:102:0x01cf, B:103:0x01d0, B:104:0x01d5, B:26:0x0078, B:50:0x011b, B:105:0x01d6, B:106:0x01db, B:46:0x0100), top: B:109:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018c A[Catch: all -> 0x007d, TryCatch #2 {all -> 0x007d, blocks: (B:97:0x01c5, B:77:0x0185, B:80:0x018c, B:82:0x0190, B:84:0x0199, B:86:0x019f, B:91:0x01ac, B:102:0x01cf, B:103:0x01d0, B:104:0x01d5, B:26:0x0078, B:50:0x011b, B:105:0x01d6, B:106:0x01db, B:46:0x0100), top: B:109:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ac A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #2 {all -> 0x007d, blocks: (B:97:0x01c5, B:77:0x0185, B:80:0x018c, B:82:0x0190, B:84:0x0199, B:86:0x019f, B:91:0x01ac, B:102:0x01cf, B:103:0x01d0, B:104:0x01d5, B:26:0x0078, B:50:0x011b, B:105:0x01d6, B:106:0x01db, B:46:0x0100), top: B:109:0x0022 }] */
    /* JADX WARN: Type inference failed for: r10v0, types: [i90.b] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.kakaopay.account.sdk.login.data.model.PaySceneType] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.kakaopay.account.sdk.client.pay.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.kakaopay.account.sdk.client.pay.a] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.kakaopay.account.sdk.client.pay.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v22, types: [Cy0.a] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Cy0.a] */
    /* JADX WARN: Type inference failed for: r9v35, types: [com.kakaopay.account.sdk.client.pay.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(i90.b r10, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sdk.client.pay.a.g(i90.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
