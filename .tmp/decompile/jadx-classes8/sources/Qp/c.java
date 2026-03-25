package Qp;

import Kp.j;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;

/* JADX INFO: compiled from: FragmentMediaStoreBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class c implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final FastScroller c;
    public final LinearLayout d;
    public final Space e;
    public final FrameLayout f;
    public final RecyclerView g;
    public final LinearLayout h;
    public final RecyclerView i;

    public c(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, FastScroller fastScroller, LinearLayout linearLayout, Space space, FrameLayout frameLayout, RecyclerView recyclerView, LinearLayout linearLayout2, RecyclerView recyclerView2) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = fastScroller;
        this.d = linearLayout;
        this.e = space;
        this.f = frameLayout;
        this.g = recyclerView;
        this.h = linearLayout2;
        this.i = recyclerView2;
    }

    public static c a(View view) {
        RecyclerView recyclerViewA;
        RecyclerView recyclerViewA2;
        int i = Kp.h.d;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, i);
        if (tdEmptyView != null) {
            i = Kp.h.f;
            FastScroller fastScroller = (FastScroller) H5.b.a(view, i);
            if (fastScroller != null) {
                i = Kp.h.g;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                if (linearLayout != null) {
                    i = Kp.h.h;
                    Space space = (Space) H5.b.a(view, i);
                    if (space != null) {
                        i = Kp.h.i;
                        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
                        if (frameLayout != null && (recyclerViewA = H5.b.a(view, (i = Kp.h.k))) != null) {
                            i = Kp.h.l;
                            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, i);
                            if (linearLayout2 != null && (recyclerViewA2 = H5.b.a(view, (i = Kp.h.m))) != null) {
                                return new c((ProtectionLayout) view, tdEmptyView, fastScroller, linearLayout, space, frameLayout, recyclerViewA, linearLayout2, recyclerViewA2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(j.c, viewGroup, false);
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
