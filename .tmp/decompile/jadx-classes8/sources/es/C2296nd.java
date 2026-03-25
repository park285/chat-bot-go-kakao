package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;

/* JADX INFO: renamed from: es.nd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusImageTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2296nd implements H5.a {
    public final RoundedConstraintLayout a;
    public final TchImageModuleView b;

    public C2296nd(RoundedConstraintLayout roundedConstraintLayout, TchImageModuleView tchImageModuleView) {
        this.a = roundedConstraintLayout;
        this.b = tchImageModuleView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2296nd a(View view) {
        TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364230);
        if (tchImageModuleViewA != null) {
            return new C2296nd((RoundedConstraintLayout) view, tchImageModuleViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131364230)));
    }

    public static C2296nd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560769, viewGroup, false);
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
