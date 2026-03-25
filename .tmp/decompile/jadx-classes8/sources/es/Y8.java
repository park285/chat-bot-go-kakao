package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutProfileCountAnimationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y8 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;

    public Y8(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
        this.f = textView5;
        this.g = textView6;
    }

    public static Y8 a(View view) {
        int i = 2131367517;
        TextView textView = (TextView) H5.b.a(view, 2131367517);
        if (textView != null) {
            i = 2131367518;
            TextView textView2 = (TextView) H5.b.a(view, 2131367518);
            if (textView2 != null) {
                i = 2131367519;
                TextView textView3 = (TextView) H5.b.a(view, 2131367519);
                if (textView3 != null) {
                    i = 2131367520;
                    TextView textView4 = (TextView) H5.b.a(view, 2131367520);
                    if (textView4 != null) {
                        i = 2131367521;
                        TextView textView5 = (TextView) H5.b.a(view, 2131367521);
                        if (textView5 != null) {
                            i = 2131367522;
                            TextView textView6 = (TextView) H5.b.a(view, 2131367522);
                            if (textView6 != null) {
                                return new Y8((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560303, viewGroup, false);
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
