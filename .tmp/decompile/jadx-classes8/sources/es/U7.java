package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdRadioButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.SettingInputWidget;

/* JADX INFO: compiled from: ItemSettingPlusRadioBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U7 implements H5.a {
    public final LinearLayout a;
    public final TdRadioButton b;
    public final SettingInputWidget c;
    public final ConstraintLayout d;
    public final LinearLayout e;
    public final ThemeTextView f;
    public final RecyclerView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ConstraintLayout j;
    public final TextView k;
    public final TextView l;
    public final TextView m;

    public U7(LinearLayout linearLayout, TdRadioButton tdRadioButton, SettingInputWidget settingInputWidget, ConstraintLayout constraintLayout, LinearLayout linearLayout2, ThemeTextView themeTextView, RecyclerView recyclerView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.a = linearLayout;
        this.b = tdRadioButton;
        this.c = settingInputWidget;
        this.d = constraintLayout;
        this.e = linearLayout2;
        this.f = themeTextView;
        this.g = recyclerView;
        this.h = themeTextView2;
        this.i = themeTextView3;
        this.j = constraintLayout2;
        this.k = textView;
        this.l = textView2;
        this.m = textView3;
    }

    public static U7 a(View view) {
        int i = 2131362461;
        TdRadioButton tdRadioButton = (TdRadioButton) H5.b.a(view, 2131362461);
        if (tdRadioButton != null) {
            i = 2131364662;
            SettingInputWidget settingInputWidgetA = H5.b.a(view, 2131364662);
            if (settingInputWidgetA != null) {
                i = 2131364794;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364794);
                if (constraintLayoutA != null) {
                    i = 2131364795;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364795);
                    if (linearLayout != null) {
                        i = 2131365062;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365062);
                        if (themeTextViewA != null) {
                            i = 2131366120;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366120);
                            if (recyclerViewA != null) {
                                i = 2131366429;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366429);
                                if (themeTextViewA2 != null) {
                                    i = 2131367154;
                                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367154);
                                    if (themeTextViewA3 != null) {
                                        i = 2131367162;
                                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131367162);
                                        if (constraintLayoutA2 != null) {
                                            i = 2131367546;
                                            TextView textView = (TextView) H5.b.a(view, 2131367546);
                                            if (textView != null) {
                                                i = 2131367589;
                                                TextView textView2 = (TextView) H5.b.a(view, 2131367589);
                                                if (textView2 != null) {
                                                    i = 2131367592;
                                                    TextView textView3 = (TextView) H5.b.a(view, 2131367592);
                                                    if (textView3 != null) {
                                                        return new U7((LinearLayout) view, tdRadioButton, settingInputWidgetA, constraintLayoutA, linearLayout, themeTextViewA, recyclerViewA, themeTextViewA2, themeTextViewA3, constraintLayoutA2, textView, textView2, textView3);
                                                    }
                                                }
                                            }
                                        }
                                    }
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
