package es;

import android.view.View;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: MultiProfileChatMemberSectionItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ea implements H5.a {
    public final ThemeRelativeLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public Ea(ThemeRelativeLayout themeRelativeLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = themeRelativeLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static Ea a(View view) {
        int i = 2131363024;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363024);
        if (themeTextViewA != null) {
            i = 2131367154;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
            if (themeTextViewA2 != null) {
                return new Ea((ThemeRelativeLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
