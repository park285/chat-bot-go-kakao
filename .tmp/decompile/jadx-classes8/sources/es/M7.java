package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: compiled from: ItemSettingEdittextBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class M7 implements H5.a {
    public final ThemeLinearLayout a;
    public final ThemeLinearLayout b;
    public final SettingInputWidget c;
    public final ThemeTextView d;

    public M7(ThemeLinearLayout themeLinearLayout, ThemeLinearLayout themeLinearLayout2, SettingInputWidget settingInputWidget, ThemeTextView themeTextView) {
        this.a = themeLinearLayout;
        this.b = themeLinearLayout2;
        this.c = settingInputWidget;
        this.d = themeTextView;
    }

    public static M7 a(View view) {
        ThemeLinearLayout themeLinearLayout = (ThemeLinearLayout) view;
        int i = 2131364662;
        SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131364662);
        if (settingInputWidgetA != null) {
            i = 2131364666;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131364666);
            if (themeTextViewA != null) {
                return new M7(themeLinearLayout, themeLinearLayout, settingInputWidgetA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
