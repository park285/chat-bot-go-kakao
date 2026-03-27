package ry0;

import Xq.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ry0.InterfaceC1119a;

/* JADX INFO: renamed from: Vp.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Available1.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"LVp/b;", "LVp/a;", "<init>", "()V", "", "value", "", "d", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LVp/a$b;", "type", "", "p", "(LVp/a$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "h", "g", "j", "n", "available", "f", "(I)Z", "o", "()I", "defaultAvailable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1125b implements InterfaceC1119a {
    public static final C1125b a = new C1125b();

    /* JADX INFO: renamed from: Vp.b$a */
    /* JADX INFO: compiled from: Available1.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.Available1Impl", f = "Available1.kt", l = {150}, m = "isOn")
    public static final class a extends ContinuationImpl {
        public Object C;
        public Object D;
        public /* synthetic */ Object E;
        public int G;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.E = obj;
            this.G |= Integer.MIN_VALUE;
            return C1125b.this.p(null, this);
        }
    }

    @Override // ry0.InterfaceC1119a
    public boolean a() {
        return InterfaceC1119a.C0180a.f(this);
    }

    @Override // ry0.InterfaceC1119a
    public boolean b() {
        return InterfaceC1119a.C0180a.e(this);
    }

    @Override // ry0.InterfaceC1119a
    public boolean c() {
        return InterfaceC1119a.C0180a.d(this);
    }

    @Override // ry0.InterfaceC1119a
    public Object d(int i, Continuation<? super Unit> continuation) {
        Object obj = y2.C.C().a().set(Boxing.d(i), continuation);
        return obj == rx0.a.f() ? obj : Unit.a;
    }

    @Override // ry0.InterfaceC1119a
    public boolean e() {
        return InterfaceC1119a.C0180a.c(this);
    }

    @Override // ry0.InterfaceC1119a
    public boolean f(int available) {
        InterfaceC1119a.b bVar = InterfaceC1119a.b.VOIP_RECEIVE_MASK;
        return (available & bVar.getMask()) == bVar.getMask();
    }

    @Override // ry0.InterfaceC1119a
    public Object g(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.PC_SETTINGS_AVAILABLE_MASK, continuation);
    }

    @Override // ry0.InterfaceC1119a
    public Object h(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.LOCATION_ENABLED_MASK, continuation);
    }

    @Override // ry0.InterfaceC1119a
    public boolean i() {
        return InterfaceC1119a.C0180a.a(this);
    }

    @Override // ry0.InterfaceC1119a
    public Object j(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.MY_WALLET_AVAILABLE_MASK, continuation);
    }

    @Override // ry0.InterfaceC1119a
    public Object k(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.SYNC_CONTACT_TO_PC_MASK, continuation);
    }

    @Override // ry0.InterfaceC1119a
    public Object l(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.AUTO_RESENDABLE, continuation);
    }

    @Override // ry0.InterfaceC1119a
    public boolean m() {
        return InterfaceC1119a.C0180a.b(this);
    }

    @Override // ry0.InterfaceC1119a
    public Object n(Continuation<? super Boolean> continuation) {
        return p(InterfaceC1119a.b.GROUPCALL_AVAILABLE_MASK, continuation);
    }

    public final int o() {
        return InterfaceC1119a.b.USE_BLOCKING_CONNECTION.getMask();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object p(ry0.InterfaceC1119a.b r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ry0.C1125b.a
            if (r0 == 0) goto L13
            r0 = r6
            Vp.b$a r0 = (ry0.C1125b.a) r0
            int r1 = r0.G
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.G = r1
            goto L18
        L13:
            Vp.b$a r0 = new Vp.b$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.E
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.G
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r4 = r0.D
            r5 = r4
            Vp.a$b r5 = (ry0.InterfaceC1119a.b) r5
            java.lang.Object r4 = r0.C
            Vp.b r4 = (ry0.C1125b) r4
            kotlin.ResultKt.b(r6)
            goto L58
        L32:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3a:
            kotlin.ResultKt.b(r6)
            Xq.y2 r6 = Xq.y2.C
            Xq.n1 r6 = r6.C()
            Z40.b r6 = r6.a()
            uy0.g r6 = r6.invoke()
            r0.C = r4
            r0.D = r5
            r0.G = r3
            java.lang.Object r6 = uy0.i.G(r6, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L61
            int r4 = r6.intValue()
            goto L65
        L61:
            int r4 = r4.o()
        L65:
            int r6 = r5.getMask()
            r4 = r4 & r6
            int r5 = r5.getMask()
            if (r4 != r5) goto L71
            goto L72
        L71:
            r3 = 0
        L72:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.a(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1125b.p(Vp.a$b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
