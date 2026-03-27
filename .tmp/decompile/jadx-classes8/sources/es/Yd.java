package es;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PreviewUrlLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Yd implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final ThemeTextView b;
    public final AppCompatImageView c;
    public final ThemeImageView d;
    public final RoundedImageView e;
    public final FrameLayout f;
    public final AppCompatImageView g;
    public final RoundedImageView h;
    public final ThemeTextView i;
    public final AppCompatImageView j;

    public Yd(ConstraintLayoutWithShadow constraintLayoutWithShadow, ThemeTextView themeTextView, AppCompatImageView appCompatImageView, ThemeImageView themeImageView, RoundedImageView roundedImageView, FrameLayout frameLayout, AppCompatImageView appCompatImageView2, RoundedImageView roundedImageView2, ThemeTextView themeTextView2, AppCompatImageView appCompatImageView3) {
        this.a = constraintLayoutWithShadow;
        this.b = themeTextView;
        this.c = appCompatImageView;
        this.d = themeImageView;
        this.e = roundedImageView;
        this.f = frameLayout;
        this.g = appCompatImageView2;
        this.h = roundedImageView2;
        this.i = themeTextView2;
        this.j = appCompatImageView3;
    }

    public static Yd a(View view) {
        int i = 2131364161;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131364161);
        if (themeTextViewA != null) {
            i = 2131364166;
            AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131364166);
            if (appCompatImageViewA != null) {
                i = 2131364174;
                ThemeImageView themeImageViewA = H5.b.a(view, 2131364174);
                if (themeImageViewA != null) {
                    i = 2131364313;
                    RoundedImageView roundedImageViewA = H5.b.a(view, 2131364313);
                    if (roundedImageViewA != null) {
                        i = 2131364374;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364374);
                        if (frameLayout != null) {
                            i = 2131364376;
                            AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131364376);
                            if (appCompatImageViewA2 != null) {
                                i = 2131366852;
                                RoundedImageView roundedImageViewA2 = H5.b.a(view, 2131366852);
                                if (roundedImageViewA2 != null) {
                                    i = 2131367154;
                                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367154);
                                    if (themeTextViewA2 != null) {
                                        i = 2131367165;
                                        AppCompatImageView appCompatImageViewA3 = H5.b.a(view, 2131367165);
                                        if (appCompatImageViewA3 != null) {
                                            return new Yd((ConstraintLayoutWithShadow) view, themeTextViewA, appCompatImageViewA, themeImageViewA, roundedImageViewA, frameLayout, appCompatImageViewA2, roundedImageViewA2, themeTextViewA2, appCompatImageViewA3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayoutWithShadow getRoot() {
        return this.a;
    }
}
