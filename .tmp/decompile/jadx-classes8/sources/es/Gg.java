package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: TchShortformHeaderItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Gg implements H5.a {
    public final ConstraintLayout a;
    public final CardView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final TextView e;

    public Gg(ConstraintLayout constraintLayout, CardView cardView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView) {
        this.a = constraintLayout;
        this.b = cardView;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = textView;
    }

    public static Gg a(View view) {
        int i = 2131362578;
        CardView cardViewA = H5.b.a(view, 2131362578);
        if (cardViewA != null) {
            i = 2131362591;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362591);
            if (constraintLayoutA != null) {
                i = 2131364811;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364811);
                if (constraintLayoutA2 != null) {
                    i = 2131367504;
                    TextView textView = (TextView) H5.b.a(view, 2131367504);
                    if (textView != null) {
                        return new Gg((ConstraintLayout) view, cardViewA, constraintLayoutA, constraintLayoutA2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Gg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561606, viewGroup, false);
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
