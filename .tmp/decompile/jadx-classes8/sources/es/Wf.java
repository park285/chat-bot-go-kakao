package es;

import android.view.View;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SubdeviceEmailRequestFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Wf implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final TdTextButton d;
    public final TdSquareButton e;
    public final ThemeTextView f;
    public final TdSquareButton g;

    public Wf(ScrollView scrollView, ThemeTextView themeTextView, ThemeTextView themeTextView2, TdTextButton tdTextButton, TdSquareButton tdSquareButton, ThemeTextView themeTextView3, TdSquareButton tdSquareButton2) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = tdTextButton;
        this.e = tdSquareButton;
        this.f = themeTextView3;
        this.g = tdSquareButton2;
    }

    public static Wf a(View view) {
        int i = 2131363208;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363208);
        if (themeTextViewA != null) {
            i = 2131363414;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363414);
            if (themeTextViewA2 != null) {
                i = 2131364042;
                TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364042);
                if (tdTextButton != null) {
                    i = 2131366824;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366824);
                    if (tdSquareButton != null) {
                        i = 2131367175;
                        ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367175);
                        if (themeTextViewA3 != null) {
                            i = 2131367673;
                            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131367673);
                            if (tdSquareButton2 != null) {
                                return new Wf((ScrollView) view, themeTextViewA, themeTextViewA2, tdTextButton, tdSquareButton, themeTextViewA3, tdSquareButton2);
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
