package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.fg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchAgeAuthTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2156fg implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final TchTextModuleView c;
    public final TchIconModuleView d;
    public final TchTextModuleView e;

    public C2156fg(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, TchTextModuleView tchTextModuleView, TchIconModuleView tchIconModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = tchTextModuleView;
        this.d = tchIconModuleView;
        this.e = tchTextModuleView2;
    }

    public static C2156fg a(View view) {
        int i = 2131362361;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362361);
        if (tdSquareButton != null) {
            i = 2131363190;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131363190);
            if (tchTextModuleViewA != null) {
                i = 2131364182;
                TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131364182);
                if (tchIconModuleViewA != null) {
                    i = 2131367154;
                    TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367154);
                    if (tchTextModuleViewA2 != null) {
                        return new C2156fg((ConstraintLayout) view, tdSquareButton, tchTextModuleViewA, tchIconModuleViewA, tchTextModuleViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2156fg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561575, viewGroup, false);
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
