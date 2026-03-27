package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.util.view.FontSizeAdjustableThemeTextView;

/* JADX INFO: renamed from: es.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatRoomSendWarningBottomLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2178h2 implements H5.a {
    public final ThemeConstraintLayout a;
    public final ThemeConstraintLayout b;
    public final ThemeImageView c;
    public final ThemeTextView d;
    public final FontSizeAdjustableThemeTextView e;

    public C2178h2(ThemeConstraintLayout themeConstraintLayout, ThemeConstraintLayout themeConstraintLayout2, ThemeImageView themeImageView, ThemeTextView themeTextView, FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextView) {
        this.a = themeConstraintLayout;
        this.b = themeConstraintLayout2;
        this.c = themeImageView;
        this.d = themeTextView;
        this.e = fontSizeAdjustableThemeTextView;
    }

    public static C2178h2 a(View view) {
        int i = 2131364930;
        ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131364930);
        if (themeConstraintLayoutA != null) {
            i = 2131367616;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131367616);
            if (themeImageViewA != null) {
                i = 2131367617;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367617);
                if (themeTextViewA != null) {
                    i = 2131367792;
                    FontSizeAdjustableThemeTextView fontSizeAdjustableThemeTextViewA = H5.b.a(view, 2131367792);
                    if (fontSizeAdjustableThemeTextViewA != null) {
                        return new C2178h2((ThemeConstraintLayout) view, themeConstraintLayoutA, themeImageViewA, themeTextViewA, fontSizeAdjustableThemeTextViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeConstraintLayout getRoot() {
        return this.a;
    }
}
