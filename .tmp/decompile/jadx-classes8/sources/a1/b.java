package a1;

import S2.j;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v1.K;

/* JADX INFO: compiled from: TalkColorPalette.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0003\"\u0018\u0010\b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0018\u0010\t\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007¨\u0006\n"}, d2 = {"Landroid/content/Context;", "Llr/a;", "d", "(Landroid/content/Context;)Llr/a;", "b", "c", "a", "Llr/a;", "cachedLightColorPalette", "cachedDarkColorPalette", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static a a;
    public static a b;

    public static final a a(Context context) {
        return new a(K.b(context.getColor(j.M1)), K.b(context.getColor(j.L1)), K.b(context.getColor(j.K1)), K.b(context.getColor(j.J1)), K.b(context.getColor(j.I1)), K.b(context.getColor(j.H1)), K.b(context.getColor(j.G1)), K.b(context.getColor(j.F1)), K.b(context.getColor(j.E1)), K.b(context.getColor(j.D1)), K.b(context.getColor(j.C1)), K.b(context.getColor(j.B1)), K.b(context.getColor(j.A1)), K.b(context.getColor(j.z1)), K.b(context.getColor(j.y1)), K.b(context.getColor(j.x1)), K.b(context.getColor(j.w1)), K.b(context.getColor(j.v1)), K.b(context.getColor(j.u1)), K.b(context.getColor(j.t1)), K.b(context.getColor(j.s1)), K.b(context.getColor(j.r1)), K.b(context.getColor(j.q1)), K.b(context.getColor(j.p1)), K.b(context.getColor(j.U1)), K.b(context.getColor(j.V1)), K.b(context.getColor(j.W1)), K.b(context.getColor(j.X1)), K.b(context.getColor(j.Y1)), K.b(context.getColor(j.R1)), K.b(context.getColor(j.Q1)), K.b(context.getColor(j.P1)), K.b(context.getColor(j.N1)), K.b(context.getColor(j.O1)), K.b(context.getColor(j.m1)), K.b(context.getColor(j.n1)), null);
    }

    public static final a b(Context context) {
        return new a(K.b(context.getColor(j.Z0)), K.b(context.getColor(j.Y0)), K.b(context.getColor(j.X0)), K.b(context.getColor(j.W0)), K.b(context.getColor(j.V0)), K.b(context.getColor(j.U0)), K.b(context.getColor(j.T0)), K.b(context.getColor(j.S0)), K.b(context.getColor(j.R0)), K.b(context.getColor(j.Q0)), K.b(context.getColor(j.P0)), K.b(context.getColor(j.O0)), K.b(context.getColor(j.N0)), K.b(context.getColor(j.M0)), K.b(context.getColor(j.L0)), K.b(context.getColor(j.K0)), K.b(context.getColor(j.J0)), K.b(context.getColor(j.I0)), K.b(context.getColor(j.H0)), K.b(context.getColor(j.G0)), K.b(context.getColor(j.F0)), K.b(context.getColor(j.E0)), K.b(context.getColor(j.D0)), K.b(context.getColor(j.C0)), K.b(context.getColor(j.h1)), K.b(context.getColor(j.i1)), K.b(context.getColor(j.j1)), K.b(context.getColor(j.k1)), K.b(context.getColor(j.l1)), K.b(context.getColor(j.e1)), K.b(context.getColor(j.d1)), K.b(context.getColor(j.c1)), K.b(context.getColor(j.a1)), K.b(context.getColor(j.b1)), K.b(context.getColor(j.z0)), K.b(context.getColor(j.A0)), null);
    }

    public static final a c(Context context) {
        Intrinsics.j(context, "<this>");
        a aVar = b;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a(context);
        b = aVarA;
        return aVarA;
    }

    public static final a d(Context context) {
        Intrinsics.j(context, "<this>");
        a aVar = a;
        if (aVar != null) {
            return aVar;
        }
        a aVarB = b(context);
        a = aVarB;
        return aVarB;
    }
}
