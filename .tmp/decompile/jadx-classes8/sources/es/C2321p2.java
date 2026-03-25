package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatToolFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2321p2 implements H5.a {
    public final ProtectionLayout a;
    public final RecyclerView b;

    public C2321p2(ProtectionLayout protectionLayout, RecyclerView recyclerView) {
        this.a = protectionLayout;
        this.b = recyclerView;
    }

    public static C2321p2 a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131366285);
        if (recyclerViewA != null) {
            return new C2321p2((ProtectionLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366285)));
    }

    public static C2321p2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559180, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
