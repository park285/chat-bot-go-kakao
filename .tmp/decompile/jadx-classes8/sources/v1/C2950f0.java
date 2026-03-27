package v1;

import R1.b;
import a1.X;
import a1.e;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.w;
import androidx.compose.ui.d;
import h3.C3036b;
import iq.EnumC2825b;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v1.C2950f0;

/* JADX INFO: renamed from: mr.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdProgressIndicator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lmr/g0;", "progressIndicatorSize", "Lmr/h0;", "progressIndicatorStyle", "Landroidx/compose/ui/d;", "modifier", "", "progress", "", "b", "(Lmr/g0;Lmr/h0;Landroidx/compose/ui/d;FLandroidx/compose/runtime/l;II)V", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C2950f0 {
    public static final void b(final InterfaceC2952g0 interfaceC2952g0, final InterfaceC2954h0 interfaceC2954h0, d dVar, float f, l lVar, final int i, final int i2) {
        int i3;
        Intrinsics.j(interfaceC2952g0, "progressIndicatorSize");
        Intrinsics.j(interfaceC2954h0, "progressIndicatorStyle");
        l lVarA = lVar.A(-341022942);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.r(interfaceC2952g0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(interfaceC2954h0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.r(dVar) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= lVarA.v(f) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                dVar = d.z0;
            }
            if (i5 != 0) {
                f = 0.0f;
            }
            if (o.L()) {
                o.U(-341022942, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdProgressIndicator (TdProgressIndicator.kt:32)");
            }
            w.b(new D0[0], c.e(1728432738, true, new a(interfaceC2954h0, dVar, interfaceC2952g0, f), lVarA, 54), lVarA, 48);
            if (o.L()) {
                o.T();
            }
        }
        final d dVar2 = dVar;
        final float f2 = f;
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: mr.c0
                public final Object invoke(Object obj, Object obj2) {
                    return C2950f0.c(interfaceC2952g0, interfaceC2954h0, dVar2, f2, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(InterfaceC2952g0 interfaceC2952g0, InterfaceC2954h0 interfaceC2954h0, d dVar, float f, int i, int i2, l lVar, int i3) {
        b(interfaceC2952g0, interfaceC2954h0, dVar, f, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: mr.f0$a */
    /* JADX INFO: compiled from: TdProgressIndicator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ InterfaceC2954h0 C;
        public final /* synthetic */ d D;
        public final /* synthetic */ InterfaceC2952g0 E;
        public final /* synthetic */ float F;

        public a(InterfaceC2954h0 interfaceC2954h0, d dVar, InterfaceC2952g0 interfaceC2952g0, float f) {
            this.C = interfaceC2954h0;
            this.D = dVar;
            this.E = interfaceC2952g0;
            this.F = f;
        }

        public final void c(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1728432738, i, -1, "com.kakao.talk.core.ui.compose.widget.TdProgressIndicator.<anonymous> (TdProgressIndicator.kt:34)");
            }
            EnumC2956i0 type = this.C.getType();
            EnumC2956i0 enumC2956i0 = EnumC2956i0.Circle;
            if (type == enumC2956i0 && this.C.b()) {
                lVar.s(1612766326);
                d dVarI = y0.i(y0.x(C3036b.a(this.D, C3036b.b(lVar, 0)), this.E.a()), this.E.a());
                e eVar = e.a;
                X.c(dVarI, eVar.b(this.C.a(), lVar, 48), this.E.b(), eVar.b(this.C.c(), lVar, 48), 0, lVar, 0, 16);
                lVar.p();
            } else if (this.C.getType() == enumC2956i0) {
                lVar.s(1613367757);
                d dVarI2 = y0.i(y0.x(C3036b.a(this.D, C3036b.b(lVar, 0)), this.E.a()), this.E.a());
                e eVar2 = e.a;
                long jB = eVar2.b(this.C.a(), lVar, 48);
                long jB2 = eVar2.b(this.C.c(), lVar, 48);
                float fB = this.E.b();
                lVar.s(-86486620);
                boolean zV = lVar.v(this.F);
                final float f = this.F;
                Object objN = lVar.N();
                if (zV || objN == l.a.a()) {
                    objN = new Function0() { // from class: mr.d0
                        public final Object invoke() {
                            return Float.valueOf(C2950f0.a.d(f));
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                X.b((Function0) objN, dVarI2, jB, fB, jB2, 0, 0.0f, lVar, 0, 96);
                lVar.p();
            } else if (this.C.getType() == EnumC2956i0.Linear && this.C.b()) {
                lVar.s(1614043991);
                d dVarI3 = y0.i(y0.h(C3036b.a(this.D, C3036b.b(lVar, 0)), 0.0f, 1, (Object) null), this.E.b());
                e eVar3 = e.a;
                X.e(dVarI3, eVar3.b(this.C.a(), lVar, 48), eVar3.b(this.C.c(), lVar, 48), 0, 0.0f, lVar, 0, 24);
                lVar.p();
            } else {
                lVar.s(1614482114);
                d dVarI4 = y0.i(y0.h(C3036b.a(this.D, C3036b.b(lVar, 0)), 0.0f, 1, (Object) null), this.E.b());
                long jA = b.a(this.C.a(), lVar, 0);
                long jA2 = b.a(this.C.c(), lVar, 0);
                lVar.s(-86454300);
                boolean zV2 = lVar.v(this.F);
                final float f2 = this.F;
                Object objN2 = lVar.N();
                if (zV2 || objN2 == l.a.a()) {
                    objN2 = new Function0() { // from class: mr.e0
                        public final Object invoke() {
                            return Float.valueOf(C2950f0.a.i(f2));
                        }
                    };
                    lVar.H(objN2);
                }
                lVar.p();
                X.d((Function0) objN2, dVarI4, jA, jA2, 0, 0.0f, (Function1) null, lVar, 0, 112);
                lVar.p();
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }

        public static final float d(float f) {
            return f;
        }

        public static final float i(float f) {
            return f;
        }
    }
}
