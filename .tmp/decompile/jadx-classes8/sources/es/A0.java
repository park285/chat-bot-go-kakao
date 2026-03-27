package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: AuthRegisterEmailBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A0 implements H5.a {
    public final ScrollView a;
    public final InputLineWidget b;
    public final TdTextButton c;
    public final TdSquareButton d;
    public final LinearLayout e;
    public final ThemeTextView f;

    public A0(ScrollView scrollView, InputLineWidget inputLineWidget, TdTextButton tdTextButton, TdSquareButton tdSquareButton, LinearLayout linearLayout, ThemeTextView themeTextView) {
        this.a = scrollView;
        this.b = inputLineWidget;
        this.c = tdTextButton;
        this.d = tdSquareButton;
        this.e = linearLayout;
        this.f = themeTextView;
    }

    public static A0 a(View view) {
        int i = 2131363413;
        InputLineWidget inputLineWidgetA = H5.b.a(view, 2131363413);
        if (inputLineWidgetA != null) {
            i = 2131366169;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131366169);
            if (tdTextButton != null) {
                i = 2131366819;
                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                if (tdSquareButton != null) {
                    i = 2131366969;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366969);
                    if (linearLayout != null) {
                        i = 2131367592;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367592);
                        if (themeTextViewA != null) {
                            return new A0((ScrollView) view, inputLineWidgetA, tdTextButton, tdSquareButton, linearLayout, themeTextViewA);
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
