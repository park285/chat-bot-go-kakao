package ry0;

import H2.a;
import S2.b;
import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.kakao.talk.core.ui.widget.ColorMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdCompoundButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0005\u001a=\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroid/graphics/drawable/LayerDrawable;", "Landroid/content/Context;", "context", "", "drawableId", "base", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "alpha", "", "a", "(Landroid/graphics/drawable/LayerDrawable;Landroid/content/Context;IILcom/kakao/talk/core/ui/widget/ColorMode;I)V", "", "", "[[I", "b", "()[[I", "compoundButtonStateList", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C3118x {
    public static final int[][] a = {new int[]{R.attr.state_checked}, new int[0]};

    public static final void a(LayerDrawable layerDrawable, Context context, int i, int i2, ColorMode colorMode, int i3) {
        Drawable drawableFindDrawableByLayerId;
        Intrinsics.j(layerDrawable, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(colorMode, "colorMode");
        if (layerDrawable == null || (drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(i)) == null) {
            return;
        }
        int iB = b.b(context, i2, colorMode);
        a.r(drawableFindDrawableByLayerId).setTint(Color.argb(i3, Color.red(iB), Color.green(iB), Color.blue(iB)));
    }

    public static final int[][] b() {
        return a;
    }
}
