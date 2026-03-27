package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchIconModuleView;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: compiled from: TchTextExtraInfoTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Mg implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final TchIconModuleView d;
    public final ConstraintLayout e;
    public final ImageView f;
    public final TchTextModuleView g;
    public final TchTextModuleView h;

    public Mg(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TchIconModuleView tchIconModuleView, ConstraintLayout constraintLayout3, ImageView imageView2, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = tchIconModuleView;
        this.e = constraintLayout3;
        this.f = imageView2;
        this.g = tchTextModuleView;
        this.h = tchTextModuleView2;
    }

    public static Mg a(View view) {
        int i = 2131364556;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364556);
        if (imageView != null) {
            i = 2131364950;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364950);
            if (constraintLayoutA != null) {
                i = 2131364955;
                TchIconModuleView tchIconModuleViewA = H5.b.a(view, 2131364955);
                if (tchIconModuleViewA != null) {
                    i = 2131366241;
                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131366241);
                    if (constraintLayoutA2 != null) {
                        i = 2131367210;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131367210);
                        if (imageView2 != null) {
                            i = 2131367403;
                            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367403);
                            if (tchTextModuleViewA != null) {
                                i = 2131367459;
                                TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367459);
                                if (tchTextModuleViewA2 != null) {
                                    return new Mg((ConstraintLayout) view, imageView, constraintLayoutA, tchIconModuleViewA, constraintLayoutA2, imageView2, tchTextModuleViewA, tchTextModuleViewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Mg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561612, viewGroup, false);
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
