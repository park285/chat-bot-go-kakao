package es;

import android.view.View;
import com.google.android.flexbox.FlexboxLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;

/* JADX INFO: compiled from: ItemSettingDdayCategoryBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I7 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final FlexboxLayout c;

    public I7(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, FlexboxLayout flexboxLayout) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = flexboxLayout;
    }

    public static I7 a(View view) {
        ThemeConstraintLayout themeConstraintLayout = (ThemeConstraintLayout) view;
        FlexboxLayout flexboxLayoutA = H5.b.a(view, 2131363902);
        if (flexboxLayoutA != null) {
            return new I7(themeConstraintLayout, themeConstraintLayout, flexboxLayoutA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363902)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
