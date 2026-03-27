package es;

import android.view.View;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.l9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutTurnOnAddByPhoneNumberBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2256l9 implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public C2256l9(LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static C2256l9 a(View view) {
        int i = 2131365066;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131365066);
        if (themeTextViewA != null) {
            i = 2131367172;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367172);
            if (themeTextViewA2 != null) {
                return new C2256l9((LinearLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
