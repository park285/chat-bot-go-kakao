package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.ug, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchPostExtraInfoTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2424ug implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final ConstraintLayout d;
    public final TchTextModuleView e;
    public final TchTextModuleView f;

    public C2424ug(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = constraintLayout3;
        this.e = tchTextModuleView;
        this.f = tchTextModuleView2;
    }

    public static C2424ug a(View view) {
        int i = 2131364540;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364540);
        if (imageView != null) {
            i = 2131364950;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364950);
            if (constraintLayoutA != null) {
                i = 2131366241;
                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366241);
                if (constraintLayoutA2 != null) {
                    i = 2131367403;
                    TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367403);
                    if (tchTextModuleViewA != null) {
                        i = 2131367459;
                        TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367459);
                        if (tchTextModuleViewA2 != null) {
                            return new C2424ug((ConstraintLayout) view, imageView, constraintLayoutA, constraintLayoutA2, tchTextModuleViewA, tchTextModuleViewA2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2424ug c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561594, viewGroup, false);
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
