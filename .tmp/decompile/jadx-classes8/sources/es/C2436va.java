package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: renamed from: es.va, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabWeatherInfoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2436va implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final ConstraintLayout e;
    public final ThemeTextView f;
    public final ThemeTextView g;
    public final ThemeTextView h;
    public final ThemeTextView i;
    public final C2454wa j;
    public final C2454wa k;

    public C2436va(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, ConstraintLayout constraintLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, ThemeTextView themeTextView3, ThemeTextView themeTextView4, C2454wa c2454wa, C2454wa c2454wa2) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = linearLayout2;
        this.d = linearLayout3;
        this.e = constraintLayout;
        this.f = themeTextView;
        this.g = themeTextView2;
        this.h = themeTextView3;
        this.i = themeTextView4;
        this.j = c2454wa;
        this.k = c2454wa2;
    }

    public static C2436va a(View view) {
        int i = 2131364577;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364577);
        if (imageView != null) {
            i = 2131365154;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365154);
            if (linearLayout != null) {
                i = 2131365155;
                LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365155);
                if (linearLayout2 != null) {
                    i = 2131365156;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365156);
                    if (constraintLayoutA != null) {
                        i = 2131367362;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131367362);
                        if (themeTextViewA != null) {
                            i = 2131367363;
                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131367363);
                            if (themeTextViewA2 != null) {
                                i = 2131367495;
                                ThemeTextView themeTextViewA3 = H5.b.a(view, 2131367495);
                                if (themeTextViewA3 != null) {
                                    i = 2131367504;
                                    ThemeTextView themeTextViewA4 = H5.b.a(view, 2131367504);
                                    if (themeTextViewA4 != null) {
                                        i = 2131367797;
                                        View viewA = H5.b.a(view, 2131367797);
                                        if (viewA != null) {
                                            C2454wa c2454waA = C2454wa.a(viewA);
                                            i = 2131367798;
                                            View viewA2 = H5.b.a(view, 2131367798);
                                            if (viewA2 != null) {
                                                return new C2436va((LinearLayout) view, imageView, linearLayout, linearLayout2, constraintLayoutA, themeTextViewA, themeTextViewA2, themeTextViewA3, themeTextViewA4, c2454waA, C2454wa.a(viewA2));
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
    public LinearLayout getRoot() {
        return this.a;
    }
}
