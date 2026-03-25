package t90;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayAccountRepositoryImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lt90/a;", "Lw90/a;", "Lq90/a;", "payAccountRemoteDataSource", "<init>", "(Lq90/a;)V", "Lp90/o;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lq90/a;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements w90.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final q90.a payAccountRemoteDataSource;

    /* JADX INFO: renamed from: t90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayAccountRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.data.repository.PayAccountRepositoryImpl", f = "PayAccountRepositoryImpl.kt", l = {19}, m = "meHash")
    public static final class C0493a extends ContinuationImpl {
        public /* synthetic */ Object C;
        public int E;

        public C0493a(Continuation<? super C0493a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return a.this.a(this);
        }
    }

    public a(q90.a aVar) {
        Intrinsics.j(aVar, "payAccountRemoteDataSource");
        this.payAccountRemoteDataSource = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation<? super p90.PayMeHashEntity> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof t90.a.C0493a
            if (r0 == 0) goto L13
            r0 = r5
            t90.a$a r0 = (t90.a.C0493a) r0
            int r1 = r0.E
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.E = r1
            goto L18
        L13:
            t90.a$a r0 = new t90.a$a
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
            q90.a r4 = r4.payAccountRemoteDataSource
            r0.E = r3
            java.lang.Object r5 = r4.a(r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            com.kakaopay.account.sdk.login.data.net.response.PayMeHashResponse r5 = (com.kakaopay.account.sdk.login.data.net.response.PayMeHashResponse) r5
            p90.o r4 = u90.a.c(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: t90.a.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
