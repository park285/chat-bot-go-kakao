package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.recyclerview.indicator.TchCircleIndicator;
import com.kakao.talk.plusfriend.cardsystem.recyclerview.indicator.pageindicator.TchPageIndicator;

/* JADX INFO: renamed from: es.kd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusHorizontalSwipeTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2242kd implements H5.a {
    public final RoundedConstraintLayout a;
    public final View b;
    public final TchCircleIndicator c;
    public final TchPageIndicator d;
    public final RecyclerView e;
    public final TextView f;

    public C2242kd(RoundedConstraintLayout roundedConstraintLayout, View view, TchCircleIndicator tchCircleIndicator, TchPageIndicator tchPageIndicator, RecyclerView recyclerView, TextView textView) {
        this.a = roundedConstraintLayout;
        this.b = view;
        this.c = tchCircleIndicator;
        this.d = tchPageIndicator;
        this.e = recyclerView;
        this.f = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2242kd a(View view) {
        int i = 2131362306;
        View viewA = H5.b.a(view, 2131362306);
        if (viewA != null) {
            i = 2131364394;
            TchCircleIndicator tchCircleIndicatorA = H5.b.a(view, 2131364394);
            if (tchCircleIndicatorA != null) {
                i = 2131364396;
                TchPageIndicator tchPageIndicatorA = H5.b.a(view, 2131364396);
                if (tchPageIndicatorA != null) {
                    i = 2131366301;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366301);
                    if (recyclerViewA != null) {
                        i = 2131367333;
                        TextView textView = (TextView) H5.b.a(view, 2131367333);
                        if (textView != null) {
                            return new C2242kd((RoundedConstraintLayout) view, viewA, tchCircleIndicatorA, tchPageIndicatorA, recyclerViewA, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2242kd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560766, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedConstraintLayout getRoot() {
        return this.a;
    }
}
