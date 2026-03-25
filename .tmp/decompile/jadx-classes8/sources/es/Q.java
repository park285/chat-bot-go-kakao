package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: ActivityShakeHomeLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TdEmptyView c;
    public final ConstraintLayout d;
    public final RecyclerView e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final TextView h;

    public Q(ConstraintLayout constraintLayout, TextView textView, TdEmptyView tdEmptyView, ConstraintLayout constraintLayout2, RecyclerView recyclerView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = tdEmptyView;
        this.d = constraintLayout2;
        this.e = recyclerView;
        this.f = linearLayout;
        this.g = linearLayout2;
        this.h = textView2;
    }

    public static Q a(View view) {
        int i = 2131362478;
        TextView textView = (TextView) H5.b.a(view, 2131362478);
        if (textView != null) {
            i = 2131363469;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
            if (tdEmptyView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131366149;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366149);
                if (recyclerViewA != null) {
                    i = 2131366509;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366509);
                    if (linearLayout != null) {
                        i = 2131366510;
                        LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131366510);
                        if (linearLayout2 != null) {
                            i = 2131367587;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367587);
                            if (textView2 != null) {
                                return new Q(constraintLayout, textView, tdEmptyView, constraintLayout, recyclerViewA, linearLayout, linearLayout2, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Q c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Q d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558496, viewGroup, false);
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
