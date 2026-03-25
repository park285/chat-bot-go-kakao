package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.sg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TchPostCommentHeaderTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2388sg implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ConstraintLayout c;
    public final TchTextModuleView d;
    public final TchTextModuleView e;

    public C2388sg(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TchTextModuleView tchTextModuleView, TchTextModuleView tchTextModuleView2) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = constraintLayout2;
        this.d = tchTextModuleView;
        this.e = tchTextModuleView2;
    }

    public static C2388sg a(View view) {
        int i = 2131364556;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364556);
        if (imageView != null) {
            i = 2131366241;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366241);
            if (constraintLayoutA != null) {
                i = 2131367403;
                TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367403);
                if (tchTextModuleViewA != null) {
                    i = 2131367459;
                    TchTextModuleView tchTextModuleViewA2 = H5.b.a(view, 2131367459);
                    if (tchTextModuleViewA2 != null) {
                        return new C2388sg((ConstraintLayout) view, imageView, constraintLayoutA, tchTextModuleViewA, tchTextModuleViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2388sg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561591, viewGroup, false);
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
