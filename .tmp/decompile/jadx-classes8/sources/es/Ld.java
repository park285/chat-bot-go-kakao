package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;

/* JADX INFO: compiled from: PlusTemplateContainerItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ld implements H5.a {
    public final RoundedConstraintLayout a;
    public final RecyclerView b;

    public Ld(RoundedConstraintLayout roundedConstraintLayout, RecyclerView recyclerView) {
        this.a = roundedConstraintLayout;
        this.b = recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Ld a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131366301);
        if (recyclerViewA != null) {
            return new Ld((RoundedConstraintLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366301)));
    }

    public static Ld c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560799, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedConstraintLayout getRoot() {
        return this.a;
    }
}
