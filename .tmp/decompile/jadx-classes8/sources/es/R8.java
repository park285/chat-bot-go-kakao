package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LayoutPlusCardItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class R8 implements H5.a {
    public final ConstraintLayout a;
    public final CardView b;
    public final ConstraintLayout c;
    public final Q8 d;
    public final ConstraintLayout e;
    public final RecyclerView f;

    public R8(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, Q8 q8, ConstraintLayout constraintLayout3, RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = cardView;
        this.c = constraintLayout2;
        this.d = q8;
        this.e = constraintLayout3;
        this.f = recyclerView;
    }

    public static R8 a(View view) {
        int i = 2131362578;
        CardView cardViewA = H5.b.a(view, 2131362578);
        if (cardViewA != null) {
            i = 2131362591;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362591);
            if (constraintLayoutA != null) {
                i = 2131364112;
                View viewA = H5.b.a(view, 2131364112);
                if (viewA != null) {
                    Q8 q8A = Q8.a(viewA);
                    i = 2131364811;
                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364811);
                    if (constraintLayoutA2 != null) {
                        i = 2131366299;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131366299);
                        if (recyclerViewA != null) {
                            return new R8((ConstraintLayout) view, cardViewA, constraintLayoutA, q8A, constraintLayoutA2, recyclerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static R8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560295, viewGroup, false);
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
