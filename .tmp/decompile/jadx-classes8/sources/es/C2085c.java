package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: es.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityAdviewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2085c implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final FrameLayout c;

    public C2085c(FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = frameLayout3;
    }

    public static C2085c a(View view) {
        int i = 2131363946;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363946);
        if (frameLayout != null) {
            i = 2131363961;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131363961);
            if (frameLayout2 != null) {
                return new C2085c((FrameLayout) view, frameLayout, frameLayout2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2085c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2085c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558432, viewGroup, false);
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
