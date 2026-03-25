package t90;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import w90.j;

/* JADX INFO: compiled from: PayPolicyRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lt90/f;", "Lw90/j;", "Lq90/d;", "payPolicyRemoteDataSource", "<init>", "(Lq90/d;)V", "", "tokenTransactionId", "policyTransactionId", "Lcom/kakaopay/account/sdk/login/data/net/response/PayPolicyTransactionResponse;", "f", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lq90/d;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q90.d payPolicyRemoteDataSource;

    /* JADX INFO: compiled from: PayPolicyRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayPolicyRepositoryImpl", f = "PayPolicyRepositoryImpl.kt", l = {20}, m = "requestPolicy")
    public static final class a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return f.this.f(null, null, this);
        }
    }

    public f(q90.d dVar) {
        Intrinsics.j(dVar, "payPolicyRemoteDataSource");
        this.payPolicyRemoteDataSource = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(java.lang.String r5, java.lang.String r6, kotlin.coroutines.Continuation<? super com.kakaopay.account.sdk.login.data.net.response.PayPolicyTransactionResponse> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof t90.f.a
            if (r0 == 0) goto L13
            r0 = r7
            t90.f$a r0 = (t90.f.a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.f$a r0 = new t90.f$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.C
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.E
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.b(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.b(r7)
            q90.d r4 = r4.payPolicyRemoteDataSource
            retrofit2.d r4 = r4.a(r5, r6)
            r0.E = r3
            java.lang.Object r7 = ry0.C2991b.a(r4, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            retrofit2.w r7 = (retrofit2.w) r7
            java.lang.Object r4 = r7.a()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.f.f(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
