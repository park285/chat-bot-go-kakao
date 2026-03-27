package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.zf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RecommendedUsersListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2513zf implements H5.a {
    public final RelativeLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;
    public final RelativeLayout d;
    public final TopShadow e;

    public C2513zf(RelativeLayout relativeLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView, RelativeLayout relativeLayout2, TopShadow topShadow) {
        this.a = relativeLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
        this.d = relativeLayout2;
        this.e = topShadow;
    }

    public static C2513zf a(View view) {
        int i = 2131363471;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363471);
        if (tdEmptyView != null) {
            i = 2131365077;
            RecyclerView recyclerViewA = H5.b.a(view, 2131365077);
            if (recyclerViewA != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new C2513zf(relativeLayout, tdEmptyView, recyclerViewA, relativeLayout, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2513zf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2513zf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561022, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
