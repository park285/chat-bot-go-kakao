package es;

import android.view.View;
import android.widget.RelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: PlusFriendCategorySelectItemDescBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Zb implements H5.a {
    public final RelativeLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public Zb(RelativeLayout relativeLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = relativeLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static Zb a(View view) {
        int i = 2131367329;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131367329);
        if (themeTextViewA != null) {
            i = 2131367425;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367425);
            if (themeTextViewA2 != null) {
                return new Zb((RelativeLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
