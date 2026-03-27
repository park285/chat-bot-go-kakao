package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;
import com.kakao.talk.plusfriend.view.PlusChipView;

/* JADX INFO: renamed from: es.wd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusOpenChatTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2457wd implements H5.a {
    public final ConstraintLayout a;
    public final PlusChipView b;
    public final TchTextModuleView c;

    public C2457wd(ConstraintLayout constraintLayout, PlusChipView plusChipView, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = plusChipView;
        this.c = tchTextModuleView;
    }

    public static C2457wd a(View view) {
        int i = 2131362806;
        PlusChipView plusChipViewA = H5.b.a(view, 2131362806);
        if (plusChipViewA != null) {
            i = 2131367504;
            TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367504);
            if (tchTextModuleViewA != null) {
                return new C2457wd((ConstraintLayout) view, plusChipViewA, tchTextModuleViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2457wd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560782, viewGroup, false);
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
