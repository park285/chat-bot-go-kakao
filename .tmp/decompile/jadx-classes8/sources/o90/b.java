package o90;

import iy0.s;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayAuthInfoImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0017\u0010\u0018R$\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0018R$\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0011\"\u0004\b\u001d\u0010\u0018R$\u0010!\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0018¨\u0006\""}, d2 = {"Lo90/b;", "Lo90/a;", "Ls90/b;", "prefStorage", "Lw90/a;", "payAccountRepository", "<init>", "(Ls90/b;Lw90/a;)V", "", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "g", "()V", "c", "", "i", "()Ljava/lang/String;", "a", "Ls90/b;", "b", "Lw90/a;", "value", "d", "(Ljava/lang/String;)V", "meHash", "getUuid", "k", "uuid", "j", "clientUserId", "e", "f", "loginType", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements o90.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final s90.b prefStorage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final w90.a payAccountRepository;

    /* JADX INFO: compiled from: PayAuthInfoImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakaopay.account.sdk.login.auth.PayAuthInfoImpl", f = "PayAuthInfoImpl.kt", l = {91}, m = "getMeHashChecked")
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
            return b.this.h(this);
        }
    }

    public b(s90.b bVar, w90.a aVar) {
        Intrinsics.j(bVar, "prefStorage");
        Intrinsics.j(aVar, "payAccountRepository");
        this.prefStorage = bVar;
        this.payAccountRepository = aVar;
    }

    @Override // o90.a
    public String a() {
        String strA = this.prefStorage.a();
        if (strA.length() != 0) {
            return strA;
        }
        String strI = i();
        this.prefStorage.l(strI);
        return strI;
    }

    @Override // o90.a
    public String b() {
        return this.prefStorage.b();
    }

    @Override // o90.a
    public void c() {
        j("");
    }

    @Override // o90.a
    public void d(String str) {
        Intrinsics.j(str, "value");
        this.prefStorage.d(str);
    }

    @Override // o90.a
    public String e() {
        return this.prefStorage.e();
    }

    @Override // o90.a
    public void f(String str) {
        Intrinsics.j(str, "value");
        this.prefStorage.f(str);
    }

    @Override // o90.a
    public void g() {
        k("");
    }

    @Override // o90.a
    public String getUuid() {
        String uuid = this.prefStorage.getUuid();
        if (uuid.length() != 0) {
            return uuid;
        }
        String strI = i();
        this.prefStorage.m(strI);
        return strI;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // o90.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof o90.b.a
            if (r0 == 0) goto L13
            r0 = r5
            o90.b$a r0 = (o90.b.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            o90.b$a r0 = new o90.b$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.C
            o90.b r4 = (o90.b) r4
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
            if (r0 != 0) goto L5e
            r4.d(r5)
            r4 = 0
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r4
        L5e:
            r4.d(r5)
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o90.b.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String i() {
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "toString(...)");
        return s.S(string, "-", "", false, 4, (Object) null);
    }

    public synchronized void j(String str) {
        Intrinsics.j(str, "value");
        this.prefStorage.l(str);
    }

    public synchronized void k(String str) {
        Intrinsics.j(str, "value");
        this.prefStorage.m(str);
    }
}
