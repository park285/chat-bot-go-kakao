package Qp;

import Kp.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCheckBox;

/* JADX INFO: compiled from: ItemMediaPhotoBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class d implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final TdCheckBox f;
    public final View g;
    public final TextView h;
    public final View i;
    public final ImageView j;
    public final LinearLayout k;
    public final ImageView l;

    public d(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TdCheckBox tdCheckBox, View view, TextView textView, View view2, ImageView imageView4, LinearLayout linearLayout, ImageView imageView5) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = tdCheckBox;
        this.g = view;
        this.h = textView;
        this.i = view2;
        this.j = imageView4;
        this.k = linearLayout;
        this.l = imageView5;
    }

    public static d a(View view) {
        View viewA;
        View viewA2;
        int i = Kp.h.a;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
        if (frameLayout != null) {
            i = Kp.h.b;
            ImageView imageView = (ImageView) H5.b.a(view, i);
            if (imageView != null) {
                i = Kp.h.e;
                ImageView imageView2 = (ImageView) H5.b.a(view, i);
                if (imageView2 != null) {
                    i = Kp.h.j;
                    ImageView imageView3 = (ImageView) H5.b.a(view, i);
                    if (imageView3 != null) {
                        i = Kp.h.o;
                        TdCheckBox tdCheckBox = (TdCheckBox) H5.b.a(view, i);
                        if (tdCheckBox != null && (viewA = H5.b.a(view, (i = Kp.h.p))) != null) {
                            i = Kp.h.q;
                            TextView textView = (TextView) H5.b.a(view, i);
                            if (textView != null && (viewA2 = H5.b.a(view, (i = Kp.h.s))) != null) {
                                i = Kp.h.t;
                                ImageView imageView4 = (ImageView) H5.b.a(view, i);
                                if (imageView4 != null) {
                                    i = Kp.h.u;
                                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                                    if (linearLayout != null) {
                                        i = Kp.h.w;
                                        ImageView imageView5 = (ImageView) H5.b.a(view, i);
                                        if (imageView5 != null) {
                                            return new d((ConstraintLayout) view, frameLayout, imageView, imageView2, imageView3, tdCheckBox, viewA, textView, viewA2, imageView4, linearLayout, imageView5);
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

    public static d c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(j.f, viewGroup, false);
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
