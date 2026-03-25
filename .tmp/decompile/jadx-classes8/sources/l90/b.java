package l90;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2995f;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayUserProviderImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Ll90/b;", "Ll90/a;", "Lk90/d;", "storage", "Lw90/a;", "payAccountRepository", "<init>", "(Lk90/d;Lw90/a;)V", "", "b", "()Ljava/lang/String;", "hash", "", "d", "(Ljava/lang/String;)V", "a", "()V", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk90/d;", "Lw90/a;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements l90.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2882d storage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final w90.a payAccountRepository;

    /* JADX INFO: compiled from: PayUserProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.client.user.PayUserProviderImpl", f = "PayUserProviderImpl.kt", l = {39}, m = "fetchHashAndChangedUser")
    public static final class a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return b.this.c(this);
        }
    }

    public b(InterfaceC2882d interfaceC2882d, w90.a aVar) {
        Intrinsics.j(interfaceC2882d, "storage");
        Intrinsics.j(aVar, "payAccountRepository");
        this.storage = interfaceC2882d;
        this.payAccountRepository = aVar;
    }

    @Override // l90.a
    public void a() {
        if (com.kakaopay.account.sdk.client.a.INSTANCE.a().p()) {
            this.storage.d(null);
        } else {
            C2995f.INSTANCE.a().Z();
        }
    }

    @Override // l90.a
    public String b() {
        if (!com.kakaopay.account.sdk.client.a.INSTANCE.a().p()) {
            return C2995f.INSTANCE.a().u();
        }
        String strB = this.storage.b();
        return strB == null ? "" : strB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // l90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof l90.b.a
            if (r0 == 0) goto L13
            r0 = r5
            l90.b$a r0 = (l90.b.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            l90.b$a r0 = new l90.b$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            l90.b r4 = (l90.b) r4
            kotlin.ResultKt.b(r5)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r5)
            w90.a r5 = r4.payAccountRepository
            r0.C = r4
            r0.F = r3
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            p90.o r5 = (p90.PayMeHashEntity) r5
            java.lang.String r5 = r5.getResult()
            java.lang.String r0 = r4.b()
            boolean r0 = kotlin.jvm.internal.Intrinsics.e(r5, r0)
            r0 = r0 ^ r3
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.a(r0)
            r0.getClass()
            r4.d(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l90.b.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void d(String hash) {
        Intrinsics.j(hash, "hash");
        this.storage.d(hash);
    }
}
