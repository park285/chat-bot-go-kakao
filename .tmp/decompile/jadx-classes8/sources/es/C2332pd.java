package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.pd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusInfoTextTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2332pd implements H5.a {
    public final ConstraintLayout a;
    public final Guideline b;
    public final TchTextModuleView c;
    public final TchTextModuleView d;

    public C2332pd(ConstraintLayout constraintLayout, Guideline guideline, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = tchTextModuleView;
        this.d = tchTextModuleView2;
    }

    public static C2332pd a(View view) {
        int i = 2131364085;
        Guideline guidelineA = H5.b.a(view, 2131364085);
        if (guidelineA != null) {
            i = 2131367395;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367395);
            if (tchTextModuleViewA != null) {
                i = 2131367511;
                TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367511);
                if (tchTextModuleViewA2 != null) {
                    return new C2332pd((ConstraintLayout) view, guidelineA, tchTextModuleViewA, tchTextModuleViewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2332pd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560771, viewGroup, false);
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
