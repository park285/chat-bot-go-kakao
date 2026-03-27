package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ChangePhonenumberCheckLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X0 implements H5.a {
    public final ScrollView a;
    public final LinearLayout b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final RelativeLayout f;
    public final ThemeTextView g;
    public final LinearLayout h;
    public final TdSquareButton i;
    public final ThemeTextView j;
    public final LinearLayout k;
    public final LinearLayout l;
    public final ThemeTextView m;
    public final TdSquareButton n;

    public X0(ScrollView scrollView, LinearLayout linearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, RelativeLayout relativeLayout, ThemeTextView themeTextView4, LinearLayout linearLayout2, TdSquareButton tdSquareButton, ThemeTextView themeTextView5, LinearLayout linearLayout3, LinearLayout linearLayout4, ThemeTextView themeTextView6, TdSquareButton tdSquareButton2) {
        this.a = scrollView;
        this.b = linearLayout;
        this.c = themeTextView;
        this.d = themeTextView2;
        this.e = themeTextView3;
        this.f = relativeLayout;
        this.g = themeTextView4;
        this.h = linearLayout2;
        this.i = tdSquareButton;
        this.j = themeTextView5;
        this.k = linearLayout3;
        this.l = linearLayout4;
        this.m = themeTextView6;
        this.n = tdSquareButton2;
    }

    public static X0 a(View view) {
        int i = 2131362033;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362033);
        if (linearLayout != null) {
            i = 2131362034;
            ThemeTextView themeTextViewA = H5.b.a(view, 2131362034);
            if (themeTextViewA != null) {
                i = 2131362035;
                ThemeTextView themeTextViewA2 = H5.b.a(view, 2131362035);
                if (themeTextViewA2 != null) {
                    i = 2131362036;
                    ThemeTextView themeTextViewA3 = H5.b.a(view, 2131362036);
                    if (themeTextViewA3 != null) {
                        i = 2131362986;
                        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131362986);
                        if (relativeLayout != null) {
                            i = 2131363171;
                            ThemeTextView themeTextViewA4 = H5.b.a(view, 2131363171);
                            if (themeTextViewA4 != null) {
                                i = 2131363172;
                                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131363172);
                                if (linearLayout2 != null) {
                                    i = 2131365139;
                                    TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131365139);
                                    if (tdSquareButton != null) {
                                        i = 2131365277;
                                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131365277);
                                        if (themeTextViewA5 != null) {
                                            i = 2131365288;
                                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131365288);
                                            if (linearLayout3 != null) {
                                                i = 2131365764;
                                                LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, 2131365764);
                                                if (linearLayout4 != null) {
                                                    i = 2131365769;
                                                    ThemeTextView themeTextViewA6 = H5.b.a(view, 2131365769);
                                                    if (themeTextViewA6 != null) {
                                                        i = 2131366819;
                                                        TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131366819);
                                                        if (tdSquareButton2 != null) {
                                                            return new X0((ScrollView) view, linearLayout, themeTextViewA, themeTextViewA2, themeTextViewA3, relativeLayout, themeTextViewA4, linearLayout2, tdSquareButton, themeTextViewA5, linearLayout3, linearLayout4, themeTextViewA6, tdSquareButton2);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.a;
    }
}
