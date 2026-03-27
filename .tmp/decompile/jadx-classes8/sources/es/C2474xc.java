package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;

/* JADX INFO: renamed from: es.xc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendHomeBottomSlideBadgeInfoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2474xc implements H5.a {
    public final ProtectionLayout a;
    public final TextView b;
    public final View c;
    public final View d;
    public final ConstraintLayout e;
    public final C2274m9 f;
    public final C2274m9 g;
    public final C2274m9 h;
    public final C2274m9 i;
    public final C2274m9 j;
    public final FrameLayout k;
    public final View l;
    public final TextView m;
    public final TextView n;

    public C2474xc(ProtectionLayout protectionLayout, TextView textView, View view, View view2, ConstraintLayout constraintLayout, C2274m9 c2274m9, C2274m9 c2274m92, C2274m9 c2274m93, C2274m9 c2274m94, C2274m9 c2274m95, FrameLayout frameLayout, View view3, TextView textView2, TextView textView3) {
        this.a = protectionLayout;
        this.b = textView;
        this.c = view;
        this.d = view2;
        this.e = constraintLayout;
        this.f = c2274m9;
        this.g = c2274m92;
        this.h = c2274m93;
        this.i = c2274m94;
        this.j = c2274m95;
        this.k = frameLayout;
        this.l = view3;
        this.m = textView2;
        this.n = textView3;
    }

    public static C2474xc a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131364102;
                View viewA2 = H5.b.a(view, 2131364102);
                if (viewA2 != null) {
                    i = 2131364814;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364814);
                    if (constraintLayoutA != null) {
                        i = 2131364821;
                        View viewA3 = H5.b.a(view, 2131364821);
                        if (viewA3 != null) {
                            C2274m9 c2274m9A = C2274m9.a(viewA3);
                            i = 2131364822;
                            View viewA4 = H5.b.a(view, 2131364822);
                            if (viewA4 != null) {
                                C2274m9 c2274m9A2 = C2274m9.a(viewA4);
                                i = 2131364823;
                                View viewA5 = H5.b.a(view, 2131364823);
                                if (viewA5 != null) {
                                    C2274m9 c2274m9A3 = C2274m9.a(viewA5);
                                    i = 2131364824;
                                    View viewA6 = H5.b.a(view, 2131364824);
                                    if (viewA6 != null) {
                                        C2274m9 c2274m9A4 = C2274m9.a(viewA6);
                                        i = 2131364825;
                                        View viewA7 = H5.b.a(view, 2131364825);
                                        if (viewA7 != null) {
                                            C2274m9 c2274m9A5 = C2274m9.a(viewA7);
                                            i = 2131364826;
                                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364826);
                                            if (frameLayout != null) {
                                                i = 2131365795;
                                                View viewA8 = H5.b.a(view, 2131365795);
                                                if (viewA8 != null) {
                                                    i = 2131366202;
                                                    TextView textView2 = (TextView) H5.b.a(view, 2131366202);
                                                    if (textView2 != null) {
                                                        i = 2131367154;
                                                        TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                                                        if (textView3 != null) {
                                                            return new C2474xc((ProtectionLayout) view, textView, viewA, viewA2, constraintLayoutA, c2274m9A, c2274m9A2, c2274m9A3, c2274m9A4, c2274m9A5, frameLayout, viewA8, textView2, textView3);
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

    public static C2474xc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2474xc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560708, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
