package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdCheckBox;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: AuthTermsFormBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B0 implements H5.a {
    public final ScrollView a;
    public final TdCheckBox b;
    public final RelativeLayout c;
    public final LinearLayout d;
    public final ThemeTextView e;
    public final TdTextButton f;
    public final TdSquareButton g;
    public final ThemeTextView h;

    public B0(ScrollView scrollView, TdCheckBox tdCheckBox, RelativeLayout relativeLayout, LinearLayout linearLayout, ThemeTextView themeTextView, TdTextButton tdTextButton, TdSquareButton tdSquareButton, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = tdCheckBox;
        this.c = relativeLayout;
        this.d = linearLayout;
        this.e = themeTextView;
        this.f = tdTextButton;
        this.g = tdSquareButton;
        this.h = themeTextView2;
    }

    public static B0 a(View view) {
        int i = 2131362601;
        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, 2131362601);
        if (tdCheckBox != null) {
            i = 2131366260;
            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131366260);
            if (relativeLayout != null) {
                i = 2131366969;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366969);
                if (linearLayout != null) {
                    i = 2131367169;
                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367169);
                    if (themeTextViewA != null) {
                        i = 2131367386;
                        TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131367386);
                        if (tdTextButton != null) {
                            i = 2131367487;
                            TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131367487);
                            if (tdSquareButton != null) {
                                i = 2131367592;
                                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                                if (themeTextViewA2 != null) {
                                    return new B0((ScrollView) view, tdCheckBox, relativeLayout, linearLayout, themeTextViewA, tdTextButton, tdSquareButton, themeTextViewA2);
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
