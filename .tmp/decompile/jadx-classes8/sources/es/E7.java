package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ItemSettingCbtRecommendBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E7 implements H5.a {
    public final FrameLayout a;
    public final AppCompatImageView b;
    public final LinearLayout c;
    public final ThemeTextView d;
    public final ThemeTextView e;

    public E7(FrameLayout frameLayout, AppCompatImageView appCompatImageView, LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2) {
        this.a = frameLayout;
        this.b = appCompatImageView;
        this.c = linearLayout;
        this.d = themeTextView;
        this.e = themeTextView2;
    }

    public static E7 a(View view) {
        int i = 2131364313;
        AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364313);
        if (appCompatImageViewA != null) {
            i = 2131367016;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367016);
            if (linearLayout != null) {
                i = 2131367546;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131367546);
                if (themeTextViewA != null) {
                    i = 2131367592;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                    if (themeTextViewA2 != null) {
                        return new E7((FrameLayout) view, appCompatImageViewA, linearLayout, themeTextViewA, themeTextViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
