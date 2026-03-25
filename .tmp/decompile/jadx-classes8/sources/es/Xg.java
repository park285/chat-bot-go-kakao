package es;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: TranslationTranslateLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Xg implements H5.a {
    public final RelativeLayout a;
    public final NestedScrollView b;
    public final View c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ThemeTextView i;
    public final ThemeTextView j;
    public final TextView k;

    public Xg(RelativeLayout relativeLayout, NestedScrollView nestedScrollView, View view, ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, ThemeTextView themeTextView, ThemeTextView themeTextView2, TextView textView5) {
        this.a = relativeLayout;
        this.b = nestedScrollView;
        this.c = view;
        this.d = constraintLayout;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
        this.h = textView4;
        this.i = themeTextView;
        this.j = themeTextView2;
        this.k = textView5;
    }

    public static Xg a(View view) {
        int i = 2131362995;
        NestedScrollView nestedScrollViewA = H5.b.a(view, 2131362995);
        if (nestedScrollViewA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131364116;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364116);
                if (constraintLayoutA != null) {
                    i = 2131367369;
                    TextView textView = (TextView) H5.b.a(view, 2131367369);
                    if (textView != null) {
                        i = 2131367500;
                        TextView textView2 = (TextView) H5.b.a(view, 2131367500);
                        if (textView2 != null) {
                            i = 2131367506;
                            TextView textView3 = (TextView) H5.b.a(view, 2131367506);
                            if (textView3 != null) {
                                i = 2131367507;
                                TextView textView4 = (TextView) H5.b.a(view, 2131367507);
                                if (textView4 != null) {
                                    i = 2131367567;
                                    ThemeTextView themeTextViewA = H5.b.a(view, 2131367567);
                                    if (themeTextViewA != null) {
                                        i = 2131367592;
                                        ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367592);
                                        if (themeTextViewA2 != null) {
                                            i = 2131367723;
                                            TextView textView5 = (TextView) H5.b.a(view, 2131367723);
                                            if (textView5 != null) {
                                                return new Xg((RelativeLayout) view, nestedScrollViewA, viewA, constraintLayoutA, textView, textView2, textView3, textView4, themeTextViewA, themeTextViewA2, textView5);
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
    public RelativeLayout getRoot() {
        return this.a;
    }
}
