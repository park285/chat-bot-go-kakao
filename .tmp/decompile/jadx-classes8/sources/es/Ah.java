package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: WebviewPopupContextLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ah implements H5.a {
    public final FrameLayout a;
    public final LinearLayout b;

    public Ah(FrameLayout frameLayout, LinearLayout linearLayout) {
        this.a = frameLayout;
        this.b = linearLayout;
    }

    public static Ah a(View view) {
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365260);
        if (linearLayout != null) {
            return new Ah((FrameLayout) view, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365260)));
    }

    public static Ah c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ah d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561694, viewGroup, false);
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
