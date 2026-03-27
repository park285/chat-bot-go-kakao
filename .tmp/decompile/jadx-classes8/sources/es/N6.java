package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: InappAddressSuggestToolsItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class N6 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final View d;
    public final View e;

    public N6(ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view, View view2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = view;
        this.e = view2;
    }

    public static N6 a(View view) {
        int i = 2131362138;
        TextView textView = (TextView) H5.b.a(view, 2131362138);
        if (textView != null) {
            i = 2131363168;
            TextView textView2 = (TextView) H5.b.a(view, 2131363168);
            if (textView2 != null) {
                i = 2131364158;
                View viewA = H5.b.a(view, 2131364158);
                if (viewA != null) {
                    i = 2131367675;
                    View viewA2 = H5.b.a(view, 2131367675);
                    if (viewA2 != null) {
                        return new N6((ConstraintLayout) view, textView, textView2, viewA, viewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static N6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559938, viewGroup, false);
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
