package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.RoundedCornerLayout;

/* JADX INFO: renamed from: es.rg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchLinkBTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2370rg implements H5.a {
    public final RoundedConstraintLayout a;
    public final TchImageModuleView b;
    public final RoundedCornerLayout c;
    public final TchTextModuleView d;
    public final TchTextModuleView e;
    public final TchTextModuleView f;

    public C2370rg(RoundedConstraintLayout roundedConstraintLayout, TchImageModuleView tchImageModuleView, RoundedCornerLayout roundedCornerLayout, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2, TchTextModuleView tchTextModuleView3) {
        this.a = roundedConstraintLayout;
        this.b = tchImageModuleView;
        this.c = roundedCornerLayout;
        this.d = tchTextModuleView;
        this.e = tchTextModuleView2;
        this.f = tchTextModuleView3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2370rg a(View view) {
        int i = 2131364537;
        TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364537);
        if (tchImageModuleViewA != null) {
            i = 2131364829;
            RoundedCornerLayout roundedCornerLayoutA = H5.b.a(view, 2131364829);
            if (roundedCornerLayoutA != null) {
                i = 2131367364;
                TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367364);
                if (tchTextModuleViewA != null) {
                    i = 2131367371;
                    TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367371);
                    if (tchTextModuleViewA2 != null) {
                        i = 2131367504;
                        TchTextModuleView tchTextModuleViewA3 = H5.b.a(view, 2131367504);
                        if (tchTextModuleViewA3 != null) {
                            return new C2370rg((RoundedConstraintLayout) view, tchImageModuleViewA, roundedCornerLayoutA, tchTextModuleViewA, tchTextModuleViewA2, tchTextModuleViewA3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2370rg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561590, viewGroup, false);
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
