package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: PlusDividerTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Kb implements H5.a {
    public final View a;

    public Kb(View view) {
        this.a = view;
    }

    public static Kb a(View view) {
        if (view != null) {
            return new Kb(view);
        }
        throw new NullPointerException("rootView");
    }

    public static Kb b(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560652, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    public View getRoot() {
        return this.a;
    }
}
