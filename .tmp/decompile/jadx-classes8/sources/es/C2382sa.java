package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.sa, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabServiceGroupItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2382sa implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final RecyclerView c;

    public C2382sa(LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = recyclerView;
    }

    public static C2382sa a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366150);
        if (recyclerViewA != null) {
            return new C2382sa(linearLayout, linearLayout, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366150)));
    }

    public static C2382sa c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560463, viewGroup, false);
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
