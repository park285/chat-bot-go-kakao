package ry0;

import Xq.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import ry0.InterfaceC1126c;

/* JADX INFO: renamed from: Vp.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Available2.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u0019\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"LVp/d;", "LVp/c;", "<init>", "()V", "", "value", "", "e", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LVp/c$b;", "type", "", "w", "(LVp/c$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "u", "l", "h", "m", "s", "c", "f", "q", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1136d implements InterfaceC1126c {
    public static final C1136d a = new C1136d();

    /* JADX INFO: renamed from: Vp.d$a */
    /* JADX INFO: compiled from: Available2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.Available2Impl", f = "Available2.kt", l = {222}, m = "isOn")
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
            return C1136d.this.w(null, this);
        }
    }

    /* JADX INFO: renamed from: Vp.d$b */
    /* JADX INFO: compiled from: Available2.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.core.flag.Available2Impl", f = "Available2.kt", l = {239, 239}, m = "isSnowFallEnabled")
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
            return C1136d.this.h(this);
        }
    }

    @Override // ry0.InterfaceC1126c
    public Object a(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_TALK_SHARE_LOG, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean b() {
        return InterfaceC1126c.a.i(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object c(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_OPENLINK, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean d() {
        return InterfaceC1126c.a.b(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object e(long j, Continuation<? super Unit> continuation) {
        Object obj = y2.C.C().b().set(Boxing.e(j), continuation);
        return obj == rx0.a.f() ? obj : Unit.a;
    }

    @Override // ry0.InterfaceC1126c
    public Object f(Continuation<? super Boolean> continuation) {
        return Kp.a.isNotMarketNorRealBuild ? Boxing.a(true) : w(InterfaceC1126c.b.USE_OPENLINK_FLOATING_BANNER, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public Object g(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_PROFILE_SENDING, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ry0.InterfaceC1126c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ry0.C1136d.b
            if (r0 == 0) goto L13
            r0 = r6
            Vp.d$b r0 = (ry0.C1136d.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Vp.d$b r0 = new Vp.d$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.D
            java.lang.Object r1 = rx0.a.f()
            int r2 = r0.F
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.b(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.C
            Vp.d r5 = (ry0.C1136d) r5
            kotlin.ResultKt.b(r6)
            goto L58
        L3c:
            kotlin.ResultKt.b(r6)
            Xq.y2 r6 = Xq.y2.C
            Xq.l2 r6 = r6.L()
            Z40.a r6 = r6.e0()
            uy0.g r6 = r6.invoke()
            r0.C = r5
            r0.F = r4
            java.lang.Object r6 = uy0.i.G(r6, r0)
            if (r6 != r1) goto L58
            goto L6d
        L58:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L6f
            Vp.c$b r6 = ry0.InterfaceC1126c.b.USE_SNOWFALL
            r2 = 0
            r0.C = r2
            r0.F = r3
            java.lang.Object r5 = r5.w(r6, r0)
            if (r5 != r1) goto L6e
        L6d:
            return r1
        L6e:
            return r5
        L6f:
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1136d.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ry0.InterfaceC1126c
    public Object i(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_GAME_MSG_ONLY_FRIEND, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean j() {
        return InterfaceC1126c.a.c(this);
    }

    @Override // ry0.InterfaceC1126c
    public boolean k() {
        return InterfaceC1126c.a.e(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object l(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_ADD_URLS_EXTRA, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public Object m(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_S2_EVENTS, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean n() {
        return InterfaceC1126c.a.g(this);
    }

    @Override // ry0.InterfaceC1126c
    public boolean o() {
        return InterfaceC1126c.a.f(this);
    }

    @Override // ry0.InterfaceC1126c
    public boolean p() {
        return InterfaceC1126c.a.h(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object q(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_SCRAP, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean r() {
        return InterfaceC1126c.a.d(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object s(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_SHARP_SEARCH, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean t() {
        return InterfaceC1126c.a.j(this);
    }

    @Override // ry0.InterfaceC1126c
    public Object u(Continuation<? super Boolean> continuation) {
        return w(InterfaceC1126c.b.USE_DIGITAL_ITEM_FRIENDS_EMOJI, continuation);
    }

    @Override // ry0.InterfaceC1126c
    public boolean v() {
        return InterfaceC1126c.a.a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object w(ry0.InterfaceC1126c.b r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof ry0.C1136d.a
            if (r0 == 0) goto L13
            r0 = r7
            Vp.d$a r0 = (ry0.C1136d.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Vp.d$a r0 = new Vp.d$a
            r0.<init>(r7)
        L18:
            java.lang.Object r5 = r0.D
            java.lang.Object r7 = rx0.a.f()
            int r1 = r0.F
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r6 = r0.C
            Vp.c$b r6 = (ry0.InterfaceC1126c.b) r6
            kotlin.ResultKt.b(r5)
            goto L51
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.b(r5)
            Xq.y2 r5 = Xq.y2.C
            Xq.n1 r5 = r5.C()
            Z40.a r5 = r5.b()
            uy0.g r5 = r5.invoke()
            r0.C = r6
            r0.F = r2
            java.lang.Object r5 = uy0.i.G(r5, r0)
            if (r5 != r7) goto L51
            return r7
        L51:
            java.lang.Number r5 = (java.lang.Number) r5
            long r0 = r5.longValue()
            long r3 = r6.getMask()
            long r0 = r0 & r3
            long r5 = r6.getMask()
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L65
            goto L66
        L65:
            r2 = 0
        L66:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1136d.w(Vp.c$b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
