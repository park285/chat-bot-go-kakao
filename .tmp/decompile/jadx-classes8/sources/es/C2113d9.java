package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: renamed from: es.d9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfilePostMultiImagePickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2113d9 implements H5.a {
    public final FrameLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView g;
    public final LinearLayout h;
    public final TextView i;
    public final TextView j;
    public final ConstraintLayout k;
    public final CardView l;
    public final CardView m;
    public final ConstraintLayout n;
    public final FragmentContainerView o;
    public final View p;
    public final View q;

    public C2113d9(FrameLayout frameLayout, LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, TextView textView4, LinearLayout linearLayout3, TextView textView5, TextView textView6, ConstraintLayout constraintLayout, CardView cardView, CardView cardView2, ConstraintLayout constraintLayout2, FragmentContainerView fragmentContainerView, View view, View view2) {
        this.a = frameLayout;
        this.b = linearLayout;
        this.c = textView;
        this.d = textView2;
        this.e = linearLayout2;
        this.f = textView3;
        this.g = textView4;
        this.h = linearLayout3;
        this.i = textView5;
        this.j = textView6;
        this.k = constraintLayout;
        this.l = cardView;
        this.m = cardView2;
        this.n = constraintLayout2;
        this.o = fragmentContainerView;
        this.p = view;
        this.q = view2;
    }

    public static C2113d9 a(View view) {
        int i = 2131363070;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363070);
        if (linearLayout != null) {
            i = 2131363071;
            TextView textView = (TextView) H5.b.a(view, 2131363071);
            if (textView != null) {
                i = 2131363072;
                TextView textView2 = (TextView) H5.b.a(view, 2131363072);
                if (textView2 != null) {
                    i = 2131363073;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131363073);
                    if (linearLayout2 != null) {
                        i = 2131363074;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363074);
                        if (textView3 != null) {
                            i = 2131363075;
                            TextView textView4 = (TextView) H5.b.a(view, 2131363075);
                            if (textView4 != null) {
                                i = 2131363077;
                                LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131363077);
                                if (linearLayout3 != null) {
                                    i = 2131363078;
                                    TextView textView5 = (TextView) H5.b.a(view, 2131363078);
                                    if (textView5 != null) {
                                        i = 2131363079;
                                        TextView textView6 = (TextView) H5.b.a(view, 2131363079);
                                        if (textView6 != null) {
                                            i = 2131365273;
                                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365273);
                                            if (constraintLayoutA != null) {
                                                i = 2131365274;
                                                CardView cardViewA = H5.b.a(view, 2131365274);
                                                if (cardViewA != null) {
                                                    i = 2131365275;
                                                    CardView cardViewA2 = H5.b.a(view, 2131365275);
                                                    if (cardViewA2 != null) {
                                                        i = 2131365276;
                                                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131365276);
                                                        if (constraintLayoutA2 != null) {
                                                            i = 2131365419;
                                                            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131365419);
                                                            if (fragmentContainerViewA != null) {
                                                                i = 2131366435;
                                                                View viewA = H5.b.a(view, 2131366435);
                                                                if (viewA != null) {
                                                                    i = 2131366436;
                                                                    View viewA2 = H5.b.a(view, 2131366436);
                                                                    if (viewA2 != null) {
                                                                        return new C2113d9((FrameLayout) view, linearLayout, textView, textView2, linearLayout2, textView3, textView4, linearLayout3, textView5, textView6, constraintLayoutA, cardViewA, cardViewA2, constraintLayoutA2, fragmentContainerViewA, viewA, viewA2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
