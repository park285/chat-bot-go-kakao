package L80;

import com.kakaopay.account.sameci.data.request.SameCiAuthTransactionIdRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\bJ\u0010\u0010\u000b\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\bJ\u0010\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0004\b\r\u0010\bJ\u0010\u0010\u000e\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u000e\u0010\bJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\bJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LL80/d;", "LN80/a;", "LL80/c;", "sameCiRemoteDataSource", "<init>", "(LL80/c;)V", "LO80/b;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "f", "h", "LO80/a;", "g", "b", "", "authTransactionId", "", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "LO80/c;", "a", "LL80/c;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements N80.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final L80.c sameCiRemoteDataSource;

    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {15}, m = "getDuplicatedAccountCheck")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.e(this);
        }
    }

    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {19}, m = "getDuplicatedAccountMe")
    public static final class b extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.f(this);
        }
    }

    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {23}, m = "getDuplicatedAccountSecureMe")
    public static final class c extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.h(this);
        }
    }

    /* JADX INFO: renamed from: L80.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {27}, m = "postDuplicatedAccountAuthRequest")
    public static final class C0073d extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0073d(Continuation<? super C0073d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.g(this);
        }
    }

    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {31}, m = "postDuplicatedAccountDeactivationAuthRequest")
    public static final class e extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.b(this);
        }
    }

    /* JADX INFO: compiled from: SameCiRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sameci.data.SameCiRepositoryImpl", f = "SameCiRepositoryImpl.kt", l = {43}, m = "signupLimit")
    public static final class f extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return d.this.a(this);
        }
    }

    public d(L80.c cVar) {
        Intrinsics.j(cVar, "sameCiRemoteDataSource");
        this.sameCiRemoteDataSource = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super O80.SameCiSignupLimitEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.f
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$f r0 = (L80.d.f) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$f r0 = new L80.d$f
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiSignupLimitResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiSignupLimitResponse) r5
            O80.c r4 = L80.b.d(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.coroutines.Continuation<? super O80.SameCiAccountAuthRequestEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.e
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$e r0 = (L80.d.e) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$e r0 = new L80.d$e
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.c(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse) r5
            O80.a r4 = L80.b.b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // N80.a
    public Object c(String str, Continuation<? super Unit> continuation) {
        Object objE = this.sameCiRemoteDataSource.e(new SameCiAuthTransactionIdRequest(str), continuation);
        return objE == rx0.a.f() ? objE : Unit.a;
    }

    @Override // N80.a
    public Object d(Continuation<? super Unit> continuation) {
        Object objD = this.sameCiRemoteDataSource.d(continuation);
        return objD == rx0.a.f() ? objD : Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.coroutines.Continuation<? super O80.SameCiAccountCheckEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.a
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$a r0 = (L80.d.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$a r0 = new L80.d$a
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.b(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse) r5
            O80.b r4 = L80.b.c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(kotlin.coroutines.Continuation<? super com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.b
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$b r0 = (L80.d.b) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$b r0 = new L80.d$b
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.f(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse) r5
            com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity r4 = L80.b.e(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(kotlin.coroutines.Continuation<? super O80.SameCiAccountAuthRequestEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.C0073d
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$d r0 = (L80.d.C0073d) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$d r0 = new L80.d$d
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.h(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse) r5
            O80.a r4 = L80.b.b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.g(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // N80.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(kotlin.coroutines.Continuation<? super com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof L80.d.c
            if (r0 == 0) goto L13
            r0 = r5
            L80.d$c r0 = (L80.d.c) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            L80.d$c r0 = new L80.d$c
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
            L80.c r4 = r4.sameCiRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.g(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse r5 = (com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse) r5
            com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity r4 = L80.b.e(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: L80.d.h(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
