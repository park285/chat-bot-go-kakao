package U80;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\bJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\bJ\u0010\u0010\u0018\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0018\u0010\bJ\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001b\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, d2 = {"LU80/b;", "LW80/h;", "LU80/a;", "remote", "<init>", "(LU80/a;)V", "LW80/d;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LO80/b;", "d", "LW80/a;", "f", "LW80/e;", "b", "LW80/c;", "c", "", "authTransactionId", "LW80/b;", "i", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LW80/i;", "e", "a", "h", "LW80/f;", "g", "LU80/a;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements W80.h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final U80.a remote;

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {25}, m = "checkDuplicatedAccount")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    /* JADX INFO: renamed from: U80.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {33}, m = "checkSwitchingCondition")
    public static final class C0175b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0175b(Continuation<? super C0175b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.b(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {41}, m = "confirmAuthForCurrentAccount")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.i(null, this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {53}, m = "confirmAuthForExistAccount")
    public static final class d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.h(null, this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {29}, m = "getSwitchAccountDisplayId")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.f(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {57}, m = "getUnmaskExistAccount")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.g(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {21}, m = "isSwitchingAvailable")
    public static final class g extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.j(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {37}, m = "requestAuthForCurrentAccount")
    public static final class h extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.c(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {49}, m = "requestAuthForExistAccount")
    public static final class i extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRepositoryImpl", f = "PayAccountSwitchingRepositoryImpl.kt", l = {45}, m = "requestSwitch")
    public static final class j extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return b.this.e(this);
        }
    }

    public b(U80.a aVar) {
        Intrinsics.j(aVar, "remote");
        this.remote = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingAuthRequestEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.i
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$i r0 = (U80.b.i) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$i r0 = new U80.b$i
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse) r5
            W80.c r4 = W80.g.c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingCheckConditionEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.C0175b
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$b r0 = (U80.b.C0175b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$b r0 = new U80.b$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.b(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse) r5
            W80.e r4 = W80.g.f(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingAuthRequestEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.h
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$h r0 = (U80.b.h) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$h r0 = new U80.b$h
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.c(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse) r5
            W80.c r4 = W80.g.c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.coroutines.Continuation<? super O80.SameCiAccountCheckEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.a
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$a r0 = (U80.b.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$a r0 = new U80.b$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.d(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse) r5
            O80.b r4 = L80.b.c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingRequestEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.j
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$j r0 = (U80.b.j) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$j r0 = new U80.b$j
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.e(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRequestResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRequestResponse) r5
            W80.i r4 = W80.g.h(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(kotlin.coroutines.Continuation<? super W80.AccountSwitchingDisplayIdEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.e
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$e r0 = (U80.b.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$e r0 = new U80.b$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.f(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingDisplayIdResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingDisplayIdResponse) r5
            W80.a r4 = W80.g.a(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingExistAccountEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.f
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$f r0 = (U80.b.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$f r0 = new U80.b$f
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.g(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingUnmaskExistIdResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingUnmaskExistIdResponse) r5
            W80.f r4 = W80.g.g(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(java.lang.String r5, kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingAuthConfirmEntity> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof U80.b.d
            if (r0 == 0) goto L13
            r0 = r6
            U80.b$d r0 = (U80.b.d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$d r0 = new U80.b$d
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            U80.a r4 = r4.remote
            com.kakaopay.account.sameci.switching.data.SwitchingAuthConfirmRequest r6 = new com.kakaopay.account.sameci.switching.data.SwitchingAuthConfirmRequest
            r6.<init>(r5)
            r0.E = r3
            java.lang.Object r6 = r4.i(r6, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse r6 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse) r6
            W80.b r4 = W80.g.b(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(java.lang.String r5, kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingAuthConfirmEntity> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof U80.b.c
            if (r0 == 0) goto L13
            r0 = r6
            U80.b$c r0 = (U80.b.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$c r0 = new U80.b$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r6)
            U80.a r4 = r4.remote
            com.kakaopay.account.sameci.switching.data.SwitchingAuthConfirmRequest r6 = new com.kakaopay.account.sameci.switching.data.SwitchingAuthConfirmRequest
            r6.<init>(r5)
            r0.E = r3
            java.lang.Object r6 = r4.h(r6, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse r6 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse) r6
            W80.b r4 = W80.g.b(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.i(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // W80.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object j(kotlin.coroutines.Continuation<? super W80.PayAccountSwitchingAvailabilityEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof U80.b.g
            if (r0 == 0) goto L13
            r0 = r5
            U80.b$g r0 = (U80.b.g) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            U80.b$g r0 = new U80.b$g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r5)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r5)
            U80.a r4 = r4.remote
            r0.E = r3
            java.lang.Object r5 = r4.j(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAvailabilityResponse r5 = (com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAvailabilityResponse) r5
            W80.d r4 = W80.g.d(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: U80.b.j(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
