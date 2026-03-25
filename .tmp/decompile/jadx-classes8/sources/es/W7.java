package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: compiled from: ItemSettingRadioBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W7 implements H5.a {
    public final LinearLayout a;
    public final TdRadioButton b;
    public final SettingInputWidget c;
    public final ThemeTextView d;
    public final ConstraintLayout e;
    public final TextView f;
    public final TextView g;

    public W7(LinearLayout linearLayout, TdRadioButton tdRadioButton, SettingInputWidget settingInputWidget, ThemeTextView themeTextView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.a = linearLayout;
        this.b = tdRadioButton;
        this.c = settingInputWidget;
        this.d = themeTextView;
        this.e = constraintLayout;
        this.f = textView;
        this.g = textView2;
    }

    public static W7 a(View view) {
        int i = 2131362461;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362461);
        if (tdRadioButton != null) {
            i = 2131364662;
            SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131364662);
            if (settingInputWidgetA != null) {
                i = 2131365062;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365062);
                if (themeTextViewA != null) {
                    i = 2131367162;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367162);
                    if (constraintLayoutA != null) {
                        i = 2131367546;
                        TextView textView = (TextView) H5.b.a(view, 2131367546);
                        if (textView != null) {
                            i = 2131367592;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367592);
                            if (textView2 != null) {
                                return new W7((LinearLayout) view, tdRadioButton, settingInputWidgetA, themeTextViewA, constraintLayoutA, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
