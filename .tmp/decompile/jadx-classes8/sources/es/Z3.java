package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.InputLineWidget;

/* JADX INFO: compiled from: FragmentChatBackupRestorationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Z3 implements H5.a {
    public final ScrollView a;
    public final TdSquareButton b;
    public final TdTextButton c;
    public final ThemeTextView d;
    public final InputLineWidget e;
    public final ThemeTextView f;
    public final ThemeTextView g;

    public Z3(ScrollView scrollView, TdSquareButton tdSquareButton, TdTextButton tdTextButton, ThemeTextView themeTextView, InputLineWidget inputLineWidget, ThemeTextView themeTextView2, ThemeTextView themeTextView3) {
        this.a = scrollView;
        this.b = tdSquareButton;
        this.c = tdTextButton;
        this.d = themeTextView;
        this.e = inputLineWidget;
        this.f = themeTextView2;
        this.g = themeTextView3;
    }

    public static Z3 a(View view) {
        int i = 2131362470;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362470);
        if (tdSquareButton != null) {
            i = 2131362480;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362480);
            if (tdTextButton != null) {
                i = 2131364080;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131364080);
                if (themeTextViewA != null) {
                    i = 2131365702;
                    InputLineWidget inputLineWidgetA = H5.b.a(view, 2131365702);
                    if (inputLineWidgetA != null) {
                        i = 2131367546;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367546);
                        if (themeTextViewA2 != null) {
                            i = 2131367592;
                            ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367592);
                            if (themeTextViewA3 != null) {
                                return new Z3((ScrollView) view, tdSquareButton, tdTextButton, themeTextViewA, inputLineWidgetA, themeTextViewA2, themeTextViewA3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Z3 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Z3 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559462, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
