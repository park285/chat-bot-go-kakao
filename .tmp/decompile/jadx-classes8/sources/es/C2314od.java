package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.kakao.talk.plusfriend.cardsystem.module.view.TchTextModuleView;

/* JADX INFO: renamed from: es.od, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusInfoIconsTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2314od implements H5.a {
    public final ConstraintLayout a;
    public final Guideline b;
    public final LinearLayout c;
    public final TchTextModuleView d;

    public C2314od(ConstraintLayout constraintLayout, Guideline guideline, LinearLayout linearLayout, TchTextModuleView tchTextModuleView) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = linearLayout;
        this.d = tchTextModuleView;
    }

    public static C2314od a(View view) {
        int i = 2131364085;
        Guideline guidelineA = H5.b.a(view, 2131364085);
        if (guidelineA != null) {
            i = 2131364828;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131364828);
            if (linearLayout != null) {
                i = 2131367395;
                TchTextModuleView tchTextModuleViewA = H5.b.a(view, 2131367395);
                if (tchTextModuleViewA != null) {
                    return new C2314od((ConstraintLayout) view, guidelineA, linearLayout, tchTextModuleViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2314od c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560770, viewGroup, false);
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
