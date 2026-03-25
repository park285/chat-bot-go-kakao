package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.xb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PickerSheetTopSelectedListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2473xb implements H5.a {
    public final LinearLayout a;
    public final View b;
    public final RecyclerView c;

    public C2473xb(LinearLayout linearLayout, View view, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = view;
        this.c = recyclerView;
    }

    public static C2473xb a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131365077;
            RecyclerView recyclerViewA = H5.b.a(view, 2131365077);
            if (recyclerViewA != null) {
                return new C2473xb((LinearLayout) view, viewA, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2473xb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560627, viewGroup, false);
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
