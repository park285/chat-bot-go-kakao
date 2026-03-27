package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: MainTabBannerLightLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F9 implements H5.a {
    public final LinearLayout a;
    public final ThemeConstraintLayout b;
    public final ImageView c;
    public final ThemeConstraintLayout d;
    public final ThemeImageView e;
    public final ThemeImageView f;
    public final ThemeTextView g;

    public F9(LinearLayout linearLayout, ThemeConstraintLayout themeConstraintLayout, ImageView imageView, ThemeConstraintLayout themeConstraintLayout2, ThemeImageView themeImageView, ThemeImageView themeImageView2, ThemeTextView themeTextView) {
        this.a = linearLayout;
        this.b = themeConstraintLayout;
        this.c = imageView;
        this.d = themeConstraintLayout2;
        this.e = themeImageView;
        this.f = themeImageView2;
        this.g = themeTextView;
    }

    public static F9 a(View view) {
        int i = 2131362169;
        ThemeConstraintLayout themeConstraintLayoutA = H5.b.a(view, 2131362169);
        if (themeConstraintLayoutA != null) {
            i = 2131362852;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362852);
            if (imageView != null) {
                i = 2131362858;
                ThemeConstraintLayout themeConstraintLayoutA2 = H5.b.a(view, 2131362858);
                if (themeConstraintLayoutA2 != null) {
                    i = 2131364182;
                    ThemeImageView themeImageViewA = H5.b.a(view, 2131364182);
                    if (themeImageViewA != null) {
                        i = 2131366933;
                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366933);
                        if (themeImageViewA2 != null) {
                            i = 2131366972;
                            ThemeTextView themeTextViewA = H5.b.a(view, 2131366972);
                            if (themeTextViewA != null) {
                                return new F9((LinearLayout) view, themeConstraintLayoutA, imageView, themeConstraintLayoutA2, themeImageViewA, themeImageViewA2, themeTextViewA);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static F9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560403, viewGroup, false);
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
