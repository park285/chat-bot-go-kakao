package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: MainTabBannerFullLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E9 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final ThemeImageView e;
    public final TextView f;

    public E9(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout2, ThemeImageView themeImageView, TextView textView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = linearLayout2;
        this.e = themeImageView;
        this.f = textView;
    }

    public static E9 a(View view) {
        int i = 2131362855;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362855);
        if (imageView != null) {
            i = 2131364182;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364182);
            if (imageView2 != null) {
                i = 2131365030;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365030);
                if (linearLayout != null) {
                    i = 2131366933;
                    ThemeImageView themeImageViewA = H5.b.a(view, 2131366933);
                    if (themeImageViewA != null) {
                        i = 2131366972;
                        TextView textView = (TextView) H5.b.a(view, 2131366972);
                        if (textView != null) {
                            return new E9((LinearLayout) view, imageView, imageView2, linearLayout, themeImageViewA, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static E9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560402, viewGroup, false);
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
