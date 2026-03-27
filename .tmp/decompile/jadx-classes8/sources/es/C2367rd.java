package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;

/* JADX INFO: renamed from: es.rd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusKakaoTvEmptyTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2367rd implements H5.a {
    public final RoundedConstraintLayout a;
    public final View b;

    public C2367rd(RoundedConstraintLayout roundedConstraintLayout, View view) {
        this.a = roundedConstraintLayout;
        this.b = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2367rd a(View view) {
        View viewA = H5.b.a(view, 2131363469);
        if (viewA != null) {
            return new C2367rd((RoundedConstraintLayout) view, viewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363469)));
    }

    public static C2367rd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560773, viewGroup, false);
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
