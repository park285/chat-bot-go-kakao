package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.ag, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SubdeviceQrPasscodeFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2065ag implements H5.a {
    public final ScrollView a;
    public final ThemeTextView b;
    public final ThemeTextView c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final ThemeTextView f;
    public final LinearLayout g;
    public final ThemeImageView h;
    public final ConstraintLayout i;
    public final ThemeTextView j;
    public final ThemeTextView k;
    public final ThemeTextView l;
    public final ThemeTextView m;
    public final ThemeTextView n;

    public C2065ag(ScrollView scrollView, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, ThemeTextView themeTextView5, LinearLayout linearLayout, ThemeImageView themeImageView, ConstraintLayout constraintLayout, ThemeTextView themeTextView6, ThemeTextView themeTextView7, ThemeTextView themeTextView8, ThemeTextView themeTextView9, ThemeTextView themeTextView10) {
        this.a = scrollView;
        this.b = themeTextView;
        this.c = themeTextView2;
        this.d = themeTextView3;
        this.e = themeTextView4;
        this.f = themeTextView5;
        this.g = linearLayout;
        this.h = themeImageView;
        this.i = constraintLayout;
        this.j = themeTextView6;
        this.k = themeTextView7;
        this.l = themeTextView8;
        this.m = themeTextView9;
        this.n = themeTextView10;
    }

    public static C2065ag a(View view) {
        int i = 2131362142;
        ThemeTextView themeTextViewA = H5.b.a(view, 2131362142);
        if (themeTextViewA != null) {
            i = 2131365690;
            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131365690);
            if (themeTextViewA2 != null) {
                i = 2131365691;
                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131365691);
                if (themeTextViewA3 != null) {
                    i = 2131365692;
                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131365692);
                    if (themeTextViewA4 != null) {
                        i = 2131365693;
                        ThemeTextView themeTextViewA5 = H5.b.a(view, 2131365693);
                        if (themeTextViewA5 != null) {
                            i = 2131365697;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365697);
                            if (linearLayout != null) {
                                i = 2131366403;
                                ThemeImageView themeImageViewA = H5.b.a(view, 2131366403);
                                if (themeImageViewA != null) {
                                    i = 2131367146;
                                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367146);
                                    if (constraintLayoutA != null) {
                                        i = 2131367147;
                                        ThemeTextView themeTextViewA6 = H5.b.a(view, 2131367147);
                                        if (themeTextViewA6 != null) {
                                            i = 2131367152;
                                            ThemeTextView themeTextViewA7 = H5.b.a(view, 2131367152);
                                            if (themeTextViewA7 != null) {
                                                i = 2131367546;
                                                ThemeTextView themeTextViewA8 = H5.b.a(view, 2131367546);
                                                if (themeTextViewA8 != null) {
                                                    i = 2131367547;
                                                    ThemeTextView themeTextViewA9 = H5.b.a(view, 2131367547);
                                                    if (themeTextViewA9 != null) {
                                                        i = 2131367592;
                                                        ThemeTextView themeTextViewA10 = H5.b.a(view, 2131367592);
                                                        if (themeTextViewA10 != null) {
                                                            return new C2065ag((ScrollView) view, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4, themeTextViewA5, linearLayout, themeImageViewA, constraintLayoutA, themeTextViewA6, themeTextViewA7, themeTextViewA8, themeTextViewA9, themeTextViewA10);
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
