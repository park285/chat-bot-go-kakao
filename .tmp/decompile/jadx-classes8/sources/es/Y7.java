package es;

import android.view.View;
import com.kakao.talk.core.ui.widget.TdTextField;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: compiled from: ItemSettingTextfieldBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y7 implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeLinearLayout b;
    public final TdTextField c;

    public Y7(ThemeLinearLayout themeLinearLayout, ThemeLinearLayout themeLinearLayout2, TdTextField tdTextField) {
        this.a = themeLinearLayout;
        this.b = themeLinearLayout2;
        this.c = tdTextField;
    }

    public static Y7 a(View view) {
        ThemeLinearLayout themeLinearLayout = (ThemeLinearLayout) view;
        TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131364662);
        if (tdTextField != null) {
            return new Y7(themeLinearLayout, themeLinearLayout, tdTextField);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364662)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
