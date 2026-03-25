package Cr;

import IZ.a2;
import S2.i;
import S2.j;
import S2.p;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import com.kakao.talk.activity.i;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdChip;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TdResourceManager.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010\u0019J+\u0010 \u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b \u0010\u0017J'\u0010!\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b!\u0010\u0019J-\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\"\u0010\u0017J\u001d\u0010#\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b'\u0010$J#\u0010(\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b(\u0010&J-\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b0\u00101J5\u00105\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u0002022\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020/¢\u0006\u0004\b5\u00106J7\u00109\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u00108\u001a\u00020\u000f¢\u0006\u0004\b9\u0010:J7\u0010;\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u00108\u001a\u00020\u000f¢\u0006\u0004\b;\u0010:¨\u0006<"}, d2 = {"LCr/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/ui/widget/TdChip$b$f;", "type", "", "", "Landroid/content/res/ColorStateList;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/TdChip$b$f;)Ljava/util/Map;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "isTransparentBackground", "a", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lcom/kakao/talk/core/ui/widget/ColorMode;Z)Landroid/content/res/ColorStateList;", "Lkotlin/Function0;", "LIZ/a2;", "themeManager", "m", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lkotlin/jvm/functions/Function0;)Landroid/content/res/ColorStateList;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lcom/kakao/talk/core/ui/widget/ColorMode;)Landroid/content/res/ColorStateList;", "n", "i", "(Landroid/content/Context;)Landroid/content/res/ColorStateList;", "r", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/TdChip$b$f;LIZ/a2;)Landroid/content/res/ColorStateList;", "l", "s", "e", "p", "f", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Landroid/content/res/ColorStateList;", "q", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)Landroid/content/res/ColorStateList;", "c", "o", "Lcom/kakao/talk/core/ui/widget/TdChip$b$e;", "size", "Lcom/kakao/talk/core/ui/widget/TdChip$b$a;", "shape", "Lcom/kakao/talk/core/ui/widget/TdChip$c;", "align", "", "t", "(Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lcom/kakao/talk/core/ui/widget/TdChip$b$e;Lcom/kakao/talk/core/ui/widget/TdChip$b$a;Lcom/kakao/talk/core/ui/widget/TdChip$c;)I", "Lcom/kakao/talk/core/ui/widget/TdChip$b$d;", "chipIconShape", "originPaddingStart", "u", "(Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lcom/kakao/talk/core/ui/widget/TdChip$b$e;Lcom/kakao/talk/core/ui/widget/TdChip$b$d;Lcom/kakao/talk/core/ui/widget/TdChip$b$a;I)I", "isChecked", "isBlurMode", "j", "(Lcom/kakao/talk/core/ui/widget/TdChip$b$f;Lcom/kakao/talk/core/ui/widget/TdChip$b$e;ZLcom/kakao/talk/core/ui/widget/ColorMode;Z)I", "g", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final b a = new b();

    /* JADX INFO: compiled from: TdResourceManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;
        public static final /* synthetic */ int[] e;
        public static final /* synthetic */ int[] f;

        static {
            int[] iArr = new int[ColorMode.values().length];
            try {
                iArr[ColorMode.DayOnly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColorMode.NightOnly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColorMode.DayNight.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[TdChip.b.f.values().length];
            try {
                iArr2[TdChip.b.f.Tab.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TdChip.b.f.Curation.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TdChip.b.f.Option.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            b = iArr2;
            int[] iArr3 = new int[TdChip.b.a.values().length];
            try {
                iArr3[TdChip.b.a.Rectangle.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[TdChip.b.a.Square.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[TdChip.b.a.Circle.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[TdChip.b.a.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            c = iArr3;
            int[] iArr4 = new int[TdChip.b.e.values().length];
            try {
                iArr4[TdChip.b.e.XLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[TdChip.b.e.Large.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[TdChip.b.e.Medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[TdChip.b.e.Small.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            d = iArr4;
            int[] iArr5 = new int[TdChip.c.values().length];
            try {
                iArr5[TdChip.c.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[TdChip.c.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr5[TdChip.c.Both.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            e = iArr5;
            int[] iArr6 = new int[TdChip.b.d.values().length];
            try {
                iArr6[TdChip.b.d.Ellipse.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[TdChip.b.d.RoundedRect.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            f = iArr6;
        }
    }

    public static /* synthetic */ int h(b bVar, TdChip.b.f fVar, TdChip.b.e eVar, boolean z, ColorMode colorMode, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return bVar.g(fVar, eVar, z, colorMode, z2);
    }

    public static /* synthetic */ int k(b bVar, TdChip.b.f fVar, TdChip.b.e eVar, boolean z, ColorMode colorMode, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return bVar.j(fVar, eVar, z, colorMode, z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList a(Context context, TdChip.b.f type, ColorMode colorMode, boolean isTransparentBackground) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(colorMode, "colorMode");
        int i3 = a.b[type.ordinal()];
        if (i3 == 1) {
            if (isTransparentBackground) {
                i = j.B2;
            } else {
                int i4 = a.a[colorMode.ordinal()];
                i = i4 != 1 ? i4 != 2 ? j.r2 : j.t2 : j.s2;
            }
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{S2.b.b(context, j.l0, colorMode), D2.b.getColor(context, i)});
        }
        if (i3 == 2) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(S2.b.b(context, j.V, colorMode));
            Intrinsics.g(colorStateListValueOf);
            return colorStateListValueOf;
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (isTransparentBackground) {
            i2 = j.B2;
        } else {
            int i5 = a.a[colorMode.ordinal()];
            i2 = i5 != 1 ? i5 != 2 ? j.r2 : j.t2 : j.s2;
        }
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(D2.b.getColor(context, i2));
        Intrinsics.g(colorStateListValueOf2);
        return colorStateListValueOf2;
    }

    public final ColorStateList b(Context context, TdChip.b.f type, ColorMode colorMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(colorMode, "colorMode");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{0, S2.b.b(context, j.a0, colorMode)});
        }
        if (i != 3) {
            return null;
        }
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[]{-16842912, i.a}, new int[0]};
        int iB = S2.b.b(context, j.Y, colorMode);
        int i2 = j.l0;
        return new ColorStateList(iArr, new int[]{iB, S2.b.b(context, i2, colorMode), S2.b.b(context, i2, colorMode), S2.b.b(context, j.a0, colorMode)});
    }

    public final ColorStateList c(Context context, ColorMode colorMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorMode, "colorMode");
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[0]}, new int[]{S2.b.b(context, j.c0, colorMode), S2.b.b(context, j.l0, colorMode), S2.b.b(context, j.f0, colorMode)});
    }

    public final Map<String, ColorStateList> d(Context context, TdChip.b.f type) {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        if (type != TdChip.b.f.Tab) {
            return w.j();
        }
        int i = i50.b.a.d() ? 23 : 40;
        int[][] iArr = {new int[]{R.attr.state_checked}, new int[0]};
        int i2 = j.L1;
        Pair pairA = TuplesKt.a("backgroundColor", new ColorStateList(iArr, new int[]{D2.b.getColor(context, i2), c50.b.b(Color.parseColor("#A5A5A5"), i)}));
        int[][] iArr2 = {new int[]{R.attr.state_checked}, new int[0]};
        int i3 = j.U1;
        Pair pairA2 = TuplesKt.a("textColor", new ColorStateList(iArr2, new int[]{D2.b.getColor(context, i3), D2.b.getColor(context, i2)}));
        int[][] iArr3 = {new int[]{R.attr.state_checked}, new int[0]};
        int i4 = j.z1;
        return w.p(new Pair[]{pairA, pairA2, TuplesKt.a("borderColor", new ColorStateList(iArr3, new int[]{D2.b.getColor(context, i4), D2.b.getColor(context, i4)})), TuplesKt.a("rippleColor", new ColorStateList(new int[][]{new int[0]}, new int[]{c50.b.b(Color.parseColor("#4B4B4B"), i)})), TuplesKt.a("chipIconTintColor", new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{D2.b.getColor(context, i3), D2.b.getColor(context, j.h1)}))});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList e(Context context, TdChip.b.f type, ColorMode colorMode) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(colorMode, "colorMode");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{S2.b.b(context, j.u0, colorMode), S2.b.b(context, j.l0, colorMode)});
        }
        if (i != 2) {
            if (i == 3) {
                return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{S2.b.b(context, j.d0, colorMode), S2.b.b(context, j.l0, colorMode)});
            }
            throw new NoWhenBranchMatchedException();
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(S2.b.b(context, j.l0, colorMode));
        Intrinsics.i(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }

    public final ColorStateList f(Context context, ColorMode colorMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(colorMode, "colorMode");
        int i = i.a;
        int[][] iArr = {new int[]{-16842910}, new int[]{i, R.attr.state_checked}, new int[]{i, -16842912}, new int[]{R.attr.state_checked}, new int[0]};
        int iB = S2.b.b(context, j.c0, colorMode);
        int i2 = j.l0;
        return new ColorStateList(iArr, new int[]{iB, S2.b.b(context, i2, colorMode), S2.b.b(context, i2, colorMode), S2.b.b(context, i2, colorMode), S2.b.b(context, j.e0, colorMode)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int g(TdChip.b.f type, TdChip.b.e size, boolean isChecked, ColorMode colorMode, boolean isBlurMode) throws NoWhenBranchMatchedException {
        Intrinsics.j(type, "type");
        Intrinsics.j(size, "size");
        Intrinsics.j(colorMode, "colorMode");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            int i2 = a.d[size.ordinal()];
            if (i2 == 1) {
                if (isBlurMode) {
                    return p.n0;
                }
                int i3 = a.a[colorMode.ordinal()];
                if (i3 == 1) {
                    return p.l0;
                }
                if (i3 == 2) {
                    return p.n0;
                }
                if (i3 == 3) {
                    return p.o0;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 == 2) {
                int i4 = a.a[colorMode.ordinal()];
                if (i4 == 1) {
                    return p.T;
                }
                if (i4 == 2) {
                    return p.V;
                }
                if (i4 == 3) {
                    return p.W;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 == 3) {
                int i5 = a.a[colorMode.ordinal()];
                if (i5 == 1) {
                    return p.Z;
                }
                if (i5 == 2) {
                    return p.b0;
                }
                if (i5 == 3) {
                    return p.c0;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = a.a[colorMode.ordinal()];
            if (i6 == 1) {
                return p.f0;
            }
            if (i6 == 2) {
                return p.h0;
            }
            if (i6 == 3) {
                return p.i0;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i != 3) {
            return -1;
        }
        int i7 = a.d[size.ordinal()];
        if (i7 == 2) {
            if (isChecked) {
                int i8 = a.a[colorMode.ordinal()];
                if (i8 == 1) {
                    return p.m;
                }
                if (i8 == 2) {
                    return p.q;
                }
                if (i8 == 3) {
                    return p.t;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i9 = a.a[colorMode.ordinal()];
            if (i9 == 1) {
                return p.l;
            }
            if (i9 == 2) {
                return p.p;
            }
            if (i9 == 3) {
                return p.s;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i7 == 3) {
            if (isChecked) {
                int i10 = a.a[colorMode.ordinal()];
                if (i10 == 1) {
                    return p.y;
                }
                if (i10 == 2) {
                    return p.C;
                }
                if (i10 == 3) {
                    return p.F;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i11 = a.a[colorMode.ordinal()];
            if (i11 == 1) {
                return p.x;
            }
            if (i11 == 2) {
                return p.B;
            }
            if (i11 == 3) {
                return p.E;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i7 != 4) {
            return -1;
        }
        if (isChecked) {
            int i12 = a.a[colorMode.ordinal()];
            if (i12 == 1) {
                return p.J;
            }
            if (i12 == 2) {
                return p.N;
            }
            if (i12 == 3) {
                return p.Q;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i13 = a.a[colorMode.ordinal()];
        if (i13 == 1) {
            return p.I;
        }
        if (i13 == 2) {
            return p.M;
        }
        if (i13 == 3) {
            return p.P;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ColorStateList i(Context context) {
        Intrinsics.j(context, "context");
        return new ColorStateList(new int[][]{new int[0]}, new int[]{D2.b.getColor(context, j.p2)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int j(TdChip.b.f type, TdChip.b.e size, boolean isChecked, ColorMode colorMode, boolean isBlurMode) throws NoWhenBranchMatchedException {
        Intrinsics.j(type, "type");
        Intrinsics.j(size, "size");
        Intrinsics.j(colorMode, "colorMode");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            int i2 = a.d[size.ordinal()];
            if (i2 == 1) {
                if (isBlurMode) {
                    return p.m0;
                }
                int i3 = a.a[colorMode.ordinal()];
                if (i3 == 1) {
                    return p.k0;
                }
                if (i3 == 2) {
                    return p.m0;
                }
                if (i3 == 3) {
                    return p.j0;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 == 2) {
                int i4 = a.a[colorMode.ordinal()];
                if (i4 == 1) {
                    return p.S;
                }
                if (i4 == 2) {
                    return p.U;
                }
                if (i4 == 3) {
                    return p.R;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 == 3) {
                int i5 = a.a[colorMode.ordinal()];
                if (i5 == 1) {
                    return p.Y;
                }
                if (i5 == 2) {
                    return p.a0;
                }
                if (i5 == 3) {
                    return p.X;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            int i6 = a.a[colorMode.ordinal()];
            if (i6 == 1) {
                return p.e0;
            }
            if (i6 == 2) {
                return p.g0;
            }
            if (i6 == 3) {
                return p.d0;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i == 2) {
            int i7 = a.d[size.ordinal()];
            if (i7 == 3) {
                int i8 = a.a[colorMode.ordinal()];
                if (i8 == 1) {
                    return p.e;
                }
                if (i8 == 2) {
                    return p.f;
                }
                if (i8 == 3) {
                    return p.d;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (i7 != 4) {
                int i9 = a.a[colorMode.ordinal()];
                if (i9 == 1) {
                    return p.e;
                }
                if (i9 == 2) {
                    return p.f;
                }
                if (i9 == 3) {
                    return p.d;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i10 = a.a[colorMode.ordinal()];
            if (i10 == 1) {
                return p.h;
            }
            if (i10 == 2) {
                return p.i;
            }
            if (i10 == 3) {
                return p.g;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i11 = a.d[size.ordinal()];
        if (i11 == 2) {
            if (isChecked) {
                int i12 = a.a[colorMode.ordinal()];
                if (i12 == 1) {
                    return p.n;
                }
                if (i12 == 2) {
                    return p.r;
                }
                if (i12 == 3) {
                    return p.u;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i13 = a.a[colorMode.ordinal()];
            if (i13 == 1) {
                return p.k;
            }
            if (i13 == 2) {
                return p.o;
            }
            if (i13 == 3) {
                return p.j;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i11 == 3) {
            if (isChecked) {
                int i14 = a.a[colorMode.ordinal()];
                if (i14 == 1) {
                    return p.z;
                }
                if (i14 == 2) {
                    return p.D;
                }
                if (i14 == 3) {
                    return p.F;
                }
                throw new NoWhenBranchMatchedException();
            }
            int i15 = a.a[colorMode.ordinal()];
            if (i15 == 1) {
                return p.w;
            }
            if (i15 == 2) {
                return p.A;
            }
            if (i15 == 3) {
                return p.v;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i11 != 4) {
            return -1;
        }
        if (isChecked) {
            int i16 = a.a[colorMode.ordinal()];
            if (i16 == 1) {
                return p.K;
            }
            if (i16 == 2) {
                return p.O;
            }
            if (i16 == 3) {
                return p.Q;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i17 = a.a[colorMode.ordinal()];
        if (i17 == 1) {
            return p.H;
        }
        if (i17 == 2) {
            return p.L;
        }
        if (i17 == 3) {
            return p.G;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList l(Context context, TdChip.b.f type, ColorMode colorMode) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(colorMode, "colorMode");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{S2.b.b(context, j.u0, colorMode), S2.b.b(context, j.l0, colorMode)});
        }
        if (i != 2) {
            if (i == 3) {
                return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{S2.b.b(context, j.c0, colorMode), S2.b.b(context, j.l0, colorMode)});
            }
            throw new NoWhenBranchMatchedException();
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(S2.b.b(context, j.l0, colorMode));
        Intrinsics.i(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList m(Context context, TdChip.b.f type, Function0<a2> themeManager) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(themeManager, "themeManager");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null), 0});
        }
        if (i == 2) {
            return new ColorStateList(new int[][]{new int[0]}, new int[]{c50.b.b(a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null), 10)});
        }
        if (i == 3) {
            return new ColorStateList(new int[][]{new int[0]}, new int[]{0});
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ColorStateList n(Context context, TdChip.b.f type, Function0<a2> themeManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(themeManager, "themeManager");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{0, c50.b.b(a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null), 20)});
        }
        if (i != 3) {
            return null;
        }
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[]{-16842912, S2.i.a}, new int[0]};
        a2 a2Var = (a2) themeManager.invoke();
        int i2 = m00.b.l;
        return new ColorStateList(iArr, new int[]{c50.b.b(a2.B(a2Var, context, i2, 0, (i.a) null, 12, (Object) null), 10), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), c50.b.b(a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), 20)});
    }

    public final ColorStateList o(Context context, Function0<a2> themeManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(themeManager, "themeManager");
        int[][] iArr = {new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[0]};
        a2 a2Var = (a2) themeManager.invoke();
        int i = m00.b.l;
        return new ColorStateList(iArr, new int[]{c50.b.b(a2.B(a2Var, context, i, 0, (i.a) null, 12, (Object) null), 30), a2.B((a2) themeManager.invoke(), context, i, 0, (i.a) null, 12, (Object) null), c50.b.b(a2.B((a2) themeManager.invoke(), context, i, 0, (i.a) null, 12, (Object) null), 60)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList p(Context context, TdChip.b.f type, Function0<a2> themeManager) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(themeManager, "themeManager");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{a2.B((a2) themeManager.invoke(), context, m00.b.c, 0, (i.a) null, 12, (Object) null), a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null)});
        }
        if (i == 2) {
            return null;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int[][] iArr = {new int[]{-16842910}, new int[0]};
        a2 a2Var = (a2) themeManager.invoke();
        int i2 = m00.b.l;
        return new ColorStateList(iArr, new int[]{c50.b.b(a2.B(a2Var, context, i2, 0, (i.a) null, 12, (Object) null), 30), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null)});
    }

    public final ColorStateList q(Context context, Function0<a2> themeManager) {
        Intrinsics.j(context, "context");
        Intrinsics.j(themeManager, "themeManager");
        int i = S2.i.a;
        int[][] iArr = {new int[]{-16842910}, new int[]{i, R.attr.state_checked}, new int[]{i, -16842912}, new int[]{R.attr.state_checked}, new int[0]};
        a2 a2Var = (a2) themeManager.invoke();
        int i2 = m00.b.l;
        return new ColorStateList(iArr, new int[]{c50.b.b(a2.B(a2Var, context, i2, 0, (i.a) null, 12, (Object) null), 30), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), c50.b.b(a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null), 50)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList r(Context context, TdChip.b.f type, a2 themeManager) throws NoWhenBranchMatchedException {
        int iJ;
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(themeManager, "themeManager");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            iJ = c50.b.j(8);
        } else if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            iJ = c50.b.j(8);
        } else {
            iJ = c50.b.j(6);
        }
        return new ColorStateList(new int[][]{new int[0]}, new int[]{c50.b.b(a2.B(themeManager, context, m00.b.l, 0, (i.a) null, 12, (Object) null), iJ)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final ColorStateList s(Context context, TdChip.b.f type, Function0<a2> themeManager) throws NoWhenBranchMatchedException {
        Intrinsics.j(context, "context");
        Intrinsics.j(type, "type");
        Intrinsics.j(themeManager, "themeManager");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            return new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{a2.B((a2) themeManager.invoke(), context, m00.b.c, 0, (i.a) null, 12, (Object) null), a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null)});
        }
        if (i == 2) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(a2.B((a2) themeManager.invoke(), context, m00.b.l, 0, (i.a) null, 12, (Object) null));
            Intrinsics.i(colorStateListValueOf, "valueOf(...)");
            return colorStateListValueOf;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int[][] iArr = {new int[]{-16842910}, new int[0]};
        a2 a2Var = (a2) themeManager.invoke();
        int i2 = m00.b.l;
        return new ColorStateList(iArr, new int[]{c50.b.b(a2.B(a2Var, context, i2, 0, (i.a) null, 12, (Object) null), 30), a2.B((a2) themeManager.invoke(), context, i2, 0, (i.a) null, 12, (Object) null)});
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int t(TdChip.b.f type, TdChip.b.e size, TdChip.b.a shape, TdChip.c align) throws NoWhenBranchMatchedException {
        float f;
        float f2;
        Intrinsics.j(type, "type");
        Intrinsics.j(size, "size");
        Intrinsics.j(shape, "shape");
        Intrinsics.j(align, "align");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            int i2 = a.d[size.ordinal()];
            if (i2 == 1 || i2 == 2 || a.c[shape.ordinal()] != 1) {
                f = 4;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            } else {
                f = 3;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            }
        } else if (i == 2) {
            int i3 = a.d[size.ordinal()];
            if (i3 == 3) {
                int i4 = a.c[shape.ordinal()];
                if (i4 == 1) {
                    int i5 = a.e[align.ordinal()];
                    if (i5 == 1) {
                        f = 4;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    } else {
                        if (i5 != 2 && i5 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f = 5;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    }
                } else if (i4 == 2 || i4 == 3) {
                    f = 5;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else {
                    if (i4 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (align != TdChip.c.End) {
                        return 0;
                    }
                    f = 5;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                }
            } else {
                if (i3 != 4) {
                    String upperCase = size.name().toUpperCase(Locale.ROOT);
                    Intrinsics.i(upperCase, "toUpperCase(...)");
                    throw new IllegalArgumentException("not defined Curation " + upperCase + " size");
                }
                int i6 = a.c[shape.ordinal()];
                if (i6 == 1) {
                    int i7 = a.e[align.ordinal()];
                    if (i7 == 1) {
                        f = 3;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    } else {
                        if (i7 != 2 && i7 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f = 4;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    }
                } else if (i6 == 2 || i6 == 3) {
                    f = 4;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else {
                    if (i6 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (align != TdChip.c.End) {
                        return 0;
                    }
                    f = 4;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                }
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = a.d[size.ordinal()];
            if (i8 == 2) {
                f = 5;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            } else if (i8 != 3) {
                if (i8 != 4) {
                    return 0;
                }
                if (a.e[align.ordinal()] == 2) {
                    f = 4;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else {
                    f = 3;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                }
            } else if (a.e[align.ordinal()] == 2) {
                f = 5;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            } else {
                f = 4;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            }
        }
        return (int) (f * f2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int u(TdChip.b.f type, TdChip.b.e size, TdChip.b.d shape, TdChip.b.a chipIconShape, int originPaddingStart) throws NoWhenBranchMatchedException {
        float f;
        float f2;
        Intrinsics.j(type, "type");
        Intrinsics.j(size, "size");
        Intrinsics.j(shape, "shape");
        Intrinsics.j(chipIconShape, "chipIconShape");
        int i = a.b[type.ordinal()];
        if (i == 1) {
            int i2 = a.c[chipIconShape.ordinal()];
            if (i2 == 1) {
                int i3 = a.d[size.ordinal()];
                if (i3 == 1) {
                    f = 16;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else if (i3 == 2 || i3 == 3) {
                    f = 12;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else {
                    if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f = 11;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return originPaddingStart;
                }
                f = 6;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            }
            return (int) (f * f2);
        }
        if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = a.d[size.ordinal()];
            if (i4 != 2 && i4 != 3) {
                if (i4 == 4) {
                    f = 11;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                }
                return originPaddingStart;
            }
            f = 12;
            f2 = Resources.getSystem().getDisplayMetrics().density;
            return (int) (f * f2);
        }
        int i5 = a.d[size.ordinal()];
        if (i5 == 2) {
            throw new IllegalArgumentException("not defined Curation LARGE size.");
        }
        if (i5 != 3) {
            if (i5 == 4) {
                int i6 = a.f[shape.ordinal()];
                if (i6 == 1) {
                    int i7 = a.c[chipIconShape.ordinal()];
                    if (i7 == 1) {
                        f = 11;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    } else if (i7 == 2 || i7 == 3) {
                        f = 6;
                        f2 = Resources.getSystem().getDisplayMetrics().density;
                    } else if (i7 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return (int) (f * f2);
                }
                if (i6 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                int i8 = a.c[chipIconShape.ordinal()];
                if (i8 == 1) {
                    f = 10;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else if (i8 == 2 || i8 == 3) {
                    f = 6;
                    f2 = Resources.getSystem().getDisplayMetrics().density;
                } else if (i8 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return (int) (f * f2);
            }
            return originPaddingStart;
        }
        int i9 = a.f[shape.ordinal()];
        if (i9 == 1) {
            int i10 = a.c[chipIconShape.ordinal()];
            if (i10 == 1) {
                f = 12;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            } else {
                if (i10 != 2 && i10 != 3) {
                    if (i10 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return originPaddingStart;
                }
                f = 6;
                f2 = Resources.getSystem().getDisplayMetrics().density;
            }
            return (int) (f * f2);
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i11 = a.c[chipIconShape.ordinal()];
        if (i11 == 1) {
            f = 11;
            f2 = Resources.getSystem().getDisplayMetrics().density;
        } else {
            if (i11 != 2 && i11 != 3) {
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return originPaddingStart;
            }
            f = 6;
            f2 = Resources.getSystem().getDisplayMetrics().density;
        }
        return (int) (f * f2);
    }
}
