package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: compiled from: LayoutTdDialogBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class p implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final LinearLayout c;
    public final TdCheckBox d;
    public final LinearLayout e;
    public final TextView f;
    public final ConstraintLayout g;
    public final FrameLayout h;
    public final FrameLayout i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final NestedScrollView l;
    public final FrameLayout m;
    public final LinearLayout n;
    public final FrameLayout o;
    public final FrameLayout p;
    public final TextView q;
    public final TextView r;
    public final TextView s;
    public final TextView t;

    public p(ConstraintLayout constraintLayout, FrameLayout frameLayout, LinearLayout linearLayout, TdCheckBox tdCheckBox, LinearLayout linearLayout2, TextView textView, ConstraintLayout constraintLayout2, FrameLayout frameLayout2, FrameLayout frameLayout3, LinearLayout linearLayout3, LinearLayout linearLayout4, NestedScrollView nestedScrollView, FrameLayout frameLayout4, LinearLayout linearLayout5, FrameLayout frameLayout5, FrameLayout frameLayout6, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = linearLayout;
        this.d = tdCheckBox;
        this.e = linearLayout2;
        this.f = textView;
        this.g = constraintLayout2;
        this.h = frameLayout2;
        this.i = frameLayout3;
        this.j = linearLayout3;
        this.k = linearLayout4;
        this.l = nestedScrollView;
        this.m = frameLayout4;
        this.n = linearLayout5;
        this.o = frameLayout5;
        this.p = frameLayout6;
        this.q = textView2;
        this.r = textView3;
        this.s = textView4;
        this.t = textView5;
    }

    public static p a(View view) {
        ConstraintLayout constraintLayoutA;
        NestedScrollView nestedScrollViewA;
        int i = S2.m.l;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
        if (frameLayout != null) {
            i = S2.m.t;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
            if (linearLayout != null) {
                i = S2.m.y;
                TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, i);
                if (tdCheckBox != null) {
                    i = S2.m.z;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, i);
                    if (linearLayout2 != null) {
                        i = S2.m.A;
                        TextView textView = (TextView) H5.b.a(view, i);
                        if (textView != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.B))) != null) {
                            i = S2.m.C;
                            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, i);
                            if (frameLayout2 != null) {
                                i = S2.m.E;
                                FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, i);
                                if (frameLayout3 != null) {
                                    i = S2.m.F;
                                    LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, i);
                                    if (linearLayout3 != null) {
                                        i = S2.m.Y;
                                        LinearLayout linearLayout4 = (LinearLayout) H5.b.a(view, i);
                                        if (linearLayout4 != null && (nestedScrollViewA = H5.b.a(view, (i = S2.m.F0))) != null) {
                                            i = S2.m.I0;
                                            FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, i);
                                            if (frameLayout4 != null) {
                                                i = S2.m.M0;
                                                LinearLayout linearLayout5 = (LinearLayout) H5.b.a(view, i);
                                                if (linearLayout5 != null) {
                                                    i = S2.m.R0;
                                                    FrameLayout frameLayout5 = (FrameLayout) H5.b.a(view, i);
                                                    if (frameLayout5 != null) {
                                                        i = S2.m.n1;
                                                        FrameLayout frameLayout6 = (FrameLayout) H5.b.a(view, i);
                                                        if (frameLayout6 != null) {
                                                            i = S2.m.x1;
                                                            TextView textView2 = (TextView) H5.b.a(view, i);
                                                            if (textView2 != null) {
                                                                i = S2.m.z1;
                                                                TextView textView3 = (TextView) H5.b.a(view, i);
                                                                if (textView3 != null) {
                                                                    i = S2.m.A1;
                                                                    TextView textView4 = (TextView) H5.b.a(view, i);
                                                                    if (textView4 != null) {
                                                                        i = S2.m.B1;
                                                                        TextView textView5 = (TextView) H5.b.a(view, i);
                                                                        if (textView5 != null) {
                                                                            return new p((ConstraintLayout) view, frameLayout, linearLayout, tdCheckBox, linearLayout2, textView, constraintLayoutA, frameLayout2, frameLayout3, linearLayout3, linearLayout4, nestedScrollViewA, frameLayout4, linearLayout5, frameLayout5, frameLayout6, textView2, textView3, textView4, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static p c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static p d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.r, viewGroup, false);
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
