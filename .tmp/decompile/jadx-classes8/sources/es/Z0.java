package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: compiled from: ChangePhonenumberPasscodeFormLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z0 implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final TdTextButton c;
    public final ThemeTextView d;
    public final SettingInputWidget e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final TdSquareButton h;

    public Z0(ScrollView scrollView, LinearLayout linearLayout, TdTextButton tdTextButton, ThemeTextView themeTextView, SettingInputWidget settingInputWidget, ThemeTextView themeTextView2, ThemeTextView themeTextView3, TdSquareButton tdSquareButton) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = tdTextButton;
        this.d = themeTextView;
        this.e = settingInputWidget;
        this.f = themeTextView2;
        this.g = themeTextView3;
        this.h = tdSquareButton;
    }

    public static Z0 a(View view) {
        int i = 2131362986;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362986);
        if (linearLayout != null) {
            i = 2131364040;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364040);
            if (tdTextButton != null) {
                i = 2131364958;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131364958);
                if (themeTextViewA != null) {
                    i = 2131365689;
                    SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131365689);
                    if (settingInputWidgetA != null) {
                        i = 2131365769;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365769);
                        if (themeTextViewA2 != null) {
                            i = 2131366210;
                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131366210);
                            if (themeTextViewA3 != null) {
                                i = 2131366819;
                                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                                if (tdSquareButton != null) {
                                    return new Z0((ScrollView) view, linearLayout, tdTextButton, themeTextViewA, settingInputWidgetA, themeTextViewA2, themeTextViewA3, tdSquareButton);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
