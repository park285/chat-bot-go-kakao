package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeButton;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.kspanwidget.KSpanThemeTextView;

/* JADX INFO: compiled from: ItemBookmarkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S6 implements H5.a {
    public final ConstraintLayout a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final KSpanThemeTextView e;
    public final ConstraintLayout f;
    public final ImageView g;
    public final ThemeButton h;
    public final ThemeButton i;
    public final ConstraintLayout j;

    public S6(ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, KSpanThemeTextView kSpanThemeTextView, ConstraintLayout constraintLayout2, ImageView imageView, ThemeButton themeButton, ThemeButton themeButton2, ConstraintLayout constraintLayout3) {
        this.a = constraintLayout;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = themeTextView3;
        this.e = kSpanThemeTextView;
        this.f = constraintLayout2;
        this.g = imageView;
        this.h = themeButton;
        this.i = themeButton2;
        this.j = constraintLayout3;
    }

    public static S6 a(View view) {
        int i = 2131362272;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362272);
        if (themeTextViewA != null) {
            i = 2131362273;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131362273);
            if (themeTextViewA2 != null) {
                i = 2131362274;
                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131362274);
                if (themeTextViewA3 != null) {
                    i = 2131362275;
                    KSpanThemeTextView kSpanThemeTextViewA = H5.b.a(view, 2131362275);
                    if (kSpanThemeTextViewA != null) {
                        i = 2131362276;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362276);
                        if (constraintLayoutA != null) {
                            i = 2131362277;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131362277);
                            if (imageView != null) {
                                i = 2131363169;
                                ThemeButton themeButtonA = H5.b.a(view, 2131363169);
                                if (themeButtonA != null) {
                                    i = 2131363365;
                                    ThemeButton themeButtonA2 = H5.b.a(view, 2131363365);
                                    if (themeButtonA2 != null) {
                                        i = 2131363368;
                                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131363368);
                                        if (constraintLayoutA2 != null) {
                                            return new S6((ConstraintLayout) view, themeTextViewA, themeTextViewA2, themeTextViewA3, kSpanThemeTextViewA, constraintLayoutA, imageView, themeButtonA, themeButtonA2, constraintLayoutA2);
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

    public static S6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559947, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
