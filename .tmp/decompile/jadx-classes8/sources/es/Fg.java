package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: TchShortformEmptyItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Fg implements H5.a {
    public final ConstraintLayout a;
    public final CardView b;
    public final ConstraintLayout c;
    public final TdEmptyView d;

    public Fg(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, TdEmptyView tdEmptyView) {
        this.a = constraintLayout;
        this.b = cardView;
        this.c = constraintLayout2;
        this.d = tdEmptyView;
    }

    public static Fg a(View view) {
        int i = 2131362578;
        CardView cardViewA = H5.b.a(view, 2131362578);
        if (cardViewA != null) {
            i = 2131362591;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362591);
            if (constraintLayoutA != null) {
                i = 2131363469;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
                if (tdEmptyView != null) {
                    return new Fg((ConstraintLayout) view, cardViewA, constraintLayoutA, tdEmptyView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Fg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561605, viewGroup, false);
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
