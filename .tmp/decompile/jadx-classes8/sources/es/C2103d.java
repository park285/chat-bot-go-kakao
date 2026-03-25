package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityBackgroundSelectorBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2103d implements H5.a {
    public final LinearLayout a;
    public final RecyclerView b;
    public final LinearLayout c;

    public C2103d(LinearLayout linearLayout, RecyclerView recyclerView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = recyclerView;
        this.c = linearLayout2;
    }

    public static C2103d a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366152)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new C2103d(linearLayout, recyclerViewA, linearLayout);
    }

    public static C2103d c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2103d d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558434, viewGroup, false);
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
