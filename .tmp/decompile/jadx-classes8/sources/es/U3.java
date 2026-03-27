package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: FragmentBackupCheckBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U3 implements H5.a {
    public final ScrollView a;
    public final TdTextButton b;
    public final ThemeTextView c;
    public final TdSquareButton d;
    public final TdSquareButton e;
    public final TdSquareButton f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;

    public U3(ScrollView scrollView, TdTextButton tdTextButton, ThemeTextView themeTextView, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, TdSquareButton tdSquareButton3, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5) {
        this.a = scrollView;
        this.b = tdTextButton;
        this.c = themeTextView;
        this.d = tdSquareButton;
        this.e = tdSquareButton2;
        this.f = tdSquareButton3;
        this.g = themeTextView2;
        this.h = themeTextView3;
        this.i = themeTextView4;
        this.j = themeTextView5;
    }

    public static U3 a(View view) {
        int i = 2131362387;
        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131362387);
        if (tdTextButton != null) {
            i = 2131362427;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131362427);
            if (themeTextViewA != null) {
                i = 2131362464;
                TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362464);
                if (tdSquareButton != null) {
                    i = 2131362470;
                    TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362470);
                    if (tdSquareButton2 != null) {
                        i = 2131362480;
                        TdSquareButton tdSquareButton3 = (TdSquareButton) H5.b.a(view, 2131362480);
                        if (tdSquareButton3 != null) {
                            i = 2131364313;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131364313);
                            if (themeTextViewA2 != null) {
                                i = 2131364801;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131364801);
                                if (themeTextViewA3 != null) {
                                    i = 2131366216;
                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131366216);
                                    if (themeTextViewA4 != null) {
                                        i = 2131367592;
                                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131367592);
                                        if (themeTextViewA5 != null) {
                                            return new U3((ScrollView) view, tdTextButton, themeTextViewA, tdSquareButton, tdSquareButton2, tdSquareButton3, themeTextViewA2, themeTextViewA3, themeTextViewA4, themeTextViewA5);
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
    public ScrollView getRoot() {
        return this.a;
    }
}
