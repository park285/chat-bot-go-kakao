package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: compiled from: TchTwoTextTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ng implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TchTextModuleView c;
    public final TchTextModuleView d;

    public Ng(ConstraintLayout constraintLayout, View view, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = tchTextModuleView;
        this.d = tchTextModuleView2;
    }

    public static Ng a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131367398;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367398);
            if (tchTextModuleViewA != null) {
                i = 2131367399;
                TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367399);
                if (tchTextModuleViewA2 != null) {
                    return new Ng((ConstraintLayout) view, viewA, tchTextModuleViewA, tchTextModuleViewA2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ng c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561613, viewGroup, false);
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
