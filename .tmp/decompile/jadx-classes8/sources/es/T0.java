package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: BotImagePluginTitleBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T0 implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final LinearLayout c;
    public final ThemeTextView d;

    public T0(LinearLayout linearLayout, ThemeTextView themeTextView, LinearLayout linearLayout2, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = linearLayout2;
        this.d = themeTextView2;
    }

    public static T0 a(View view) {
        int i = 2131363190;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363190);
        if (themeTextViewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
            if (themeTextViewA2 != null) {
                return new T0(linearLayout, themeTextViewA, linearLayout, themeTextViewA2);
            }
            i = 2131367154;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static T0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558585, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
