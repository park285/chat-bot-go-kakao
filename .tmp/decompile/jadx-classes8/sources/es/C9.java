package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: LocationSearchBubbleBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C9 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final ThemeTextView d;
    public final ThemeTextView e;

    public C9(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = linearLayout2;
        this.d = themeTextView;
        this.e = themeTextView2;
    }

    public static C9 a(View view) {
        int i = 2131362095;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
        if (imageView != null) {
            i = 2131362339;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362339);
            if (linearLayout != null) {
                i = 2131365120;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365120);
                if (themeTextViewA != null) {
                    i = 2131365124;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365124);
                    if (themeTextViewA2 != null) {
                        return new C9((LinearLayout) view, imageView, linearLayout, themeTextViewA, themeTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560395, viewGroup, false);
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
