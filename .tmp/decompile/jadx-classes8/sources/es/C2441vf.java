package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.vf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ReauthPhoneNumberCheckBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2441vf implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final TdTextButton c;
    public final ThemeTextView d;
    public final TdSquareButton e;
    public final ThemeTextView f;

    public C2441vf(ScrollView scrollView, LinearLayout linearLayout, TdTextButton tdTextButton, ThemeTextView themeTextView, TdSquareButton tdSquareButton, ThemeTextView themeTextView2) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = tdTextButton;
        this.d = themeTextView;
        this.e = tdSquareButton;
        this.f = themeTextView2;
    }

    public static C2441vf a(View view) {
        int i = 2131362967;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362967);
        if (linearLayout != null) {
            i = 2131364041;
            TdTextButton tdTextButton = (TdTextButton) H5.b.a(view, 2131364041);
            if (tdTextButton != null) {
                i = 2131365763;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365763);
                if (themeTextViewA != null) {
                    i = 2131366819;
                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131366819);
                    if (tdSquareButton != null) {
                        i = 2131367592;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                        if (themeTextViewA2 != null) {
                            return new C2441vf((ScrollView) view, linearLayout, tdTextButton, themeTextViewA, tdSquareButton, themeTextViewA2);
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
