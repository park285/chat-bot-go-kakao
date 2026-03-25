package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: SubdeviceEmailVerifyFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Xf implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final TdTextButton c;
    public final InputLineWidget d;
    public final TdSquareButton e;
    public final ThemeTextView f;

    public Xf(ScrollView scrollView, ThemeTextView themeTextView, TdTextButton tdTextButton, InputLineWidget inputLineWidget, TdSquareButton tdSquareButton, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = tdTextButton;
        this.d = inputLineWidget;
        this.e = tdSquareButton;
        this.f = themeTextView2;
    }

    public static Xf a(View view) {
        int i = 2131363414;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363414);
        if (themeTextViewA != null) {
            i = 2131364042;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364042);
            if (tdTextButton != null) {
                i = 2131365688;
                InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365688);
                if (inputLineWidgetA != null) {
                    i = 2131366824;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366824);
                    if (tdSquareButton != null) {
                        i = 2131367175;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367175);
                        if (themeTextViewA2 != null) {
                            return new Xf((ScrollView) view, themeTextViewA, tdTextButton, inputLineWidgetA, tdSquareButton, themeTextViewA2);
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
