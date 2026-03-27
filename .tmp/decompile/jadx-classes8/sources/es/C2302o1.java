package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogReactionFriendBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2302o1 implements H5.a {
    public final RelativeLayout a;
    public final RecyclerView b;
    public final ProtectionLayout c;

    public C2302o1(RelativeLayout relativeLayout, RecyclerView recyclerView, ProtectionLayout protectionLayout) {
        this.a = relativeLayout;
        this.b = recyclerView;
        this.c = protectionLayout;
    }

    public static C2302o1 a(View view) {
        int i = 2131362646;
        RecyclerView recyclerViewA = H5.b.a(view, 2131362646);
        if (recyclerViewA != null) {
            i = 2131366052;
            ProtectionLayout protectionLayoutA = H5.b.a(view, 2131366052);
            if (protectionLayoutA != null) {
                return new C2302o1((RelativeLayout) view, recyclerViewA, protectionLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2302o1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558825, viewGroup, false);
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
