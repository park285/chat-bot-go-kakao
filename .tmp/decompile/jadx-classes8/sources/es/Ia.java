package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: MultiProfileListActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ia implements H5.a {
    public final FrameLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;
    public final TopShadow d;

    public Ia(FrameLayout frameLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = frameLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
        this.d = topShadow;
    }

    public static Ia a(View view) {
        int i = 2131363448;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363448);
        if (tdEmptyView != null) {
            i = 2131366298;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366298);
            if (recyclerViewA != null) {
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new Ia((FrameLayout) view, tdEmptyView, recyclerViewA, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ia c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ia d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560511, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
