package es;

import android.view.View;
import android.widget.ImageView;
import com.kakao.talk.activity.chatroom.ConstraintLayoutWithShadow;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.RoundedImageView;
import com.kakao.talk.widget.kspanwidget.KSpanThemeTextView;

/* JADX INFO: compiled from: PreviewIndicatorLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Xd implements H5.a {
    public final ConstraintLayoutWithShadow a;
    public final View b;
    public final View c;
    public final ThemeImageView d;
    public final ThemeImageView e;
    public final View f;
    public final RoundedImageView g;
    public final ImageView h;
    public final KSpanThemeTextView i;
    public final ThemeTextView j;

    public Xd(ConstraintLayoutWithShadow constraintLayoutWithShadow, View view, View view2, ThemeImageView themeImageView, ThemeImageView themeImageView2, View view3, RoundedImageView roundedImageView, ImageView imageView, KSpanThemeTextView kSpanThemeTextView, ThemeTextView themeTextView) {
        this.a = constraintLayoutWithShadow;
        this.b = view;
        this.c = view2;
        this.d = themeImageView;
        this.e = themeImageView2;
        this.f = view3;
        this.g = roundedImageView;
        this.h = imageView;
        this.i = kSpanThemeTextView;
        this.j = themeTextView;
    }

    public static Xd a(View view) {
        int i = 2131362854;
        View viewA = H5.b.a(view, 2131362854);
        if (viewA != null) {
            i = 2131362993;
            View viewA2 = H5.b.a(view, 2131362993);
            if (viewA2 != null) {
                i = 2131364173;
                ThemeImageView themeImageViewA = H5.b.a(view, 2131364173);
                if (themeImageViewA != null) {
                    i = 2131364174;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131364174);
                    if (themeImageViewA2 != null) {
                        i = 2131364183;
                        View viewA3 = H5.b.a(view, 2131364183);
                        if (viewA3 != null) {
                            i = 2131364313;
                            RoundedImageView roundedImageViewA = H5.b.a(view, 2131364313);
                            if (roundedImageViewA != null) {
                                i = 2131364496;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131364496);
                                if (imageView != null) {
                                    i = 2131365277;
                                    KSpanThemeTextView kSpanThemeTextViewA = H5.b.a(view, 2131365277);
                                    if (kSpanThemeTextViewA != null) {
                                        i = 2131365561;
                                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365561);
                                        if (themeTextViewA != null) {
                                            return new Xd((ConstraintLayoutWithShadow) view, viewA, viewA2, themeImageViewA, themeImageViewA2, viewA3, roundedImageViewA, imageView, kSpanThemeTextViewA, themeTextViewA);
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
