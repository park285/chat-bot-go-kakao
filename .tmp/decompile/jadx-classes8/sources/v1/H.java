package v1;

import F0.n;
import L0.f;
import V1.B;
import V1.V;
import a1.E0;
import a1.G;
import a1.a0;
import a1.c;
import a1.c0;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c2.e;
import com.kakao.talk.core.ui.widget.ColorMode;
import g2.h;
import g2.j;
import g2.k;
import g2.q;
import g2.s;
import g2.t;
import h3.C3036b;
import iq.EnumC2825b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s50.b;
import v1.H;
import v1.I;
import v1.t0;
import x1.g;

/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001au\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u0019\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010 \u001a\u00020\f*\u00020\nH\u0002¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\f*\u00020\nH\u0002¢\u0006\u0004\b\"\u0010!¨\u0006#²\u0006\f\u0010\u0018\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "text", "Lmr/I;", "buttonSize", "Lmr/K;", "buttonStyle", "Landroidx/compose/ui/d;", "modifier", "Lmr/A;", "buttonIcon", "", "enabled", "isGentleClickEnable", "Lkotlin/Function0;", "", "onClick", "e", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Ljava/lang/String;Lmr/I;Lmr/K;Landroidx/compose/ui/d;Lmr/A;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "LV1/d;", "annotatedText", "d", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Ljava/lang/String;LV1/d;Lmr/I;Lmr/K;Landroidx/compose/ui/d;Lmr/A;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "isPressed", "i", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Lmr/A;Lmr/K;ZZLandroidx/compose/runtime/l;II)V", "", "contentColor", "La1/a0;", "q", "(ILandroidx/compose/runtime/l;II)La1/a0;", "o", "(Lmr/A;)Z", "p", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class H {

    /* JADX INFO: compiled from: TdButton.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ d C;
        public final /* synthetic */ n D;
        public final /* synthetic */ I E;
        public final /* synthetic */ K F;
        public final /* synthetic */ ColorMode G;
        public final /* synthetic */ boolean H;
        public final /* synthetic */ Function0<Unit> I;
        public final /* synthetic */ boolean J;
        public final /* synthetic */ u1<Boolean> K;
        public final /* synthetic */ A L;
        public final /* synthetic */ V1.d M;
        public final /* synthetic */ String N;

        /* JADX INFO: renamed from: mr.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TdButton.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0441a implements Function3<v0, l, Integer, Unit> {
            public final /* synthetic */ A C;
            public final /* synthetic */ K D;
            public final /* synthetic */ boolean E;
            public final /* synthetic */ I F;
            public final /* synthetic */ V1.d G;
            public final /* synthetic */ String H;
            public final /* synthetic */ ColorMode I;
            public final /* synthetic */ u1<Boolean> J;

            public C0441a(A a, K k, boolean z, I i, V1.d dVar, String str, ColorMode colorMode, u1<Boolean> u1Var) {
                this.C = a;
                this.D = k;
                this.E = z;
                this.F = i;
                this.G = dVar;
                this.H = str;
                this.I = colorMode;
                this.J = u1Var;
            }

            public final void a(v0 v0Var, l lVar, int i) {
                Unit unit;
                l lVar2 = lVar;
                Intrinsics.j(v0Var, "$this$Button");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(130159391, i, -1, "com.kakao.talk.core.ui.compose.widget.TdButton.<anonymous>.<anonymous> (TdButton.kt:156)");
                }
                lVar2.s(-2025058634);
                A a = this.C;
                if (a != null && H.o(a)) {
                    H.i(null, this.C, this.D, this.E, H.g(this.J), lVar, 0, 1);
                    lVar2 = lVar;
                    A0.a(y0.x(d.z0, this.F.f()), lVar2, 0);
                }
                lVar2.p();
                V1.d dVar = this.G;
                lVar2.s(-2025046069);
                if (dVar == null) {
                    unit = null;
                } else {
                    I i2 = this.F;
                    K k = this.D;
                    ColorMode colorMode = this.I;
                    boolean z = this.E;
                    V1.d dVar2 = this.G;
                    u1<Boolean> u1Var = this.J;
                    V vM = ((V) lVar2.F(E0.d())).M(new V(k.d((Context) lVar2.F(AndroidCompositionLocals_androidKt.g()), colorMode).b(z, H.g(u1Var), lVar2, 0), i2.e(), E.D.d(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (k) null, (t0) null, (g) null, j.b.a(), 0, 0L, (q) null, (B) null, (h) null, 0, 0, (s) null, 16744440, (DefaultConstructorMarker) null));
                    E0.c(dVar2, (d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, k.a(), (j) null, 0L, t.a.b(), false, 1, 0, (Map) null, (Function1) null, vM, lVar, 0, 3120, 120574);
                    lVar2 = lVar;
                    unit = Unit.a;
                }
                lVar2.p();
                lVar2.s(-2025045913);
                if (unit == null) {
                    String str = this.H;
                    if (str == null) {
                        str = "";
                    }
                    V vM2 = ((V) lVar2.F(E0.d())).M(new V(this.D.d((Context) lVar2.F(AndroidCompositionLocals_androidKt.g()), this.I).b(this.E, H.g(this.J), lVar2, 0), this.F.e(), E.D.d(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (k) null, (t0) null, (g) null, j.b.a(), 0, 0L, (q) null, (B) null, (h) null, 0, 0, (s) null, 16744440, (DefaultConstructorMarker) null));
                    E0.b(str, (d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, this.D.a(), (j) null, 0L, t.a.b(), false, 1, 0, (Function1) null, vM2, lVar, 0, 3120, 55038);
                    lVar2 = lVar;
                }
                lVar2.p();
                A a2 = this.C;
                if (a2 != null && H.p(a2)) {
                    A0.a(y0.x(d.z0, this.F.f()), lVar2, 0);
                    H.i(this.I, this.C, this.D, this.E, H.g(this.J), lVar2, 0, 0);
                }
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((v0) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public a(d dVar, n nVar, I i, K k, ColorMode colorMode, boolean z, Function0<Unit> function0, boolean z2, u1<Boolean> u1Var, A a, V1.d dVar2, String str) {
            this.C = dVar;
            this.D = nVar;
            this.E = i;
            this.F = k;
            this.G = colorMode;
            this.H = z;
            this.I = function0;
            this.J = z2;
            this.K = u1Var;
            this.L = a;
            this.M = dVar2;
            this.N = str;
        }

        public static final Unit c(boolean z, Function0 function0) {
            if (!z || b.c(0L, 1, (Object) null)) {
                function0.invoke();
            }
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-211038961, i, -1, "com.kakao.talk.core.ui.compose.widget.TdButton.<anonymous> (TdButton.kt:125)");
            }
            d dVarA = C3036b.a(y0.a(androidx.compose.foundation.d.b(this.C, this.D, c0.c(false, 0.0f, 0L, 7, (Object) null)), j2.h.g(1), this.E.b()), C3036b.b(lVar, 0));
            k0 k0VarB = i0.b(this.E.c(), this.E.d());
            TdButtonStroke tdButtonStrokeC = this.F.c((Context) lVar.F(AndroidCompositionLocals_androidKt.g()), this.G);
            lVar.s(228304127);
            z0.j jVarA = tdButtonStrokeC == null ? null : z0.k.a(tdButtonStrokeC.getStrokeWidth(), tdButtonStrokeC.getStrokeColor().b(this.J, H.g(this.K), lVar, 0));
            lVar.p();
            c cVarE = this.F.e(this.G, lVar, 0);
            I i2 = this.E;
            f fVarF = i2 instanceof InterfaceC2973r0 ? L0.g.f() : L0.g.c(i2.a());
            lVar.s(228288270);
            boolean zU = lVar.u(this.H) | lVar.r(this.I);
            final boolean z = this.H;
            final Function0<Unit> function0 = this.I;
            Object objN = lVar.N();
            if (zU || objN == l.a.a()) {
                objN = new Function0() { // from class: mr.G
                    public final Object invoke() {
                        return H.a.c(z, function0);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            boolean z2 = this.J;
            a1.f.a((Function0) objN, dVarA, z2, fVarF, cVarE, (a1.e) null, jVarA, k0VarB, (n) null, j1.c.e(130159391, true, new C0441a(this.L, this.F, z2, this.E, this.M, this.N, this.G, this.K), lVar, 54), lVar, 805306368, 288);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final com.kakao.talk.core.ui.widget.ColorMode r20, java.lang.String r21, V1.d r22, final v1.I r23, final v1.K r24, final androidx.compose.ui.d r25, v1.A r26, boolean r27, boolean r28, final kotlin.jvm.functions.Function0<kotlin.Unit> r29, androidx.compose.runtime.l r30, final int r31, final int r32) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.H.d(com.kakao.talk.core.ui.widget.ColorMode, java.lang.String, V1.d, mr.I, mr.K, androidx.compose.ui.d, mr.A, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final com.kakao.talk.core.ui.widget.ColorMode r18, final java.lang.String r19, final v1.I r20, final v1.K r21, final androidx.compose.ui.d r22, v1.A r23, boolean r24, boolean r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.l r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.H.e(com.kakao.talk.core.ui.widget.ColorMode, java.lang.String, mr.I, mr.K, androidx.compose.ui.d, mr.A, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit f(ColorMode colorMode, String str, I i, K k, d dVar, A a2, boolean z, boolean z2, Function0 function0, int i2, int i3, l lVar, int i4) {
        e(colorMode, str, i, k, dVar, a2, z, z2, function0, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final boolean g(u1<Boolean> u1Var) {
        return ((Boolean) u1Var.getValue()).booleanValue();
    }

    public static final Unit h(ColorMode colorMode, String str, V1.d dVar, I i, K k, d dVar2, A a2, boolean z, boolean z2, Function0 function0, int i2, int i3, l lVar, int i4) {
        d(colorMode, str, dVar, i, k, dVar2, a2, z, z2, function0, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final void i(ColorMode colorMode, final A a2, final K k, final boolean z, final boolean z2, l lVar, final int i, final int i2) {
        int i3;
        l lVarA = lVar.A(-507196900);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.r(colorMode) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(a2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.r(k) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= lVarA.u(z) ? 2048 : 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= lVarA.u(z2) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        }
        if ((i3 & 9363) == 9362 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                colorMode = ColorMode.DayNight;
            }
            if (o.L()) {
                o.U(-507196900, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdButtonIcon (TdButton.kt:219)");
            }
            TdSquareButtonIcon tdSquareButtonIcon = a2 instanceof TdSquareButtonIcon ? (TdSquareButtonIcon) a2 : null;
            if (tdSquareButtonIcon != null) {
                tdSquareButtonIcon.b();
            }
            G.b(R1.e.c(a2.getResourceId(), lVarA, 0), a2.getContentDescription(), y0.i(d.z0, j2.h.g(14)), k.d((Context) lVarA.F(AndroidCompositionLocals_androidKt.g()), colorMode).b(z, z2, lVarA, (i3 >> 9) & 126), lVarA, 0, 0);
            if (o.L()) {
                o.T();
            }
        }
        final ColorMode colorMode2 = colorMode;
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: mr.F
                public final Object invoke(Object obj, Object obj2) {
                    return H.j(colorMode2, a2, k, z, z2, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit j(ColorMode colorMode, A a2, K k, boolean z, boolean z2, int i, int i2, l lVar, int i3) {
        i(colorMode, a2, k, z, z2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final boolean o(A a2) {
        return a2.getDirection() == B.Left;
    }

    public static final boolean p(A a2) {
        return a2.getDirection() == B.Right;
    }

    public static final a0 q(int i, l lVar, int i2, int i3) {
        lVar.s(1656285268);
        if ((i3 & 1) != 0) {
            i = S2.j.T;
        }
        if (o.L()) {
            o.U(1656285268, i2, -1, "com.kakao.talk.core.ui.compose.widget.tdButtonRippleConfiguration (TdButton.kt:236)");
        }
        long jA = R1.b.a(i, lVar, i2 & 14);
        float fR = I.r(jA);
        a0 a0Var = new a0(jA, new Z0.e(fR, fR, fR, fR), (DefaultConstructorMarker) null);
        if (o.L()) {
            o.T();
        }
        lVar.p();
        return a0Var;
    }
}
