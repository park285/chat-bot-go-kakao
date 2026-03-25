package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.widget.kspanwidget.KSpanThemeTextView;

/* JADX INFO: compiled from: LongMessageActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D9 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final ThemeImageView c;
    public final ThemeImageView d;
    public final LinearLayout e;
    public final ThemeImageView f;
    public final LinearLayout g;
    public final LinearLayout h;
    public final ThemeImageView i;
    public final ConstraintLayout j;
    public final KSpanThemeTextView k;
    public final ScrollView l;
    public final LinearLayoutCompat m;

    public D9(ConstraintLayout constraintLayout, LinearLayout linearLayout, ThemeImageView themeImageView, ThemeImageView themeImageView2, LinearLayout linearLayout2, ThemeImageView themeImageView3, LinearLayout linearLayout3, LinearLayout linearLayout4, ThemeImageView themeImageView4, ConstraintLayout constraintLayout2, KSpanThemeTextView kSpanThemeTextView, ScrollView scrollView, LinearLayoutCompat linearLayoutCompat) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = themeImageView;
        this.d = themeImageView2;
        this.e = linearLayout2;
        this.f = themeImageView3;
        this.g = linearLayout3;
        this.h = linearLayout4;
        this.i = themeImageView4;
        this.j = constraintLayout2;
        this.k = kSpanThemeTextView;
        this.l = scrollView;
        this.m = linearLayoutCompat;
    }

    public static D9 a(View view) {
        int i = 2131362536;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362536);
        if (linearLayout != null) {
            i = 2131362537;
            ThemeImageView themeImageViewA = H5.b.a(view, 2131362537);
            if (themeImageViewA != null) {
                i = 2131362538;
                ThemeImageView themeImageViewA2 = H5.b.a(view, 2131362538);
                if (themeImageViewA2 != null) {
                    i = 2131362539;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131362539);
                    if (linearLayout2 != null) {
                        i = 2131362540;
                        ThemeImageView themeImageViewA3 = H5.b.a(view, 2131362540);
                        if (themeImageViewA3 != null) {
                            i = 2131362541;
                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131362541);
                            if (linearLayout3 != null) {
                                i = 2131362543;
                                LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131362543);
                                if (linearLayout4 != null) {
                                    i = 2131362544;
                                    ThemeImageView themeImageViewA4 = H5.b.a(view, 2131362544);
                                    if (themeImageViewA4 != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                        i = 2131365293;
                                        KSpanThemeTextView kSpanThemeTextViewA = H5.b.a(view, 2131365293);
                                        if (kSpanThemeTextViewA != null) {
                                            i = 2131366343;
                                            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366343);
                                            if (scrollView != null) {
                                                i = 2131367278;
                                                LinearLayoutCompat linearLayoutCompatA = H5.b.a(view, 2131367278);
                                                if (linearLayoutCompatA != null) {
                                                    return new D9(constraintLayout, linearLayout, themeImageViewA, themeImageViewA2, linearLayout2, themeImageViewA3, linearLayout3, linearLayout4, themeImageViewA4, constraintLayout, kSpanThemeTextViewA, scrollView, linearLayoutCompatA);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static D9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static D9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560396, viewGroup, false);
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
