package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: nr.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonTooltipBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3003a implements H5.a {
    public final FrameLayout a;
    public final ConstraintLayout b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    public C3003a(FrameLayout frameLayout, ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.a = frameLayout;
        this.b = constraintLayout;
        this.c = imageView;
        this.d = constraintLayout2;
        this.e = textView;
        this.f = textView2;
        this.g = textView3;
    }

    public static C3003a a(View view) {
        ConstraintLayout constraintLayoutA;
        int i = S2.m.f;
        ConstraintLayout constraintLayoutA2 = H5.b.a(view, i);
        if (constraintLayoutA2 != null) {
            i = S2.m.f0;
            ImageView imageView = (ImageView) H5.b.a(view, i);
            if (imageView != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.h0))) != null) {
                i = S2.m.q1;
                TextView textView = (TextView) H5.b.a(view, i);
                if (textView != null) {
                    i = S2.m.t1;
                    TextView textView2 = (TextView) H5.b.a(view, i);
                    if (textView2 != null) {
                        i = S2.m.u1;
                        TextView textView3 = (TextView) H5.b.a(view, i);
                        if (textView3 != null) {
                            return new C3003a((FrameLayout) view, constraintLayoutA2, imageView, constraintLayoutA, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C3003a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C3003a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.a, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
