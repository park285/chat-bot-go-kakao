package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: renamed from: es.yf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReauthVerifyPasswordBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2495yf implements H5.a {
    public final ScrollView a;
    public final TdTextButton b;
    public final ThemeTextView c;
    public final InputLineWidget d;
    public final ThemeTextView e;
    public final TdSquareButton f;
    public final ThemeTextView g;

    public C2495yf(ScrollView scrollView, TdTextButton tdTextButton, ThemeTextView themeTextView, InputLineWidget inputLineWidget, ThemeTextView themeTextView2, TdSquareButton tdSquareButton, ThemeTextView themeTextView3) {
        this.a = scrollView;
        this.b = tdTextButton;
        this.c = themeTextView;
        this.d = inputLineWidget;
        this.e = themeTextView2;
        this.f = tdSquareButton;
        this.g = themeTextView3;
    }

    public static C2495yf a(View view) {
        int i = 2131363663;
        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131363663);
        if (tdTextButton != null) {
            i = 2131364084;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131364084);
            if (themeTextViewA != null) {
                i = 2131365702;
                InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365702);
                if (inputLineWidgetA != null) {
                    i = 2131366789;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366789);
                    if (themeTextViewA2 != null) {
                        i = 2131366819;
                        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                        if (tdSquareButton != null) {
                            i = 2131367592;
                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367592);
                            if (themeTextViewA3 != null) {
                                return new C2495yf((ScrollView) view, tdTextButton, themeTextViewA, inputLineWidgetA, themeTextViewA2, tdSquareButton, themeTextViewA3);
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
