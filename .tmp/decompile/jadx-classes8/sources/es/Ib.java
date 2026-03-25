package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusCommerceCTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ib implements H5.a {
    public final RoundedConstraintLayout a;
    public final Guideline b;
    public final RoundedImageView c;
    public final LinearLayout d;
    public final RecyclerView e;
    public final RoundedConstraintLayout f;
    public final TchTextModuleView g;

    public Ib(RoundedConstraintLayout roundedConstraintLayout, Guideline guideline, RoundedImageView roundedImageView, LinearLayout linearLayout, RecyclerView recyclerView, RoundedConstraintLayout roundedConstraintLayout2, TchTextModuleView tchTextModuleView) {
        this.a = roundedConstraintLayout;
        this.b = guideline;
        this.c = roundedImageView;
        this.d = linearLayout;
        this.e = recyclerView;
        this.f = roundedConstraintLayout2;
        this.g = tchTextModuleView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Ib a(View view) {
        int i = 2131364088;
        Guideline guidelineA = H5.b.a(view, 2131364088);
        if (guidelineA != null) {
            i = 2131364230;
            RoundedImageView roundedImageViewA = H5.b.a(view, 2131364230);
            if (roundedImageViewA != null) {
                i = 2131364837;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364837);
                if (linearLayout != null) {
                    i = 2131366149;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366149);
                    if (recyclerViewA != null) {
                        RoundedConstraintLayout roundedConstraintLayout = (RoundedConstraintLayout) view;
                        i = 2131367504;
                        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367504);
                        if (tchTextModuleViewA != null) {
                            return new Ib(roundedConstraintLayout, guidelineA, roundedImageViewA, linearLayout, recyclerViewA, roundedConstraintLayout, tchTextModuleViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ib c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560650, viewGroup, false);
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
