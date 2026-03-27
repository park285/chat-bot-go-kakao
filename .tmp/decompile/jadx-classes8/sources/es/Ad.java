package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: compiled from: PlusPostCommentEmptyTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ad implements H5.a {
    public final ConstraintLayout a;
    public final TchTextModuleView b;

    public Ad(ConstraintLayout constraintLayout, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = tchTextModuleView;
    }

    public static Ad a(View view) {
        TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131365277);
        if (tchTextModuleViewA != null) {
            return new Ad((ConstraintLayout) view, tchTextModuleViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365277)));
    }

    public static Ad c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560786, viewGroup, false);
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
