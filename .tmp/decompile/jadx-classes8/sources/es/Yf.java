package es;

import android.view.View;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: SubdeviceQrCodeFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Yf implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final ThemeImageView c;
    public final ConstraintLayout d;
    public final ThemeTextView e;
    public final ThemeImageView f;
    public final ConstraintLayout g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final ThemeTextView k;

    public Yf(ScrollView scrollView, ThemeTextView themeTextView, ThemeImageView themeImageView, ConstraintLayout constraintLayout, ThemeTextView themeTextView2, ThemeImageView themeImageView2, ConstraintLayout constraintLayout2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5, ThemeTextView themeTextView6) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = themeImageView;
        this.d = constraintLayout;
        this.e = themeTextView2;
        this.f = themeImageView2;
        this.g = constraintLayout2;
        this.h = themeTextView3;
        this.i = themeTextView4;
        this.j = themeTextView5;
        this.k = themeTextView6;
    }

    public static Yf a(View view) {
        int i = 2131362142;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362142);
        if (themeTextViewA != null) {
            i = 2131366068;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131366068);
            if (themeImageViewA != null) {
                i = 2131366070;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366070);
                if (constraintLayoutA != null) {
                    i = 2131366071;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366071);
                    if (themeTextViewA2 != null) {
                        i = 2131366166;
                        ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366166);
                        if (themeImageViewA2 != null) {
                            i = 2131367146;
                            ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131367146);
                            if (constraintLayoutA2 != null) {
                                i = 2131367147;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367147);
                                if (themeTextViewA3 != null) {
                                    i = 2131367152;
                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367152);
                                    if (themeTextViewA4 != null) {
                                        i = 2131367546;
                                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131367546);
                                        if (themeTextViewA5 != null) {
                                            i = 2131367592;
                                            ThemeTextView themeTextViewA6 = H5.b.a(view, 2131367592);
                                            if (themeTextViewA6 != null) {
                                                return new Yf((ScrollView) view, themeTextViewA, themeImageViewA, constraintLayoutA, themeTextViewA2, themeImageViewA2, constraintLayoutA2, themeTextViewA3, themeTextViewA4, themeTextViewA5, themeTextViewA6);
                                            }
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
    public ScrollView getRoot() {
        return this.a;
    }
}
