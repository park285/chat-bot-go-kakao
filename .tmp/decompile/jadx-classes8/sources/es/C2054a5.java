package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

/* JADX INFO: renamed from: es.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendCommonSectionDividerViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2054a5 implements H5.a {
    public final LinearLayout a;
    public final View b;

    public C2054a5(LinearLayout linearLayout, View view) {
        this.a = linearLayout;
        this.b = view;
    }

    public static C2054a5 a(View view) {
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            return new C2054a5((LinearLayout) view, viewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363264)));
    }

    public static C2054a5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559529, viewGroup, false);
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
