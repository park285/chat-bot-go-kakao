package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: TdTextFieldBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TextView c;
    public final EditText d;
    public final ImageButton e;
    public final View f;
    public final View g;
    public final TextView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextView k;
    public final ImageButton l;
    public final TextView m;
    public final ConstraintLayout n;
    public final ConstraintLayout o;
    public final ImageButton p;
    public final ConstraintLayout q;
    public final Barrier r;
    public final TextView s;
    public final TextView t;
    public final ConstraintLayout u;
    public final ConstraintLayout v;
    public final ConstraintLayout w;
    public final View x;

    public F(ConstraintLayout constraintLayout, View view, TextView textView, EditText editText, ImageButton imageButton, View view2, View view3, TextView textView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView3, ImageButton imageButton2, TextView textView4, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, ImageButton imageButton3, ConstraintLayout constraintLayout6, Barrier barrier, TextView textView5, TextView textView6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, View view4) {
        this.a = constraintLayout;
        this.b = view;
        this.c = textView;
        this.d = editText;
        this.e = imageButton;
        this.f = view2;
        this.g = view3;
        this.h = textView2;
        this.i = constraintLayout2;
        this.j = constraintLayout3;
        this.k = textView3;
        this.l = imageButton2;
        this.m = textView4;
        this.n = constraintLayout4;
        this.o = constraintLayout5;
        this.p = imageButton3;
        this.q = constraintLayout6;
        this.r = barrier;
        this.s = textView5;
        this.t = textView6;
        this.u = constraintLayout7;
        this.v = constraintLayout8;
        this.w = constraintLayout9;
        this.x = view4;
    }

    public static F a(View view) {
        View viewA;
        View viewA2;
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        ConstraintLayout constraintLayoutA5;
        Barrier barrierA;
        ConstraintLayout constraintLayoutA6;
        ConstraintLayout constraintLayoutA7;
        ConstraintLayout constraintLayoutA8;
        View viewA3;
        int i = S2.m.b;
        View viewA4 = H5.b.a(view, i);
        if (viewA4 != null) {
            i = S2.m.i;
            TextView textView = (TextView) H5.b.a(view, i);
            if (textView != null) {
                i = S2.m.G;
                EditText editText = (EditText) H5.b.a(view, i);
                if (editText != null) {
                    i = S2.m.K;
                    ImageButton imageButton = (ImageButton) H5.b.a(view, i);
                    if (imageButton != null && (viewA = H5.b.a(view, (i = S2.m.L))) != null && (viewA2 = H5.b.a(view, (i = S2.m.M))) != null) {
                        i = S2.m.N;
                        TextView textView2 = (TextView) H5.b.a(view, i);
                        if (textView2 != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.O))) != null && (constraintLayoutA2 = H5.b.a(view, (i = S2.m.P))) != null) {
                            i = S2.m.V;
                            TextView textView3 = (TextView) H5.b.a(view, i);
                            if (textView3 != null) {
                                i = S2.m.j0;
                                ImageButton imageButton2 = (ImageButton) H5.b.a(view, i);
                                if (imageButton2 != null) {
                                    i = S2.m.r0;
                                    TextView textView4 = (TextView) H5.b.a(view, i);
                                    if (textView4 != null && (constraintLayoutA3 = H5.b.a(view, (i = S2.m.s0))) != null && (constraintLayoutA4 = H5.b.a(view, (i = S2.m.t0))) != null) {
                                        i = S2.m.H0;
                                        ImageButton imageButton3 = (ImageButton) H5.b.a(view, i);
                                        if (imageButton3 != null && (constraintLayoutA5 = H5.b.a(view, (i = S2.m.L0))) != null && (barrierA = H5.b.a(view, (i = S2.m.h1))) != null) {
                                            i = S2.m.i1;
                                            TextView textView5 = (TextView) H5.b.a(view, i);
                                            if (textView5 != null) {
                                                i = S2.m.k1;
                                                TextView textView6 = (TextView) H5.b.a(view, i);
                                                if (textView6 != null && (constraintLayoutA6 = H5.b.a(view, (i = S2.m.l1))) != null && (constraintLayoutA7 = H5.b.a(view, (i = S2.m.m1))) != null && (constraintLayoutA8 = H5.b.a(view, (i = S2.m.p1))) != null && (viewA3 = H5.b.a(view, (i = S2.m.H1))) != null) {
                                                    return new F((ConstraintLayout) view, viewA4, textView, editText, imageButton, viewA, viewA2, textView2, constraintLayoutA, constraintLayoutA2, textView3, imageButton2, textView4, constraintLayoutA3, constraintLayoutA4, imageButton3, constraintLayoutA5, barrierA, textView5, textView6, constraintLayoutA6, constraintLayoutA7, constraintLayoutA8, viewA3);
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

    public static F c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.H, viewGroup, false);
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
