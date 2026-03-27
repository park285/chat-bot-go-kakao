package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemePatternView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.fb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PatternLockActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2151fb implements H5.a {
    public final View a;
    public final LinearLayout b;
    public final View c;
    public final ThemeTextView d;
    public final LinearLayout e;
    public final ThemeTextView f;
    public final ThemeImageView g;
    public final ThemeBGView h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final ThemeTextView k;
    public final ThemeLinearLayout l;
    public final ThemePatternView m;
    public final LinearLayout n;
    public final ThemeTextView o;
    public final ThemeTextView p;

    public C2151fb(View view, LinearLayout linearLayout, View view2, ThemeTextView themeTextView, LinearLayout linearLayout2, ThemeTextView themeTextView2, ThemeImageView themeImageView, ThemeBGView themeBGView, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5, ThemeLinearLayout themeLinearLayout, ThemePatternView themePatternView, LinearLayout linearLayout3, ThemeTextView themeTextView6, ThemeTextView themeTextView7) {
        this.a = view;
        this.b = linearLayout;
        this.c = view2;
        this.d = themeTextView;
        this.e = linearLayout2;
        this.f = themeTextView2;
        this.g = themeImageView;
        this.h = themeBGView;
        this.i = themeTextView3;
        this.j = themeTextView4;
        this.k = themeTextView5;
        this.l = themeLinearLayout;
        this.m = themePatternView;
        this.n = linearLayout3;
        this.o = themeTextView6;
        this.p = themeTextView7;
    }

    public static C2151fb a(View view) {
        int i = 2131362524;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362524);
        if (linearLayout != null) {
            i = 2131362947;
            View viewA = H5.b.a(view, 2131362947);
            if (viewA != null) {
                i = 2131363190;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363190);
                if (themeTextViewA != null) {
                    i = 2131364414;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364414);
                    if (linearLayout2 != null) {
                        i = 2131364951;
                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131364951);
                        if (themeTextViewA2 != null) {
                            i = 2131365134;
                            ThemeImageView themeImageViewA = H5.b.a(view, 2131365134);
                            if (themeImageViewA != null) {
                                ThemeBGView themeBGViewA = H5.b.a(view, 2131365694);
                                i = 2131365699;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365699);
                                if (themeTextViewA3 != null) {
                                    i = 2131365700;
                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131365700);
                                    if (themeTextViewA4 != null) {
                                        i = 2131365701;
                                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131365701);
                                        if (themeTextViewA5 != null) {
                                            i = 2131365709;
                                            ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131365709);
                                            if (themeLinearLayoutA != null) {
                                                i = 2131365710;
                                                ThemePatternView themePatternViewA = H5.b.a(view, 2131365710);
                                                if (themePatternViewA != null) {
                                                    i = 2131366217;
                                                    LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131366217);
                                                    if (linearLayout3 != null) {
                                                        i = 2131366243;
                                                        ThemeTextView themeTextViewA6 = H5.b.a(view, 2131366243);
                                                        if (themeTextViewA6 != null) {
                                                            i = 2131367154;
                                                            ThemeTextView themeTextViewA7 = H5.b.a(view, 2131367154);
                                                            if (themeTextViewA7 != null) {
                                                                return new C2151fb(view, linearLayout, viewA, themeTextViewA, linearLayout2, themeTextViewA2, themeImageViewA, themeBGViewA, themeTextViewA3, themeTextViewA4, themeTextViewA5, themeLinearLayoutA, themePatternViewA, linearLayout3, themeTextViewA6, themeTextViewA7);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2151fb b(LayoutInflater layoutInflater) {
        return c(layoutInflater, null, false);
    }

    public static C2151fb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560591, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public View getRoot() {
        return this.a;
    }
}
