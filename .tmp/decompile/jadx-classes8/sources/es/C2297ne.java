package es;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.ne, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditLevelUpEditViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2297ne implements H5.a {
    public final ConstraintLayout a;
    public final Button b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final CardView e;
    public final ConstraintLayout f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final ConstraintLayout j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final TextView n;
    public final TextView o;

    public C2297ne(ConstraintLayout constraintLayout, Button button, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CardView cardView, ConstraintLayout constraintLayout4, ImageView imageView, ImageView imageView2, ImageView imageView3, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = button;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = cardView;
        this.f = constraintLayout4;
        this.g = imageView;
        this.h = imageView2;
        this.i = imageView3;
        this.j = constraintLayout5;
        this.k = textView;
        this.l = textView2;
        this.m = textView3;
        this.n = textView4;
        this.o = textView5;
    }

    public static C2297ne a(View view) {
        int i = 2131362475;
        Button button = (Button) H5.b.a(view, 2131362475);
        if (button != null) {
            i = 2131362593;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362593);
            if (constraintLayoutA != null) {
                i = 2131362594;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131362594);
                if (constraintLayoutA2 != null) {
                    i = 2131362627;
                    CardView cardViewA = H5.b.a(view, 2131362627);
                    if (cardViewA != null) {
                        i = 2131362995;
                        ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131362995);
                        if (constraintLayoutA3 != null) {
                            i = 2131364341;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131364341);
                            if (imageView != null) {
                                i = 2131364342;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364342);
                                if (imageView2 != null) {
                                    i = 2131364362;
                                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364362);
                                    if (imageView3 != null) {
                                        i = 2131364865;
                                        ConstraintLayout constraintLayoutA4 = H5.b.a(view, 2131364865);
                                        if (constraintLayoutA4 != null) {
                                            i = 2131367539;
                                            TextView textView = (TextView) H5.b.a(view, 2131367539);
                                            if (textView != null) {
                                                i = 2131367540;
                                                TextView textView2 = (TextView) H5.b.a(view, 2131367540);
                                                if (textView2 != null) {
                                                    i = 2131367541;
                                                    TextView textView3 = (TextView) H5.b.a(view, 2131367541);
                                                    if (textView3 != null) {
                                                        i = 2131367565;
                                                        TextView textView4 = (TextView) H5.b.a(view, 2131367565);
                                                        if (textView4 != null) {
                                                            i = 2131367569;
                                                            TextView textView5 = (TextView) H5.b.a(view, 2131367569);
                                                            if (textView5 != null) {
                                                                return new C2297ne((ConstraintLayout) view, button, constraintLayoutA, constraintLayoutA2, cardViewA, constraintLayoutA3, imageView, imageView2, imageView3, constraintLayoutA4, textView, textView2, textView3, textView4, textView5);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
