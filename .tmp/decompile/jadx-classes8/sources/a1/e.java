package a1;

import N1.n0;
import R1.b;
import android.content.Context;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.kakao.talk.core.ui.compose.theme.c;
import com.kakao.talk.core.ui.compose.theme.d;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import v1.I;
import z0.r;

/* JADX INFO: compiled from: TalkTheme.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\b\b\u0001\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001e\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010 \u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000b¨\u0006!"}, d2 = {"Llr/e;", "", "<init>", "()V", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Llr/a;", "d", "(Lcom/kakao/talk/core/ui/widget/ColorMode;Landroidx/compose/runtime/l;I)Llr/a;", "", "h", "(Landroidx/compose/runtime/l;I)Z", "", "id", "Lv1/I;", "b", "(ILandroidx/compose/runtime/l;I)J", "customThemeColorResId", "alternativeColor", "a", "(IJLandroidx/compose/runtime/l;I)J", "Lz1/b;", "i", "(ILandroidx/compose/runtime/l;I)Lz1/b;", "c", "(Landroidx/compose/runtime/l;I)Llr/a;", "colorPalette", "f", "lightColorPalette", "e", "darkColorPalette", "g", "isCustomThemeApplied", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {
    public static final e a = new e();
    public static final int b = 0;

    /* JADX INFO: compiled from: TalkTheme.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayNight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final long a(int i, long j, l lVar, int i2) {
        if (o.L()) {
            o.U(952701936, i2, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.colorResource (TalkTheme.kt:207)");
        }
        if (g(lVar, (i2 >> 6) & 14)) {
            j = b(i, lVar, (i2 & 14) | ((i2 >> 3) & 112));
        }
        if (o.L()) {
            o.T();
        }
        return j;
    }

    public final long b(int i, l lVar, int i2) {
        int i3;
        l lVar2;
        I iK;
        long jY;
        if (o.L()) {
            o.U(872680999, i2, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.colorResource (TalkTheme.kt:160)");
        }
        c cVar = (c) lVar.F(m.d);
        if (cVar == null) {
            iK = null;
            i3 = i;
            lVar2 = lVar;
        } else {
            i3 = i;
            lVar2 = lVar;
            iK = I.k(cVar.b((Context) lVar.F(AndroidCompositionLocals_androidKt.g()), (Context) lVar.F(m.f), i3, lVar2, (i2 << 6) & 896));
        }
        if (iK == null) {
            lVar2.s(-1976495855);
            if (!((Boolean) lVar2.F(n0.a())).booleanValue()) {
                throw new IllegalStateException("No TalkThemeType provided");
            }
            jY = b.a(i3, lVar2, i2 & 14);
            lVar2.p();
        } else {
            jY = iK.y();
        }
        if (o.L()) {
            o.T();
        }
        return jY;
    }

    @JvmName
    public final a1.a c(l lVar, int i) {
        if (o.L()) {
            o.U(-372532285, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.<get-colorPalette> (TalkTheme.kt:94)");
        }
        a1.a aVarD = (a1.a) lVar.F(m.a);
        if (aVarD == null) {
            lVar.s(477306923);
            if (!((Boolean) lVar.F(n0.a())).booleanValue()) {
                throw new IllegalStateException("No LocalTalkColorPalette provided");
            }
            if (r.a(lVar, 0)) {
                lVar.s(335444250);
                aVarD = b.c((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
                lVar.p();
            } else {
                lVar.s(335528601);
                aVarD = b.d((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
                lVar.p();
            }
            lVar.p();
        }
        if (o.L()) {
            o.T();
        }
        return aVarD;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final a1.a d(ColorMode colorMode, l lVar, int i) throws NoWhenBranchMatchedException {
        a1.a aVarD;
        Intrinsics.j(colorMode, "colorMode");
        if (o.L()) {
            o.U(1668034076, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.getColorPalette (TalkTheme.kt:106)");
        }
        int i2 = a.a[colorMode.ordinal()];
        if (i2 == 1) {
            lVar.s(-439003734);
            aVarD = (a1.a) lVar.F(m.a);
            if (aVarD == null) {
                if (r.a(lVar, 0)) {
                    lVar.s(-438948492);
                    aVarD = b.c((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
                    lVar.p();
                } else {
                    lVar.s(-438872077);
                    aVarD = b.d((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
                    lVar.p();
                }
            }
            lVar.p();
        } else if (i2 == 2) {
            lVar.s(-438766739);
            aVarD = (a1.a) lVar.F(m.b);
            if (aVarD == null) {
                aVarD = b.d((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
            }
            lVar.p();
        } else {
            if (i2 != 3) {
                lVar.s(-1261088809);
                lVar.p();
                throw new NoWhenBranchMatchedException();
            }
            lVar.s(-438653713);
            aVarD = (a1.a) lVar.F(m.c);
            if (aVarD == null) {
                aVarD = b.c((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
            }
            lVar.p();
        }
        if (o.L()) {
            o.T();
        }
        return aVarD;
    }

    @JvmName
    public final a1.a e(l lVar, int i) {
        if (o.L()) {
            o.U(1067512471, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.<get-darkColorPalette> (TalkTheme.kt:133)");
        }
        a1.a aVarC = (a1.a) lVar.F(m.c);
        if (aVarC == null) {
            lVar.s(1130186176);
            if (!((Boolean) lVar.F(n0.a())).booleanValue()) {
                throw new IllegalStateException("No LocalTalkDarkColorPalette provided");
            }
            aVarC = b.c((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
            lVar.p();
        }
        if (o.L()) {
            o.T();
        }
        return aVarC;
    }

    @JvmName
    public final a1.a f(l lVar, int i) {
        if (o.L()) {
            o.U(928216617, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.<get-lightColorPalette> (TalkTheme.kt:121)");
        }
        a1.a aVarD = (a1.a) lVar.F(m.b);
        if (aVarD == null) {
            lVar.s(-647164230);
            if (!((Boolean) lVar.F(n0.a())).booleanValue()) {
                throw new IllegalStateException("No LocalTalkLightColorPalette provided");
            }
            aVarD = b.d((Context) lVar.F(AndroidCompositionLocals_androidKt.g()));
            lVar.p();
        }
        if (o.L()) {
            o.T();
        }
        return aVarD;
    }

    @JvmName
    public final boolean g(l lVar, int i) {
        if (o.L()) {
            o.U(-1546760665, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.<get-isCustomThemeApplied> (TalkTheme.kt:153)");
        }
        boolean zE = Intrinsics.e(lVar.F(m.d), d.c());
        if (o.L()) {
            o.T();
        }
        return zE;
    }

    public final boolean h(l lVar, int i) {
        if (o.L()) {
            o.U(-1423293870, i, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.isDark (TalkTheme.kt:147)");
        }
        boolean zBooleanValue = ((Boolean) lVar.F(m.e)).booleanValue();
        if (o.L()) {
            o.T();
        }
        return zBooleanValue;
    }

    public final z1.b i(int i, l lVar, int i2) {
        int i3;
        l lVar2;
        z1.b bVarA;
        lVar.s(1676795031);
        if (o.L()) {
            o.U(1676795031, i2, -1, "com.kakao.talk.core.ui.compose.theme.TalkTheme.painterResource (TalkTheme.kt:219)");
        }
        c cVar = (c) lVar.F(m.d);
        lVar.s(-237118415);
        if (cVar == null) {
            bVarA = null;
            i3 = i;
            lVar2 = lVar;
        } else {
            i3 = i;
            lVar2 = lVar;
            bVarA = cVar.a((Context) lVar.F(AndroidCompositionLocals_androidKt.g()), (Context) lVar.F(m.f), i3, lVar2, (i2 << 6) & 896);
        }
        lVar2.p();
        if (bVarA == null) {
            lVar2.s(-237112597);
            if (!((Boolean) lVar2.F(n0.a())).booleanValue()) {
                throw new IllegalStateException("No TalkThemeType provided");
            }
            bVarA = R1.e.c(i3, lVar2, i2 & 14);
            lVar2.p();
        }
        if (o.L()) {
            o.T();
        }
        lVar2.p();
        return bVarA;
    }
}
