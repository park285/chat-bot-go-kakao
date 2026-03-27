package S2;

import W40.d;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a/\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u00012\b\b\u0001\u0010\t\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0010\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "", "id", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "b", "(Landroid/content/Context;ILcom/kakao/talk/core/ui/widget/ColorMode;)I", "c", "styleResId", "attrResId", "e", "(Landroid/content/Context;IILcom/kakao/talk/core/ui/widget/ColorMode;)Ljava/lang/Integer;", "resId", "Landroid/graphics/drawable/Drawable;", "d", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;I)Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;I)I", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: Context.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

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
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int a(Context context, ColorMode colorMode, int i) throws NoWhenBranchMatchedException {
        Integer num;
        Intrinsics.j(context, "<this>");
        Intrinsics.j(colorMode, "colorMode");
        int i2 = a.a[colorMode.ordinal()];
        if (i2 == 1) {
            num = 16;
        } else if (i2 == 2) {
            num = 32;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            num = null;
        }
        if (num != null) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.uiMode = num.intValue() | (configuration.uiMode & (-49));
            context = context.createConfigurationContext(configuration);
        }
        return D2.b.getColor(context, i);
    }

    public static final int b(Context context, int i, ColorMode colorMode) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(colorMode, "colorMode");
        Pair<Integer, Integer> pair = S2.a.a().get(Integer.valueOf(i));
        if (pair == null) {
            return d.e(context, i);
        }
        int i2 = a.a[colorMode.ordinal()];
        if (i2 == 1) {
            i = ((Number) pair.g()).intValue();
        } else if (i2 == 2) {
            i = ((Number) pair.h()).intValue();
        }
        return context.getColor(i);
    }

    public static final int c(Context context, int i, ColorMode colorMode) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(colorMode, "colorMode");
        Pair<Integer, Integer> pair = S2.a.a().get(Integer.valueOf(i));
        if (pair != null) {
            int i2 = a.a[colorMode.ordinal()];
            if (i2 == 1) {
                return ((Number) pair.g()).intValue();
            }
            if (i2 == 2) {
                return ((Number) pair.h()).intValue();
            }
        }
        return i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Drawable d(Context context, ColorMode colorMode, int i) throws NoWhenBranchMatchedException {
        Integer num;
        Intrinsics.j(context, "<this>");
        Intrinsics.j(colorMode, "colorMode");
        int i2 = a.a[colorMode.ordinal()];
        if (i2 == 1) {
            num = 16;
        } else if (i2 == 2) {
            num = 32;
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            num = null;
        }
        if (num != null) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.uiMode = num.intValue() | (configuration.uiMode & (-49));
            context = context.createConfigurationContext(configuration);
        }
        return D2.b.getDrawable(context, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Integer e(Context context, int i, int i2, ColorMode colorMode) throws NoWhenBranchMatchedException {
        Integer num;
        Intrinsics.j(context, "<this>");
        Intrinsics.j(colorMode, "colorMode");
        int i3 = a.a[colorMode.ordinal()];
        if (i3 == 1) {
            num = 16;
        } else if (i3 == 2) {
            num = 32;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            num = null;
        }
        if (num != null) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.uiMode = num.intValue() | (configuration.uiMode & (-49));
            context = context.createConfigurationContext(configuration);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, new int[]{i2});
        Intrinsics.i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return Integer.valueOf(color);
    }
}
