package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchImageModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.RoundedFrameLayout;

/* JADX INFO: renamed from: es.hg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchCardViewTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2192hg implements H5.a {
    public final RoundedConstraintLayout a;
    public final RoundedFrameLayout b;
    public final TchIconModuleView c;
    public final TchImageModuleView d;
    public final ConstraintLayout e;
    public final ConstraintLayout f;
    public final TchTextModuleView g;
    public final TextView h;

    public C2192hg(RoundedConstraintLayout roundedConstraintLayout, RoundedFrameLayout roundedFrameLayout, TchIconModuleView tchIconModuleView, TchImageModuleView tchImageModuleView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TchTextModuleView tchTextModuleView, TextView textView) {
        this.a = roundedConstraintLayout;
        this.b = roundedFrameLayout;
        this.c = tchIconModuleView;
        this.d = tchImageModuleView;
        this.e = constraintLayout;
        this.f = constraintLayout2;
        this.g = tchTextModuleView;
        this.h = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2192hg a(View view) {
        int i = 2131363235;
        RoundedFrameLayout roundedFrameLayoutA = H5.b.a(view, 2131363235);
        if (roundedFrameLayoutA != null) {
            i = 2131364508;
            TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131364508);
            if (tchIconModuleViewA != null) {
                i = 2131364537;
                TchImageModuleView tchImageModuleViewA = H5.b.a(view, 2131364537);
                if (tchImageModuleViewA != null) {
                    i = 2131364808;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364808);
                    if (constraintLayoutA != null) {
                        i = 2131364829;
                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364829);
                        if (constraintLayoutA2 != null) {
                            i = 2131367316;
                            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367316);
                            if (tchTextModuleViewA != null) {
                                i = 2131367402;
                                TextView textView = (TextView) H5.b.a(view, 2131367402);
                                if (textView != null) {
                                    return new C2192hg((RoundedConstraintLayout) view, roundedFrameLayoutA, tchIconModuleViewA, tchImageModuleViewA, constraintLayoutA, constraintLayoutA2, tchTextModuleViewA, textView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2192hg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561578, viewGroup, false);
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
