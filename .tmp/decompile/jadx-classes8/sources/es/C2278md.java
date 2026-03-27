package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.md, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusIconTextV2TemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2278md implements H5.a {
    public final ConstraintLayout a;
    public final TchIconModuleView b;
    public final TchIconModuleView c;
    public final TchTextModuleView d;
    public final TchTextModuleView e;

    public C2278md(ConstraintLayout constraintLayout, TchIconModuleView tchIconModuleView, TchIconModuleView tchIconModuleView2, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = tchIconModuleView;
        this.c = tchIconModuleView2;
        this.d = tchTextModuleView;
        this.e = tchTextModuleView2;
    }

    public static C2278md a(View view) {
        int i = 2131364540;
        TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131364540);
        if (tchIconModuleViewA != null) {
            i = 2131364556;
            TchIconModuleView tchIconModuleViewA2 = H5.b.a(view, 2131364556);
            if (tchIconModuleViewA2 != null) {
                i = 2131367403;
                TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367403);
                if (tchTextModuleViewA != null) {
                    i = 2131367459;
                    TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367459);
                    if (tchTextModuleViewA2 != null) {
                        return new C2278md((ConstraintLayout) view, tchIconModuleViewA, tchIconModuleViewA2, tchTextModuleViewA, tchTextModuleViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2278md c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560768, viewGroup, false);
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
