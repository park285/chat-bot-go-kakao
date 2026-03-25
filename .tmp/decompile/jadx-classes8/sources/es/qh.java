package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdSquareButton;
import com.kakao.talk.core.ui.widget.TdTextField;

/* JADX INFO: compiled from: VoiceroomCreateFragmentContentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class qh implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final ConstraintLayout c;
    public final TdTextField d;

    public qh(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, ConstraintLayout constraintLayout2, TdTextField tdTextField) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = constraintLayout2;
        this.d = tdTextField;
    }

    public static qh a(View view) {
        int i = 2131362398;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362398);
        if (tdSquareButton != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            TdTextField tdTextField = (TdTextField) H5.b.a(view, 2131367107);
            if (tdTextField != null) {
                return new qh(constraintLayout, tdSquareButton, constraintLayout, tdTextField);
            }
            i = 2131367107;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static qh c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561679, viewGroup, false);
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
