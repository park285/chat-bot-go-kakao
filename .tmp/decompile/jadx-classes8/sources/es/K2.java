package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: CountryCodesListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K2 implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;

    public K2(LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
    }

    public static K2 a(View view) {
        int i = 2131363030;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131363030);
        if (themeTextViewA != null) {
            i = 2131363031;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363031);
            if (themeTextViewA2 != null) {
                return new K2((LinearLayout) view, themeTextViewA, themeTextViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static K2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559309, viewGroup, false);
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
