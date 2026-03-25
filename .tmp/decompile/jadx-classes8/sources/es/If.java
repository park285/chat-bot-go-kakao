package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SettingListSectionHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class If implements H5.a {
    public final LinearLayout a;
    public final ThemeImageView b;
    public final ThemeTextView c;
    public final View d;
    public final LinearLayout e;
    public final ThemeTextView f;

    public If(LinearLayout linearLayout, ThemeImageView themeImageView, ThemeTextView themeTextView, View view, LinearLayout linearLayout2, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeImageView;
        this.c = themeTextView;
        this.d = view;
        this.e = linearLayout2;
        this.f = themeTextView2;
    }

    public static If a(View view) {
        int i = 2131362873;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362873);
        if (themeImageViewA != null) {
            i = 2131363024;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131363024);
            if (themeTextViewA != null) {
                i = 2131363264;
                View viewA = H5.b.a(view, 2131363264);
                if (viewA != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = 2131367154;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                    if (themeTextViewA2 != null) {
                        return new If(linearLayout, themeImageViewA, themeTextViewA, viewA, linearLayout, themeTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static If c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561523, viewGroup, false);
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
