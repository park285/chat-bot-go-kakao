package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SearchLocationListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Cf implements H5.a {
    public final LinearLayout a;
    public final ThemeTextView b;
    public final ImageView c;
    public final LinearLayout d;
    public final ThemeTextView e;

    public Cf(LinearLayout linearLayout, ThemeTextView themeTextView, ImageView imageView, LinearLayout linearLayout2, ThemeTextView themeTextView2) {
        this.a = linearLayout;
        this.b = themeTextView;
        this.c = imageView;
        this.d = linearLayout2;
        this.e = themeTextView2;
    }

    public static Cf a(View view) {
        int i = 2131361991;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131361991);
        if (themeTextViewA != null) {
            i = 2131366426;
            ImageView imageView = (ImageView) H5.b.a(view, 2131366426);
            if (imageView != null) {
                i = 2131367049;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367049);
                if (linearLayout != null) {
                    i = 2131367154;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                    if (themeTextViewA2 != null) {
                        return new Cf((LinearLayout) view, themeTextViewA, imageView, linearLayout, themeTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Cf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561508, viewGroup, false);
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
