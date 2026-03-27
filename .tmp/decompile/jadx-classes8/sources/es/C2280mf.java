package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: es.mf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: QrLoginPasscodeActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2280mf implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;

    public C2280mf(FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = frameLayout2;
    }

    public static C2280mf a(View view) {
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363957);
        if (frameLayout != null) {
            return new C2280mf((FrameLayout) view, frameLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363957)));
    }

    public static C2280mf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2280mf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560916, viewGroup, false);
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
