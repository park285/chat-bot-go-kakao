package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: LayoutPasscodeLeftTimeBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P8 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public P8(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static P8 a(View view) {
        int i = 2131364958;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131364958);
        if (themeTextViewA != null) {
            i = 2131366210;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366210);
            if (themeTextViewA2 != null) {
                return new P8((ConstraintLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
