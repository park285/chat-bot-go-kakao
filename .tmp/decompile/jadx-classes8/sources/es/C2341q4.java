package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: es.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentHellopassSignedBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2341q4 implements H5.a {
    public final FrameLayout a;

    public C2341q4(FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    public static C2341q4 a(View view) {
        if (view != null) {
            return new C2341q4((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static C2341q4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559481, viewGroup, false);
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
