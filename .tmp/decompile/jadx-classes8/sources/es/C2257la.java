package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.la, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionGlobalServiceGroupBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2257la implements H5.a {
    public final RelativeLayout a;
    public final RelativeLayout b;
    public final RecyclerView c;

    public C2257la(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RecyclerView recyclerView) {
        this.a = relativeLayout;
        this.b = relativeLayout2;
        this.c = recyclerView;
    }

    public static C2257la a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366150);
        if (recyclerViewA != null) {
            return new C2257la(relativeLayout, relativeLayout, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366150)));
    }

    public static C2257la c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560456, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
