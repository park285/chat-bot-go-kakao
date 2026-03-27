package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: FragmentProfileDdayListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class L4 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;
    public final TdEmptyView d;
    public final TopShadow e;

    public L4(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView, TdEmptyView tdEmptyView2, TopShadow topShadow) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
        this.d = tdEmptyView2;
        this.e = topShadow;
    }

    public static L4 a(View view) {
        int i = 2131366168;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366168);
        if (tdEmptyView != null) {
            i = 2131366287;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366287);
            if (recyclerViewA != null) {
                i = 2131366838;
                TdEmptyView tdEmptyView2 = (TdEmptyView) H5.b.a(view, 2131366838);
                if (tdEmptyView2 != null) {
                    i = 2131367240;
                    TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                    if (topShadow != null) {
                        return new L4((ConstraintLayout) view, tdEmptyView, recyclerViewA, tdEmptyView2, topShadow);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static L4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static L4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559508, viewGroup, false);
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
