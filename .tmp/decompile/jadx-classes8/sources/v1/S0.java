package v1;

import F0.n;
import K1.I;
import M1.g;
import T1.v;
import android.content.res.Configuration;
import androidx.compose.foundation.e;
import androidx.compose.foundation.layout.W;
import androidx.compose.foundation.layout.Y;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import j2.h;
import j2.i;
import j2.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import y0.D;
import y0.M;
import y0.N;
import y0.c0;
import y0.u0;
import y0.x0;

/* JADX INFO: compiled from: TdlMenuPopup.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a`\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a)\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aN\u0010\u0018\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0002\b\rH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a9\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010!\u001a\u00020\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010&\u001a\u00020\u00162\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'\"\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)\"\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\"\u0014\u00100\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-\"\u0014\u00102\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-\"\u0014\u00104\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-\"\u0014\u00106\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010-\"\u0014\u00108\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010-¨\u0006<²\u0006\f\u0010:\u001a\u0002098\nX\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u0002098\nX\u008a\u0084\u0002"}, d2 = {"", "expanded", "Landroidx/compose/ui/d;", "modifier", "Lj2/j;", "offset", "Lkotlin/Function0;", "", "onDismissRequest", "Lo2/s;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s;", "Lkotlin/ExtensionFunctionType;", "content", "o", "(ZLandroidx/compose/ui/d;JLkotlin/jvm/functions/Function0;Lo2/s;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/l;II)V", "s", "(Landroidx/compose/ui/d;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;II)V", "Ly0/c0;", "expandedStates", "Landroidx/compose/runtime/p0;", "Landroidx/compose/ui/graphics/f;", "transformOriginState", "j", "(Ly0/c0;Landroidx/compose/runtime/p0;Landroidx/compose/ui/d;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/l;II)V", "", "text", "onClick", "LF0/n;", "interactionSource", "u", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/d;LF0/n;Landroidx/compose/runtime/l;II)V", "p", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/d;LF0/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;II)V", "Lj2/p;", "parentBounds", "menuBounds", "A", "(Lj2/p;Lj2/p;)J", "a", "J", "TdlMenuPopupDefaultOffset", "Lj2/h;", "b", "F", "TdlMenuPopupItemMinWidth", "c", "TdlMenuPopupItemMaxWidth", "d", "TdlMenuPopupSurfaceRadius", "e", "TdlMenuPopupShadowElevation", "f", "TdlMenuPopupTextItemHorizontalPadding", "g", "TdlMenuPopupTextItemVerticalPadding", "", "scale", "alpha", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class S0 {
    public static final long a;
    public static final float d;
    public static final float e;
    public static final float b = h.g(160);
    public static final float c = h.g(250);
    public static final float f = h.g(16);
    public static final float g = h.g(14);

    /* JADX INFO: compiled from: TdlMenuPopup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ androidx.compose.ui.d C;
        public final /* synthetic */ Function3<s, l, Integer, Unit> D;

        public a(androidx.compose.ui.d dVar, Function3<? super s, ? super l, ? super Integer, Unit> function3) {
            this.C = dVar;
            this.D = function3;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1260038208, i, -1, "com.kakao.talk.core.ui.compose.widget.MenuContent.<anonymous> (TdlMenuPopup.kt:240)");
            }
            androidx.compose.ui.d dVarF = e.f(W.c(y0.w(this.C, 0.0f, 0.0f, 0.0f, h.g(h.g(((Configuration) lVar.F(AndroidCompositionLocals_androidKt.f())).screenHeightDp) * 0.7f), 7, (Object) null), Y.Max), e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null);
            Function3<s, l, Integer, Unit> function3 = this.D;
            I iA = q.a(f.a.h(), o1.c.a.k(), lVar, 0);
            int iA2 = j.a(lVar, 0);
            x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarF);
            g.a aVar = g.c0;
            Function0 function0A = aVar.a();
            if (lVar.B() == null) {
                j.c();
            }
            lVar.k();
            if (lVar.z()) {
                lVar.T(function0A);
            } else {
                lVar.g();
            }
            l lVarA = z1.a(lVar);
            z1.c(lVarA, iA, aVar.c());
            z1.c(lVarA, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                lVarA.H(Integer.valueOf(iA2));
                lVarA.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA, dVarE, aVar.d());
            function3.invoke(t.a, lVar, 6);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: TdlMenuPopup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function3<u0.b<Boolean>, l, Integer, N<Float>> {
        public static final b C = new b();

        public final N<Float> a(u0.b<Boolean> bVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$animateFloat");
            lVar.s(1338516091);
            if (o.L()) {
                o.U(1338516091, i, -1, "com.kakao.talk.core.ui.compose.widget.MenuContent.<anonymous> (TdlMenuPopup.kt:218)");
            }
            x0 x0VarN = bVar.d(Boolean.FALSE, Boolean.TRUE) ? y0.j.n(30, 0, (D) null, 6, (Object) null) : y0.j.n(75, 0, (D) null, 6, (Object) null);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return x0VarN;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((u0.b) obj, (l) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: TdlMenuPopup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function3<u0.b<Boolean>, l, Integer, N<Float>> {
        public static final c C = new c();

        public final N<Float> a(u0.b<Boolean> bVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$animateFloat");
            lVar.s(1082987879);
            if (o.L()) {
                o.U(1082987879, i, -1, "com.kakao.talk.core.ui.compose.widget.MenuContent.<anonymous> (TdlMenuPopup.kt:196)");
            }
            x0 x0VarN = bVar.d(Boolean.FALSE, Boolean.TRUE) ? y0.j.n(120, 0, M.f(), 2, (Object) null) : y0.j.n(1, 74, (D) null, 4, (Object) null);
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return x0VarN;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((u0.b) obj, (l) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: TdlMenuPopup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Function2<l, Integer, Unit> {
        public final /* synthetic */ c0<Boolean> C;
        public final /* synthetic */ p0<androidx.compose.ui.graphics.f> D;
        public final /* synthetic */ androidx.compose.ui.d E;
        public final /* synthetic */ Function3<s, l, Integer, Unit> F;

        public d(c0<Boolean> c0Var, p0<androidx.compose.ui.graphics.f> p0Var, androidx.compose.ui.d dVar, Function3<? super s, ? super l, ? super Integer, Unit> function3) {
            this.C = c0Var;
            this.D = p0Var;
            this.E = dVar;
            this.F = function3;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-971354337, i, -1, "com.kakao.talk.core.ui.compose.widget.TdlMenuPopup.<anonymous> (TdlMenuPopup.kt:112)");
            }
            S0.j(this.C, this.D, this.E, this.F, lVar, c0.d | 48, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    static {
        float f2 = 8;
        a = i.a(h.g(f2), h.g(12));
        d = h.g(f2);
        e = h.g(f2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long A(j2.p r5, j2.p r6) {
        /*
            int r0 = r6.h()
            int r1 = r5.i()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.i()
            int r1 = r5.h()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.m()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.h()
            int r1 = r6.h()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.i()
            int r4 = r6.i()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.h()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.m()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.k()
            int r4 = r5.e()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.e()
            int r4 = r5.k()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.g()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.k()
            int r2 = r6.k()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.e()
            int r2 = r6.e()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.k()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r6 = r6.g()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = v1.C0.a(r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.A(j2.p, j2.p):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final y0.c0<java.lang.Boolean> r21, final androidx.compose.runtime.p0<androidx.compose.ui.graphics.f> r22, androidx.compose.ui.d r23, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.s, ? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.l r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.j(y0.c0, androidx.compose.runtime.p0, androidx.compose.ui.d, kotlin.jvm.functions.Function3, androidx.compose.runtime.l, int, int):void");
    }

    public static final float k(u1<Float> u1Var) {
        return ((Number) u1Var.getValue()).floatValue();
    }

    public static final Unit l(p0 p0Var, u1 u1Var, u1 u1Var2, androidx.compose.ui.graphics.c cVar) {
        Intrinsics.j(cVar, "$this$graphicsLayer");
        cVar.j(n(u1Var));
        cVar.k(n(u1Var));
        cVar.c(k(u1Var2));
        cVar.k0(((androidx.compose.ui.graphics.f) p0Var.getValue()).j());
        return Unit.a;
    }

    public static final Unit m(c0 c0Var, p0 p0Var, androidx.compose.ui.d dVar, Function3 function3, int i, int i2, l lVar, int i3) {
        j(c0Var, p0Var, dVar, function3, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final float n(u1<Float> u1Var) {
        return ((Number) u1Var.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(final boolean r24, androidx.compose.ui.d r25, long r26, kotlin.jvm.functions.Function0<kotlin.Unit> r28, o2.s r29, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.s, ? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.l r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.o(boolean, androidx.compose.ui.d, long, kotlin.jvm.functions.Function0, o2.s, kotlin.jvm.functions.Function3, androidx.compose.runtime.l, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.ui.d r24, F0.n r25, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.l r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.p(kotlin.jvm.functions.Function0, androidx.compose.ui.d, F0.n, kotlin.jvm.functions.Function2, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit q(T1.x xVar) {
        Intrinsics.j(xVar, "$this$semantics");
        v.n0(xVar, T1.i.b.a());
        return Unit.a;
    }

    public static final Unit r(Function0 function0, androidx.compose.ui.d dVar, n nVar, Function2 function2, int i, int i2, l lVar, int i3) {
        p(function0, dVar, nVar, function2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s(androidx.compose.ui.d r16, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.l r18, final int r19, final int r20) {
        /*
            r0 = r19
            r1 = r20
            r2 = 304499970(0x12264d02, float:5.2475284E-28)
            r3 = r18
            androidx.compose.runtime.l r13 = r3.A(r2)
            r3 = r1 & 1
            if (r3 == 0) goto L17
            r4 = r0 | 6
            r5 = r4
            r4 = r16
            goto L2b
        L17:
            r4 = r0 & 6
            if (r4 != 0) goto L28
            r4 = r16
            boolean r5 = r13.r(r4)
            if (r5 == 0) goto L25
            r5 = 4
            goto L26
        L25:
            r5 = 2
        L26:
            r5 = r5 | r0
            goto L2b
        L28:
            r4 = r16
            r5 = r0
        L2b:
            r6 = r1 & 2
            if (r6 == 0) goto L34
            r5 = r5 | 48
        L31:
            r7 = r17
            goto L46
        L34:
            r7 = r0 & 48
            if (r7 != 0) goto L31
            r7 = r17
            boolean r8 = r13.P(r7)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r5 = r5 | r8
        L46:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L59
            boolean r8 = r13.c()
            if (r8 != 0) goto L53
            goto L59
        L53:
            r13.m()
            r3 = r4
            r12 = r7
            goto La8
        L59:
            if (r3 == 0) goto L5e
            androidx.compose.ui.d$a r3 = androidx.compose.ui.d.z0
            goto L5f
        L5e:
            r3 = r4
        L5f:
            if (r6 == 0) goto L69
            mr.i r4 = v1.C2955i.a
            kotlin.jvm.functions.Function2 r4 = r4.a()
            r12 = r4
            goto L6a
        L69:
            r12 = r7
        L6a:
            boolean r4 = androidx.compose.runtime.o.L()
            if (r4 == 0) goto L76
            r4 = -1
            java.lang.String r6 = "com.kakao.talk.core.ui.compose.widget.TdlMenuPopupSurface (TdlMenuPopup.kt:172)"
            androidx.compose.runtime.o.U(r2, r5, r4, r6)
        L76:
            float r2 = v1.S0.d
            L0.f r4 = L0.g.c(r2)
            lr.e r2 = a1.e.a
            int r6 = a1.e.b
            lr.a r2 = r2.c(r13, r6)
            long r6 = r2.E()
            float r10 = v1.S0.e
            r2 = r5 & 14
            r8 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r8
            r8 = 29360128(0x1c00000, float:7.052966E-38)
            int r5 = r5 << r9
            r5 = r5 & r8
            r14 = r2 | r5
            r15 = 88
            r5 = r6
            r7 = 0
            r9 = 0
            r11 = 0
            a1.y0.a(r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15)
            boolean r2 = androidx.compose.runtime.o.L()
            if (r2 == 0) goto La8
            androidx.compose.runtime.o.T()
        La8:
            androidx.compose.runtime.S0 r2 = r13.C()
            if (r2 == 0) goto Lb6
            mr.P0 r4 = new mr.P0
            r4.<init>()
            r2.a(r4)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.s(androidx.compose.ui.d, kotlin.jvm.functions.Function2, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit t(androidx.compose.ui.d dVar, Function2 function2, int i, int i2, l lVar, int i3) {
        s(dVar, function2, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void u(final java.lang.String r27, final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.ui.d r29, F0.n r30, androidx.compose.runtime.l r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.S0.u(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.d, F0.n, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit v(T1.x xVar) {
        Intrinsics.j(xVar, "$this$semantics");
        v.n0(xVar, T1.i.b.a());
        return Unit.a;
    }

    public static final Unit w(String str, Function0 function0, androidx.compose.ui.d dVar, n nVar, int i, int i2, l lVar, int i3) {
        u(str, function0, dVar, nVar, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit x(p0 p0Var, p pVar, p pVar2) {
        Intrinsics.j(pVar, "parentBounds");
        Intrinsics.j(pVar2, "menuBounds");
        p0Var.setValue(androidx.compose.ui.graphics.f.b(A(pVar, pVar2)));
        return Unit.a;
    }

    public static final Unit y(boolean z, androidx.compose.ui.d dVar, long j, Function0 function0, o2.s sVar, Function3 function3, int i, int i2, l lVar, int i3) {
        o(z, dVar, j, function0, sVar, function3, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
