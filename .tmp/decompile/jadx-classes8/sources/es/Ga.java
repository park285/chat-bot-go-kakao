package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.widget.CommonCountButtonToolbar;

/* JADX INFO: compiled from: MultiProfileDesignationActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ga implements H5.a {
    public final ProtectionLayout a;
    public final LinearLayout b;
    public final TdEmptyView c;
    public final ProtectionLayout d;
    public final RecyclerView e;
    public final RecyclerView f;
    public final CommonCountButtonToolbar g;
    public final TopShadow h;

    public Ga(ProtectionLayout protectionLayout, LinearLayout linearLayout, TdEmptyView tdEmptyView, ProtectionLayout protectionLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, CommonCountButtonToolbar commonCountButtonToolbar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = linearLayout;
        this.c = tdEmptyView;
        this.d = protectionLayout2;
        this.e = recyclerView;
        this.f = recyclerView2;
        this.g = commonCountButtonToolbar;
        this.h = topShadow;
    }

    public static Ga a(View view) {
        int i = 2131363000;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363000);
        if (linearLayout != null) {
            i = 2131363459;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363459);
            if (tdEmptyView != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131366152;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                if (recyclerViewA != null) {
                    i = 2131366431;
                    RecyclerView recyclerViewA2 = H5.b.a(view, 2131366431);
                    if (recyclerViewA2 != null) {
                        i = 2131367184;
                        CommonCountButtonToolbar commonCountButtonToolbarA = H5.b.a(view, 2131367184);
                        if (commonCountButtonToolbarA != null) {
                            i = 2131367240;
                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                            if (topShadow != null) {
                                return new Ga(protectionLayout, linearLayout, tdEmptyView, protectionLayout, recyclerViewA, recyclerViewA2, commonCountButtonToolbarA, topShadow);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ga c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ga d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560509, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
