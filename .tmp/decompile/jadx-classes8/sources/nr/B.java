package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: TdDialogYearMonthPickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ConstraintLayout c;
    public final RecyclerView d;
    public final LinearLayout e;
    public final View f;
    public final RecyclerView g;
    public final TextView h;

    public B(ConstraintLayout constraintLayout, View view, ConstraintLayout constraintLayout2, RecyclerView recyclerView, LinearLayout linearLayout, View view2, RecyclerView recyclerView2, TextView textView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = constraintLayout2;
        this.d = recyclerView;
        this.e = linearLayout;
        this.f = view2;
        this.g = recyclerView2;
        this.h = textView;
    }

    public static B a(View view) {
        View viewA;
        RecyclerView recyclerViewA;
        int i = S2.m.j;
        View viewA2 = H5.b.a(view, i);
        if (viewA2 != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = S2.m.m0;
            RecyclerView recyclerViewA2 = H5.b.a(view, i);
            if (recyclerViewA2 != null) {
                i = S2.m.R0;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                if (linearLayout != null && (viewA = H5.b.a(view, (i = S2.m.j1))) != null && (recyclerViewA = H5.b.a(view, (i = S2.m.J1))) != null) {
                    i = S2.m.K1;
                    TextView textView = (TextView) H5.b.a(view, i);
                    if (textView != null) {
                        return new B(constraintLayout, viewA2, constraintLayout, recyclerViewA2, linearLayout, viewA, recyclerViewA, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static B c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.D, viewGroup, false);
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
