package Eo;

import IZ.a2;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import com.kakao.talk.activity.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MentionPopOverDrawableUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class m {
    public static final Drawable a(Context context) {
        Intrinsics.j(context, "context");
        int iB = a2.B(a2.m.c(), context, 2131102521, 0, (i.a) null, 12, (Object) null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float f = 12;
        gradientDrawable.setCornerRadius(Resources.getSystem().getDisplayMetrics().density * f);
        gradientDrawable.setColor(c50.b.e(iB) ? iB : c50.b.a(iB, 0.5f));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iB);
        ColorDrawable colorDrawable = new ColorDrawable(0);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(f * Resources.getSystem().getDisplayMetrics().density);
        gradientDrawable2.setColor(-1);
        Unit unit = Unit.a;
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf, colorDrawable, gradientDrawable2);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable);
        stateListDrawable.addState(new int[0], rippleDrawable);
        return stateListDrawable;
    }
}
