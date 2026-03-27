package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.ld, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusIconTextTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2260ld implements H5.a {
    public final ConstraintLayout a;
    public final TchImageModuleView b;
    public final TchTextModuleView c;

    public C2260ld(ConstraintLayout constraintLayout, TchImageModuleView tchImageModuleView, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = tchImageModuleView;
        this.c = tchTextModuleView;
    }

    public static C2260ld a(View view) {
        int i = 2131364536;
        TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364536);
        if (tchImageModuleViewA != null) {
            i = 2131367500;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367500);
            if (tchTextModuleViewA != null) {
                return new C2260ld((ConstraintLayout) view, tchImageModuleViewA, tchTextModuleViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2260ld c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560767, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
