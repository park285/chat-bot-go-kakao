package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: renamed from: es.f9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutProfileReactionPollBottomBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2149f9 implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;

    public C2149f9(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
    }

    public static C2149f9 a(View view) {
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362389);
        if (tdSquareButton != null) {
            return new C2149f9((ConstraintLayout) view, tdSquareButton);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131362389)));
    }

    public static C2149f9 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2149f9 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560312, viewGroup, false);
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
