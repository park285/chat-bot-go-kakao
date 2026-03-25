package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: ItemProfileDdayBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y6 implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final H7 c;

    public Y6(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, H7 h7) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = h7;
    }

    public static Y6 a(View view) {
        int i = 2131362401;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362401);
        if (tdSquareButton != null) {
            i = 2131363133;
            View viewA = H5.b.a(view, 2131363133);
            if (viewA != null) {
                return new Y6((ConstraintLayout) view, tdSquareButton, H7.a(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Y6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559995, viewGroup, false);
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
