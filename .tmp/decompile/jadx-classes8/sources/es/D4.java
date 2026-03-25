package es;

import android.view.View;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: FragmentNewDrawerSubscriptionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D4 implements H5.a {
    public final View a;
    public final TdSquareButton b;
    public final View c;
    public final ThemeTextView d;
    public final ThemeTextView e;

    public D4(View view, TdSquareButton tdSquareButton, View view2, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = view;
        this.b = tdSquareButton;
        this.c = view2;
        this.d = themeTextView;
        this.e = themeTextView2;
    }

    public static D4 a(View view) {
        int i = 2131362394;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362394);
        if (tdSquareButton != null) {
            i = 2131364521;
            View viewA = H5.b.a(view, 2131364521);
            if (viewA != null) {
                i = 2131367364;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367364);
                if (themeTextViewA != null) {
                    i = 2131367504;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367504);
                    if (themeTextViewA2 != null) {
                        return new D4(view, tdSquareButton, viewA, themeTextViewA, themeTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public View getRoot() {
        return this.a;
    }
}
