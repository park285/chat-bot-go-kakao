package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: LayoutMeMultiProfileCreateBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class J8 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeImageView b;
    public final ThemeTextView c;

    public J8(ThemeConstraintLayout themeConstraintLayout, ThemeImageView themeImageView, ThemeTextView themeTextView) {
        this.a = themeConstraintLayout;
        this.b = themeImageView;
        this.c = themeTextView;
    }

    public static J8 a(View view) {
        int i = 2131364536;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131364536);
        if (themeImageViewA != null) {
            i = 2131364891;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131364891);
            if (themeTextViewA != null) {
                return new J8((ThemeConstraintLayout) view, themeImageViewA, themeTextViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
