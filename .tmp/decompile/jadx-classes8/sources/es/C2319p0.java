package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AudioPopupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2319p0 implements H5.a {
    public final LinearLayout a;

    public C2319p0(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    public static C2319p0 a(View view) {
        if (view != null) {
            return new C2319p0((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2319p0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2319p0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558539, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
