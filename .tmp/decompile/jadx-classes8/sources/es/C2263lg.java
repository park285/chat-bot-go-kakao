package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.lg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchContentsFilterTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2263lg implements H5.a {
    public final ConstraintLayout a;
    public final TchTextModuleView b;
    public final TchTextModuleView c;

    public C2263lg(ConstraintLayout constraintLayout, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = tchTextModuleView;
        this.c = tchTextModuleView2;
    }

    public static C2263lg a(View view) {
        int i = 2131367381;
        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367381);
        if (tchTextModuleViewA != null) {
            i = 2131367504;
            TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367504);
            if (tchTextModuleViewA2 != null) {
                return new C2263lg((ConstraintLayout) view, tchTextModuleViewA, tchTextModuleViewA2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2263lg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561582, viewGroup, false);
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
