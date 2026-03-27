package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: FragmentTextSelectionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W4 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final ConstraintLayout c;
    public final ScrollView d;

    public W4(ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ScrollView scrollView) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = constraintLayout2;
        this.d = scrollView;
    }

    public static W4 a(View view) {
        int i = 2131362947;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362947);
        if (linearLayout != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366337);
            if (scrollView != null) {
                return new W4(constraintLayout, linearLayout, constraintLayout, scrollView);
            }
            i = 2131366337;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static W4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static W4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559523, viewGroup, false);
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
